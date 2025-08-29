(function(){
  function el(id){return document.getElementById(id);}

  function fetchClients(){
    fetch('/api/clients').then(function(r){return r.json();}).then(function(list){
      var ul = el('clientList'); ul.innerHTML = '';
      list.forEach(function(c){
        var li = document.createElement('li');
        li.textContent = c.clientId + ' - ' + c.name + ' ('+c.cgRating+')';
        li.style.cursor = 'pointer';
        li.onclick = function(){ loadClient(c.clientId); };
        ul.appendChild(li);
      });
    }).catch(function(e){ console.error(e); });
  }

  function loadClient(id){
    fetch('/api/clients/' + id + '/analysis')
      .then(function(r){return r.json();})
      .then(function(resp){
        el('title').textContent = resp.client.name + ' (' + resp.client.clientId + ')';
        el('summary').innerHTML = '<b>Limits:</b> ' + resp.client.limits + ' &nbsp; <b>Exposure:</b> ' + resp.client.exposure + ' &nbsp; <b>RWA:</b> ' + resp.client.rwa;
        el('commentary').textContent = resp.commentary + '\n\nAudit events:\n' + JSON.stringify(resp.audit, null, 2);
      });
  }

  fetchClients();
})();