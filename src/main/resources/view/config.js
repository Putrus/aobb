import { GraphicEntityModule } from './entity-module/GraphicEntityModule.js';
import { ToggleModule } from './toggle-module/ToggleModule.js';
import { TooltipModule } from './tooltip-module/TooltipModule.js';

export const modules = [
  GraphicEntityModule,
  ToggleModule,
  TooltipModule
];

// Initial state: default to 'THIN' so grid is visible on launch
let currentGrid = 'THIN';
ToggleModule.toggles['gridThin'] = true;
ToggleModule.toggles['gridThick'] = false;

export const options = [
  {
    title: 'GRID',
    get: function () {
      return currentGrid;
    },
    set: function (val) {
      currentGrid = val;
      ToggleModule.toggles['gridThin'] = (val === 'THIN');
      ToggleModule.toggles['gridThick'] = (val === 'THICK');
      ToggleModule.refreshContent();
    },
    values: {
      'THICK': 'THICK',
      'THIN': 'THIN',
      'OFF': 'OFF'
    }
  }
];
