package p487Xa;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p047C3.C0514b;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.C4901y0;
import p712ja.C19403T0;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Xa.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache$load$2$1", m24904f = "SocialProfileCache.kt", m24905l = {C13449BR.hasPrevious}, m24906m = "invokeSuspend")
public final class C7772u extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super PersonalSocialProfile>, Object> {

    /* JADX INFO: renamed from: a */
    public PersonalSocialProfile f26534a;

    /* JADX INFO: renamed from: b */
    public int f26535b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f26536c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7772u(boolean z10, Continuation<? super C7772u> continuation) {
        super(2, continuation);
        this.f26536c = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7772u(this.f26536c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super PersonalSocialProfile> continuation) {
        return ((C7772u) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        PersonalSocialProfile personalSocialProfile;
        MediaEntity[] data;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26535b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            PersonalSocialProfile personalSocialProfile2 = C7768q.f26512c;
            if (!this.f26536c && personalSocialProfile2 != null && !C7768q.f26516g) {
                C7768q.f26510a.getClass();
                if (!((Boolean) C19403T0.m25717e().m25679d(C19403T0.f62146n, Boolean.TRUE)).booleanValue()) {
                    return personalSocialProfile2;
                }
            }
            InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            this.f26534a = personalSocialProfile2;
            this.f26535b = 1;
            Object objMo30639v = mediaApi.mo30639v(this);
            if (objMo30639v == enumC18475a) {
                return enumC18475a;
            }
            obj = objMo30639v;
            personalSocialProfile = personalSocialProfile2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            personalSocialProfile = this.f26534a;
            C8541r.m11034b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
        PersonalSocialProfile personalSocialProfile3 = mediaEntity instanceof PersonalSocialProfile ? (PersonalSocialProfile) mediaEntity : null;
        if (personalSocialProfile3 == null) {
            C0514b.m950i(C7768q.f26510a, new C7771t(0));
            return personalSocialProfile;
        }
        C7768q c7768q = C7768q.f26510a;
        C7768q.f26512c = personalSocialProfile3;
        C4901y0 c4901y0 = C7768q.f26511b;
        c4901y0.getClass();
        c4901y0.m7131j(null, personalSocialProfile3);
        C7768q.f26516g = false;
        C19403T0.m25726n(false);
        C7768q c7768q2 = C7768q.f26510a;
        boolean zIsOnboarded = personalSocialProfile3.isOnboarded();
        c7768q2.getClass();
        boolean z10 = zIsOnboarded != C19403T0.m25721i();
        C19403T0.m25725m(zIsOnboarded);
        if (z10) {
            C4594f.m6896a(new C4589a(EnumC15618e.SOCIAL_ONBOARDED_CHANGED, null));
        }
        return personalSocialProfile3;
    }
}
