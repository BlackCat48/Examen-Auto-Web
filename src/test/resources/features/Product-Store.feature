Feature: Product - Store

  @productoTienda
  Scenario Outline: : Validar del precio de un producto
    Given estoy en la tienda
    When me logueo con mi usuario "<email>" y clave "<password>"
    And navego a la categoria "<category>" y subcategoria "<subcategory>"
    And agrego 2 unidades del primer producto al carrito
    Then valido en el popup la confirmacion del producto agregado
    And valido en el popup que el monto total sea calculado correctamente
    When finalizo la compra
    Then valido el titulo de la pagina del carrito
    And vuelvo a validar el calculo de precios en el carrito
    Examples:
      | email                      | password     | category  | subcategory |
      | fiorella.matta98@gmail.com | KuL8aExhdJ5K | clothes   | men         |
      | fiorella.matta98@gmail.com | 123456       | clothes   | men         |
      | fiorella.matta98@gmail.com | KuL8aExhdJ5K | abarrotes | men         |