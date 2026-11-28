package p170I;

import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.radio3.RadioFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import kotlin.Unit;
import p022B0.C0212c;
import p108F.C1185L;
import p212K.C3024k1;
import p253M0.C3587t;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4302p;
import p389Sb.C6138s1;
import p389Sb.InterfaceC6096m1;
import p418U.C6509L;
import p558b0.C9639T1;
import p610e0.C18218c;
import p656g8.C18688a;
import p662h0.C18853j;
import p662h0.C18858o;
import p731k8.C19693A0;
import p740l0.C20052b1;
import p740l0.C20058d1;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p808p1.C21471o0;
import p808p1.InterfaceC21481r1;
import p837qi.C22829a;
import p902ui.C23539j;
import p984z0.C25519E1;

/* JADX INFO: renamed from: I.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2073Q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6731a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6732b;

    public /* synthetic */ C2073Q(Object obj, int i10) {
        this.f6731a = i10;
        this.f6732b = obj;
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
    @Override // p803oi.InterfaceC21222a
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
        switch (this.f6731a) {
            case 0:
                return Float.valueOf(C2156v0.m3538h(((InterfaceC4052G) this.f6732b).getCoroutineContext()));
            case 1:
                C3587t c3587t = (C3587t) this.f6732b;
                while (true) {
                    Object obj2 = c3587t.f12070g;
                    synchronized (obj2) {
                        try {
                            if (c3587t.f12066c) {
                                c10 = c12;
                                z10 = z13;
                                obj = obj2;
                            } else {
                                c3587t.f12066c = z13;
                                try {
                                    C0212c<C3587t.a> c0212c = c3587t.f12069f;
                                    C3587t.a[] aVarArr = c0212c.f732a;
                                    int i10 = c0212c.f734c;
                                    for (?? r10 = z12; r10 < i10; r10++) {
                                        C3587t.a aVar = aVarArr[r10];
                                        C1185L<Object> c1185l = aVar.f12080g;
                                        Object[] objArr = c1185l.f3565b;
                                        long[] jArr = c1185l.f3564a;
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
                                                                aVar.f12074a.invoke(objArr[(r13 << 3) + r11]);
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                c3587t.f12066c = false;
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
                                        c1185l.m2048e();
                                        z12 = false;
                                        obj2 = obj;
                                        z13 = z11;
                                        c12 = c11;
                                    }
                                    c10 = c12;
                                    z10 = z13;
                                    obj = obj2;
                                    try {
                                        c3587t.f12066c = z12;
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
                            Unit unit = Unit.f64582a;
                            if (!c3587t.m5562b()) {
                                return Unit.f64582a;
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
                return SettingsViewModel.getLibraryCategory$lambda$23((InterfaceC21222a) this.f6732b);
            case 3:
                C9639T1 c9639t1 = (C9639T1) this.f6732b;
                return Boolean.valueOf(c9639t1 != null ? ((Boolean) new C3024k1(c9639t1, z14 ? 1 : 0).invoke()).booleanValue() : false);
            case 4:
                return MLIViewModel.postInitialTransferBanner$lambda$11$lambda$9((MLIViewModel.InterfaceC13342a) this.f6732b);
            case 5:
                int i13 = CuratorLabelFragment.f48844c;
                return "Unknown PageType for contentType: " + ((CuratorLabelFragment) this.f6732b).m17603t1().getType();
            case 6:
                int i14 = AccountSettingsFragment.f50618U;
                ((AccountSettingsFragment) this.f6732b).m18984s1().setSignOutDialogOpen(false);
                return Unit.f64582a;
            case 7:
                C6138s1 c6138s1 = ((ProfileSetupStepFragment) this.f6732b).f51520f;
                if (c6138s1 != null) {
                    InterfaceC6096m1.m8431a(c6138s1, null, 3);
                }
                return Unit.f64582a;
            case 8:
                return Integer.valueOf(C22829a.m29134b(C4302p.m6500c(((C18688a) this.f6732b).f60219b)));
            case 9:
                C18858o c18858o = (C18858o) this.f6732b;
                return c18858o.f14548H ? C18853j.m25092a(c18858o) : C18218c.f58578b;
            case 10:
                C6509L c6509l = (C6509L) this.f6732b;
                float fM29859g = 0.0f;
                if (c6509l.m8757h() <= 0) {
                    float fM8758i = c6509l.m8758i();
                    float f10 = C19693A0.f63505a;
                    fM29859g = C23539j.m29859g(1.0f - (fM8758i / 120.0f), 0.0f, 1.0f);
                }
                return Float.valueOf(fM29859g);
            case 11:
                C25519E1 c25519e1 = C21471o0.f69663t;
                C20052b1 c20052b1 = (C20052b1) this.f6732b;
                c20052b1.f64788g0 = (InterfaceC21481r1) C21004i.m27763a(c20052b1, c25519e1);
                c20052b1.f64776U.f66391d = c20052b1.m26578w2();
                if (c20052b1.m26578w2() && c20052b1.f64789h0 == null) {
                    c20052b1.f64789h0 = C4101g.m6221c(c20052b1.m6437f2(), null, null, new C20058d1(c20052b1, null), 3);
                } else if (!c20052b1.m26578w2()) {
                    C4059J0 c4059j0 = c20052b1.f64789h0;
                    if (c4059j0 != null) {
                        c4059j0.mo6132a(null);
                    }
                    c20052b1.f64789h0 = null;
                }
                return Unit.f64582a;
            case 12:
                int i15 = ArtistFragment.f49161f;
                C13332c.m16938i((ArtistFragment) this.f6732b, null);
                return Unit.f64582a;
            default:
                int i16 = RadioFragment.f49574c;
                ((RadioFragment) this.f6732b).m17705t1().reload();
                return Unit.f64582a;
        }
    }
}
