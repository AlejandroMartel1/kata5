package software.ulpgc.kata5.application.folder2;

import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.Plot;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYBarRenderer;

import static java.awt.Color.*;

public class Desktop {

    private final Plot plot;

    Desktop(Plot plot) {
        this.plot = plot;
    }

    public static Desktop createDesktop(Plot plot) {
        return new Desktop(plot);
    }

    public JFreeChart forXYPlot() {
        XYPlot xyPlot = (XYPlot) plot;
        setBackgroundTheme(xyPlot);
        setForegroundTheme(xyPlot);
        return xyPlot.getChart();
    }

    private void setBackgroundTheme(XYPlot xyPlot) {
        xyPlot.setBackgroundPaint(WHITE);
    }

    private void setForegroundTheme(XYPlot xyPlot) {
        XYBarRenderer renderer = (XYBarRenderer) xyPlot.getRenderer();
        setBarColor(renderer);
        setBarBorder(renderer);
    }

    private void setBarBorder(XYBarRenderer renderer) {
        renderer.setDrawBarOutline(true);
        renderer.setDefaultOutlinePaint(BLACK);
    }

    private void setBarColor(XYBarRenderer renderer) {
        renderer.setSeriesPaint(0, BLUE);
    }
}
