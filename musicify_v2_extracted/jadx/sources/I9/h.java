package I9;

import Nj.G;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$executeAnthemQuery$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1631}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<G, Continuation<? super G9.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f7469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K9.a f7470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f7471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f7472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f7473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f7474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List<K9.g> f7475h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p298o8.h<K9.g> f7476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List<p298o8.h<K9.g>> f7477k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(d dVar, K9.a aVar, String str, String str2, String str3, String str4, List<K9.g> list, p298o8.h<K9.g> hVar, List<p298o8.h<K9.g>> list2, Continuation<? super h> continuation) {
        super(2, continuation);
        this.f7469b = dVar;
        this.f7470c = aVar;
        this.f7471d = str;
        this.f7472e = str2;
        this.f7473f = str3;
        this.f7474g = str4;
        this.f7475h = list;
        this.f7476j = hVar;
        this.f7477k = list2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h(this.f7469b, this.f7470c, this.f7471d, this.f7472e, this.f7473f, this.f7474g, this.f7475h, this.f7476j, this.f7477k, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super G9.a> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f7468a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        G9.g gVar = this.f7469b.f7417x;
        p298o8.h<K9.g> hVar = this.f7476j;
        String str = hVar != null ? hVar.f67093a : null;
        this.f7468a = 1;
        Object objF = gVar.f(this.f7470c, this.f7471d, "playlist-idea", this.f7472e, this.f7473f, this.f7474g, this.f7475h, str, this.f7477k, this);
        return objF == aVar ? aVar : objF;
    }
}
