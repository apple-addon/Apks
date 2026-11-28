package mh;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0304a0;
import p253M0.AbstractC3574g;
import p292Nj.C4101g;
import p294O0.InterfaceC4280i;
import p295O1.C4299m;
import p419U0.C6543c;
import p419U0.C6546f;
import p438V0.InterfaceC6963I;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p609e.ActivityC18198i;
import p649g1.C18623c;
import p757m1.InterfaceC20458A;
import p786o1.AbstractC20995d0;
import p786o1.C20962H;
import p786o1.C21004i;
import p786o1.InterfaceC20948A;
import p786o1.InterfaceC20971L0;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21022r;
import p786o1.InterfaceC21026t;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p837qi.C22829a;

/* JADX INFO: renamed from: mh.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20702u extends InterfaceC4280i.c implements InterfaceC21002h, InterfaceC21026t, InterfaceC20948A, InterfaceC21022r, InterfaceC20971L0 {

    /* JADX INFO: renamed from: L */
    public final C20688g f67258L;

    /* JADX INFO: renamed from: M */
    public float f67259M;

    /* JADX INFO: renamed from: Q */
    public C20704w f67260Q;

    /* JADX INFO: renamed from: T */
    public C20664E f67261T;

    public C20702u(C20704w state, float f10) {
        C19981l.m26525g(state, "state");
        C20688g c20688g = new C20688g();
        this.f67258L = c20688g;
        c20688g.f67212c.mo31896o(f10);
        this.f67259M = f10;
        this.f67260Q = state;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:3:0x0004, B:7:0x000d, B:9:0x001d, B:11:0x002b, B:18:0x003d, B:17:0x0034, B:21:0x004b), top: B:26:0x0004 }] */
    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        C20688g c20688g = this.f67258L;
        try {
            c20688g.f67216g = true;
            if (this.f14548H) {
                if (C22829a.m29134b(C6546f.m8834c(c20962h.f68192a.mo10050c())) >= 1) {
                    InterfaceC6963I interfaceC6963I = (InterfaceC6963I) C21004i.m27763a(this, C21471o0.f69650g);
                    C7880e c7880eM27237a = c20688g.m27237a();
                    if (c7880eM27237a == null) {
                        c7880eM27237a = interfaceC6963I.mo8266c();
                        c20688g.f67215f.setValue(c7880eM27237a);
                    } else {
                        if (c7880eM27237a.f26914s) {
                            c7880eM27237a = null;
                        }
                        if (c7880eM27237a == null) {
                            c7880eM27237a = interfaceC6963I.mo8266c();
                            c20688g.f67215f.setValue(c7880eM27237a);
                        }
                    }
                    c20962h.mo10051h1(C4299m.m6494b(c20962h.mo10050c()), c7880eM27237a, new C0304a0(c20962h, c7880eM27237a));
                    C7882g.m10332a(c20962h, c7880eM27237a);
                } else {
                    C18623c.m24753h(c20962h);
                }
            }
        } finally {
            c20688g.f67216g = false;
        }
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: j */
    public final void mo8509j(InterfaceC20458A coordinates) {
        C20688g c20688g = this.f67258L;
        C19981l.m26525g(coordinates, "coordinates");
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            if ((c20688g.m27238b() & 9223372034707292159L) == 9205357640488583168L && this.f14548H) {
                long jMo27004y = coordinates.mo27004y(0L);
                c20688g.getClass();
                c20688g.f67210a.setValue(new C6543c(jMo27004y));
                c20688g.f67211b.setValue(new C6546f(C4299m.m6495c(coordinates.mo26997a())));
                c20688g.f67213d = ((View) C21004i.m27763a(this, AndroidCompositionLocals_androidKt.f30413f)).getWindowId();
            }
            Unit unit = Unit.f64582a;
        } finally {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.ViewTreeObserver$OnPreDrawListener, mh.D] */
    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        ActivityC18198i activityC18198i;
        C20704w c20704w = this.f67260Q;
        c20704w.getClass();
        C20688g area = this.f67258L;
        C19981l.m26525g(area, "area");
        c20704w.f67266a.add(area);
        Context baseContext = (Context) C21004i.m27763a(this, AndroidCompositionLocals_androidKt.f30409b);
        while (true) {
            if (!(baseContext instanceof ActivityC18198i)) {
                if (!(baseContext instanceof ContextWrapper)) {
                    activityC18198i = null;
                    break;
                } else {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    C19981l.m26524f(baseContext, "getBaseContext(...)");
                }
            } else {
                activityC18198i = (ActivityC18198i) baseContext;
                break;
            }
        }
        if (activityC18198i != null) {
            C4101g.m6221c(m6437f2(), null, null, new C20703v(activityC18198i, this, null), 3);
        }
        final C20701t c20701t = new C20701t(this);
        View view = (View) C21004i.m27763a(this, AndroidCompositionLocals_androidKt.f30413f);
        ?? r10 = new ViewTreeObserver.OnPreDrawListener() { // from class: mh.D
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                c20701t.invoke();
                return true;
            }
        };
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnPreDrawListener(r10);
        this.f67261T = new C20664E(viewTreeObserver, view, r10);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        C20664E c20664e = this.f67261T;
        if (c20664e != null) {
            c20664e.dispose();
        }
        C20688g c20688g = this.f67258L;
        c20688g.getClass();
        c20688g.f67210a.setValue(new C6543c(9205357640488583168L));
        c20688g.f67211b.setValue(new C6546f(9205357640488583168L));
        c20688g.f67216g = false;
        C7880e c7880eM27237a = c20688g.m27237a();
        if (c7880eM27237a != null) {
            ((InterfaceC6963I) C21004i.m27763a(this, C21471o0.f69650g)).mo8264a(c7880eM27237a);
        }
        c20688g.f67215f.setValue(null);
        C20704w c20704w = this.f67260Q;
        c20704w.getClass();
        c20704w.f67266a.remove(c20688g);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: l2 */
    public final void mo3015l2() {
        C20688g c20688g = this.f67258L;
        c20688g.getClass();
        c20688g.f67210a.setValue(new C6543c(9205357640488583168L));
        c20688g.f67211b.setValue(new C6546f(9205357640488583168L));
        c20688g.f67216g = false;
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        if (this.f14548H) {
            long jMo27004y = abstractC20995d0.mo27004y(0L);
            C20688g c20688g = this.f67258L;
            c20688g.getClass();
            c20688g.f67210a.setValue(new C6543c(jMo27004y));
            c20688g.f67211b.setValue(new C6546f(C4299m.m6495c(abstractC20995d0.mo26997a())));
            c20688g.f67213d = ((View) C21004i.m27763a(this, AndroidCompositionLocals_androidKt.f30413f)).getWindowId();
        }
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return EnumC20660A.Source;
    }
}
