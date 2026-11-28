package p170I;

import ai.C8535l;
import ai.EnumC8536m;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p067D1.C0752g;
import p067D1.C0753h;
import p253M0.AbstractC3574g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: I.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2072P0 {

    /* JADX INFO: renamed from: a */
    public static final C2056H0 f6728a = new C2056H0(0);

    /* JADX INFO: renamed from: b */
    public static final Object f6729b = C8535l.m11030a(EnumC8536m.NONE, new C2058I0(0));

    /* JADX INFO: renamed from: I.P0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC25546Q {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2046C0 f6730a;

        public a(C2046C0 c2046c0) {
            this.f6730a = c2046c0;
        }

        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
            C2046C0 c2046c0 = this.f6730a;
            c2046c0.m3401h();
            c2046c0.f6622a.getClass();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <S, T, V extends AbstractC2146s> void m3418a(final C2046C0<S> c2046c0, final C2046C0<S>.d<T, V> dVar, final T t9, final T t10, final InterfaceC2049E<T> interfaceC2049E, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(867041821);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c2046c0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(dVar) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c25613qMo31819i.mo31809O(t9) : c25613qMo31819i.mo31797C(t9) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c25613qMo31819i.mo31809O(t10) : c25613qMo31819i.mo31797C(t10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c25613qMo31819i.mo31809O(interfaceC2049E) : c25613qMo31819i.mo31797C(interfaceC2049E) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if (!c25613qMo31819i.mo31829s(i11 & 1, (i11 & 9363) != 9362)) {
            c25613qMo31819i.mo31803I();
        } else if (c2046c0.m3399f()) {
            dVar.m3410h(t9, t10, interfaceC2049E);
        } else {
            dVar.m3411j(t10, interfaceC2049E);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: I.K0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C2072P0.m3418a(c2046c0, dVar, t9, t10, interfaceC2049E, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: b */
    public static final C2046C0.a m3419b(C2046C0 c2046c0, C2079T0 c2079t0, String str, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        C2046C0.a.C25966a c25966a;
        if ((i11 & 2) != 0) {
            str = "DeferredAnimation";
        }
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i12 > 4 && interfaceC25604n.mo31809O(c2046c0)) || (i10 & 6) == 4;
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (z11 || objMo31795A == c26305a) {
            objMo31795A = new C2046C0.a(c2079t0, str);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C2046C0.a aVar = (C2046C0.a) objMo31795A;
        if ((i12 <= 4 || !interfaceC25604n.mo31809O(c2046c0)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zMo31797C = interfaceC25604n.mo31797C(aVar) | z10;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == c26305a) {
            objMo31795A2 = new C2054G0(c2046c0, 0, aVar);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31750c(aVar, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        if (c2046c0.m3399f() && (c25966a = (C2046C0.a.C25966a) aVar.f6634b.getValue()) != null) {
            AbstractC19983n abstractC19983n = c25966a.f6638c;
            C2046C0<S> c2046c1 = C2046C0.this;
            c25966a.f6636a.m3410h((T) abstractC19983n.invoke(c2046c1.m3398e().mo3056e()), (T) c25966a.f6638c.invoke(c2046c1.m3398e().mo3055b()), (InterfaceC2049E<T>) ((InterfaceC2049E) c25966a.f6637b.invoke(c2046c1.m3398e())));
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public static final C2046C0.d m3420c(C2046C0 c2046c0, Object obj, Object obj2, InterfaceC2049E interfaceC2049E, InterfaceC2077S0 interfaceC2077S0, InterfaceC25604n interfaceC25604n, int i10) {
        boolean zMo31809O = interfaceC25604n.mo31809O(c2046c0);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj3 = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj3) {
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                AbstractC2146s abstractC2146s = (AbstractC2146s) interfaceC2077S0.mo3465a().invoke(obj2);
                abstractC2146s.mo3517d();
                objMo31795A = new C2046C0.d(obj, abstractC2146s, interfaceC2077S0);
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                interfaceC25604n.mo31830t(objMo31795A);
            } catch (Throwable th2) {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                throw th2;
            }
        }
        C2046C0.d dVar = (C2046C0.d) objMo31795A;
        m3418a(c2046c0, dVar, obj, obj2, interfaceC2049E, interfaceC25604n, 0);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(c2046c0) | interfaceC25604n.mo31809O(dVar);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A2 == obj3) {
            objMo31795A2 = new C0753h(c2046c0, 1, dVar);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31750c(dVar, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        return dVar;
    }

    /* JADX INFO: renamed from: d */
    public static final C2046C0 m3421d(C2096b0 c2096b0, String str, InterfaceC25604n interfaceC25604n, int i10) {
        boolean z10 = (((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(c2096b0)) || (i10 & 6) == 4;
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (z10 || objMo31795A == obj) {
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                Object c2046c0 = new C2046C0(c2096b0, null, str);
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                interfaceC25604n.mo31830t(c2046c0);
                objMo31795A = c2046c0;
            } catch (Throwable th2) {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                throw th2;
            }
        }
        C2046C0 c2046c1 = (C2046C0) objMo31795A;
        interfaceC25604n.mo31810P(-1357145920);
        c2046c1.m3394a(c2096b0.f6778c.getValue(), interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
        boolean zMo31809O = interfaceC25604n.mo31809O(c2046c1);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C2050E0(c2046c1, 0);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31750c(c2046c1, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        return c2046c1;
    }

    /* JADX INFO: renamed from: e */
    public static final <T> C2046C0<T> m3422e(T t9, String str, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = new C2046C0(new C2096b0(t9), null, str);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C2046C0<T> c2046c0 = (C2046C0) objMo31795A;
        c2046c0.m3394a(t9, interfaceC25604n, (i10 & 8) | 48 | (i10 & 14));
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == c26305a) {
            objMo31795A2 = new C0752g(c2046c0, 1);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31750c(c2046c0, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        return c2046c0;
    }
}
