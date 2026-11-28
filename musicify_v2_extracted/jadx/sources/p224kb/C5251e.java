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
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.PageModuleResponse;
import com.apple.android.music.model.PageModuleResponseLinkerKt;
import com.google.gson.Gson;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p522zh.n;
import p522zh.p;

/* JADX INFO: renamed from: kb.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5251e<T> implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f62715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f62716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62717c;

    /* JADX INFO: renamed from: kb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$postToUrlWithHeadersSingle$$inlined$singleFromCoroutine$1$1", f = "BrowseRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f62720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map f62721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f62722e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, Continuation continuation, String str, Map map, String str2) {
            super(2, continuation);
            Gson gson = C5252f.f62724a;
            this.f62719b = c0120a;
            this.f62720c = str;
            this.f62721d = map;
            this.f62722e = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Mh.a.C0120a c0120a = this.f62719b;
            Gson gson = C5252f.f62724a;
            return new a(c0120a, continuation, this.f62720c, this.f62721d, this.f62722e);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62718a;
            Mh.a.C0120a c0120a = this.f62719b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    String str = this.f62720c;
                    Map map = this.f62721d;
                    String str2 = this.f62722e;
                    this.f62718a = 1;
                    obj = g.f(this, str, str2, map);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Object objFromJson = C5252f.f62724a.fromJson((String) obj, (Class<Object>) BaseResponse.class);
                PageModuleResponse pageModuleResponse = objFromJson instanceof PageModuleResponse ? (PageModuleResponse) objFromJson : null;
                if (pageModuleResponse != null) {
                    PageModuleResponseLinkerKt.linkContentItems(pageModuleResponse);
                }
                if (!c0120a.e()) {
                    c0120a.a(objFromJson);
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

    /* JADX INFO: renamed from: kb.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f62723a;

        public b(J0 j10) {
            this.f62723a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f62723a.a(null);
        }
    }

    public C5251e(String str, String str2, Map map) {
        Gson gson = C5252f.f62724a;
        this.f62715a = str;
        this.f62716b = map;
        this.f62717c = str2;
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        c cVar = Y.f13596a;
        C2505d c2505dA = H.a(Xj.b.f26480b);
        Gson gson = C5252f.f62724a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(c2505dA, null, null, new a(c0120a, null, this.f62715a, this.f62716b, this.f62717c), 3)));
    }
}
