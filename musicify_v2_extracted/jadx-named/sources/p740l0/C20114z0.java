package p740l0;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import com.apple.android.music.library3.librarypin.C13019q;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p089E1.InterfaceC0942B;
import p214K1.EnumC3075g;
import p292Nj.C4130u0;
import p315P0.C4569o;
import p419U0.C6544d;
import p438V0.C6973T;
import p757m1.InterfaceC20458A;
import p902ui.C23539j;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20114z0 {

    /* JADX INFO: renamed from: a */
    public final C20050b.a.b f65012a;

    /* JADX INFO: renamed from: b */
    public final C20102t0 f65013b;

    /* JADX INFO: renamed from: d */
    public boolean f65015d;

    /* JADX INFO: renamed from: e */
    public boolean f65016e;

    /* JADX INFO: renamed from: f */
    public boolean f65017f;

    /* JADX INFO: renamed from: g */
    public boolean f65018g;

    /* JADX INFO: renamed from: h */
    public boolean f65019h;

    /* JADX INFO: renamed from: i */
    public boolean f65020i;

    /* JADX INFO: renamed from: j */
    public C0952L f65021j;

    /* JADX INFO: renamed from: k */
    public C25659Q f65022k;

    /* JADX INFO: renamed from: l */
    public InterfaceC0942B f65023l;

    /* JADX INFO: renamed from: m */
    public C6544d f65024m;

    /* JADX INFO: renamed from: n */
    public C6544d f65025n;

    /* JADX INFO: renamed from: c */
    public final Object f65014c = new Object();

    /* JADX INFO: renamed from: o */
    public final CursorAnchorInfo.Builder f65026o = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: p */
    public final float[] f65027p = C6973T.m9363a();

    /* JADX INFO: renamed from: q */
    public final Matrix f65028q = new Matrix();

    public C20114z0(C20050b.a.b bVar, C20102t0 c20102t0) {
        this.f65012a = bVar;
        this.f65013b = c20102t0;
    }

    /* JADX INFO: renamed from: a */
    public final void m26655a() {
        int i10;
        C20102t0 c20102t0 = this.f65013b;
        InputMethodManager inputMethodManagerM26644a = c20102t0.m26644a();
        View view = c20102t0.f65000a;
        if (!inputMethodManagerM26644a.isActive(view) || this.f65021j == null || this.f65023l == null || this.f65022k == null || this.f65024m == null || this.f65025n == null) {
            return;
        }
        float[] fArr = this.f65027p;
        C6973T.m9366d(fArr);
        InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f65012a.f64773a.f65011T.getValue();
        if (interfaceC20458A != null) {
            if (!interfaceC20458A.mo26998b()) {
                interfaceC20458A = null;
            }
            if (interfaceC20458A != null) {
                interfaceC20458A.mo27003u(fArr);
            }
        }
        Unit unit = Unit.f64582a;
        C6544d c6544d = this.f65025n;
        C19981l.m26522d(c6544d);
        float f10 = -c6544d.f22021a;
        C6544d c6544d2 = this.f65025n;
        C19981l.m26522d(c6544d2);
        C6973T.m9368f(fArr, f10, -c6544d2.f22022b);
        Matrix matrix = this.f65028q;
        C4569o.m6873n(matrix, fArr);
        C0952L c0952l = this.f65021j;
        C19981l.m26522d(c0952l);
        InterfaceC0942B interfaceC0942B = this.f65023l;
        C19981l.m26522d(interfaceC0942B);
        C25659Q c25659q = this.f65022k;
        C19981l.m26522d(c25659q);
        C6544d c6544d3 = this.f65024m;
        C19981l.m26522d(c6544d3);
        C6544d c6544d4 = this.f65025n;
        C19981l.m26522d(c6544d4);
        boolean z10 = this.f65017f;
        boolean z11 = this.f65018g;
        boolean z12 = this.f65019h;
        boolean z13 = this.f65020i;
        CursorAnchorInfo.Builder builder = this.f65026o;
        builder.reset();
        builder.setMatrix(matrix);
        long j10 = c0952l.f3075b;
        int iM31991g = C25664W.m31991g(j10);
        builder.setSelectionRange(iM31991g, C25664W.m31990f(j10));
        if (!z10 || iM31991g < 0) {
            i10 = 1;
        } else {
            int iMo1645b = interfaceC0942B.mo1645b(iM31991g);
            C6544d c6544dM31972c = c25659q.m31972c(iMo1645b);
            i10 = 1;
            float fM29859g = C23539j.m29859g(c6544dM31972c.f22021a, 0.0f, (int) (c25659q.f88233c >> 32));
            boolean zM26653a = C20112y0.m26653a(c6544d3, fM29859g, c6544dM31972c.f22022b);
            boolean zM26653a2 = C20112y0.m26653a(c6544d3, fM29859g, c6544dM31972c.f22024d);
            boolean z14 = c25659q.m31970a(iMo1645b) == EnumC3075g.Rtl;
            int i11 = (zM26653a || zM26653a2) ? 1 : 0;
            if (!zM26653a || !zM26653a2) {
                i11 |= 2;
            }
            if (z14) {
                i11 |= 4;
            }
            int i12 = i11;
            float f11 = c6544dM31972c.f22022b;
            float f12 = c6544dM31972c.f22024d;
            builder.setInsertionMarkerLocation(fM29859g, f11, f12, f12, i12);
        }
        if (z11) {
            C25664W c25664w = c0952l.f3076c;
            int iM31991g2 = c25664w != null ? C25664W.m31991g(c25664w.f88247a) : -1;
            int iM31990f = c25664w != null ? C25664W.m31990f(c25664w.f88247a) : -1;
            if (iM31991g2 >= 0 && iM31991g2 < iM31990f) {
                builder.setComposingText(iM31991g2, c0952l.f3074a.f88265b.subSequence(iM31991g2, iM31990f));
                InterfaceC0942B interfaceC0942B2 = interfaceC0942B;
                int iMo1645b2 = interfaceC0942B2.mo1645b(iM31991g2);
                int iMo1645b3 = interfaceC0942B2.mo1645b(iM31990f);
                float[] fArr2 = new float[(iMo1645b3 - iMo1645b2) * 4];
                c25659q.f88232b.m32036a(C4130u0.m6260d(iMo1645b2, iMo1645b3), fArr2);
                int i13 = iM31991g2;
                while (i13 < iM31990f) {
                    int iMo1645b4 = interfaceC0942B2.mo1645b(i13);
                    int i14 = (iMo1645b4 - iMo1645b2) * 4;
                    float f13 = fArr2[i14];
                    int i15 = iM31990f;
                    float f14 = fArr2[i14 + 1];
                    InterfaceC0942B interfaceC0942B3 = interfaceC0942B2;
                    float f15 = fArr2[i14 + 2];
                    float f16 = fArr2[i14 + 3];
                    int i16 = iMo1645b2;
                    int i17 = (c6544d3.f22021a < f15 ? i10 : 0) & (f13 < c6544d3.f22023c ? i10 : 0) & (c6544d3.f22022b < f16 ? i10 : 0) & (f14 < c6544d3.f22024d ? i10 : 0);
                    if (!C20112y0.m26653a(c6544d3, f13, f14) || !C20112y0.m26653a(c6544d3, f15, f16)) {
                        i17 |= 2;
                    }
                    if (c25659q.m31970a(iMo1645b4) == EnumC3075g.Rtl) {
                        i17 |= 4;
                    }
                    builder.addCharacterBounds(i13, f13, f14, f15, f16, i17);
                    i13++;
                    iM31990f = i15;
                    interfaceC0942B2 = interfaceC0942B3;
                    iMo1645b2 = i16;
                }
            }
        }
        int i18 = Build.VERSION.SDK_INT;
        if (i18 >= 33 && z12) {
            builder.setEditorBoundsInfo(C20103u.m26646a().setEditorBounds(C13019q.m16769q(c6544d4)).setHandwritingBounds(C13019q.m16769q(c6544d4)).build());
        }
        if (i18 >= 34 && z13) {
            C20113z.m26654a(builder, c25659q, c6544d3);
        }
        c20102t0.m26644a().updateCursorAnchorInfo(view, builder.build());
        this.f65016e = false;
    }
}
