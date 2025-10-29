FROM ghcr.io/valhalla/valhalla:latest
COPY custom_files/valhalla.json /valhalla/valhalla.json
COPY ../../../../../../../blumenau-acessibilidade.pbf /valhalla/blumenau-acessibilidade.pbf
CMD ["valhalla_service", "/valhalla/valhalla.json"]
