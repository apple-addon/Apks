package p487Xa;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p047C3.C0514b;
import p064Ck.C0673V;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Xa.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache$update$2", m24904f = "SocialProfileCache.kt", m24905l = {C13449BR.imageUrl}, m24906m = "invokeSuspend")
public final class C7774w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f26541a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map<String, Object> f26542b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7774w(Map<String, ? extends Object> map, Continuation<? super C7774w> continuation) {
        super(2, continuation);
        this.f26542b = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7774w(this.f26542b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C7774w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Error[] errors;
        int i10 = 1;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f26541a;
        Map<String, Object> map = this.f26542b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (map.isEmpty()) {
                return Boolean.TRUE;
            }
            C7768q c7768q = C7768q.f26510a;
            this.f26541a = 1;
            c7768q.getClass();
            C7858c c7858c = C4087Y.f13770a;
            obj = C4101g.m6224f(ExecutorC7857b.f26834b, new C7775x(map, null), this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        boolean z10 = mediaApiResponse != null && ((errors = mediaApiResponse.getErrors()) == null || errors.length == 0);
        if (!z10) {
            C0514b.m950i(C7768q.f26510a, new C0673V(map, i10));
        }
        return Boolean.valueOf(z10);
    }
}
