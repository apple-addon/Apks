package p487Xa;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p047C3.C0514b;
import p292Nj.InterfaceC4052G;
import p343Q7.C4747f;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Xa.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache$updateSharedPlaylists$2", m24904f = "SocialProfileCache.kt", m24905l = {C13449BR.isFollowButtonInactive, C13449BR.isInitialized}, m24906m = "invokeSuspend")
public final class C7776y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f26546a;

    /* JADX INFO: renamed from: b */
    public int f26547b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<String> f26548c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7776y(List<String> list, Continuation<? super C7776y> continuation) {
        super(2, continuation);
        this.f26548c = list;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7776y(this.f26548c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C7776y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        int i10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f26547b;
        if (i11 != 0) {
            if (i11 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f26546a;
                C8541r.m11034b(obj);
            }
            return Boolean.valueOf(i10 != 0);
        }
        C8541r.m11034b(obj);
        InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
        List<String> list = this.f26548c;
        this.f26547b = 1;
        obj = mediaApi.mo30613h0(list, this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        int i12 = obj != null ? 1 : 0;
        if (i12 == 0) {
            C0514b.m950i(C7768q.f26510a, new C4747f(2));
        }
        C7768q c7768q = C7768q.f26510a;
        c7768q.getClass();
        C7768q.f26516g = true;
        this.f26546a = i12;
        this.f26547b = 2;
        if (c7768q.m10247c(this) != enumC18475a) {
            i10 = i12;
            return Boolean.valueOf(i10 != 0);
        }
        return enumC18475a;
    }
}
