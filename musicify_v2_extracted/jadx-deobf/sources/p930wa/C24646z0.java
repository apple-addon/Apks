package p930wa;

import ai.C8541r;
import bi.C10086y;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: wa.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayShareRemoteDataSource$fetchShareAssets$2", m24904f = "ReplayShareViewModel.kt", m24905l = {C13449BR.explicit}, m24906m = "invokeSuspend")
public final class C24646z0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84047a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f84048b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f84049c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f84050d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f84051e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f84052f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f84053g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24646z0(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super C24646z0> continuation) {
        super(2, continuation);
        this.f84048b = str;
        this.f84049c = str2;
        this.f84050d = str3;
        this.f84051e = str4;
        this.f84052f = str5;
        this.f84053g = str6;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24646z0(this.f84048b, this.f84049c, this.f84050d, this.f84051e, this.f84052f, this.f84053g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
        return ((C24646z0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84047a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        StringBuilder sb2 = new StringBuilder("fetch share asset response: id: ");
        String str = this.f84048b;
        sb2.append(str);
        sb2.append(", assetKind: ");
        sb2.append(this.f84049c);
        sb2.append(", backgroundColorScheme: ");
        sb2.append(this.f84050d);
        sb2.append(", colorTheme: ");
        sb2.append(this.f84051e);
        Log.m20250d("A0", sb2.toString());
        InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.f84047a = 1;
        Object objMo30624n = mediaApiWithHTTPCache.mo30624n(str, this.f84049c, this.f84052f, this.f84050d, this.f84053g, this.f84051e, C10086y.f36820a, this);
        return objMo30624n == enumC18475a ? enumC18475a : objMo30624n;
    }
}
