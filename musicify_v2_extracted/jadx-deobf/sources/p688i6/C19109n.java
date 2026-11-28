package p688i6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import bi.C10075n;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p483X5.C7675n;
import p708j6.AbstractC19315a;
import p708j6.C19321g;
import p708j6.EnumC19320f;
import p729k6.InterfaceC19681a;
import p729k6.InterfaceC19682b;
import p746l6.InterfaceC20130c;
import p775n6.C20757f;
import p775n6.C20758g;
import p775n6.ComponentCallbacks2C20763l;

/* JADX INFO: renamed from: i6.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19109n {

    /* JADX INFO: renamed from: a */
    public final C7675n f61223a;

    /* JADX INFO: renamed from: b */
    public final ComponentCallbacks2C20763l f61224b;

    public C19109n(C7675n c7675n, ComponentCallbacks2C20763l componentCallbacks2C20763l) {
        this.f61223a = c7675n;
        this.f61224b = componentCallbacks2C20763l;
    }

    /* JADX INFO: renamed from: a */
    public static C19100e m25316a(C19102g c19102g, Throwable th2) {
        Drawable drawableM27348b;
        if (th2 instanceof C19105j) {
            c19102g.f61152E.getClass();
            C19098c c19098c = C20757f.f67395a;
            c19102g.f61152E.getClass();
            drawableM27348b = C20757f.m27348b(c19102g, c19102g.f61150C, c19102g.f61149B);
        } else {
            c19102g.f61152E.getClass();
            drawableM27348b = C20757f.m27348b(c19102g, c19102g.f61150C, c19102g.f61149B);
        }
        return new C19100e(drawableM27348b, c19102g, th2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25317b(C19102g c19102g, Bitmap.Config config) {
        if (config == Bitmap.Config.HARDWARE) {
            if (c19102g.f61164l) {
                InterfaceC19681a interfaceC19681a = c19102g.f61155c;
                if (interfaceC19681a instanceof InterfaceC19682b) {
                    View view = ((InterfaceC19682b) interfaceC19681a).getView();
                    if (!view.isAttachedToWindow() || view.isHardwareAccelerated()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final C19106k m25318c(C19102g c19102g, C19321g c19321g) {
        List<InterfaceC20130c> list = c19102g.f61159g;
        boolean zIsEmpty = list.isEmpty();
        Bitmap.Config config = c19102g.f61157e;
        if ((!zIsEmpty && !C10075n.m14354N(C20758g.f67397a, config)) || (config == Bitmap.Config.HARDWARE && !m25317b(c19102g, config))) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap.Config config2 = config;
        AbstractC19315a abstractC19315a = c19321g.f61796a;
        AbstractC19315a.b bVar = AbstractC19315a.b.f61791a;
        return new C19106k(c19102g.f61153a, config2, null, c19321g, (C19981l.m26521c(abstractC19315a, bVar) || C19981l.m26521c(c19321g.f61797b, bVar)) ? EnumC19320f.FIT : c19102g.f61176x, C20757f.m27347a(c19102g), c19102g.f61165m && list.isEmpty() && config2 != Bitmap.Config.ALPHA_8, c19102g.f61166n, c19102g.f61156d, c19102g.f61161i, c19102g.f61162j, c19102g.f61177y, c19102g.f61167o, c19102g.f61168p, c19102g.f61169q);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX INFO: renamed from: d */
    public final C19106k m25319d(C19106k c19106k) {
        boolean z10;
        boolean z11;
        Bitmap.Config config = c19106k.f61204b;
        EnumC19097b enumC19097b = c19106k.f61217o;
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        if (enumC19097b.m25305a()) {
            ComponentCallbacks2C20763l componentCallbacks2C20763l = this.f61224b;
            synchronized (componentCallbacks2C20763l) {
                componentCallbacks2C20763l.m27355a();
                z11 = componentCallbacks2C20763l.f67416e;
            }
            if (z11) {
                z10 = false;
            } else {
                enumC19097b = EnumC19097b.DISABLED;
                z10 = true;
            }
        } else {
            z10 = false;
        }
        return z10 ? new C19106k(c19106k.f61203a, config, c19106k.f61205c, c19106k.f61206d, c19106k.f61207e, c19106k.f61208f, c19106k.f61209g, c19106k.f61210h, c19106k.f61211i, c19106k.f61212j, c19106k.f61213k, c19106k.f61214l, c19106k.f61215m, c19106k.f61216n, enumC19097b) : c19106k;
    }
}
