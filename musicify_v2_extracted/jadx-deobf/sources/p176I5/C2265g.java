package p176I5;

import android.graphics.Rect;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p114F5.C1280b;
import p135G5.C1547c;
import p135G5.C1558n;
import p135G5.C1559o;
import p135G5.InterfaceC1546b;

/* JADX INFO: renamed from: I5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2265g {
    /* JADX INFO: renamed from: a */
    public static C1547c m3631a(C1559o windowMetrics, FoldingFeature oemFeature) {
        C1547c.a aVar;
        InterfaceC1546b.b bVar;
        C19981l.m26525g(windowMetrics, "windowMetrics");
        C19981l.m26525g(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            aVar = C1547c.a.f5064b;
        } else {
            if (type != 2) {
                return null;
            }
            aVar = C1547c.a.f5065c;
        }
        int state = oemFeature.getState();
        if (state == 1) {
            bVar = InterfaceC1546b.b.f5058b;
        } else {
            if (state != 2) {
                return null;
            }
            bVar = InterfaceC1546b.b.f5059c;
        }
        Rect bounds = oemFeature.getBounds();
        C19981l.m26524f(bounds, "getBounds(...)");
        C1280b c1280b = new C1280b(bounds);
        Rect rectM2666a = windowMetrics.m2666a();
        if (c1280b.m2239a() == 0 && c1280b.m2240b() == 0) {
            return null;
        }
        if (c1280b.m2240b() != rectM2666a.width() && c1280b.m2239a() != rectM2666a.height()) {
            return null;
        }
        if (c1280b.m2240b() < rectM2666a.width() && c1280b.m2239a() < rectM2666a.height()) {
            return null;
        }
        if (c1280b.m2240b() == rectM2666a.width() && c1280b.m2239a() == rectM2666a.height()) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        C19981l.m26524f(bounds2, "getBounds(...)");
        return new C1547c(new C1280b(bounds2), aVar, bVar);
    }

    /* JADX INFO: renamed from: b */
    public static C1558n m3632b(C1559o windowMetrics, WindowLayoutInfo info) {
        C19981l.m26525g(windowMetrics, "windowMetrics");
        C19981l.m26525g(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        C19981l.m26524f(displayFeatures, "getDisplayFeatures(...)");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            C1547c c1547cM3631a = foldingFeature instanceof FoldingFeature ? m3631a(windowMetrics, foldingFeature) : null;
            if (c1547cM3631a != null) {
                arrayList.add(c1547cM3631a);
            }
        }
        return new C1558n(arrayList);
    }
}
