package p710j8;

import ai.C8541r;
import bi.C10056H;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: j8.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchArtistConcertRoom$1", m24904f = "ConcertRemoteDataSource.kt", m24905l = {83, 87, 87}, m24906m = "invokeSuspend")
public final class C19351n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61892a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61893b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f61894c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f61895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19351n(String str, String str2, Continuation<? super C19351n> continuation) {
        super(2, continuation);
        this.f61894c = str;
        this.f61895d = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19351n c19351n = new C19351n(this.f61894c, this.f61895d, continuation);
        c19351n.f61893b = obj;
        return c19351n;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C19351n) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r2.emit(null, r18) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if (r2.emit(r5, r18) == r1) goto L25;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        Object objMo30601b0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61892a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    interfaceC4866h = (InterfaceC4866h) this.f61893b;
                    C8541r.m11034b(obj);
                    objMo30601b0 = obj;
                    this.f61893b = null;
                    this.f61892a = 3;
                } else if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        interfaceC4866h = (InterfaceC4866h) this.f61893b;
        String str = this.f61894c;
        if (str == null) {
            this.f61892a = 1;
        } else {
            ArrayList arrayListM14392v = C10076o.m14392v(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS);
            HashMap mapM14323r = C10056H.m14323r(new Pair("platform", "android"), new Pair("art[url]", "c,f"), new Pair("extend[concerts]", "tickets,eventDataProviders"), new Pair("include[concerts]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)));
            String str2 = this.f61895d;
            if (str2 != null) {
                arrayListM14392v.add(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS);
                mapM14323r.put("geoHashLocation", str2);
            }
            mapM14323r.put("views", C10083v.m14454j0(arrayListM14392v, ",", null, null, null, 62));
            InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            String type = Type.ARTISTS.getType();
            this.f61893b = interfaceC4866h;
            this.f61892a = 2;
            objMo30601b0 = mediaApiWithHTTPCache.mo30601b0(this, type, str, mapM14323r);
            if (objMo30601b0 != enumC18475a) {
                this.f61893b = null;
                this.f61892a = 3;
            }
        }
        return enumC18475a;
    }
}
