package p757m1;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p108F.C1175B;
import p108F.C1181H;
import p108F.C1184K;
import p108F.C1185L;
import p253M0.C3581n;
import p253M0.C3584q;
import p253M0.InterfaceC3590w;
import p771n2.C20728b;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24876U;
import p943x2.C24877V;
import p943x2.C24883e;
import p943x2.InterfaceC24895q;
import p984z0.C25506A0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: m1.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC20545t extends C24876U.b implements Runnable, InterfaceC24895q, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b */
    public boolean f66653b;

    /* JADX INFO: renamed from: c */
    public int f66654c;

    /* JADX INFO: renamed from: d */
    public C24877V f66655d;

    /* JADX INFO: renamed from: e */
    public final C1184K f66656e;

    /* JADX INFO: renamed from: f */
    public final C25506A0 f66657f;

    /* JADX INFO: renamed from: g */
    public final C1181H<InterfaceC25623t0<Rect>> f66658g;

    /* JADX INFO: renamed from: h */
    public final C3584q<InterfaceC20459A0> f66659h;

    public RunnableC20545t() {
        super(1);
        C1184K c1184k = new C1184K(9);
        InterfaceC20498U0.f66568a.getClass();
        c1184k.m2046m(InterfaceC20498U0.a.f66570b, new C20504X0("caption bar"));
        c1184k.m2046m(InterfaceC20498U0.a.f66571c, new C20504X0("display cutout"));
        c1184k.m2046m(InterfaceC20498U0.a.f66572d, new C20504X0("ime"));
        c1184k.m2046m(InterfaceC20498U0.a.f66573e, new C20504X0("mandatory system gestures"));
        c1184k.m2046m(InterfaceC20498U0.a.f66574f, new C20504X0("navigation bars"));
        c1184k.m2046m(InterfaceC20498U0.a.f66575g, new C20504X0("status bars"));
        c1184k.m2046m(InterfaceC20498U0.a.f66576h, new C20504X0("system gestures"));
        c1184k.m2046m(InterfaceC20498U0.a.f66577i, new C20504X0("tappable element"));
        c1184k.m2046m(InterfaceC20498U0.a.f66578j, new C20504X0("waterfall"));
        this.f66656e = c1184k;
        this.f66657f = new C25506A0(0);
        this.f66658g = new C1181H<>(4);
        this.f66659h = new C3584q<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: a */
    public final void mo8220a(C24876U c24876u) {
        boolean z10 = false;
        this.f66653b = false;
        int typeMask = c24876u.f84656a.f84660a.getTypeMask();
        this.f66654c &= ~typeMask;
        this.f66655d = null;
        InterfaceC20498U0 interfaceC20498U0 = (InterfaceC20498U0) C20502W0.f66586a.m2118b(typeMask);
        if (interfaceC20498U0 != null) {
            V vM2072d = this.f66656e.m2072d(interfaceC20498U0);
            C19981l.m26522d(vM2072d);
            C20504X0 c20504x0 = (C20504X0) vM2072d;
            c20504x0.f66591c.mo31896o(0.0f);
            c20504x0.f66593e.mo31896o(1.0f);
            c20504x0.f66592d.mo31953r(0L);
            c20504x0.f66591c.mo31896o(0.0f);
            c20504x0.f66590b.setValue(Boolean.FALSE);
            c20504x0.f66598j = -1L;
            c20504x0.f66599k = -1L;
            C25506A0 c25506a0 = this.f66657f;
            c25506a0.mo31949f(c25506a0.mo31950p() + 1);
            synchronized (C3581n.f12048c) {
                C1185L<InterfaceC3590w> c1185l = C3581n.f12055j.f12008h;
                if (c1185l != null && c1185l.m2082c()) {
                    z10 = true;
                }
            }
            if (z10) {
                C3581n.m5528a();
            }
        }
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: b */
    public final void mo8221b() {
        this.f66653b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: c */
    public final C24877V mo7167c(C24877V c24877v, List<C24876U> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C24876U c24876u = list.get(i10);
            InterfaceC20498U0 interfaceC20498U0 = (InterfaceC20498U0) C20502W0.f66586a.m2118b(c24876u.f84656a.f84660a.getTypeMask());
            if (interfaceC20498U0 != null) {
                V vM2072d = this.f66656e.m2072d(interfaceC20498U0);
                C19981l.m26522d(vM2072d);
                C20504X0 c20504x0 = (C20504X0) vM2072d;
                if (((Boolean) c20504x0.f66590b.getValue()).booleanValue()) {
                    c20504x0.f66591c.mo31896o(c24876u.f84656a.f84660a.getInterpolatedFraction());
                    C24876U.c cVar = c24876u.f84656a;
                    c20504x0.f66593e.mo31896o(cVar.f84660a.getAlpha());
                    c20504x0.f66592d.mo31953r(cVar.f84660a.getDurationMillis());
                }
            }
        }
        m27078e(c24877v);
        return c24877v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: d */
    public final C24876U.a mo7168d(C24876U c24876u, C24876U.a aVar) {
        C24877V c24877v = this.f66655d;
        boolean z10 = false;
        this.f66653b = false;
        this.f66655d = null;
        if (c24876u.f84656a.f84660a.getDurationMillis() > 0 && c24877v != null) {
            int typeMask = c24876u.f84656a.f84660a.getTypeMask();
            this.f66654c |= typeMask;
            InterfaceC20498U0 interfaceC20498U0 = (InterfaceC20498U0) C20502W0.f66586a.m2118b(typeMask);
            if (interfaceC20498U0 != null) {
                V vM2072d = this.f66656e.m2072d(interfaceC20498U0);
                C19981l.m26522d(vM2072d);
                C20504X0 c20504x0 = (C20504X0) vM2072d;
                C20728b c20728bMo30999g = c24877v.f84666a.mo30999g(typeMask);
                long j10 = (((long) c20728bMo30999g.f67326a) << 48) | (((long) c20728bMo30999g.f67327b) << 32) | (((long) c20728bMo30999g.f67328c) << 16) | ((long) c20728bMo30999g.f67329d);
                long j11 = c20504x0.f66596h;
                if (!C20489P0.m27050a(j10, j11)) {
                    c20504x0.f66598j = j11;
                    c20504x0.f66599k = j10;
                    c20504x0.f66590b.setValue(Boolean.TRUE);
                    c20504x0.f66591c.mo31896o(c24876u.f84656a.f84660a.getInterpolatedFraction());
                    C24876U.c cVar = c24876u.f84656a;
                    c20504x0.f66593e.mo31896o(cVar.f84660a.getAlpha());
                    c20504x0.f66592d.mo31953r(cVar.f84660a.getDurationMillis());
                    C25506A0 c25506a0 = this.f66657f;
                    c25506a0.mo31949f(c25506a0.mo31950p() + 1);
                    synchronized (C3581n.f12048c) {
                        C1185L<InterfaceC3590w> c1185l = C3581n.f12055j.f12008h;
                        if (c1185l != null && c1185l.m2082c()) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        C3581n.m5528a();
                        return aVar;
                    }
                }
            }
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m27078e(C24877V c24877v) {
        char c10;
        char c11;
        char c12;
        boolean z10;
        boolean z11;
        boolean z12;
        long j10;
        boolean z13;
        boolean z14;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i10;
        C1175B c1175b = C20502W0.f66586a;
        int[] iArr2 = c1175b.f3650b;
        Object[] objArr3 = c1175b.f3651c;
        long[] jArr2 = c1175b.f3649a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            z11 = false;
            z12 = false;
            c10 = 16;
            c11 = ' ';
            while (true) {
                long j11 = jArr2[i11];
                int i12 = i11;
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    c12 = '0';
                    while (i15 < i14) {
                        if ((j11 & 255) < 128) {
                            int i16 = (i12 << 3) + i15;
                            int i17 = iArr2[i16];
                            InterfaceC20498U0 interfaceC20498U0 = (InterfaceC20498U0) objArr3[i16];
                            C20728b c20728bMo30999g = c24877v.f84666a.mo30999g(i17);
                            long j12 = (((long) c20728bMo30999g.f67326a) << 48) | (((long) c20728bMo30999g.f67327b) << 32) | (((long) c20728bMo30999g.f67328c) << 16) | ((long) c20728bMo30999g.f67329d);
                            V vM2072d = this.f66656e.m2072d(interfaceC20498U0);
                            C19981l.m26522d(vM2072d);
                            C20504X0 c20504x0 = (C20504X0) vM2072d;
                            if (!C20489P0.m27050a(j12, c20504x0.f66596h)) {
                                c20504x0.f66596h = j12;
                                z11 = true;
                                if (!C20489P0.m27050a(j12, 0L)) {
                                    z12 = true;
                                }
                            }
                            if (i17 != 8) {
                                C20728b c20728bMo31000h = c24877v.f84666a.mo31000h(i17);
                                objArr2 = objArr3;
                                long j13 = (((long) c20728bMo31000h.f67327b) << 32) | (((long) c20728bMo31000h.f67326a) << 48) | (((long) c20728bMo31000h.f67328c) << 16) | ((long) c20728bMo31000h.f67329d);
                                if (!C20489P0.m27050a(c20504x0.f66597i, j13)) {
                                    c20504x0.f66597i = j13;
                                    z11 = true;
                                    if (!C20489P0.m27050a(j13, 0L)) {
                                        z12 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            c20504x0.f66589a.setValue(Boolean.valueOf(c24877v.f84666a.mo31004q(i17)));
                            i10 = 8;
                        } else {
                            objArr2 = objArr3;
                            i10 = i13;
                        }
                        j11 >>= i10;
                        i15++;
                        i13 = i10;
                        objArr3 = objArr2;
                        iArr2 = iArr2;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    z10 = true;
                    if (i14 != i13) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c12 = '0';
                    z10 = true;
                }
                if (i12 == length) {
                    break;
                }
                i11 = i12 + 1;
                objArr3 = objArr;
                iArr2 = iArr;
                jArr2 = jArr;
            }
        } else {
            c10 = 16;
            c11 = ' ';
            c12 = '0';
            z10 = true;
            z11 = false;
            z12 = false;
        }
        C24883e c24883eMo31016f = c24877v.f84666a.mo31016f();
        if (c24883eMo31016f == null) {
            j10 = 0;
        } else {
            C20728b c20728bM27295b = C20728b.m27295b(c24883eMo31016f.f84712a.getWaterfallInsets());
            j10 = (((long) c20728bM27295b.f67326a) << c12) | (((long) c20728bM27295b.f67327b) << c11) | (((long) c20728bM27295b.f67328c) << c10) | ((long) c20728bM27295b.f67329d);
        }
        C1184K c1184k = this.f66656e;
        InterfaceC20498U0.f66568a.getClass();
        V vM2072d2 = c1184k.m2072d(InterfaceC20498U0.a.f66578j);
        C19981l.m26522d(vM2072d2);
        C20504X0 c20504x1 = (C20504X0) vM2072d2;
        c20504x1.f66589a.setValue(Boolean.valueOf(!C20489P0.m27050a(j10, 0L)));
        if (!C20489P0.m27050a(c20504x1.f66596h, j10)) {
            c20504x1.f66596h = j10;
            c20504x1.f66597i = j10;
            z11 = z10;
            if (!C20489P0.m27050a(j10, 0L)) {
                z12 = z11;
            }
        }
        if (c24883eMo31016f == null) {
            C1181H<InterfaceC25623t0<Rect>> c1181h = this.f66658g;
            if (c1181h.f3537b > 0) {
                c1181h.m2027j();
                this.f66659h.clear();
                z11 = z10;
            }
        } else {
            List<Rect> boundingRects = c24883eMo31016f.f84712a.getBoundingRects();
            int size = boundingRects.size();
            C1181H<InterfaceC25623t0<Rect>> c1181h2 = this.f66658g;
            if (size < c1181h2.f3537b) {
                c1181h2.m2030m(boundingRects.size(), this.f66658g.f3537b);
                this.f66659h.m5554f(boundingRects.size(), this.f66659h.size());
                z11 = z10;
            } else {
                int size2 = boundingRects.size() - this.f66658g.f3537b;
                int i18 = 0;
                while (i18 < size2) {
                    C1181H<InterfaceC25623t0<Rect>> c1181h3 = this.f66658g;
                    c1181h3.m2024g(C0558f.m1093h(boundingRects.get(c1181h3.f3537b)));
                    this.f66659h.add(new C20461B0("display cutout rect " + this.f66658g.f3537b));
                    i18++;
                    z11 = z10;
                }
            }
            List<Rect> list = boundingRects;
            int size3 = list.size();
            for (int i19 = 0; i19 < size3; i19++) {
                Rect rect = boundingRects.get(i19);
                InterfaceC25623t0<Rect> interfaceC25623t0M2061b = this.f66658g.m2061b(i19);
                if (!C19981l.m26521c(interfaceC25623t0M2061b.getValue(), rect)) {
                    interfaceC25623t0M2061b.setValue(rect);
                    z11 = z10;
                }
            }
            if (!list.isEmpty()) {
                z12 = z10;
            }
        }
        if ((z12 || this.f66657f.mo31950p() != 0) && z11) {
            C25506A0 c25506a0 = this.f66657f;
            c25506a0.mo31949f(c25506a0.mo31950p() + 1);
            synchronized (C3581n.f12048c) {
                C1185L<InterfaceC3590w> c1185l = C3581n.f12055j.f12008h;
                z13 = (c1185l == null || c1185l.m2082c() != (z14 = z10)) ? false : z14;
            }
            if (z13) {
                C3581n.m5528a();
            }
        }
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public final C24877V mo223f(View view, C24877V c24877v) {
        if (this.f66653b) {
            this.f66655d = c24877v;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return c24877v;
            }
        } else if (this.f66654c == 0) {
            m27078e(c24877v);
        }
        return c24877v;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(view, this);
        C24861E.m30928m(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(view, null);
        view.setWindowInsetsAnimationCallback(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f66653b) {
            this.f66654c = 0;
            this.f66653b = false;
            C24877V c24877v = this.f66655d;
            if (c24877v != null) {
                m27078e(c24877v);
                this.f66655d = null;
            }
        }
    }
}
