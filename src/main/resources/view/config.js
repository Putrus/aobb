import { GraphicEntityModule } from './entity-module/GraphicEntityModule.js';
import { ToggleModule } from './toggle-module/ToggleModule.js';

export const modules = [
  GraphicEntityModule,
  ToggleModule
];

export const options = [
  ToggleModule.defineToggle({
    toggle: 'grid',
    title: 'GRID',
    values: {
      'ON': true,
      'OFF': false
    },
    default: false
  })
];
