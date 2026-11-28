package p487Xa;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Xa.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache$updateForResponse$2", m24904f = "SocialProfileCache.kt", m24905l = {207, C13449BR.isDigitalMaster}, m24906m = "invokeSuspend")
public final class C7775x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public MediaApiResponse f26543a;

    /* JADX INFO: renamed from: b */
    public int f26544b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<String, Object> f26545c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7775x(Map<String, ? extends Object> map, Continuation<? super C7775x> continuation) {
        super(2, continuation);
        this.f26545c = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7775x(this.f26545c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((C7775x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26544b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            Map<String, Object> map = this.f26545c;
            this.f26544b = 1;
            obj = mediaApi.mo30642x(map, this);
            if (obj != enumC18475a) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MediaApiResponse mediaApiResponse = this.f26543a;
            C8541r.m11034b(obj);
            return mediaApiResponse;
        }
        C8541r.m11034b(obj);
        MediaApiResponse mediaApiResponse2 = (MediaApiResponse) obj;
        C7768q c7768q = C7768q.f26510a;
        c7768q.getClass();
        C7768q.f26516g = true;
        this.f26543a = mediaApiResponse2;
        this.f26544b = 2;
        return c7768q.m10247c(this) == enumC18475a ? enumC18475a : mediaApiResponse2;
    }
}
