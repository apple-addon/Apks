package androidx.work.impl.utils;

import J3.B;
import N5.p0;
import Nj.G;
import U5.z;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p221k8.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", f = "WorkForeground.kt", l = {42, 50}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.p<G, Continuation<? super Void>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.work.c f34119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f34120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f34121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f34122e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.work.c cVar, z zVar, u uVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f34119b = cVar;
        this.f34120c = zVar;
        this.f34121d = uVar;
        this.f34122e = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r(this.f34119b, this.f34120c, this.f34121d, this.f34122e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Void> continuation) {
        return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f34118a;
        androidx.work.c cVar = this.f34119b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Zf.q<M5.k> foregroundInfoAsync = cVar.getForegroundInfoAsync();
            kotlin.jvm.internal.l.f(foregroundInfoAsync, "getForegroundInfoAsync(...)");
            this.f34118a = 1;
            obj = p0.a(foregroundInfoAsync, cVar, this);
            if (obj != aVar) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        M5.k kVar = (M5.k) obj;
        z zVar = this.f34120c;
        if (kVar == null) {
            throw new IllegalStateException(B.a(new StringBuilder("Worker was marked important ("), zVar.f22171c, ") but did not provide ForegroundInfo"));
        }
        int i11 = s.f34123a;
        M5.r.a().getClass();
        T1.c.d dVarA = this.f34121d.a(this.f34122e, cVar.getId(), kVar);
        this.f34118a = 2;
        Object objB = V.b(dVarA, this);
        return objB == aVar ? aVar : objB;
    }
}
