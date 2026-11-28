package p224kb;

import Bb.g;
import D1.v;
import Dh.d;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import Uj.C2505d;
import Xj.c;
import com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse;
import com.google.gson.Gson;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p522zh.n;
import p522zh.p;

/* JADX INFO: renamed from: kb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5250d<T> implements p {

    /* JADX INFO: renamed from: kb.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$getSocialPlaylistsSingle$$inlined$singleFromCoroutine$1$1", f = "BrowseRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public E f62713c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, Continuation continuation) {
            super(2, continuation);
            Gson gson = C5252f.f62724a;
            this.f62712b = c0120a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Mh.a.C0120a c0120a = this.f62712b;
            Gson gson = C5252f.f62724a;
            return new a(c0120a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            E e10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62711a;
            Mh.a.C0120a c0120a = this.f62712b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    E e11 = E.f62677a;
                    v.e();
                    this.f62713c = e11;
                    this.f62711a = 1;
                    Object objE = g.e(this);
                    if (objE == aVar) {
                        return aVar;
                    }
                    obj = objE;
                    e10 = e11;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e10 = this.f62713c;
                    r.b(obj);
                }
                SocialPlaylistResponse socialPlaylistResponse = (SocialPlaylistResponse) obj;
                e10.getClass();
                l.g(socialPlaylistResponse, "<this>");
                Gson gson = E.f62678b;
                Object objFromJson = gson.fromJson(gson.toJson(socialPlaylistResponse), (Class<Object>) com.apple.android.music.model.SocialPlaylistResponse.class);
                l.f(objFromJson, "fromJson(...)");
                com.apple.android.music.model.SocialPlaylistResponse socialPlaylistResponse2 = (com.apple.android.music.model.SocialPlaylistResponse) objFromJson;
                if (!c0120a.e()) {
                    c0120a.a(socialPlaylistResponse2);
                }
            } catch (CancellationException unused) {
            } catch (Exception e12) {
                if (!c0120a.e()) {
                    c0120a.c(e12);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: kb.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f62714a;

        public b(J0 j10) {
            this.f62714a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f62714a.a(null);
        }
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        c cVar = Y.f13596a;
        C2505d c2505dA = H.a(Xj.b.f26480b);
        Gson gson = C5252f.f62724a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(c2505dA, null, null, new a(c0120a, null), 3)));
    }
}
