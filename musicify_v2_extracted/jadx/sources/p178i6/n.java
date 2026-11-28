package p178i6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.List;
import p198j6.g;
import p219k6.a;
import p219k6.b;
import p238l6.c;
import p276n6.f;
import p276n6.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X5.n f59655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f59656b;

    public n(X5.n nVar, l lVar) {
        this.f59655a = nVar;
        this.f59656b = lVar;
    }

    public static e a(g gVar, Throwable th2) {
        Drawable drawableB;
        if (th2 instanceof j) {
            gVar.f59589E.getClass();
            c cVar = f.f65739a;
            gVar.f59589E.getClass();
            drawableB = f.b(gVar, gVar.f59587C, gVar.f59586B);
        } else {
            gVar.f59589E.getClass();
            drawableB = f.b(gVar, gVar.f59587C, gVar.f59586B);
        }
        return new e(drawableB, gVar, th2);
    }

    public static boolean b(g gVar, Bitmap.Config config) {
        if (config == Bitmap.Config.HARDWARE) {
            if (gVar.l) {
                a aVar = gVar.f59592c;
                if (aVar instanceof b) {
                    View view = ((b) aVar).getView();
                    if (!view.isAttachedToWindow() || view.isHardwareAccelerated()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final k c(g gVar, g gVar2) {
        List<c> list = gVar.f59596g;
        boolean zIsEmpty = list.isEmpty();
        Bitmap.Config config = gVar.f59594e;
        if ((!zIsEmpty && !p042bi.n.N(p276n6.g.f65741a, config)) || (config == Bitmap.Config.HARDWARE && !b(gVar, config))) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap.Config config2 = config;
        p198j6.a aVar = gVar2.f60225a;
        j6.a.b bVar = j6.a.b.f60220a;
        return new k(gVar.f59590a, config2, null, gVar2, (kotlin.jvm.internal.l.c(aVar, bVar) || kotlin.jvm.internal.l.c(gVar2.f60226b, bVar)) ? p198j6.f.FIT : gVar.f59611x, f.a(gVar), gVar.f59601m && list.isEmpty() && config2 != Bitmap.Config.ALPHA_8, gVar.f59602n, gVar.f59593d, gVar.f59598i, gVar.f59599j, gVar.f59612y, gVar.f59603o, gVar.f59604p, gVar.f59605q);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public final k d(k kVar) {
        boolean z10;
        boolean z11;
        Bitmap.Config config = kVar.f59637b;
        b bVar = kVar.f59649o;
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        if (bVar.a()) {
            l lVar = this.f59656b;
            synchronized (lVar) {
                lVar.a();
                z11 = lVar.f65760e;
            }
            if (z11) {
                z10 = false;
            } else {
                bVar = b.DISABLED;
                z10 = true;
            }
        } else {
            z10 = false;
        }
        return z10 ? new k(kVar.f59636a, config, kVar.f59638c, kVar.f59639d, kVar.f59640e, kVar.f59641f, kVar.f59642g, kVar.f59643h, kVar.f59644i, kVar.f59645j, kVar.f59646k, kVar.l, kVar.f59647m, kVar.f59648n, bVar) : kVar;
    }
}
