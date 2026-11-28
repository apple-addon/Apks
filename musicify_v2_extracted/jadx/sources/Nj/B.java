package Nj;

import com.apple.android.music.data.emoji.db.dao.EmojiDao;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.player.viewmodel.ConsumableEventObserver;
import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import p507z1.AbstractC7027o;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13558a;

    public /* synthetic */ B(int i10) {
        this.f13558a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p507z1.L l;
        switch (this.f13558a) {
            case 0:
                ei.e.a aVar = (ei.e.a) obj;
                if (aVar instanceof C) {
                    return (C) aVar;
                }
                return null;
            case 1:
                ErrorCode errorCode = (ErrorCode) obj;
                kotlin.jvm.internal.l.g(errorCode, "errorCode");
                Objects.toString(errorCode.getValue());
                if (errorCode.getValue() == Error.Success) {
                    X6.e eVar = X6.e.f25863a;
                    com.apple.android.music.storeapi.model.Error error = com.apple.android.music.storeapi.model.Error.Success;
                    eVar.getClass();
                    Qj.y0 y0Var = X6.e.f25865c;
                    y0Var.setValue(error);
                    X6.e.f25872j.a(Boolean.TRUE);
                    P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE, null));
                    y0Var.setValue(error);
                } else {
                    Error value = errorCode.getValue();
                    errorCode.getServerCode();
                    Objects.toString(value);
                    if (D1.v.e().a().isLoggedIn() && errorCode.getValue() == Error.UserCancelled) {
                        X6.e eVar2 = X6.e.f25863a;
                        com.apple.android.music.storeapi.model.Error error2 = com.apple.android.music.storeapi.model.Error.ReAuthCancelled;
                        eVar2.getClass();
                        X6.e.f25867e.setValue(error2);
                    } else {
                        X6.e eVar3 = X6.e.f25863a;
                        com.apple.android.music.storeapi.model.Error error3 = com.apple.android.music.storeapi.model.Error.AuthCancelled;
                        eVar3.getClass();
                        X6.e.f25865c.setValue(error3);
                    }
                }
                return Unit.f62964a;
            case 2:
                List list = (List) obj;
                return new U.L(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 3:
                C7015c.d dVar = (C7015c.d) obj;
                T t9 = dVar.f86357a;
                if (t9 instanceof AbstractC7027o) {
                    kotlin.jvm.internal.l.e(t9, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                    p507z1.S sB = ((AbstractC7027o) t9).b();
                    if (sB != null && (sB.f86319a != null || sB.f86320b != null || sB.f86321c != null || sB.f86322d != null)) {
                        T t10 = dVar.f86357a;
                        kotlin.jvm.internal.l.e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                        p507z1.S sB2 = ((AbstractC7027o) t10).b();
                        if (sB2 == null || (l = sB2.f86319a) == null) {
                            l = new p507z1.L(0L, 0L, (D1.p) null, (D1.n) null, (D1.o) null, (D1.f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (V0.e0) null, 65535);
                        }
                        return p042bi.o.p(dVar, new C7015c.d(dVar.f86358b, dVar.f86359c, l));
                    }
                }
                return p042bi.o.p(dVar);
            case 4:
                return EmojiDao.buildFinalQuery$lambda$0((String) obj);
            case 5:
                return ListenNowEpoxyController.getChinAccessibilitySubtitle$lambda$140((String) obj);
            case 6:
                return Boolean.valueOf(ConsumableEventObserver._init_$lambda$0(obj));
            case 7:
                return PageViewState._init_$lambda$1((PageViewResult) obj);
            default:
                p447w1.H.n((p447w1.L) obj, 1);
                return Unit.f62964a;
        }
    }
}
