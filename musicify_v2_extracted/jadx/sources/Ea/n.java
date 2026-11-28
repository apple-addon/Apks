package Ea;

import Nj.G;
import Nj.K;
import android.util.Log;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchData;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p020ai.r;
import p308oi.p;
import p308oi.q;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper$searchTopResult$2", f = "VoiceSearchHelper.kt", l = {519}, m = "invokeSuspend")
public final class n extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VoiceSearchData f3354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.InterfaceC0038b f3355c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements q<String, Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
        @Override // p308oi.q
        public final Object invoke(String str, Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
            return ((InterfaceC6589a) this.receiver).g(str, continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(VoiceSearchData voiceSearchData, b.InterfaceC0038b interfaceC0038b, Continuation<? super n> continuation) {
        super(2, continuation);
        this.f3354b = voiceSearchData;
        this.f3355c = interfaceC0038b;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n(this.f3354b, this.f3355c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        int i10 = 0;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = this.f3353a;
        if (i11 == 0) {
            r.b(obj);
            VoiceSearchData voiceSearchData = this.f3354b;
            String type = voiceSearchData.getType();
            String id2 = voiceSearchData.getId();
            b bVar = b.f3295a;
            if (kotlin.jvm.internal.l.c(type, b.c.ARTIST.g())) {
                b bVar2 = b.f3295a;
                a aVar2 = new a(3, b.b(bVar2), InterfaceC6589a.class, "getArtistDefaultPlayableContent", "getArtistDefaultPlayableContent(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                HashMap map = new HashMap();
                this.f3353a = 1;
                if (b.c(bVar2, this.f3355c, aVar2, id2, map, this) == aVar) {
                    return aVar;
                }
            } else {
                Mh.a aVarB = p224kb.l.b(Bd.c.l(id2));
                b.InterfaceC0038b interfaceC0038b = this.f3355c;
                aVarB.j(new l(id2, i10, interfaceC0038b), new m(interfaceC0038b, i10));
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        K.c(Log.w(b.f3296b, "Artist"));
        return Unit.f62964a;
    }
}
