package p453w7;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import V0.C2542h;
import V0.O;
import Xj.b;
import Xj.c;
import android.graphics.Bitmap;
import com.apple.android.music.AppleMusicApplication;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistGeneratedCoverArtKt$PlaylistGeneratedCoverArt$2$1", f = "PlaylistGeneratedCoverArt.kt", l = {}, m = "invokeSuspend")
public final class b0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f80455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f80456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0.e f80457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f80458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f80459e;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistGeneratedCoverArtKt$PlaylistGeneratedCoverArt$2$1$1", f = "PlaylistGeneratedCoverArt.kt", l = {60}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f80460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y0.e f80461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<String, Unit> f80462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f80463d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Y0.e eVar, l<? super String, Unit> lVar, p308oi.a<Unit> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80461b = eVar;
            this.f80462c = lVar;
            this.f80463d = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80461b, this.f80462c, this.f80463d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f80460a;
            if (i10 == 0) {
                r.b(obj);
                this.f80460a = 1;
                obj = this.f80461b.l(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Bitmap bitmapA = C2542h.a((O) obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            String strB = c0.b(bitmapA, AppleMusicApplication.a.a(), null);
            int i11 = i0.f80492a;
            this.f80462c.invoke(strB);
            this.f80463d.invoke();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b0(boolean z10, Y0.e eVar, l<? super String, Unit> lVar, p308oi.a<Unit> aVar, Continuation<? super b0> continuation) {
        super(2, continuation);
        this.f80456b = z10;
        this.f80457c = eVar;
        this.f80458d = lVar;
        this.f80459e = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b0 b0Var = new b0(this.f80456b, this.f80457c, this.f80458d, this.f80459e, continuation);
        b0Var.f80455a = obj;
        return b0Var;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((b0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        G g10 = (G) this.f80455a;
        if (this.f80456b) {
            c cVar = Y.f13596a;
            C1699g.c(g10, b.f26480b, null, new a(this.f80457c, this.f80458d, this.f80459e, null), 2);
        }
        return Unit.f62964a;
    }
}
