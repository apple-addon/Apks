package I;

import Nj.C1699g;
import Sb.C2279s1;
import Sb.InterfaceC2238m1;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.radio3.RadioFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import kotlin.Unit;
import p024b0.T1;
import p291o1.C5567i;
import p312p1.C5675o0;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6667b;

    public /* synthetic */ Q(Object obj, int i10) {
        this.f6666a = i10;
        this.f6667b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r18v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj;
        char c10;
        boolean z10;
        char c11;
        boolean z11;
        boolean z12 = false;
        char c12 = 3;
        boolean z13 = true;
        boolean z14 = true;
        switch (this.f6666a) {
            case 0:
                return Float.valueOf(C1269v0.h(((Nj.G) this.f6667b).getCoroutineContext()));
            case 1:
                M0.t tVar = (M0.t) this.f6667b;
                while (true) {
                    Object obj2 = tVar.f11930g;
                    synchronized (obj2) {
                        try {
                            if (tVar.f11926c) {
                                c10 = c12;
                                z10 = z13;
                                obj = obj2;
                            } else {
                                tVar.f11926c = z13;
                                try {
                                    B0.c<M0.t.a> cVar = tVar.f11929f;
                                    M0.t.a[] aVarArr = cVar.f755a;
                                    int i10 = cVar.f757c;
                                    for (?? r10 = z12; r10 < i10; r10++) {
                                        M0.t.a aVar = aVarArr[r10];
                                        F.L<Object> l = aVar.f11940g;
                                        Object[] objArr = l.f3555b;
                                        long[] jArr = l.f3554a;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            ?? r13 = z12;
                                            while (true) {
                                                long j10 = jArr[r13];
                                                z11 = z13;
                                                obj = obj2;
                                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i11 = 8;
                                                    int i12 = 8 - ((~(r13 - length)) >>> 31);
                                                    c11 = c12;
                                                    for (?? r11 = z12; r11 < i12; r11++) {
                                                        if ((j10 & 255) < 128) {
                                                            try {
                                                                aVar.f11934a.invoke(objArr[(r13 << 3) + r11]);
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                tVar.f11926c = false;
                                                                throw th;
                                                            }
                                                        }
                                                        j10 >>= i11;
                                                        i11 = i11;
                                                    }
                                                    if (i12 == i11) {
                                                    }
                                                } else {
                                                    c11 = c12;
                                                }
                                                if (r13 != length) {
                                                    z12 = false;
                                                    obj2 = obj;
                                                    z13 = z11;
                                                    c12 = c11;
                                                    r13++;
                                                }
                                            }
                                        } else {
                                            c11 = c12;
                                            z11 = z13;
                                            obj = obj2;
                                        }
                                        l.e();
                                        z12 = false;
                                        obj2 = obj;
                                        z13 = z11;
                                        c12 = c11;
                                    }
                                    c10 = c12;
                                    z10 = z13;
                                    obj = obj2;
                                    try {
                                        tVar.f11926c = z12;
                                        z12 = false;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj = obj2;
                                }
                            }
                            Unit unit = Unit.f62964a;
                            if (!tVar.b()) {
                                return Unit.f62964a;
                            }
                            z13 = z10;
                            c12 = c10;
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                }
                break;
            case 2:
                return SettingsViewModel.getLibraryCategory$lambda$23((p308oi.a) this.f6667b);
            case 3:
                T1 t9 = (T1) this.f6667b;
                return Boolean.valueOf(t9 != null ? ((Boolean) new K.k1(t9, z14 ? 1 : 0).invoke()).booleanValue() : false);
            case 4:
                return MLIViewModel.postInitialTransferBanner$lambda$11$lambda$9((MLIViewModel.a) this.f6667b);
            case 5:
                int i13 = CuratorLabelFragment.f47557c;
                return "Unknown PageType for contentType: " + ((CuratorLabelFragment) this.f6667b).t1().getType();
            case 6:
                int i14 = AccountSettingsFragment.f49250U;
                ((AccountSettingsFragment) this.f6667b).s1().setSignOutDialogOpen(false);
                return Unit.f62964a;
            case 7:
                C2279s1 c2279s1 = ((ProfileSetupStepFragment) this.f6667b).f50149f;
                if (c2279s1 != null) {
                    InterfaceC2238m1.a(c2279s1, null, 3);
                }
                return Unit.f62964a;
            case 8:
                return Integer.valueOf(p347qi.a.b(O1.p.c(((p140g8.a) this.f6667b).f58664b)));
            case 9:
                p153h0.o oVar = (p153h0.o) this.f6667b;
                return oVar.f14366H ? p153h0.j.a(oVar) : p090e0.c.f57065b;
            case 10:
                U.L l10 = (U.L) this.f6667b;
                float fG = 0.0f;
                if (l10.h() <= 0) {
                    float fI = l10.i();
                    float f10 = p221k8.A0.f61901a;
                    fG = p425ui.j.g(1.0f - (fI / 120.0f), 0.0f, 1.0f);
                }
                return Float.valueOf(fG);
            case 11:
                E1 e10 = C5675o0.f67977t;
                p233l0.b1 b1Var = (p233l0.b1) this.f6667b;
                b1Var.f63167g0 = (p312p1.r1) C5567i.a(b1Var, e10);
                b1Var.f63155U.f64743d = b1Var.w2();
                if (b1Var.w2() && b1Var.f63168h0 == null) {
                    b1Var.f63168h0 = C1699g.c(b1Var.f2(), null, null, new p233l0.d1(b1Var, null), 3);
                } else if (!b1Var.w2()) {
                    Nj.J0 j11 = b1Var.f63168h0;
                    if (j11 != null) {
                        j11.a(null);
                    }
                    b1Var.f63168h0 = null;
                }
                return Unit.f62964a;
            case 12:
                int i15 = ArtistFragment.f47871f;
                com.apple.android.music.metrics.c.i((ArtistFragment) this.f6667b, null);
                return Unit.f62964a;
            default:
                int i16 = RadioFragment.f48273c;
                ((RadioFragment) this.f6667b).t1().reload();
                return Unit.f62964a;
        }
    }
}
