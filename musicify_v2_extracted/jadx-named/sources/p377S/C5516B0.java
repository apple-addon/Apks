package p377S;

import android.view.View;
import bi.C10083v;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.profiles.ArtistEpoxyController;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C3009f1;
import p253M0.AbstractC3574g;
import p356R.C4907d;
import p418U.C6507J;
import p418U.C6509L;
import p418U.C6515a;
import p418U.C6540z;
import p418U.InterfaceC6526l;
import p418U.InterfaceC6537w;
import p438V0.C6979Z;
import p457W.C7279B0;
import p457W.C7325f0;
import p478X0.InterfaceC7568e;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p757m1.AbstractC20556y0;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;
import p808p1.C21394I0;
import p926w6.C24320c;

/* JADX INFO: renamed from: S.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5516B0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18792b;

    public /* synthetic */ C5516B0(Object obj, int i10) {
        this.f18791a = i10;
        this.f18792b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10;
        C7325f0.b bVar;
        C7325f0.b bVar2;
        C7325f0.b bVar3;
        C7325f0.b bVar4;
        C6540z c6540z;
        Object obj2 = this.f18792b;
        switch (this.f18791a) {
            case 0:
                C21394I0 c21394i0 = (C21394I0) obj;
                c21394i0.getClass();
                c21394i0.f69491a.m14413c("offset", (InterfaceC21233l) obj2);
                return Unit.f64582a;
            case 1:
                float f10 = -((Float) obj).floatValue();
                C6509L c6509l = (C6509L) obj2;
                if ((f10 >= 0.0f || c6509l.mo4866d()) && (f10 <= 0.0f || c6509l.mo4865c())) {
                    if (Math.abs(c6509l.f21880h) > 0.5f) {
                        C4907d.m7141c("entered drag with non-zero pending scroll");
                    }
                    c6509l.f21876d = true;
                    float f11 = c6509l.f21880h + f10;
                    c6509l.f21880h = f11;
                    if (Math.abs(f11) > 0.5f) {
                        float f12 = c6509l.f21880h;
                        int iRound = Math.round(f12);
                        C6540z c6540zM8805p = ((C6540z) c6509l.f21878f.getValue()).m8805p(iRound, !c6509l.f21874b);
                        if (c6540zM8805p != null && (c6540z = c6509l.f21875c) != null) {
                            C6540z c6540zM8805p2 = c6540z.m8805p(iRound, true);
                            if (c6540zM8805p2 != null) {
                                c6509l.f21875c = c6540zM8805p2;
                            } else {
                                c6540zM8805p = null;
                            }
                        }
                        C6507J c6507j = c6509l.f21889q;
                        C6515a c6515a = c6509l.f21873a;
                        if (c6540zM8805p != null) {
                            c6509l.m8756g(c6540zM8805p, c6509l.f21874b, true);
                            C7279B0.m9740b(c6509l.f21894v);
                            float f13 = f12 - c6509l.f21880h;
                            if (c6509l.f21882j) {
                                c6515a.getClass();
                                if (!c6540zM8805p.mo8799h().isEmpty()) {
                                    z10 = f13 < 0.0f;
                                    int iM8767a = C6515a.m8767a(c6540zM8805p, z10);
                                    if (iM8767a >= 0 && iM8767a < c6540zM8805p.mo8801k()) {
                                        if (iM8767a != c6515a.f21914a) {
                                            if (c6515a.f21916c != z10) {
                                                c6515a.f21914a = -1;
                                                C7325f0.b bVar5 = c6515a.f21915b;
                                                if (bVar5 != null) {
                                                    bVar5.cancel();
                                                }
                                                c6515a.f21915b = null;
                                            }
                                            c6515a.f21916c = z10;
                                            c6515a.f21914a = iM8767a;
                                            C6509L c6509l2 = c6507j.f21870a;
                                            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
                                            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
                                            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
                                            try {
                                                C6540z c6540z2 = (C6540z) c6509l2.f21878f.getValue();
                                                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                                                c6515a.f21915b = c6509l2.f21888p.m9783a(iM8767a, c6540z2.f22007j, c6509l2.f21876d, new C3009f1(iM8767a, c6540z2));
                                            } catch (Throwable th2) {
                                                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                                                throw th2;
                                            }
                                        }
                                        if (z10) {
                                            InterfaceC6526l interfaceC6526l = (InterfaceC6526l) C10083v.m14456l0(c6540zM8805p.mo8799h());
                                            if (((interfaceC6526l.getSize() + interfaceC6526l.mo8727a()) + c6540zM8805p.mo8802l()) - c6540zM8805p.mo8800i() < (-f13) && (bVar4 = c6515a.f21915b) != null) {
                                                bVar4.mo9743c();
                                            }
                                        } else if (c6540zM8805p.mo8803m() - ((InterfaceC6526l) C10083v.m14446b0(c6540zM8805p.mo8799h())).mo8727a() < f13 && (bVar3 = c6515a.f21915b) != null) {
                                            bVar3.mo9743c();
                                        }
                                    }
                                }
                                c6515a.f21918e = f13;
                            }
                        } else {
                            C20956E c20956e = c6509l.f21883k;
                            if (c20956e != null) {
                                c20956e.mo27009f();
                            }
                            float f14 = f12 - c6509l.f21880h;
                            InterfaceC6537w interfaceC6537wM8759j = c6509l.m8759j();
                            if (c6509l.f21882j) {
                                c6515a.getClass();
                                if (!interfaceC6537wM8759j.mo8799h().isEmpty()) {
                                    z10 = f14 < 0.0f;
                                    int iM8767a2 = C6515a.m8767a(interfaceC6537wM8759j, z10);
                                    if (iM8767a2 >= 0 && iM8767a2 < interfaceC6537wM8759j.mo8801k()) {
                                        if (iM8767a2 != c6515a.f21914a) {
                                            if (c6515a.f21916c != z10) {
                                                c6515a.f21914a = -1;
                                                C7325f0.b bVar6 = c6515a.f21915b;
                                                if (bVar6 != null) {
                                                    bVar6.cancel();
                                                }
                                                c6515a.f21915b = null;
                                            }
                                            c6515a.f21916c = z10;
                                            c6515a.f21914a = iM8767a2;
                                            C6509L c6509l3 = c6507j.f21870a;
                                            AbstractC3574g abstractC3574gM5511a2 = AbstractC3574g.a.m5511a();
                                            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e2 = abstractC3574gM5511a2 != null ? abstractC3574gM5511a2.mo5485e() : null;
                                            AbstractC3574g abstractC3574gM5512b2 = AbstractC3574g.a.m5512b(abstractC3574gM5511a2);
                                            try {
                                                C6540z c6540z3 = (C6540z) c6509l3.f21878f.getValue();
                                                AbstractC3574g.a.m5514d(abstractC3574gM5511a2, abstractC3574gM5512b2, interfaceC21233lMo5485e2);
                                                c6515a.f21915b = c6509l3.f21888p.m9783a(iM8767a2, c6540z3.f22007j, c6509l3.f21876d, new C3009f1(iM8767a2, c6540z3));
                                            } catch (Throwable th3) {
                                                AbstractC3574g.a.m5514d(abstractC3574gM5511a2, abstractC3574gM5512b2, interfaceC21233lMo5485e2);
                                                throw th3;
                                            }
                                        }
                                        if (z10) {
                                            InterfaceC6526l interfaceC6526l2 = (InterfaceC6526l) C10083v.m14456l0(interfaceC6537wM8759j.mo8799h());
                                            if (((interfaceC6526l2.getSize() + interfaceC6526l2.mo8727a()) + interfaceC6537wM8759j.mo8802l()) - interfaceC6537wM8759j.mo8800i() < (-f14) && (bVar2 = c6515a.f21915b) != null) {
                                                bVar2.mo9743c();
                                            }
                                        } else if (interfaceC6537wM8759j.mo8803m() - ((InterfaceC6526l) C10083v.m14446b0(interfaceC6537wM8759j.mo8799h())).mo8727a() < f14 && (bVar = c6515a.f21915b) != null) {
                                            bVar.mo9743c();
                                        }
                                    }
                                }
                                c6515a.f21918e = f14;
                            }
                        }
                    }
                    if (Math.abs(c6509l.f21880h) > 0.5f) {
                        f10 -= c6509l.f21880h;
                        c6509l.f21880h = 0.0f;
                    }
                } else {
                    f10 = 0.0f;
                }
                return Float.valueOf(-f10);
            case 2:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    AbstractC20556y0.a.m27088k(aVar, (AbstractC20556y0) arrayList.get(i10), 0, 0);
                }
                return Unit.f64582a;
            case 3:
                return BaseActivityFragment.registerFavoriteUpdateListener$lambda$11((BaseActivityFragment) obj2, (C11954v0) obj);
            case 4:
                C24320c c24320c = (C24320c) obj;
                int i11 = LibraryTabbedContentFragment.f45366W;
                Objects.toString(c24320c != null ? c24320c.f82168a : null);
                if ((c24320c != null ? c24320c.f82168a : null) == C24320c.a.ENTITY_CHANGE_EVENT) {
                    ((LibraryTabbedContentFragment) obj2).m16583l(true);
                }
                return Unit.f64582a;
            case 5:
                return ArtistEpoxyController.createAndAssignMotionManager$lambda$17$lambda$15((TextureViewSurfaceTextureListenerC7945d) obj2, (View) obj);
            case 6:
                int i12 = AccountSettingsSubscriptionActivity.f50478U0;
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                accountSettingsSubscriptionActivity.m18959Z0();
                AccountSettingsSubscriptionActivity.m18958Y0(accountSettingsSubscriptionActivity);
                return Unit.f64582a;
            default:
                InterfaceC7568e onDrawBehind = (InterfaceC7568e) obj;
                C19981l.m26525g(onDrawBehind, "$this$onDrawBehind");
                InterfaceC7568e.m10038M1(onDrawBehind, (C6979Z) obj2, Float.intBitsToFloat((int) (onDrawBehind.mo10050c() >> 32)) / 2.0f, 0L, null, 0, 124);
                return Unit.f64582a;
        }
    }
}
