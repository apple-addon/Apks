package p224kb;

import Bd.c;
import D1.v;
import Mh.a;
import Nj.G;
import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.y;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p516zb.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.adapters.LookupRxBridge$lookupItemsByIdInternal$1$job$1", f = "LookupRxBridge.kt", l = {BR.downloaded}, m = "invokeSuspend")
public final class k extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Collection<String> f62741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a.C0120a f62743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Collection collection, String str, a.C0120a c0120a, Continuation continuation) {
        super(2, continuation);
        this.f62741b = collection;
        this.f62742c = str;
        this.f62743d = c0120a;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k(this.f62741b, this.f62742c, this.f62743d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f62740a;
        a.C0120a c0120a = this.f62743d;
        String str = this.f62742c;
        try {
            if (i10 == 0) {
                r.b(obj);
                v.e();
                List listM0 = p042bi.v.M0(this.f62741b);
                this.f62740a = 1;
                obj = j.b(listM0, str, this, 8);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Response response = (Response) obj;
            InputStream inputStreamBodyAsInputStream = response != null ? response.bodyAsInputStream() : null;
            Map<String, CollectionItemView> map = y.f36259a;
            if (inputStreamBodyAsInputStream == null) {
                c0120a.a(map);
                return Unit.f62964a;
            }
            try {
                Map<String, CollectionItemView> storePlatformData = ((BaseStorePlatformResponse) l.a(str).fromJson((Reader) new InputStreamReader(inputStreamBodyAsInputStream, C.UTF8_NAME), BaseStorePlatformResponse.class)).getStorePlatformData();
                if (storePlatformData != null) {
                    map = storePlatformData;
                }
                inputStreamBodyAsInputStream.close();
                c0120a.a(map);
                return Unit.f62964a;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    c.g(inputStreamBodyAsInputStream, th2);
                    throw th3;
                }
            }
        } catch (CancellationException unused) {
        } catch (Exception e10) {
            c0120a.c(e10);
        }
    }
}
