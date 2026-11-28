package F8;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import com.apple.android.music.download.controller.DownloadService;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p522zh.n;
import p522zh.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c<T> implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F8.b f4051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DownloadService f4052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H8.b f4053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p379s8.a f4054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p418u8.c f4055e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$createAssetDownloadable$$inlined$singleFromCoroutine$1$1", f = "DownloadablesFactoryImpl.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f4057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F8.b f4058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ DownloadService f4059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ H8.b f4060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p379s8.a f4061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p418u8.c f4062g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, Continuation continuation, F8.b bVar, DownloadService downloadService, H8.b bVar2, p379s8.a aVar, p418u8.c cVar) {
            super(2, continuation);
            this.f4057b = c0120a;
            this.f4058c = bVar;
            this.f4059d = downloadService;
            this.f4060e = bVar2;
            this.f4061f = aVar;
            this.f4062g = cVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f4057b, continuation, this.f4058c, this.f4059d, this.f4060e, this.f4061f, this.f4062g);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f4056a;
            Mh.a.C0120a c0120a = this.f4057b;
            H8.b bVar = this.f4060e;
            F8.b bVar2 = this.f4058c;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    DownloadService downloadService = this.f4059d;
                    p379s8.a aVar2 = this.f4061f;
                    p418u8.c cVar = this.f4062g;
                    this.f4056a = 1;
                    obj = F8.b.a(bVar2, downloadService, bVar, aVar2, cVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                p514z8.a aVar3 = (p514z8.a) obj;
                p514z8.e eVar = bVar2.f4049a.get(z8.f.e.ASSET);
                if (eVar == null) {
                    eVar = new p514z8.e(7);
                }
                p514z8.d dVar = new p514z8.d(bVar, aVar3, eVar);
                if (!c0120a.e()) {
                    c0120a.a(dVar);
                }
            } catch (CancellationException unused) {
            } catch (Exception e10) {
                if (!c0120a.e()) {
                    c0120a.c(e10);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f4063a;

        public b(J0 j10) {
            this.f4063a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f4063a.a(null);
        }
    }

    public c(F8.b bVar, DownloadService downloadService, H8.b bVar2, p379s8.a aVar, p418u8.c cVar) {
        this.f4051a = bVar;
        this.f4052b = downloadService;
        this.f4053c = bVar2;
        this.f4054d = aVar;
        this.f4055e = cVar;
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        Xj.c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(H.a(Xj.b.f26480b), null, null, new a(c0120a, null, this.f4051a, this.f4052b, this.f4053c, this.f4054d, this.f4055e), 3)));
    }
}
