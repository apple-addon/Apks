package p203jb;

import D1.v;
import Hb.x;
import J3.F;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.SignOutStatus;
import com.apple.android.music.storeapi.modelprivate.PrivateStoreApi;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.AuthenticationCoordinator$signOut$2", f = "AuthenticationCoordinator.kt", l = {103}, m = "invokeSuspend")
public final class h extends i implements l<Continuation<? super ErrorCode>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f61049b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(a aVar, Continuation<? super h> continuation) {
        super(1, continuation);
        this.f61049b = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new h(this.f61049b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super ErrorCode> continuation) {
        return ((h) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f61048a;
        a aVar2 = this.f61049b;
        if (i10 == 0) {
            r.b(obj);
            String str = aVar2.f61007a;
            long jB = F.b();
            PrivateStoreApi.Companion companion = PrivateStoreApi.INSTANCE;
            this.f61048a = 1;
            obj = x.a(jB, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        SignOutStatus signOutStatus = (SignOutStatus) obj;
        Integer status = signOutStatus.getStatus();
        if (status == null || status.intValue() != 0) {
            return new ErrorCode(Error.HttpRequestFailed, "Failed to sign out. Protocol status: " + signOutStatus.getStatus(), (Integer) null, 4, (C5263g) null);
        }
        String str2 = aVar2.f61007a;
        Account accountActiveAccount = v.e().a().activeAccount();
        if (accountActiveAccount != null) {
            UserProfile userProfile = v.e().i().userProfile(accountActiveAccount.getDsid());
            if (userProfile != null) {
                v.e().i().removeProfile(userProfile);
            }
            v.e().a().setSignedOutDsid(v.e().a().dsid());
            accountActiveAccount.clearxToken(v.e().f());
            v.e().a().removeAccount(accountActiveAccount);
            v.e().e().clear(accountActiveAccount.getDsid());
            v.e().g().clear();
        }
        try {
            com.apple.android.music.foothill.impl.a aVar3 = v.e().h().f64312c;
            ADIInterface.f43113a.getClass();
            aVar3.c(ADIInterface.f43118f);
            v.e().h().f64312c.c(ADIInterface.f43119g);
            Unit unit = Unit.f62964a;
        } catch (Exception unused) {
        }
        v.e().a().clearActive();
        return new ErrorCode(Error.Success, (String) null, (Integer) null, 6, (C5263g) null);
    }
}
