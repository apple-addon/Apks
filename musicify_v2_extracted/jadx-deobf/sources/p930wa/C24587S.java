package p930wa;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: wa.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchTabResponse$2", m24904f = "ReplayInAppViewModel.kt", m24905l = {317}, m24906m = "invokeSuspend")
public final class C24587S extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public int f83821a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f83822b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24587S(String str, Continuation<? super C24587S> continuation) {
        super(2, continuation);
        this.f83822b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24587S(this.f83822b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((C24587S) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83821a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        Object obj2 = C24634t0.f84023a;
        String year = this.f83822b;
        C19981l.m26525g(year, "year");
        Map mapM14324s = C10056H.m14324s(new Pair("fields[music-summaries]", "month,year,period,description,listenTimeInMinutes,name"), new Pair("year", year), new Pair("period", "month"), new Pair("omit[resource]", "autos"), new Pair("with", "emptyMonths"), new Pair("timezone", C24634t0.m30671a()));
        this.f83821a = 1;
        Object objMo30616j = mediaApiWithHTTPCache.mo30616j(mapM14324s, this);
        return objMo30616j == enumC18475a ? enumC18475a : objMo30616j;
    }
}
