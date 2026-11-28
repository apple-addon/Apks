package p233l0;

import K1.g;
import Nj.C1727u0;
import Nj.G;
import Nj.J0;
import P0.o;
import U0.d;
import V0.T;
import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import com.apple.android.music.library3.librarypin.q;
import p213k0.b;
import p252m1.A;
import p311p0.Y;
import p425ui.j;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1 f62993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1 f62994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5298p f62995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f62996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J0 f62997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f62998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f62999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f63000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f63001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f63002j = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f63003k = T.a();
    public final Matrix l = new Matrix();

    public B(m1 m1Var, l1 l1Var, C5298p c5298p, G g10) {
        this.f62993a = m1Var;
        this.f62994b = l1Var;
        this.f62995c = c5298p;
        this.f62996d = g10;
    }

    public final CursorAnchorInfo a() {
        A a10;
        A aB;
        Q qC;
        l1 l1Var = this.f62994b;
        A aE = l1Var.e();
        if (aE != null) {
            if (!aE.b()) {
                aE = null;
            }
            if (aE != null && (a10 = (A) l1Var.f63319d.getValue()) != null) {
                if (!a10.b()) {
                    a10 = null;
                }
                if (a10 != null && (aB = l1Var.b()) != null) {
                    if (!aB.b()) {
                        aB = null;
                    }
                    if (aB != null && (qC = l1Var.c()) != null) {
                        b bVarD = this.f62993a.d();
                        float[] fArr = this.f63003k;
                        T.d(fArr);
                        aE.u(fArr);
                        Matrix matrix = this.l;
                        o.n(matrix, fArr);
                        d dVarK = Y.b(a10).k(aE.q(a10, 0L));
                        d dVarK2 = Y.b(aB).k(aE.q(aB, 0L));
                        long j10 = bVarD.f61739d;
                        boolean z10 = this.f62998f;
                        boolean z11 = this.f62999g;
                        boolean z12 = this.f63000h;
                        boolean z13 = this.f63001i;
                        CursorAnchorInfo.Builder builder = this.f63002j;
                        builder.reset();
                        builder.setMatrix(matrix);
                        int iG = W.g(j10);
                        builder.setSelectionRange(iG, W.f(j10));
                        if (z10 && iG >= 0) {
                            d dVarC = qC.c(iG);
                            float fG = j.g(dVarC.f21745a, 0.0f, (int) (qC.f86315c >> 32));
                            boolean zA = C5316y0.a(dVarK, fG, dVarC.f21746b);
                            boolean zA2 = C5316y0.a(dVarK, fG, dVarC.f21748d);
                            boolean z14 = qC.a(iG) == g.Rtl;
                            int i10 = (zA || zA2) ? 1 : 0;
                            if (!zA || !zA2) {
                                i10 |= 2;
                            }
                            if (z14) {
                                i10 |= 4;
                            }
                            int i11 = i10;
                            float f10 = dVarC.f21746b;
                            float f11 = dVarC.f21748d;
                            builder.setInsertionMarkerLocation(fG, f10, f11, f11, i11);
                        }
                        if (z11) {
                            W w = bVarD.f61740e;
                            int iG2 = w != null ? W.g(w.f86329a) : -1;
                            int iF = w != null ? W.f(w.f86329a) : -1;
                            if (iG2 >= 0 && iG2 < iF) {
                                builder.setComposingText(iG2, bVarD.f61738c.subSequence(iG2, iF));
                                float[] fArr2 = new float[(iF - iG2) * 4];
                                qC.f86314b.a(C1727u0.d(iG2, iF), fArr2);
                                int i12 = iG2;
                                while (i12 < iF) {
                                    int i13 = (i12 - iG2) * 4;
                                    float f12 = fArr2[i13];
                                    float f13 = fArr2[i13 + 1];
                                    float f14 = fArr2[i13 + 2];
                                    float f15 = fArr2[i13 + 3];
                                    int i14 = (dVarK.f21745a < f14 ? 1 : 0) & (f12 < dVarK.f21747c ? 1 : 0) & (dVarK.f21746b < f15 ? 1 : 0) & (f13 < dVarK.f21748d ? 1 : 0);
                                    if (!C5316y0.a(dVarK, f12, f13) || !C5316y0.a(dVarK, f14, f15)) {
                                        i14 |= 2;
                                    }
                                    float[] fArr3 = fArr2;
                                    if (qC.a(i12) == g.Rtl) {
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
                            builder.setEditorBoundsInfo(C5307u.a().setEditorBounds(q.q(dVarK2)).setHandwritingBounds(q.q(dVarK2)).build());
                        }
                        if (i15 >= 34 && z13) {
                            C5317z.a(builder, qC, dVarK);
                        }
                        return builder.build();
                    }
                }
            }
        }
        return null;
    }
}
