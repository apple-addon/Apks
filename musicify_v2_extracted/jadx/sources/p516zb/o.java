package p516zb;

import H1.n;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p400tb.b;
import p400tb.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.requests.UserProfileRequestKt$getUserProfileRequest$2", f = "UserProfileRequest.kt", l = {27}, m = "invokeSuspend")
public final class o extends i implements l<Continuation<? super UserProfile>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UserProfile.Companion f87336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f87338c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j10, Continuation<? super o> continuation) {
        super(1, continuation);
        this.f87338c = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new o(this.f87338c, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super UserProfile> continuation) {
        return ((o) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        UserProfile.Companion companion;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f87337b;
        if (i10 == 0) {
            r.b(obj);
            UserProfile.Companion companion2 = UserProfile.INSTANCE;
            c.a aVar2 = new c.a();
            aVar2.f76189a = "musicCommon/userProfile";
            aVar2.g("user", String.valueOf(this.f87338c));
            b bVarA = aVar2.a();
            this.f87336a = companion2;
            this.f87337b = 1;
            Object objA = c.a(bVarA, this);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = this.f87336a;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        return companion.toUserProfile(fVar);
    }
}
