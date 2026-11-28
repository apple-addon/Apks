package p123fc;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Sa.C2150y;
import V0.C2542h;
import V0.O;
import Xj.b;
import Xj.c;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;
import p506z0.C6987m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.utils.expressions.Expression9Kt$Expression9$1$1", f = "Expression9.kt", l = {67}, m = "invokeSuspend")
public final class j extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f58105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f58106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y0.e f58107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<Bitmap, Unit> f58108e;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.utils.expressions.Expression9Kt$Expression9$1$1$2", f = "Expression9.kt", l = {71}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f58109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y0.e f58110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<Bitmap, Unit> f58111c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Y0.e eVar, l lVar, Continuation continuation) {
            super(2, continuation);
            this.f58110b = eVar;
            this.f58111c = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f58110b, this.f58111c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f58109a;
            l<Bitmap, Unit> lVar = this.f58111c;
            if (i10 == 0) {
                r.b(obj);
                Y0.e eVar = this.f58110b;
                long j10 = eVar.f26561u;
                if (((int) (j10 >> 32)) <= 0 || ((int) (j10 & 4294967295L)) <= 0) {
                    int i11 = (int) 1890.0f;
                    lVar.invoke(Bitmap.createBitmap(i11, i11, Bitmap.Config.ARGB_8888));
                } else {
                    this.f58109a = 1;
                    obj = eVar.l(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            lVar.invoke(C2542h.a((O) obj));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z10, Y0.e eVar, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f58106c = z10;
        this.f58107d = eVar;
        this.f58108e = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        j jVar = new j(this.f58106c, this.f58107d, this.f58108e, continuation);
        jVar.f58105b = obj;
        return jVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        G g10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f58104a;
        if (i10 == 0) {
            r.b(obj);
            G g11 = (G) this.f58105b;
            if (this.f58106c) {
                C2150y c2150y = new C2150y(3);
                this.f58105b = g11;
                this.f58104a = 1;
                if (C6987m0.a(getContext()).o(c2150y, this) == aVar) {
                    return aVar;
                }
                g10 = g11;
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g10 = (G) this.f58105b;
        r.b(obj);
        c cVar = Y.f13596a;
        C1699g.c(g10, b.f26480b, null, new a(this.f58107d, this.f58108e, null), 2);
        return Unit.f62964a;
    }
}
