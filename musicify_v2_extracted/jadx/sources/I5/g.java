package I5;

import G5.n;
import G5.o;
import android.graphics.Rect;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static G5.c a(o windowMetrics, FoldingFeature oemFeature) {
        G5.c.a aVar;
        G5.b.C0055b c0055b;
        l.g(windowMetrics, "windowMetrics");
        l.g(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            aVar = G5.c.a.f5026b;
        } else {
            if (type != 2) {
                return null;
            }
            aVar = G5.c.a.f5027c;
        }
        int state = oemFeature.getState();
        if (state == 1) {
            c0055b = G5.b.C0055b.f5020b;
        } else {
            if (state != 2) {
                return null;
            }
            c0055b = G5.b.C0055b.f5021c;
        }
        Rect bounds = oemFeature.getBounds();
        l.f(bounds, "getBounds(...)");
        F5.b bVar = new F5.b(bounds);
        Rect rectA = windowMetrics.a();
        if (bVar.a() == 0 && bVar.b() == 0) {
            return null;
        }
        if (bVar.b() != rectA.width() && bVar.a() != rectA.height()) {
            return null;
        }
        if (bVar.b() < rectA.width() && bVar.a() < rectA.height()) {
            return null;
        }
        if (bVar.b() == rectA.width() && bVar.a() == rectA.height()) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        l.f(bounds2, "getBounds(...)");
        return new G5.c(new F5.b(bounds2), aVar, c0055b);
    }

    public static n b(o windowMetrics, WindowLayoutInfo info) {
        l.g(windowMetrics, "windowMetrics");
        l.g(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        l.f(displayFeatures, "getDisplayFeatures(...)");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            G5.c cVarA = foldingFeature instanceof FoldingFeature ? a(windowMetrics, foldingFeature) : null;
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return new n(arrayList);
    }
}
