package I9;

import Nj.C1727u0;
import Nj.G;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$initializeAnthem$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1188}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f7494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f7495d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(d dVar, Continuation<? super m> continuation) {
        super(2, continuation);
        this.f7495d = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        m mVar = new m(this.f7495d, continuation);
        mVar.f7494c = obj;
        return mVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        G g10;
        String str;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f7493b;
        d dVar = this.f7495d;
        if (i10 == 0) {
            p020ai.r.b(obj);
            G g11 = (G) this.f7494c;
            String str2 = dVar.f7402g;
            String strE = dVar.f7403h.e("playlist_id_key");
            String strE2 = dVar.f7403h.e("playlist_name_key");
            if (strE2 == null) {
                strE2 = "";
            }
            String str3 = strE2;
            String strE3 = dVar.f7403h.e("playlist_version_hash_key");
            G9.g gVar = dVar.f7417x;
            List<K9.g> listB = dVar.f7403h.f7547a.f10723b.b();
            this.f7494c = g11;
            this.f7492a = str3;
            this.f7493b = 1;
            Object objE = gVar.e(strE, str3, strE3, listB, this);
            if (objE == aVar) {
                return aVar;
            }
            obj = objE;
            g10 = g11;
            str = str3;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f7492a;
            g10 = (G) this.f7494c;
            p020ai.r.b(obj);
        }
        G9.a aVar2 = (G9.a) obj;
        String str4 = dVar.f7402g;
        G9.b bVar = aVar2.f5145a;
        if (bVar == null) {
            d.H(dVar, aVar2, str);
            d.X(dVar, K9.b.INITIALIZE, null, null, 14);
            return Unit.f62964a;
        }
        try {
            dVar.f7403h.i(dVar.P(str, aVar2));
        } catch (Exception e10) {
            C1727u0.i(g10.getCoroutineContext());
            e10.toString();
        }
        d.K(dVar, K9.a.INIT, bVar);
        return Unit.f62964a;
    }
}
