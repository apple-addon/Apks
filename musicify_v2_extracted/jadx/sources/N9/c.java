package N9;

import J4.C1483x;
import Nj.C1709l;
import Nj.G;
import Uj.y;
import com.apple.android.music.library3.W;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$awaitMediaBrowser$3", f = "LyricsShareDeepLinkHandler.kt", l = {BR.initials}, m = "invokeSuspend")
public final class c extends p150gi.i implements p<G, Continuation<? super C1483x>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13319a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f13320a;

        public a(b bVar) {
            this.f13320a = bVar;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            p182ia.a.f(this.f13320a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1709l f13321a;

        public b(C1709l c1709l) {
            this.f13321a = c1709l;
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(C1483x mediaBrowser) {
            kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
            p182ia.a.f(this);
            C1709l c1709l = this.f13321a;
            y yVarG = c1709l.g(mediaBrowser);
            if (yVarG != null) {
                c1709l.N(yVarG);
            }
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onConnectionFailed() {
            p182ia.a.f(this);
            C1709l c1709l = this.f13321a;
            y yVarG = c1709l.g(null);
            if (yVarG != null) {
                c1709l.N(yVarG);
            }
        }
    }

    public c() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super C1483x> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13319a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        this.f13319a = 1;
        C1709l c1709l = new C1709l(1, W.c(this));
        c1709l.s();
        b bVar = new b(c1709l);
        c1709l.u(new a(bVar));
        p182ia.a.a(bVar);
        p182ia.a.b();
        Object objR = c1709l.r();
        return objR == aVar ? aVar : objR;
    }
}
