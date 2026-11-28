package S;

import U.C2401a;
import U.InterfaceC2412l;
import W.C2640f0;
import android.view.View;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.profiles.ArtistEpoxyController;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18551b;

    public /* synthetic */ B0(Object obj, int i10) {
        this.f18550a = i10;
        this.f18551b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10;
        C2640f0.b bVar;
        C2640f0.b bVar2;
        C2640f0.b bVar3;
        C2640f0.b bVar4;
        U.z zVar;
        Object obj2 = this.f18551b;
        switch (this.f18550a) {
            case 0:
                p312p1.I0 i10 = (p312p1.I0) obj;
                i10.getClass();
                i10.f67807a.c("offset", (p308oi.l) obj2);
                return Unit.f62964a;
            case 1:
                float f10 = -((Float) obj).floatValue();
                U.L l = (U.L) obj2;
                if ((f10 >= 0.0f || l.d()) && (f10 <= 0.0f || l.c())) {
                    if (Math.abs(l.f21610h) > 0.5f) {
                        R.d.c("entered drag with non-zero pending scroll");
                    }
                    l.f21606d = true;
                    float f11 = l.f21610h + f10;
                    l.f21610h = f11;
                    if (Math.abs(f11) > 0.5f) {
                        float f12 = l.f21610h;
                        int iRound = Math.round(f12);
                        U.z zVarP = ((U.z) l.f21608f.getValue()).p(iRound, !l.f21604b);
                        if (zVarP != null && (zVar = l.f21605c) != null) {
                            U.z zVarP2 = zVar.p(iRound, true);
                            if (zVarP2 != null) {
                                l.f21605c = zVarP2;
                            } else {
                                zVarP = null;
                            }
                        }
                        U.J j10 = l.f21618q;
                        C2401a c2401a = l.f21603a;
                        if (zVarP != null) {
                            l.g(zVarP, l.f21604b, true);
                            W.B0.b(l.f21623v);
                            float f13 = f12 - l.f21610h;
                            if (l.f21612j) {
                                c2401a.getClass();
                                if (!zVarP.h().isEmpty()) {
                                    z10 = f13 < 0.0f;
                                    int iA = C2401a.a(zVarP, z10);
                                    if (iA >= 0 && iA < zVarP.k()) {
                                        if (iA != c2401a.f21642a) {
                                            if (c2401a.f21644c != z10) {
                                                c2401a.f21642a = -1;
                                                C2640f0.b bVar5 = c2401a.f21643b;
                                                if (bVar5 != null) {
                                                    bVar5.cancel();
                                                }
                                                c2401a.f21643b = null;
                                            }
                                            c2401a.f21644c = z10;
                                            c2401a.f21642a = iA;
                                            U.L l10 = j10.f21600a;
                                            M0.g gVarA = M0.g.a.a();
                                            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
                                            M0.g gVarB = M0.g.a.b(gVarA);
                                            try {
                                                U.z zVar2 = (U.z) l10.f21608f.getValue();
                                                M0.g.a.d(gVarA, gVarB, lVarE);
                                                c2401a.f21643b = l10.f21617p.a(iA, zVar2.f21732j, l10.f21606d, new K.f1(iA, zVar2));
                                            } catch (Throwable th2) {
                                                M0.g.a.d(gVarA, gVarB, lVarE);
                                                throw th2;
                                            }
                                        }
                                        if (z10) {
                                            InterfaceC2412l interfaceC2412l = (InterfaceC2412l) p042bi.v.l0(zVarP.h());
                                            if (((interfaceC2412l.getSize() + interfaceC2412l.a()) + zVarP.l()) - zVarP.i() < (-f13) && (bVar4 = c2401a.f21643b) != null) {
                                                bVar4.c();
                                            }
                                        } else if (zVarP.m() - ((InterfaceC2412l) p042bi.v.b0(zVarP.h())).a() < f13 && (bVar3 = c2401a.f21643b) != null) {
                                            bVar3.c();
                                        }
                                    }
                                }
                                c2401a.f21646e = f13;
                            }
                        } else {
                            p291o1.E e10 = l.f21613k;
                            if (e10 != null) {
                                e10.f();
                            }
                            float f14 = f12 - l.f21610h;
                            U.w wVarJ = l.j();
                            if (l.f21612j) {
                                c2401a.getClass();
                                if (!wVarJ.h().isEmpty()) {
                                    z10 = f14 < 0.0f;
                                    int iA2 = C2401a.a(wVarJ, z10);
                                    if (iA2 >= 0 && iA2 < wVarJ.k()) {
                                        if (iA2 != c2401a.f21642a) {
                                            if (c2401a.f21644c != z10) {
                                                c2401a.f21642a = -1;
                                                C2640f0.b bVar6 = c2401a.f21643b;
                                                if (bVar6 != null) {
                                                    bVar6.cancel();
                                                }
                                                c2401a.f21643b = null;
                                            }
                                            c2401a.f21644c = z10;
                                            c2401a.f21642a = iA2;
                                            U.L l11 = j10.f21600a;
                                            M0.g gVarA2 = M0.g.a.a();
                                            p308oi.l<Object, Unit> lVarE2 = gVarA2 != null ? gVarA2.e() : null;
                                            M0.g gVarB2 = M0.g.a.b(gVarA2);
                                            try {
                                                U.z zVar3 = (U.z) l11.f21608f.getValue();
                                                M0.g.a.d(gVarA2, gVarB2, lVarE2);
                                                c2401a.f21643b = l11.f21617p.a(iA2, zVar3.f21732j, l11.f21606d, new K.f1(iA2, zVar3));
                                            } catch (Throwable th3) {
                                                M0.g.a.d(gVarA2, gVarB2, lVarE2);
                                                throw th3;
                                            }
                                        }
                                        if (z10) {
                                            InterfaceC2412l interfaceC2412l2 = (InterfaceC2412l) p042bi.v.l0(wVarJ.h());
                                            if (((interfaceC2412l2.getSize() + interfaceC2412l2.a()) + wVarJ.l()) - wVarJ.i() < (-f14) && (bVar2 = c2401a.f21643b) != null) {
                                                bVar2.c();
                                            }
                                        } else if (wVarJ.m() - ((InterfaceC2412l) p042bi.v.b0(wVarJ.h())).a() < f14 && (bVar = c2401a.f21643b) != null) {
                                            bVar.c();
                                        }
                                    }
                                }
                                c2401a.f21646e = f14;
                            }
                        }
                    }
                    if (Math.abs(l.f21610h) > 0.5f) {
                        f10 -= l.f21610h;
                        l.f21610h = 0.0f;
                    }
                } else {
                    f10 = 0.0f;
                }
                return Float.valueOf(-f10);
            case 2:
                m1.y0.a aVar = (m1.y0.a) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    m1.y0.a.k(aVar, (p252m1.y0) arrayList.get(i11), 0, 0);
                }
                return Unit.f62964a;
            case 3:
                return BaseActivityFragment.registerFavoriteUpdateListener$lambda$11((BaseActivityFragment) obj2, (com.apple.android.music.common.v0) obj);
            case 4:
                p452w6.c cVar = (p452w6.c) obj;
                int i12 = LibraryTabbedContentFragment.f44138W;
                Objects.toString(cVar != null ? cVar.f80338a : null);
                if ((cVar != null ? cVar.f80338a : null) == w6.c.a.ENTITY_CHANGE_EVENT) {
                    ((LibraryTabbedContentFragment) obj2).l(true);
                }
                return Unit.f62964a;
            case 5:
                return ArtistEpoxyController.createAndAssignMotionManager$lambda$17$lambda$15((Y7.d) obj2, (View) obj);
            case 6:
                int i13 = AccountSettingsSubscriptionActivity.f49111U0;
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                accountSettingsSubscriptionActivity.Z0();
                AccountSettingsSubscriptionActivity.Y0(accountSettingsSubscriptionActivity);
                return Unit.f62964a;
            default:
                X0.e onDrawBehind = (X0.e) obj;
                kotlin.jvm.internal.l.g(onDrawBehind, "$this$onDrawBehind");
                X0.e.M1(onDrawBehind, (V0.Z) obj2, Float.intBitsToFloat((int) (onDrawBehind.c() >> 32)) / 2.0f, 0L, null, 0, 124);
                return Unit.f62964a;
        }
    }
}
