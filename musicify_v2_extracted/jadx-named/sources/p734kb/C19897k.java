package p734kb;

import ai.C8541r;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p035Bd.C0354c;
import p067D1.C0767v;
import p270Mh.C3747a;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p994zb.C25782j;

/* JADX INFO: renamed from: kb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.adapters.LookupRxBridge$lookupItemsByIdInternal$1$job$1", m24904f = "LookupRxBridge.kt", m24905l = {C13449BR.downloaded}, m24906m = "invokeSuspend")
public final class C19897k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64355a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Collection<String> f64356b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f64357c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3747a.a f64358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19897k(Collection collection, String str, C3747a.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f64356b = collection;
        this.f64357c = str;
        this.f64358d = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19897k(this.f64356b, this.f64357c, this.f64358d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19897k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64355a;
        C3747a.a aVar = this.f64358d;
        String str = this.f64357c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C0767v.m1394e();
                List listM14426M0 = C10083v.m14426M0(this.f64356b);
                this.f64355a = 1;
                obj = C25782j.m32200b(listM14426M0, str, this, 8);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Response response = (Response) obj;
            InputStream inputStreamBodyAsInputStream = response != null ? response.bodyAsInputStream() : null;
            Map<String, CollectionItemView> map = C10086y.f36820a;
            if (inputStreamBodyAsInputStream == null) {
                aVar.m5758a(map);
                return Unit.f64582a;
            }
            try {
                Map<String, CollectionItemView> storePlatformData = ((BaseStorePlatformResponse) C19898l.m26353a(str).fromJson((Reader) new InputStreamReader(inputStreamBodyAsInputStream, C16311C.UTF8_NAME), BaseStorePlatformResponse.class)).getStorePlatformData();
                if (storePlatformData != null) {
                    map = storePlatformData;
                }
                inputStreamBodyAsInputStream.close();
                aVar.m5758a(map);
                return Unit.f64582a;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(inputStreamBodyAsInputStream, th2);
                    throw th3;
                }
            }
        } catch (CancellationException unused) {
        } catch (Exception e10) {
            aVar.m5760c(e10);
        }
    }
}
