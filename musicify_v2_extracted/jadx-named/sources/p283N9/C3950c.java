package p283N9;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p436Uj.C6898y;
import p692ia.C19132a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: N9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$awaitMediaBrowser$3", m24904f = "LyricsShareDeepLinkHandler.kt", m24905l = {C13449BR.initials}, m24906m = "invokeSuspend")
public final class C3950c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C2806x>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13489a;

    /* JADX INFO: renamed from: N9.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f13490a;

        public a(b bVar) {
            this.f13490a = bVar;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            C19132a.m25377f(this.f13490a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: N9.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements C19132a.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4111l f13491a;

        public b(C4111l c4111l) {
            this.f13491a = c4111l;
        }

        @Override // p692ia.C19132a.a
        public final void onBrowserConnected(C2806x mediaBrowser) {
            C19981l.m26525g(mediaBrowser, "mediaBrowser");
            C19132a.m25377f(this);
            C4111l c4111l = this.f13491a;
            C6898y c6898yMo6230g = c4111l.mo6230g(mediaBrowser);
            if (c6898yMo6230g != null) {
                c4111l.mo6227N(c6898yMo6230g);
            }
        }

        @Override // p692ia.C19132a.a
        public final void onConnectionFailed() {
            C19132a.m25377f(this);
            C4111l c4111l = this.f13491a;
            C6898y c6898yMo6230g = c4111l.mo6230g(null);
            if (c6898yMo6230g != null) {
                c4111l.mo6227N(c6898yMo6230g);
            }
        }
    }

    public C3950c() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3950c(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C2806x> continuation) {
        return ((C3950c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13489a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f13489a = 1;
        C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
        c4111l.m6245s();
        b bVar = new b(c4111l);
        c4111l.m6247u(new a(bVar));
        C19132a.m25372a(bVar);
        C19132a.m25373b();
        Object objM6244r = c4111l.m6244r();
        return objM6244r == enumC18475a ? enumC18475a : objM6244r;
    }
}
