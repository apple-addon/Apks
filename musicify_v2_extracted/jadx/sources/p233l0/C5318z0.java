package p233l0;

import E1.B;
import E1.L;
import K1.g;
import Nj.C1727u0;
import P0.o;
import U0.d;
import V0.T;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import com.apple.android.music.library3.librarypin.q;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.A;
import p425ui.j;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: l0.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5318z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5270b.a.C0749b f63389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5306t0 f63390b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f63392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f63393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f63394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f63395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f63396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f63397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public L f63398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Q f63399k;
    public B l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f63400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f63401n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f63391c = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f63402o = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float[] f63403p = T.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Matrix f63404q = new Matrix();

    public C5318z0(C5270b.a.C0749b c0749b, C5306t0 c5306t0) {
        this.f63389a = c0749b;
        this.f63390b = c5306t0;
    }

    public final void a() {
        int i10;
        C5306t0 c5306t0 = this.f63390b;
        InputMethodManager inputMethodManagerA = c5306t0.a();
        View view = c5306t0.f63377a;
        if (!inputMethodManagerA.isActive(view) || this.f63398j == null || this.l == null || this.f63399k == null || this.f63400m == null || this.f63401n == null) {
            return;
        }
        float[] fArr = this.f63403p;
        T.d(fArr);
        A a10 = (A) this.f63389a.f63152a.f63388T.getValue();
        if (a10 != null) {
            if (!a10.b()) {
                a10 = null;
            }
            if (a10 != null) {
                a10.u(fArr);
            }
        }
        Unit unit = Unit.f62964a;
        d dVar = this.f63401n;
        l.d(dVar);
        float f10 = -dVar.f21745a;
        d dVar2 = this.f63401n;
        l.d(dVar2);
        T.f(fArr, f10, -dVar2.f21746b);
        Matrix matrix = this.f63404q;
        o.n(matrix, fArr);
        L l = this.f63398j;
        l.d(l);
        B b10 = this.l;
        l.d(b10);
        Q q2 = this.f63399k;
        l.d(q2);
        d dVar3 = this.f63400m;
        l.d(dVar3);
        d dVar4 = this.f63401n;
        l.d(dVar4);
        boolean z10 = this.f63394f;
        boolean z11 = this.f63395g;
        boolean z12 = this.f63396h;
        boolean z13 = this.f63397i;
        CursorAnchorInfo.Builder builder = this.f63402o;
        builder.reset();
        builder.setMatrix(matrix);
        long j10 = l.f3072b;
        int iG = W.g(j10);
        builder.setSelectionRange(iG, W.f(j10));
        if (!z10 || iG < 0) {
            i10 = 1;
        } else {
            int iB = b10.b(iG);
            d dVarC = q2.c(iB);
            i10 = 1;
            float fG = j.g(dVarC.f21745a, 0.0f, (int) (q2.f86315c >> 32));
            boolean zA = C5316y0.a(dVar3, fG, dVarC.f21746b);
            boolean zA2 = C5316y0.a(dVar3, fG, dVarC.f21748d);
            boolean z14 = q2.a(iB) == g.Rtl;
            int i11 = (zA || zA2) ? 1 : 0;
            if (!zA || !zA2) {
                i11 |= 2;
            }
            if (z14) {
                i11 |= 4;
            }
            int i12 = i11;
            float f11 = dVarC.f21746b;
            float f12 = dVarC.f21748d;
            builder.setInsertionMarkerLocation(fG, f11, f12, f12, i12);
        }
        if (z11) {
            W w = l.f3073c;
            int iG2 = w != null ? W.g(w.f86329a) : -1;
            int iF = w != null ? W.f(w.f86329a) : -1;
            if (iG2 >= 0 && iG2 < iF) {
                builder.setComposingText(iG2, l.f3071a.f86347b.subSequence(iG2, iF));
                B b11 = b10;
                int iB2 = b11.b(iG2);
                int iB3 = b11.b(iF);
                float[] fArr2 = new float[(iB3 - iB2) * 4];
                q2.f86314b.a(C1727u0.d(iB2, iB3), fArr2);
                int i13 = iG2;
                while (i13 < iF) {
                    int iB4 = b11.b(i13);
                    int i14 = (iB4 - iB2) * 4;
                    float f13 = fArr2[i14];
                    int i15 = iF;
                    float f14 = fArr2[i14 + 1];
                    B b12 = b11;
                    float f15 = fArr2[i14 + 2];
                    float f16 = fArr2[i14 + 3];
                    int i16 = iB2;
                    int i17 = (dVar3.f21745a < f15 ? i10 : 0) & (f13 < dVar3.f21747c ? i10 : 0) & (dVar3.f21746b < f16 ? i10 : 0) & (f14 < dVar3.f21748d ? i10 : 0);
                    if (!C5316y0.a(dVar3, f13, f14) || !C5316y0.a(dVar3, f15, f16)) {
                        i17 |= 2;
                    }
                    if (q2.a(iB4) == g.Rtl) {
                        i17 |= 4;
                    }
                    builder.addCharacterBounds(i13, f13, f14, f15, f16, i17);
                    i13++;
                    iF = i15;
                    b11 = b12;
                    iB2 = i16;
                }
            }
        }
        int i18 = Build.VERSION.SDK_INT;
        if (i18 >= 33 && z12) {
            builder.setEditorBoundsInfo(C5307u.a().setEditorBounds(q.q(dVar4)).setHandwritingBounds(q.q(dVar4)).build());
        }
        if (i18 >= 34 && z13) {
            C5317z.a(builder, q2, dVar3);
        }
        c5306t0.a().updateCursorAnchorInfo(view, builder.build());
        this.f63393e = false;
    }
}
