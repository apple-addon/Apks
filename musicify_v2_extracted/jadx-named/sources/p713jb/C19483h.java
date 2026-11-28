package p713jb;

import ai.C8541r;
import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.SignOutStatus;
import com.apple.android.music.storeapi.modelprivate.PrivateStoreApi;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import p067D1.C0767v;
import p161Hb.C1936x;
import p195J3.C2454F;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: jb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.AuthenticationCoordinator$signOut$2", m24904f = "AuthenticationCoordinator.kt", m24905l = {103}, m24906m = "invokeSuspend")
public final class C19483h extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ErrorCode>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62637a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19476a f62638b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19483h(C19476a c19476a, Continuation<? super C19483h> continuation) {
        super(1, continuation);
        this.f62638b = c19476a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C19483h(this.f62638b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super ErrorCode> continuation) {
        return ((C19483h) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62637a;
        C19476a c19476a = this.f62638b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            String str = c19476a.f62595a;
            long jM3864b = C2454F.m3864b();
            PrivateStoreApi.Companion companion = PrivateStoreApi.INSTANCE;
            this.f62637a = 1;
            obj = C1936x.m3226a(jM3864b, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        SignOutStatus signOutStatus = (SignOutStatus) obj;
        Integer status = signOutStatus.getStatus();
        if (status == null || status.intValue() != 0) {
            return new ErrorCode(Error.HttpRequestFailed, "Failed to sign out. Protocol status: " + signOutStatus.getStatus(), (Integer) null, 4, (C19976g) null);
        }
        String str2 = c19476a.f62595a;
        Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
        if (accountActiveAccount != null) {
            UserProfile userProfile = C0767v.m1394e().m26797i().userProfile(accountActiveAccount.getDsid());
            if (userProfile != null) {
                C0767v.m1394e().m26797i().removeProfile(userProfile);
            }
            C0767v.m1394e().m26791a().setSignedOutDsid(C0767v.m1394e().m26791a().dsid());
            accountActiveAccount.clearxToken(C0767v.m1394e().m26794f());
            C0767v.m1394e().m26791a().removeAccount(accountActiveAccount);
            C0767v.m1394e().m26793e().clear(accountActiveAccount.getDsid());
            C0767v.m1394e().m26795g().clear();
        }
        try {
            C12379a c12379a = C0767v.m1394e().m26796h().f65954c;
            ADIInterface.f44327a.getClass();
            c12379a.m16339c(ADIInterface.f44332f);
            C0767v.m1394e().m26796h().f65954c.m16339c(ADIInterface.f44333g);
            Unit unit = Unit.f64582a;
        } catch (Exception unused) {
        }
        C0767v.m1394e().m26791a().clearActive();
        return new ErrorCode(Error.Success, (String) null, (Integer) null, 6, (C19976g) null);
    }
}
