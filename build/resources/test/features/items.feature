Feature: Item Management

  @create
  Scenario: Create a new item
    Given I am on the items page
    When I create a new item with the text "Esto es una prueba" and image "/Users/roblesbr/Documents/selenium/src/main/resources/coleman.jpg"
    Then the item with the text "Esto es una prueba" should appear in the list

  @edit
  Scenario: Edit an existing item
    Given I am on the items page
    When I edit the item with the text "Esto es una prueba" to "Esto es una prueba editada"
    Then the item with the text "Esto es una prueba editada" should appear in the list

  @delete
  Scenario: Delete the created item
    Given I am on the items page
    When I delete the item with the text "Esto es una prueba editada"
    Then the item with the text "Esto es una prueba editada" should not appear in the list

  @maxlength
  Scenario: Check max description length
    Given I am on the items page
    When I try to create an item with description longer than 255 characters
    Then I should see a validation error

  @creators
  Scenario: Verify creators text exists
    Given I am on the items page
    Then the item "Creators: Matt Duffer, Ross Duffer" should appear in the list
