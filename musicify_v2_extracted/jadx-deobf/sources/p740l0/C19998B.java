package p740l0;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import com.apple.android.music.library3.librarypin.C13019q;
import p214K1.EnumC3075g;
import p292Nj.C4059J0;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p315P0.C4569o;
import p419U0.C6544d;
import p438V0.C6973T;
import p723k0.C19632b;
import p757m1.InterfaceC20458A;
import p807p0.C21320Y;
import p902ui.C23539j;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19998B {

    /* JADX INFO: renamed from: a */
    public final C20085m1 f64611a;

    /* JADX INFO: renamed from: b */
    public final C20082l1 f64612b;

    /* JADX INFO: renamed from: c */
    public final C20092p f64613c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4052G f64614d;

    /* JADX INFO: renamed from: e */
    public C4059J0 f64615e;

    /* JADX INFO: renamed from: f */
    public boolean f64616f;

    /* JADX INFO: renamed from: g */
    public boolean f64617g;

    /* JADX INFO: renamed from: h */
    public boolean f64618h;

    /* JADX INFO: renamed from: i */
    public boolean f64619i;

    /* JADX INFO: renamed from: j */
    public final CursorAnchorInfo.Builder f64620j = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: k */
    public final float[] f64621k = C6973T.m9363a();

    /* JADX INFO: renamed from: l */
    public final Matrix f64622l = new Matrix();

    public C19998B(C20085m1 c20085m1, C20082l1 c20082l1, C20092p c20092p, InterfaceC4052G interfaceC4052G) {
        this.f64611a = c20085m1;
        this.f64612b = c20082l1;
        this.f64613c = c20092p;
        this.f64614d = interfaceC4052G;
    }

    /* JADX INFO: renamed from: a */
    public final CursorAnchorInfo m26536a() {
        InterfaceC20458A interfaceC20458A;
        InterfaceC20458A interfaceC20458AM26616b;
        C25659Q c25659qM26617c;
        C20082l1 c20082l1 = this.f64612b;
        InterfaceC20458A interfaceC20458AM26619e = c20082l1.m26619e();
        if (interfaceC20458AM26619e != null) {
            if (!interfaceC20458AM26619e.mo26998b()) {
                interfaceC20458AM26619e = null;
            }
            if (interfaceC20458AM26619e != null && (interfaceC20458A = (InterfaceC20458A) c20082l1.f64942d.getValue()) != null) {
                if (!interfaceC20458A.mo26998b()) {
                    interfaceC20458A = null;
                }
                if (interfaceC20458A != null && (interfaceC20458AM26616b = c20082l1.m26616b()) != null) {
                    if (!interfaceC20458AM26616b.mo26998b()) {
                        interfaceC20458AM26616b = null;
                    }
                    if (interfaceC20458AM26616b != null && (c25659qM26617c = c20082l1.m26617c()) != null) {
                        C19632b c19632bM26627d = this.f64611a.m26627d();
                        float[] fArr = this.f64621k;
                        C6973T.m9366d(fArr);
                        interfaceC20458AM26619e.mo27003u(fArr);
                        Matrix matrix = this.f64622l;
                        C4569o.m6873n(matrix, fArr);
                        C6544d c6544dM8829k = C21320Y.m28072b(interfaceC20458A).m8829k(interfaceC20458AM26619e.mo27002q(interfaceC20458A, 0L));
                        C6544d c6544dM8829k2 = C21320Y.m28072b(interfaceC20458AM26616b).m8829k(interfaceC20458AM26619e.mo27002q(interfaceC20458AM26616b, 0L));
                        long j10 = c19632bM26627d.f63341d;
                        boolean z10 = this.f64616f;
                        boolean z11 = this.f64617g;
                        boolean z12 = this.f64618h;
                        boolean z13 = this.f64619i;
                        CursorAnchorInfo.Builder builder = this.f64620j;
                        builder.reset();
                        builder.setMatrix(matrix);
                        int iM31991g = C25664W.m31991g(j10);
                        builder.setSelectionRange(iM31991g, C25664W.m31990f(j10));
                        if (z10 && iM31991g >= 0) {
                            C6544d c6544dM31972c = c25659qM26617c.m31972c(iM31991g);
                            float fM29859g = C23539j.m29859g(c6544dM31972c.f22021a, 0.0f, (int) (c25659qM26617c.f88233c >> 32));
                            boolean zM26653a = C20112y0.m26653a(c6544dM8829k, fM29859g, c6544dM31972c.f22022b);
                            boolean zM26653a2 = C20112y0.m26653a(c6544dM8829k, fM29859g, c6544dM31972c.f22024d);
                            boolean z14 = c25659qM26617c.m31970a(iM31991g) == EnumC3075g.Rtl;
                            int i10 = (zM26653a || zM26653a2) ? 1 : 0;
                            if (!zM26653a || !zM26653a2) {
                                i10 |= 2;
                            }
                            if (z14) {
                                i10 |= 4;
                            }
                            int i11 = i10;
                            float f10 = c6544dM31972c.f22022b;
                            float f11 = c6544dM31972c.f22024d;
                            builder.setInsertionMarkerLocation(fM29859g, f10, f11, f11, i11);
                        }
                        if (z11) {
                            C25664W c25664w = c19632bM26627d.f63342e;
                            int iM31991g2 = c25664w != null ? C25664W.m31991g(c25664w.f88247a) : -1;
                            int iM31990f = c25664w != null ? C25664W.m31990f(c25664w.f88247a) : -1;
                            if (iM31991g2 >= 0 && iM31991g2 < iM31990f) {
                                builder.setComposingText(iM31991g2, c19632bM26627d.f63340c.subSequence(iM31991g2, iM31990f));
                                float[] fArr2 = new float[(iM31990f - iM31991g2) * 4];
                                c25659qM26617c.f88232b.m32036a(C4130u0.m6260d(iM31991g2, iM31990f), fArr2);
                                int i12 = iM31991g2;
                                while (i12 < iM31990f) {
                                    int i13 = (i12 - iM31991g2) * 4;
                                    float f12 = fArr2[i13];
                                    float f13 = fArr2[i13 + 1];
                                    float f14 = fArr2[i13 + 2];
                                    float f15 = fArr2[i13 + 3];
                                    int i14 = (c6544dM8829k.f22021a < f14 ? 1 : 0) & (f12 < c6544dM8829k.f22023c ? 1 : 0) & (c6544dM8829k.f22022b < f15 ? 1 : 0) & (f13 < c6544dM8829k.f22024d ? 1 : 0);
                                    if (!C20112y0.m26653a(c6544dM8829k, f12, f13) || !C20112y0.m26653a(c6544dM8829k, f14, f15)) {
                                        i14 |= 2;
                                    }
                                    float[] fArr3 = fArr2;
                                    if (c25659qM26617c.m31970a(i12) == EnumC3075g.Rtl) {
                                        i14 |= 4;
                                    }
                                    builder.addCharacterBounds(i12, f12, f13, f14, f15, i14);
                                    i12++;
                                    fArr2 = fArr3;
                                }
                            }
                        }
                        int i15 = Build.VERSION.SDK_INT;
                        if (i15 >= 33 && z12) {
                            builder.setEditorBoundsInfo(C20103u.m26646a().setEditorBounds(C13019q.m16769q(c6544dM8829k2)).setHandwritingBounds(C13019q.m16769q(c6544dM8829k2)).build());
                        }
                        if (i15 >= 34 && z13) {
                            C20113z.m26654a(builder, c25659qM26617c, c6544dM8829k);
                        }
                        return builder.build();
                    }
                }
            }
        }
        return null;
    }
}
