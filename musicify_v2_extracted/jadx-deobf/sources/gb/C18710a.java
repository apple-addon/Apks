package gb;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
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

/* JADX INFO: renamed from: gb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.songcredits2.SongCreditsRemoteDataSource$fetchSongCredits$1", m24904f = "SongCreditsRemoteDataSource.kt", m24905l = {32, 41, 41}, m24906m = "invokeSuspend")
public final class C18710a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f60259a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f60260b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f60261c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18710a(String str, Continuation<? super C18710a> continuation) {
        super(2, continuation);
        this.f60261c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C18710a c18710a = new C18710a(this.f60261c, continuation);
        c18710a.f60260b = obj;
        return c18710a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C18710a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r1.emit(null, r10) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r1.emit(r11, r10) == r0) goto L22;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f60259a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    interfaceC4866h = (InterfaceC4866h) this.f60260b;
                    C8541r.m11034b(obj);
                    this.f60260b = null;
                    this.f60259a = 3;
                } else if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        interfaceC4866h = (InterfaceC4866h) this.f60260b;
        String str = this.f60261c;
        if (str == null) {
            this.f60259a = 1;
        } else {
            Map mapM14324s = C10056H.m14324s(new Pair("include", Relationship.CREDITS_RELATIONSHIP_KEY), new Pair("extend[songs]", "aiTraits"), new Pair("extend[role-categories]", "titleInTitleCase,title"));
            InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            String type = Type.SONGS.getType();
            this.f60260b = interfaceC4866h;
            this.f60259a = 2;
            obj = mediaApiWithHTTPCache.mo30601b0(this, type, str, mapM14324s);
            if (obj != enumC18475a) {
                this.f60260b = null;
                this.f60259a = 3;
            }
        }
        return enumC18475a;
    }
}
