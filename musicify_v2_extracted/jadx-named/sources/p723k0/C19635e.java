package p723k0;

import ai.C8537n;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p048C4.C0558f;
import p149Gj.C1732w;
import p152H1.C1878n;
import p253M0.AbstractC3574g;
import p292Nj.C4130u0;
import p329Pe.C4620d;
import p558b0.C9664b1;
import p558b0.C9676e1;
import p740l0.C20005E0;
import p740l0.C20086n;
import p769n0.C20717d;
import p769n0.C20718e;
import p769n0.EnumC20716c;
import p803oi.InterfaceC21233l;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p985z1.C25664W;

/* JADX INFO: renamed from: k0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19635e {

    /* JADX INFO: renamed from: a */
    public final C19638h f63350a;

    /* JADX INFO: renamed from: b */
    public C19631a f63351b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f63352c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f63353d;

    /* JADX INFO: renamed from: e */
    public final C4620d f63354e;

    /* JADX INFO: renamed from: f */
    public final C0212c<a> f63355f;

    /* JADX INFO: renamed from: k0.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26205a(C19632b c19632b, C19632b c19632b2, boolean z10);
    }

    /* JADX INFO: renamed from: k0.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f63356a;

        static {
            int[] iArr = new int[EnumC20716c.values().length];
            try {
                iArr[EnumC20716c.ClearHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20716c.MergeIfPossible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC20716c.NeverMerge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f63356a = iArr;
        }
    }

    public C19635e(String str) {
        int length = str.length();
        long jM6260d = C4130u0.m6260d(length, length);
        this.f63350a = new C19638h(0);
        this.f63351b = new C19631a(new C19632b(str, C4130u0.m6264h(str.length(), jM6260d), null, null, null, null, 60), null, null, 14);
        this.f63352c = C0558f.m1093h(Boolean.FALSE);
        this.f63353d = C0558f.m1093h(new C19632b(str, jM6260d, null, null, null, null, 60));
        this.f63354e = new C4620d(this);
        this.f63355f = new C0212c<>(0, new a[16]);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0191  */
    /* JADX INFO: renamed from: a */
    public static final void m26201a(C19635e c19635e, C9664b1 c9664b1, boolean z10, EnumC20716c enumC20716c) {
        boolean z11;
        C19632b c19632bM26202b = c19635e.m26202b();
        if (c19635e.f63351b.m26195a().f64956a.f734c == 0 && C25664W.m31987c(c19632bM26202b.f63341d, c19635e.f63351b.f63334d)) {
            if (C19981l.m26521c(c19632bM26202b.f63342e, c19635e.f63351b.f63335e)) {
                if (C19981l.m26521c(c19632bM26202b.f63343f, c19635e.f63351b.f63337g)) {
                    if (C19981l.m26521c(c19632bM26202b.f63338a, c19635e.f63351b.f63336f)) {
                        return;
                    }
                }
            }
            C19632b c19632bM26202b2 = c19635e.m26202b();
            String string = c19635e.f63351b.f63332b.toString();
            C19631a c19631a = c19635e.f63351b;
            long j10 = c19631a.f63334d;
            C25664W c25664w = c19631a.f63335e;
            c19635e.m26204d(c19632bM26202b2, new C19632b(string, j10, c25664w, c19631a.f63337g, C19636f.m26206a(c25664w, c19631a.f63336f), null, 32), z10);
            return;
        }
        boolean z12 = c19635e.f63351b.m26195a().f64956a.f734c != 0;
        String string2 = c19635e.f63351b.f63332b.toString();
        C19631a c19631a2 = c19635e.f63351b;
        long j11 = c19631a2.f63334d;
        C25664W c25664w2 = c19631a2.f63335e;
        C19632b c19632b = new C19632b(string2, j11, c25664w2, c19631a2.f63337g, C19636f.m26206a(c25664w2, c19631a2.f63336f), null, 32);
        if (c9664b1 == null) {
            c19635e.m26204d(c19632bM26202b, c19632b, z12 && z10);
            c19635e.m26203c(c19632bM26202b, c19632b, c19635e.f63351b.m26195a(), enumC20716c);
            return;
        }
        C19631a c19631a3 = new C19631a(c19632b, c19635e.f63351b.m26195a(), null, 8);
        c9664b1.getClass();
        if (c19631a3.m26195a().f64956a.f734c == 1 && C25664W.m31989e(c19631a3.m26195a().m26637c()) == 1 && C25664W.m31988d(c19631a3.f63334d)) {
            int iM31991g = C25664W.m31991g(c19631a3.m26195a().m26637c());
            if (((C25506A0) c9664b1.f35002b).mo31950p() != iM31991g) {
                ((C9676e1) c9664b1.f35001a).invoke();
                c9664b1.m14013b(iM31991g);
            }
        } else {
            c9664b1.m14013b(-1);
        }
        C20005E0 c20005e0 = c19631a3.f63332b;
        boolean zM2977v = C1732w.m2977v(c20005e0, c19632b);
        boolean zM31987c = C25664W.m31987c(c19631a3.f63334d, c19632b.f63341d);
        if (zM2977v && zM31987c) {
            c19635e.m26204d(c19632bM26202b, C19631a.m26194g(c19631a3, 0L, c19632b.f63342e, 13), z10);
        } else {
            C19632b c19632bM26194g = C19631a.m26194g(c19635e.f63351b, 0L, null, 15);
            if (zM2977v) {
                z11 = zM31987c;
                if (!z11) {
                    C19631a c19631a4 = c19635e.f63351b;
                    long j12 = c19631a3.f63334d;
                    c19631a4.m26200f(C4130u0.m6260d((int) (j12 >> 32), (int) (j12 & 4294967295L)));
                }
            } else {
                z11 = zM31987c;
                c19635e.f63351b = new C19631a(new C19632b(c20005e0.toString(), c19631a3.f63334d, null, null, null, null, 60), null, null, 14);
            }
            if (zM2977v && z11) {
                if (!C19981l.m26521c(c19632bM26194g.f63342e, c19631a3.f63335e)) {
                    c19635e.f63351b.m26199e(null);
                }
            } else {
                c19635e.f63351b.m26199e(null);
            }
            c19635e.m26204d(c19632bM26194g, C19631a.m26194g(c19635e.f63351b, 0L, null, 15), true);
        }
        c19635e.m26203c(c19632bM26202b, c19635e.m26202b(), c19631a3.m26195a(), enumC20716c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final C19632b m26202b() {
        return (C19632b) this.f63353d.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m26203c(C19632b c19632b, C19632b c19632b2, C20086n c20086n, EnumC20716c enumC20716c) {
        int i10 = b.f63356a[enumC20716c.ordinal()];
        C19638h c19638h = this.f63350a;
        if (i10 == 1) {
            c19638h.f63359b.setValue(null);
            C20718e<C20717d> c20718e = c19638h.f63358a;
            c20718e.f67312b.clear();
            c20718e.f67313c.clear();
            return;
        }
        if (i10 == 2) {
            C1878n.m3124g(c19638h, c19632b, c19632b2, c20086n, true);
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            C1878n.m3124g(c19638h, c19632b, c19632b2, c20086n, false);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m26204d(C19632b c19632b, C19632b c19632b2, boolean z10) {
        this.f63353d.setValue(c19632b2);
        this.f63352c.setValue(Boolean.FALSE);
        C0212c<a> c0212c = this.f63355f;
        a[] aVarArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            aVarArr[i11].mo26205a(c19632b, c19632b2, (!z10 || C1732w.m2977v(c19632b.f63340c, c19632b2) || c19632b.f63342e == null) ? false : true);
        }
    }

    public final String toString() {
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            return "TextFieldState(selection=" + ((Object) C25664W.m31993i(m26202b().f63341d)) + ", text=\"" + ((Object) m26202b().f63340c) + "\")";
        } finally {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        }
    }
}
