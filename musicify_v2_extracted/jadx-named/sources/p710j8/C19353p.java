package p710j8;

import ai.C8541r;
import bi.C10056H;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: j8.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchConcert$1", m24904f = "ConcertRemoteDataSource.kt", m24905l = {69, 73, 73}, m24906m = "invokeSuspend")
public final class C19353p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61898a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61899b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f61900c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19353p(String str, Continuation<? super C19353p> continuation) {
        super(2, continuation);
        this.f61900c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19353p c19353p = new C19353p(this.f61900c, continuation);
        c19353p.f61899b = obj;
        return c19353p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C19353p) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r2.emit(null, r19) == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d4, code lost:
    
        if (r2.emit(r5, r19) == r1) goto L22;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        Object objMo30575I;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61898a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    interfaceC4866h = (InterfaceC4866h) this.f61899b;
                    C8541r.m11034b(obj);
                    objMo30575I = obj;
                    this.f61899b = null;
                    this.f61898a = 3;
                } else if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        interfaceC4866h = (InterfaceC4866h) this.f61899b;
        String str = this.f61900c;
        if (str == null) {
            this.f61898a = 1;
        } else {
            Map mapM14324s = C10056H.m14324s(new Pair("platform", "android"), new Pair("include", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY, "playlists"), ",", null, null, null, 62)), new Pair("views", "more-upcoming-concerts"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "tickets,eventDataProviders"), new Pair("include[concerts]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("include[artists]", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY), new Pair("limit[more-upcoming-concerts]", "5"));
            InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            this.f61899b = interfaceC4866h;
            this.f61898a = 2;
            objMo30575I = mediaApiWithHTTPCache.mo30575I(this, str, mapM14324s);
            if (objMo30575I != enumC18475a) {
                this.f61899b = null;
                this.f61898a = 3;
            }
        }
        return enumC18475a;
    }
}
