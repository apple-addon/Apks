package p089E1;

import ai.InterfaceC8527d;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.apple.android.music.library3.librarypin.C13019q;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.EnumC3075g;
import p292Nj.C4130u0;
import p315P0.C4569o;
import p419U0.C6544d;
import p438V0.C6973T;
import p740l0.C20103u;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25688s;

/* JADX INFO: renamed from: E1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public final class C0971f {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f3115a;

    /* JADX INFO: renamed from: b */
    public final C0983r f3116b;

    /* JADX INFO: renamed from: d */
    public boolean f3118d;

    /* JADX INFO: renamed from: e */
    public boolean f3119e;

    /* JADX INFO: renamed from: f */
    public boolean f3120f;

    /* JADX INFO: renamed from: g */
    public boolean f3121g;

    /* JADX INFO: renamed from: h */
    public boolean f3122h;

    /* JADX INFO: renamed from: i */
    public boolean f3123i;

    /* JADX INFO: renamed from: j */
    public C0952L f3124j;

    /* JADX INFO: renamed from: k */
    public C25659Q f3125k;

    /* JADX INFO: renamed from: l */
    public InterfaceC0942B f3126l;

    /* JADX INFO: renamed from: n */
    public C6544d f3128n;

    /* JADX INFO: renamed from: o */
    public C6544d f3129o;

    /* JADX INFO: renamed from: c */
    public final Object f3117c = new Object();

    /* JADX INFO: renamed from: m */
    public InterfaceC21233l<? super C6973T, Unit> f3127m = C0970e.f3114a;

    /* JADX INFO: renamed from: p */
    public final CursorAnchorInfo.Builder f3130p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q */
    public final float[] f3131q = C6973T.m9363a();

    /* JADX INFO: renamed from: r */
    public final Matrix f3132r = new Matrix();

    public C0971f(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, C0983r c0983r) {
        this.f3115a = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f3116b = c0983r;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e5 A[LOOP:1: B:81:0x01e5->B:83:0x01fa, LOOP_START, PHI: r2
      0x01e5: PHI (r2v6 int) = (r2v5 int), (r2v7 int) binds: [B:80:0x01e3, B:83:0x01fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01fa A[LOOP:1: B:81:0x01e5->B:83:0x01fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x01fd A[EDGE_INSN: B:89:0x01fd->B:84:0x01fd BREAK  A[LOOP:1: B:81:0x01e5->B:83:0x01fa], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public final void m1685a() {
        C25688s c25688s;
        boolean z10;
        float f10;
        int i10;
        int i11;
        int iM29860h;
        int iM29860h2;
        C0983r c0983r = this.f3116b;
        ?? r10 = c0983r.f3160b;
        InputMethodManager inputMethodManager = (InputMethodManager) r10.getValue();
        View view = c0983r.f3159a;
        if (inputMethodManager.isActive(view)) {
            InterfaceC21233l<? super C6973T, Unit> interfaceC21233l = this.f3127m;
            float[] fArr = this.f3131q;
            interfaceC21233l.invoke(new C6973T(fArr));
            this.f3115a.mo11475c(fArr);
            Matrix matrix = this.f3132r;
            C4569o.m6873n(matrix, fArr);
            C0952L c0952l = this.f3124j;
            C19981l.m26522d(c0952l);
            InterfaceC0942B interfaceC0942B = this.f3126l;
            C19981l.m26522d(interfaceC0942B);
            C25659Q c25659q = this.f3125k;
            C19981l.m26522d(c25659q);
            C6544d c6544d = this.f3128n;
            C19981l.m26522d(c6544d);
            C6544d c6544d2 = this.f3129o;
            C19981l.m26522d(c6544d2);
            boolean z11 = this.f3120f;
            boolean z12 = this.f3121g;
            boolean z13 = this.f3122h;
            boolean z14 = this.f3123i;
            CursorAnchorInfo.Builder builder = this.f3130p;
            builder.reset();
            builder.setMatrix(matrix);
            long j10 = c0952l.f3075b;
            int iM31991g = C25664W.m31991g(j10);
            builder.setSelectionRange(iM31991g, C25664W.m31990f(j10));
            if (z11 && iM31991g >= 0) {
                int iMo1645b = interfaceC0942B.mo1645b(iM31991g);
                C6544d c6544dM31972c = c25659q.m31972c(iMo1645b);
                float fM29859g = C23539j.m29859g(c6544dM31972c.f22021a, 0.0f, (int) (c25659q.f88233c >> 32));
                boolean zM1684a = C0968c.m1684a(c6544d, fM29859g, c6544dM31972c.f22022b);
                boolean zM1684a2 = C0968c.m1684a(c6544d, fM29859g, c6544dM31972c.f22024d);
                boolean z15 = c25659q.m31970a(iMo1645b) == EnumC3075g.Rtl;
                int i12 = (zM1684a || zM1684a2) ? 1 : 0;
                if (!zM1684a || !zM1684a2) {
                    i12 |= 2;
                }
                if (z15) {
                    i12 |= 4;
                }
                float f11 = c6544dM31972c.f22022b;
                float f12 = c6544dM31972c.f22024d;
                builder.setInsertionMarkerLocation(fM29859g, f11, f12, f12, i12);
            }
            C25688s c25688s2 = c25659q.f88232b;
            float f13 = c6544d.f22024d;
            float f14 = c6544d.f22022b;
            if (z12) {
                C25664W c25664w = c0952l.f3076c;
                z10 = z13;
                int iM31991g2 = c25664w != null ? C25664W.m31991g(c25664w.f88247a) : -1;
                int iM31990f = c25664w != null ? C25664W.m31990f(c25664w.f88247a) : -1;
                if (iM31991g2 < 0 || iM31991g2 >= iM31990f) {
                    z14 = z14;
                    f10 = f14;
                    c25688s = c25688s2;
                } else {
                    builder.setComposingText(iM31991g2, c0952l.f3074a.f88265b.subSequence(iM31991g2, iM31990f));
                    int iMo1645b2 = interfaceC0942B.mo1645b(iM31991g2);
                    int iMo1645b3 = interfaceC0942B.mo1645b(iM31990f);
                    float[] fArr2 = new float[(iMo1645b3 - iMo1645b2) * 4];
                    long jM6260d = C4130u0.m6260d(iMo1645b2, iMo1645b3);
                    c25688s = c25688s2;
                    c25688s.m32036a(jM6260d, fArr2);
                    while (iM31991g2 < iM31990f) {
                        int iMo1645b4 = interfaceC0942B.mo1645b(iM31991g2);
                        int i13 = (iMo1645b4 - iMo1645b2) * 4;
                        float[] fArr3 = fArr2;
                        float f15 = fArr3[i13];
                        int i14 = iM31990f;
                        float f16 = fArr3[i13 + 1];
                        int i15 = iMo1645b2;
                        float f17 = fArr3[i13 + 2];
                        float f18 = fArr3[i13 + 3];
                        InterfaceC0942B interfaceC0942B2 = interfaceC0942B;
                        int i16 = (c6544d.f22021a < f17 ? 1 : 0) & (f15 < c6544d.f22023c ? 1 : 0) & (f14 < f18 ? 1 : 0) & (f16 < f13 ? 1 : 0);
                        if (!C0968c.m1684a(c6544d, f15, f16) || !C0968c.m1684a(c6544d, f17, f18)) {
                            i16 |= 2;
                        }
                        if (c25659q.m31970a(iMo1645b4) == EnumC3075g.Rtl) {
                            i16 |= 4;
                        }
                        float f19 = f14;
                        int i17 = iM31991g2;
                        builder.addCharacterBounds(i17, f15, f16, f17, f18, i16);
                        iM31991g2 = i17 + 1;
                        f14 = f19;
                        fArr2 = fArr3;
                        iM31990f = i14;
                        iMo1645b2 = i15;
                        interfaceC0942B = interfaceC0942B2;
                    }
                }
                i10 = Build.VERSION.SDK_INT;
                if (i10 >= 33 && z10) {
                    builder.setEditorBoundsInfo(C20103u.m26646a().setEditorBounds(C13019q.m16769q(c6544d2)).setHandwritingBounds(C13019q.m16769q(c6544d2)).build());
                }
                if (i10 >= 34 && z14 && !c6544d.m8826h()) {
                    i11 = c25688s.f88320f - 1;
                    if (i11 < 0) {
                        i11 = 0;
                    }
                    iM29860h = C23539j.m29860h(c25688s.m32040e(f10), 0, i11);
                    iM29860h2 = C23539j.m29860h(c25688s.m32040e(f13), 0, i11);
                    if (iM29860h <= iM29860h2) {
                        while (true) {
                            builder.addVisibleLineBounds(c25659q.m31975f(iM29860h), c25688s.m32041f(iM29860h), c25659q.m31976g(iM29860h), c25688s.m32037b(iM29860h));
                            if (iM29860h != iM29860h2) {
                                break;
                            } else {
                                iM29860h++;
                            }
                        }
                    }
                }
                ((InputMethodManager) r10.getValue()).updateCursorAnchorInfo(view, builder.build());
                this.f3119e = false;
            }
            c25688s = c25688s2;
            z10 = z13;
            f10 = f14;
            i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                builder.setEditorBoundsInfo(C20103u.m26646a().setEditorBounds(C13019q.m16769q(c6544d2)).setHandwritingBounds(C13019q.m16769q(c6544d2)).build());
            }
            if (i10 >= 34) {
                i11 = c25688s.f88320f - 1;
                if (i11 < 0) {
                    i11 = 0;
                }
                iM29860h = C23539j.m29860h(c25688s.m32040e(f10), 0, i11);
                iM29860h2 = C23539j.m29860h(c25688s.m32040e(f13), 0, i11);
                if (iM29860h <= iM29860h2) {
                    while (true) {
                        builder.addVisibleLineBounds(c25659q.m31975f(iM29860h), c25688s.m32041f(iM29860h), c25659q.m31976g(iM29860h), c25688s.m32037b(iM29860h));
                        if (iM29860h != iM29860h2) {
                            break;
                            break;
                        }
                        iM29860h++;
                    }
                }
            }
            ((InputMethodManager) r10.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.f3119e = false;
        }
    }
}
