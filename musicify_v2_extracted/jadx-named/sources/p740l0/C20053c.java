package p740l0;

import android.graphics.Rect;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0304a0;
import p089E1.C0952L;
import p089E1.C0982q;
import p089E1.InterfaceC0942B;
import p093E5.C1001c;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4124r0;
import p334Pj.EnumC4675a;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.InterfaceC4869i0;
import p419U0.C6544d;
import p558b0.C9715r1;
import p558b0.C9718s1;
import p702j0.C19257d;
import p837qi.C22829a;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20053c extends AbstractC19997A0 {

    /* JADX INFO: renamed from: b */
    public InterfaceC4124r0 f64810b;

    /* JADX INFO: renamed from: c */
    public C20001C0 f64811c;

    /* JADX INFO: renamed from: d */
    public C4881o0 f64812d;

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: a */
    public final void mo1648a() {
        C20108w0 c20108w0 = this.f64610a;
        if (c20108w0 == null) {
            return;
        }
        this.f64810b = c20108w0.f14548H ? C4101g.m6221c(c20108w0.m6437f2(), null, EnumC4056I.UNDISPATCHED, new C20106v0(c20108w0, new C20050b(null, this, c20108w0, null), null), 1) : null;
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: b */
    public final void mo1649b(C0952L c0952l, InterfaceC0942B interfaceC0942B, C25659Q c25659q, C9718s1 c9718s1, C6544d c6544d, C6544d c6544d2) {
        C20001C0 c20001c0 = this.f64811c;
        if (c20001c0 != null) {
            C20114z0 c20114z0 = c20001c0.f64642m;
            synchronized (c20114z0.f65014c) {
                try {
                    c20114z0.f65021j = c0952l;
                    c20114z0.f65023l = interfaceC0942B;
                    c20114z0.f65022k = c25659q;
                    c20114z0.f65024m = c6544d;
                    c20114z0.f65025n = c6544d2;
                    if (c20114z0.f65016e || c20114z0.f65015d) {
                        c20114z0.m26655a();
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: c */
    public final void mo1650c() throws Throwable {
        InterfaceC4124r0 interfaceC4124r0 = this.f64810b;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.f64810b = null;
        InterfaceC4869i0<Unit> interfaceC4869i0M26581k = m26581k();
        if (interfaceC4869i0M26581k != null) {
            ((C4881o0) interfaceC4869i0M26581k).mo7106h();
        }
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: d */
    public final void mo1651d(C0952L c0952l, C0952L c0952l2) {
        C20001C0 c20001c0 = this.f64811c;
        if (c20001c0 != null) {
            boolean z10 = (C25664W.m31987c(c20001c0.f64637h.f3075b, c0952l2.f3075b) && C19981l.m26521c(c20001c0.f64637h.f3076c, c0952l2.f3076c)) ? false : true;
            c20001c0.f64637h = c0952l2;
            int size = c20001c0.f64639j.size();
            for (int i10 = 0; i10 < size; i10++) {
                InputConnectionC20007F0 inputConnectionC20007F0 = (InputConnectionC20007F0) ((WeakReference) c20001c0.f64639j.get(i10)).get();
                if (inputConnectionC20007F0 != null) {
                    inputConnectionC20007F0.f64661g = c0952l2;
                }
            }
            C20114z0 c20114z0 = c20001c0.f64642m;
            synchronized (c20114z0.f65014c) {
                c20114z0.f65021j = null;
                c20114z0.f65023l = null;
                c20114z0.f65022k = null;
                c20114z0.f65024m = null;
                c20114z0.f65025n = null;
                Unit unit = Unit.f64582a;
            }
            if (C19981l.m26521c(c0952l, c0952l2)) {
                if (z10) {
                    C20102t0 c20102t0 = c20001c0.f64631b;
                    int iM31991g = C25664W.m31991g(c0952l2.f3075b);
                    int iM31990f = C25664W.m31990f(c0952l2.f3075b);
                    C25664W c25664w = c20001c0.f64637h.f3076c;
                    int iM31991g2 = c25664w != null ? C25664W.m31991g(c25664w.f88247a) : -1;
                    C25664W c25664w2 = c20001c0.f64637h.f3076c;
                    c20102t0.m26645b(iM31991g, iM31990f, iM31991g2, c25664w2 != null ? C25664W.m31990f(c25664w2.f88247a) : -1);
                    return;
                }
                return;
            }
            if (c0952l != null && (!C19981l.m26521c(c0952l.f3074a.f88265b, c0952l2.f3074a.f88265b) || (C25664W.m31987c(c0952l.f3075b, c0952l2.f3075b) && !C19981l.m26521c(c0952l.f3076c, c0952l2.f3076c)))) {
                C20102t0 c20102t1 = c20001c0.f64631b;
                c20102t1.m26644a().restartInput(c20102t1.f65000a);
                return;
            }
            int size2 = c20001c0.f64639j.size();
            for (int i11 = 0; i11 < size2; i11++) {
                InputConnectionC20007F0 inputConnectionC20007F1 = (InputConnectionC20007F0) ((WeakReference) c20001c0.f64639j.get(i11)).get();
                if (inputConnectionC20007F1 != null) {
                    C0952L c0952l3 = c20001c0.f64637h;
                    C20102t0 c20102t2 = c20001c0.f64631b;
                    if (inputConnectionC20007F1.f64665k) {
                        inputConnectionC20007F1.f64661g = c0952l3;
                        if (inputConnectionC20007F1.f64663i) {
                            c20102t2.m26644a().updateExtractedText(c20102t2.f65000a, inputConnectionC20007F1.f64662h, C1001c.m1721c(c0952l3));
                        }
                        C25664W c25664w3 = c0952l3.f3076c;
                        int iM31991g3 = c25664w3 != null ? C25664W.m31991g(c25664w3.f88247a) : -1;
                        C25664W c25664w4 = c0952l3.f3076c;
                        int iM31990f2 = c25664w4 != null ? C25664W.m31990f(c25664w4.f88247a) : -1;
                        long j10 = c0952l3.f3075b;
                        c20102t2.m26645b(C25664W.m31991g(j10), C25664W.m31990f(j10), iM31991g3, iM31990f2);
                    }
                }
            }
        }
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: g */
    public final void mo1654g(C0952L c0952l, C0982q c0982q, C9715r1 c9715r1, C0304a0 c0304a0) {
        C20047a c20047a = new C20047a(c0952l, this, c0982q, c9715r1, c0304a0);
        C20108w0 c20108w0 = this.f64610a;
        if (c20108w0 == null) {
            return;
        }
        this.f64810b = c20108w0.f14548H ? C4101g.m6221c(c20108w0.m6437f2(), null, EnumC4056I.UNDISPATCHED, new C20106v0(c20108w0, new C20050b(c20047a, this, c20108w0, null), null), 1) : null;
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: h */
    public final void mo1655h(C6544d c6544d) {
        Rect rect;
        C20001C0 c20001c0 = this.f64811c;
        if (c20001c0 != null) {
            c20001c0.f64641l = new Rect(C22829a.m29134b(c6544d.f22021a), C22829a.m29134b(c6544d.f22022b), C22829a.m29134b(c6544d.f22023c), C22829a.m29134b(c6544d.f22024d));
            if (!c20001c0.f64639j.isEmpty() || (rect = c20001c0.f64641l) == null) {
                return;
            }
            c20001c0.f64630a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // p740l0.AbstractC19997A0
    /* JADX INFO: renamed from: i */
    public final void mo26534i() {
        InterfaceC4869i0<Unit> interfaceC4869i0M26581k = m26581k();
        if (interfaceC4869i0M26581k != null) {
            ((C4881o0) interfaceC4869i0M26581k).mo7104a(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC4869i0<Unit> m26581k() {
        C4881o0 c4881o0 = this.f64812d;
        if (c4881o0 != null) {
            return c4881o0;
        }
        if (!C19257d.f61549a) {
            return null;
        }
        C4881o0 c4881o0M7125b = C4885q0.m7125b(1, 0, EnumC4675a.DROP_LATEST, 2);
        this.f64812d = c4881o0M7125b;
        return c4881o0M7125b;
    }
}
