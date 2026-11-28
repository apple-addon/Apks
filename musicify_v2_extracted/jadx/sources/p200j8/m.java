package p200j8;

import Nj.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.y;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchAllGenres$2", f = "ConcertRemoteDataSource.kt", l = {93}, m = "invokeSuspend")
public final class m extends i implements p<G, Continuation<? super MediaEntity[]>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60320a;

    public m() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaEntity[]> continuation) {
        return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        MediaEntity[] mediaEntityArr;
        MediaEntity[] data;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60320a;
        if (i10 == 0) {
            r.b(obj);
            InterfaceC6589a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            this.f60320a = 1;
            obj = mediaApiWithHTTPCache.V(y.f36259a, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            mediaEntityArr = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity : data) {
                if (!l.c(mediaEntity.getId(), "34")) {
                    arrayList.add(mediaEntity);
                }
            }
            mediaEntityArr = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
        }
        if (mediaEntityArr != null) {
            new Integer(mediaEntityArr.length);
        }
        return mediaEntityArr;
    }
}
