package p098Ea;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchData;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p270Mh.C3747a;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p734kb.C19898l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Ea.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.search.google.VoiceSearchHelper$searchTopResult$2", m24904f = "VoiceSearchHelper.kt", m24905l = {519}, m24906m = "invokeSuspend")
public final class C1055n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3359a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VoiceSearchData f3360b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1043b.b f3361c;

    /* JADX INFO: renamed from: Ea.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21238q<String, Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
        @Override // p803oi.InterfaceC21238q
        public final Object invoke(String str, Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
            return ((InterfaceC24474a) this.receiver).mo30610g(str, continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055n(VoiceSearchData voiceSearchData, C1043b.b bVar, Continuation<? super C1055n> continuation) {
        super(2, continuation);
        this.f3360b = voiceSearchData;
        this.f3361c = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1055n(this.f3360b, this.f3361c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1055n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        int i10 = 0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f3359a;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            VoiceSearchData voiceSearchData = this.f3360b;
            String type = voiceSearchData.getType();
            String id2 = voiceSearchData.getId();
            C1043b c1043b = C1043b.f3301a;
            if (C19981l.m26521c(type, C1043b.c.ARTIST.m1779g())) {
                C1043b c1043b2 = C1043b.f3301a;
                a aVar = new a(3, C1043b.m1765b(c1043b2), InterfaceC24474a.class, "getArtistDefaultPlayableContent", "getArtistDefaultPlayableContent(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                HashMap map = new HashMap();
                this.f3359a = 1;
                if (C1043b.m1766c(c1043b2, this.f3361c, aVar, id2, map, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                C3747a c3747aM26354b = C19898l.m26354b(C0354c.m568l(id2));
                C1043b.b bVar = this.f3361c;
                c3747aM26354b.m32295j(new C1053l(id2, i10, bVar), new C1054m(bVar, i10));
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        C4060K.m6151c(Log.w(C1043b.f3302b, "Artist"));
        return Unit.f64582a;
    }
}
