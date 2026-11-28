package p243lb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.UserProfile;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p203jb.h;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.api.StoreApi$signOut$2", f = "StoreApi.kt", l = {BR.isFloatingSearchBarHidden}, m = "invokeSuspend")
public final class g extends i implements l<Continuation<? super ErrorCode>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f64330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f64331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f64332c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar, Continuation<? super g> continuation) {
        super(1, continuation);
        this.f64332c = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new g(this.f64332c, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super ErrorCode> continuation) {
        return ((g) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        long j10;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f64331b;
        b bVar = this.f64332c;
        if (i10 == 0) {
            r.b(obj);
            long jDsid = bVar.a().dsid();
            p203jb.a aVar2 = bVar.f64295b;
            this.f64330a = jDsid;
            this.f64331b = 1;
            aVar2.getClass();
            obj = Pb.e.a(new h(aVar2, null), this);
            if (obj == aVar) {
                return aVar;
            }
            j10 = jDsid;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.f64330a;
            r.b(obj);
        }
        if (((ErrorCode) obj).getValue() == Error.Success && j10 != 0) {
            try {
                UserProfile userProfile = bVar.i().userProfile(j10);
                if (userProfile != null) {
                    bVar.i().removeProfile(userProfile);
                    Unit unit = Unit.f62964a;
                }
            } catch (Exception unused) {
            }
        }
        return obj;
    }
}
