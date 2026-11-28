package E1;

import Nj.C1727u0;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p233l0.C5307u;
import p507z1.C7030s;

/* JADX INFO: renamed from: E1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public final class C1047f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f3111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f3112b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public L f3120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p507z1.Q f3121k;
    public B l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public U0.d f3123n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public U0.d f3124o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3113c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p308oi.l<? super V0.T, Unit> f3122m = C1046e.f3110a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f3125p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f3126q = V0.T.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Matrix f3127r = new Matrix();

    public C1047f(androidx.compose.ui.platform.a aVar, r rVar) {
        this.f3111a = aVar;
        this.f3112b = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e5 A[LOOP:1: B:81:0x01e5->B:83:0x01fa, LOOP_START, PHI: r2
      0x01e5: PHI (r2v6 int) = (r2v5 int), (r2v7 int) binds: [B:80:0x01e3, B:83:0x01fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01fa A[LOOP:1: B:81:0x01e5->B:83:0x01fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x01fd A[EDGE_INSN: B:89:0x01fd->B:84:0x01fd BREAK  A[LOOP:1: B:81:0x01e5->B:83:0x01fa], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [ai.k, java.lang.Object] */
    public final void a() {
        C7030s c7030s;
        boolean z10;
        float f10;
        int i10;
        int i11;
        int iH;
        int iH2;
        r rVar = this.f3112b;
        ?? r10 = rVar.f3155b;
        InputMethodManager inputMethodManager = (InputMethodManager) r10.getValue();
        View view = rVar.f3154a;
        if (inputMethodManager.isActive(view)) {
            p308oi.l<? super V0.T, Unit> lVar = this.f3122m;
            float[] fArr = this.f3126q;
            lVar.invoke(new V0.T(fArr));
            this.f3111a.c(fArr);
            Matrix matrix = this.f3127r;
            P0.o.n(matrix, fArr);
            L l = this.f3120j;
            kotlin.jvm.internal.l.d(l);
            B b10 = this.l;
            kotlin.jvm.internal.l.d(b10);
            p507z1.Q q2 = this.f3121k;
            kotlin.jvm.internal.l.d(q2);
            U0.d dVar = this.f3123n;
            kotlin.jvm.internal.l.d(dVar);
            U0.d dVar2 = this.f3124o;
            kotlin.jvm.internal.l.d(dVar2);
            boolean z11 = this.f3116f;
            boolean z12 = this.f3117g;
            boolean z13 = this.f3118h;
            boolean z14 = this.f3119i;
            CursorAnchorInfo.Builder builder = this.f3125p;
            builder.reset();
            builder.setMatrix(matrix);
            long j10 = l.f3072b;
            int iG = p507z1.W.g(j10);
            builder.setSelectionRange(iG, p507z1.W.f(j10));
            if (z11 && iG >= 0) {
                int iB = b10.b(iG);
                U0.d dVarC = q2.c(iB);
                float fG = p425ui.j.g(dVarC.f21745a, 0.0f, (int) (q2.f86315c >> 32));
                boolean zA = C1044c.a(dVar, fG, dVarC.f21746b);
                boolean zA2 = C1044c.a(dVar, fG, dVarC.f21748d);
                boolean z15 = q2.a(iB) == K1.g.Rtl;
                int i12 = (zA || zA2) ? 1 : 0;
                if (!zA || !zA2) {
                    i12 |= 2;
                }
                if (z15) {
                    i12 |= 4;
                }
                float f11 = dVarC.f21746b;
                float f12 = dVarC.f21748d;
                builder.setInsertionMarkerLocation(fG, f11, f12, f12, i12);
            }
            C7030s c7030s2 = q2.f86314b;
            float f13 = dVar.f21748d;
            float f14 = dVar.f21746b;
            if (z12) {
                p507z1.W w = l.f3073c;
                z10 = z13;
                int iG2 = w != null ? p507z1.W.g(w.f86329a) : -1;
                int iF = w != null ? p507z1.W.f(w.f86329a) : -1;
                if (iG2 < 0 || iG2 >= iF) {
                    z14 = z14;
                    f10 = f14;
                    c7030s = c7030s2;
                } else {
                    builder.setComposingText(iG2, l.f3071a.f86347b.subSequence(iG2, iF));
                    int iB2 = b10.b(iG2);
                    int iB3 = b10.b(iF);
                    float[] fArr2 = new float[(iB3 - iB2) * 4];
                    long jD = C1727u0.d(iB2, iB3);
                    c7030s = c7030s2;
                    c7030s.a(jD, fArr2);
                    while (iG2 < iF) {
                        int iB4 = b10.b(iG2);
                        int i13 = (iB4 - iB2) * 4;
                        float[] fArr3 = fArr2;
                        float f15 = fArr3[i13];
                        int i14 = iF;
                        float f16 = fArr3[i13 + 1];
                        int i15 = iB2;
                        float f17 = fArr3[i13 + 2];
                        float f18 = fArr3[i13 + 3];
                        B b11 = b10;
                        int i16 = (dVar.f21745a < f17 ? 1 : 0) & (f15 < dVar.f21747c ? 1 : 0) & (f14 < f18 ? 1 : 0) & (f16 < f13 ? 1 : 0);
                        if (!C1044c.a(dVar, f15, f16) || !C1044c.a(dVar, f17, f18)) {
                            i16 |= 2;
                        }
                        if (q2.a(iB4) == K1.g.Rtl) {
                            i16 |= 4;
                        }
                        float f19 = f14;
                        int i17 = iG2;
                        builder.addCharacterBounds(i17, f15, f16, f17, f18, i16);
                        iG2 = i17 + 1;
                        f14 = f19;
                        fArr2 = fArr3;
                        iF = i14;
                        iB2 = i15;
                        b10 = b11;
                    }
                }
                i10 = Build.VERSION.SDK_INT;
                if (i10 >= 33 && z10) {
                    builder.setEditorBoundsInfo(C5307u.a().setEditorBounds(com.apple.android.music.library3.librarypin.q.q(dVar2)).setHandwritingBounds(com.apple.android.music.library3.librarypin.q.q(dVar2)).build());
                }
                if (i10 >= 34 && z14 && !dVar.h()) {
                    i11 = c7030s.f86402f - 1;
                    if (i11 < 0) {
                        i11 = 0;
                    }
                    iH = p425ui.j.h(c7030s.e(f10), 0, i11);
                    iH2 = p425ui.j.h(c7030s.e(f13), 0, i11);
                    if (iH <= iH2) {
                        while (true) {
                            builder.addVisibleLineBounds(q2.f(iH), c7030s.f(iH), q2.g(iH), c7030s.b(iH));
                            if (iH != iH2) {
                                break;
                            } else {
                                iH++;
                            }
                        }
                    }
                }
                ((InputMethodManager) r10.getValue()).updateCursorAnchorInfo(view, builder.build());
                this.f3115e = false;
            }
            c7030s = c7030s2;
            z10 = z13;
            f10 = f14;
            i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                builder.setEditorBoundsInfo(C5307u.a().setEditorBounds(com.apple.android.music.library3.librarypin.q.q(dVar2)).setHandwritingBounds(com.apple.android.music.library3.librarypin.q.q(dVar2)).build());
            }
            if (i10 >= 34) {
                i11 = c7030s.f86402f - 1;
                if (i11 < 0) {
                    i11 = 0;
                }
                iH = p425ui.j.h(c7030s.e(f10), 0, i11);
                iH2 = p425ui.j.h(c7030s.e(f13), 0, i11);
                if (iH <= iH2) {
                    while (true) {
                        builder.addVisibleLineBounds(q2.f(iH), c7030s.f(iH), q2.g(iH), c7030s.b(iH));
                        if (iH != iH2) {
                            break;
                            break;
                        }
                        iH++;
                    }
                }
            }
            ((InputMethodManager) r10.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.f3115e = false;
        }
    }
}
