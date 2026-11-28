package Xa;

import C3.C0984b;
import Nj.G;
import Qj.y0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.T0;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$load$2$1", f = "SocialProfileCache.kt", l = {BR.hasPrevious}, m = "invokeSuspend")
public final class u extends p150gi.i implements p308oi.p<G, Continuation<? super PersonalSocialProfile>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PersonalSocialProfile f26185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26187c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(boolean z10, Continuation<? super u> continuation) {
        super(2, continuation);
        this.f26187c = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u(this.f26187c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super PersonalSocialProfile> continuation) {
        return ((u) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        PersonalSocialProfile personalSocialProfile;
        MediaEntity[] data;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f26186b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            PersonalSocialProfile personalSocialProfile2 = q.f26163c;
            if (!this.f26187c && personalSocialProfile2 != null && !q.f26167g) {
                q.f26161a.getClass();
                if (!((Boolean) T0.e().d(T0.f60570n, Boolean.TRUE)).booleanValue()) {
                    return personalSocialProfile2;
                }
            }
            InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            this.f26185a = personalSocialProfile2;
            this.f26186b = 1;
            Object objV = mediaApi.v(this);
            if (objV == aVar) {
                return aVar;
            }
            obj = objV;
            personalSocialProfile = personalSocialProfile2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            personalSocialProfile = this.f26185a;
            p020ai.r.b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
        PersonalSocialProfile personalSocialProfile3 = mediaEntity instanceof PersonalSocialProfile ? (PersonalSocialProfile) mediaEntity : null;
        if (personalSocialProfile3 == null) {
            C0984b.i(q.f26161a, new t(0));
            return personalSocialProfile;
        }
        q qVar = q.f26161a;
        q.f26163c = personalSocialProfile3;
        y0 y0Var = q.f26162b;
        y0Var.getClass();
        y0Var.j(null, personalSocialProfile3);
        q.f26167g = false;
        T0.n(false);
        q qVar2 = q.f26161a;
        boolean zIsOnboarded = personalSocialProfile3.isOnboarded();
        qVar2.getClass();
        boolean z10 = zIsOnboarded != T0.i();
        T0.m(zIsOnboarded);
        if (z10) {
            P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED, null));
        }
        return personalSocialProfile3;
    }
}
