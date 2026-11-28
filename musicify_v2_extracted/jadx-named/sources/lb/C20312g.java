package lb;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.UserProfile;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p326Pb.C4603e;
import p713jb.C19476a;
import p713jb.C19483h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: lb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.api.StoreApi$signOut$2", m24904f = "StoreApi.kt", m24905l = {C13449BR.isFloatingSearchBarHidden}, m24906m = "invokeSuspend")
public final class C20312g extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ErrorCode>, Object> {

    /* JADX INFO: renamed from: a */
    public long f65972a;

    /* JADX INFO: renamed from: b */
    public int f65973b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20307b f65974c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20312g(C20307b c20307b, Continuation<? super C20312g> continuation) {
        super(1, continuation);
        this.f65974c = c20307b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C20312g(this.f65974c, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super ErrorCode> continuation) {
        return ((C20312g) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        long j10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f65973b;
        C20307b c20307b = this.f65974c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            long jDsid = c20307b.m26791a().dsid();
            C19476a c19476a = c20307b.f65936b;
            this.f65972a = jDsid;
            this.f65973b = 1;
            c19476a.getClass();
            obj = C4603e.m6900a(new C19483h(c19476a, null), this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
            j10 = jDsid;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.f65972a;
            C8541r.m11034b(obj);
        }
        if (((ErrorCode) obj).getValue() == Error.Success && j10 != 0) {
            try {
                UserProfile userProfile = c20307b.m26797i().userProfile(j10);
                if (userProfile != null) {
                    c20307b.m26797i().removeProfile(userProfile);
                    Unit unit = Unit.f64582a;
                }
            } catch (Exception unused) {
            }
        }
        return obj;
    }
}
