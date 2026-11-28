package p292Nj;

import bi.C10076o;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.player.viewmodel.ConsumableEventObserver;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p067D1.C0767v;
import p131G1.C1483c;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.C4901y0;
import p418U.C6509L;
import p438V0.C6989e0;
import p484X6.C7680e;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p985z1.AbstractC25684o;
import p985z1.C25654L;
import p985z1.C25660S;
import p985z1.C25672c;

/* JADX INFO: renamed from: Nj.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4042B implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13732a;

    public /* synthetic */ C4042B(int i10) {
        this.f13732a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C25654L c25654l;
        switch (this.f13732a) {
            case 0:
                InterfaceC18310e.a aVar = (InterfaceC18310e.a) obj;
                if (aVar instanceof AbstractC4044C) {
                    return (AbstractC4044C) aVar;
                }
                return null;
            case 1:
                ErrorCode errorCode = (ErrorCode) obj;
                C19981l.m26525g(errorCode, "errorCode");
                Objects.toString(errorCode.getValue());
                if (errorCode.getValue() == Error.Success) {
                    C7680e c7680e = C7680e.f26212a;
                    com.apple.android.music.storeapi.model.Error error = com.apple.android.music.storeapi.model.Error.Success;
                    c7680e.getClass();
                    C4901y0 c4901y0 = C7680e.f26214c;
                    c4901y0.setValue(error);
                    C7680e.f26221j.mo7104a(Boolean.TRUE);
                    C4594f.m6896a(new C4589a(EnumC15618e.ACCOUNT_CHANGE, null));
                    c4901y0.setValue(error);
                } else {
                    Error value = errorCode.getValue();
                    errorCode.getServerCode();
                    Objects.toString(value);
                    if (C0767v.m1394e().m26791a().isLoggedIn() && errorCode.getValue() == Error.UserCancelled) {
                        C7680e c7680e2 = C7680e.f26212a;
                        com.apple.android.music.storeapi.model.Error error2 = com.apple.android.music.storeapi.model.Error.ReAuthCancelled;
                        c7680e2.getClass();
                        C7680e.f26216e.setValue(error2);
                    } else {
                        C7680e c7680e3 = C7680e.f26212a;
                        com.apple.android.music.storeapi.model.Error error3 = com.apple.android.music.storeapi.model.Error.AuthCancelled;
                        c7680e3.getClass();
                        C7680e.f26214c.setValue(error3);
                    }
                }
                return Unit.f64582a;
            case 2:
                List list = (List) obj;
                return new C6509L(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 3:
                C25672c.d dVar = (C25672c.d) obj;
                T t9 = dVar.f88275a;
                if (t9 instanceof AbstractC25684o) {
                    C19981l.m26523e(t9, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                    C25660S c25660sMo32033b = ((AbstractC25684o) t9).mo32033b();
                    if (c25660sMo32033b != null && (c25660sMo32033b.f88237a != null || c25660sMo32033b.f88238b != null || c25660sMo32033b.f88239c != null || c25660sMo32033b.f88240d != null)) {
                        T t10 = dVar.f88275a;
                        C19981l.m26523e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                        C25660S c25660sMo32033b2 = ((AbstractC25684o) t10).mo32033b();
                        if (c25660sMo32033b2 == null || (c25654l = c25660sMo32033b2.f88237a) == null) {
                            c25654l = new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65535);
                        }
                        return C10076o.m14386p(dVar, new C25672c.d(dVar.f88276b, dVar.f88277c, c25654l));
                    }
                }
                return C10076o.m14386p(dVar);
            case 4:
                return EmojiDao.buildFinalQuery$lambda$0((String) obj);
            case 5:
                return ListenNowEpoxyController.getChinAccessibilitySubtitle$lambda$140((String) obj);
            case 6:
                return Boolean.valueOf(ConsumableEventObserver._init_$lambda$0(obj));
            case 7:
                return PageViewState._init_$lambda$1((PageViewResult) obj);
            default:
                C24249H.m30474n((InterfaceC24253L) obj, 1);
                return Unit.f64582a;
        }
    }
}
