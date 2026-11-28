package I9;

import Nj.C1727u0;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryAnthem$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1220, 1227}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f7498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f7499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K9.a f7500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f7501f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(d dVar, K9.a aVar, String str, Continuation<? super n> continuation) {
        super(2, continuation);
        this.f7499d = dVar;
        this.f7500e = aVar;
        this.f7501f = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        n nVar = new n(this.f7499d, this.f7500e, this.f7501f, continuation);
        nVar.f7498c = obj;
        return nVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        G g10;
        G g11;
        String str;
        G9.a aVar;
        G9.b bVar;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f7497b;
        String str2 = this.f7501f;
        K9.a aVar3 = this.f7500e;
        d dVar = this.f7499d;
        if (i10 == 0) {
            p020ai.r.b(obj);
            g10 = (G) this.f7498c;
            this.f7498c = g10;
            this.f7497b = 1;
            if (d.I(dVar, this) != aVar2) {
            }
            return aVar2;
        }
        if (i10 == 1) {
            G g12 = (G) this.f7498c;
            p020ai.r.b(obj);
            g10 = g12;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f7496a;
            g11 = (G) this.f7498c;
            p020ai.r.b(obj);
        }
        aVar = (G9.a) obj;
        String str3 = dVar.f7402g;
        if (aVar != null || (bVar = aVar.f5145a) == null) {
            if (aVar != null) {
                d.H(dVar, aVar, str);
            }
            dVar.Y(true);
            d.X(dVar, K9.b.QUERY, null, str2, 6);
            return Unit.f62964a;
        }
        try {
            dVar.f7403h.i(dVar.P(str, aVar));
        } catch (Exception e10) {
            C1727u0.i(g11.getCoroutineContext());
            e10.toString();
            K6.a aVar4 = K6.a.SESSION;
            String message = e10.getMessage();
            Ee.f.b(dVar.f7401f, message != null ? message : "", aVar4, 12);
        }
        d.K(dVar, aVar3, bVar);
        return Unit.f62964a;
        dVar.f7418y = 0;
        dVar.f7419z = 0;
        dVar.f7394A = 0L;
        String strE = dVar.f7403h.e("playlist_id_key");
        String strE2 = dVar.f7403h.e("playlist_name_key");
        String str4 = strE2 == null ? "" : strE2;
        String strE3 = dVar.f7403h.e("playlist_version_hash_key");
        this.f7498c = g10;
        this.f7496a = str4;
        this.f7497b = 2;
        Object objJ = d.J(this.f7499d, aVar3, str2, strE, str4, strE3, this);
        if (objJ != aVar2) {
            G g13 = g10;
            obj = objJ;
            g11 = g13;
            str = str4;
            aVar = (G9.a) obj;
            String str5 = dVar.f7402g;
            if (aVar != null) {
            }
            if (aVar != null) {
                d.H(dVar, aVar, str);
            }
            dVar.Y(true);
            d.X(dVar, K9.b.QUERY, null, str2, 6);
            return Unit.f62964a;
        }
        return aVar2;
    }
}
