package p243lb;

import com.apple.android.music.storeapi.model.Bag;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p203jb.j;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.api.StoreApi$getBagNoThrow$2", f = "StoreApi.kt", l = {143}, m = "invokeSuspend")
public final class d extends i implements l<Continuation<? super Bag>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f64319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a f64320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j.a f64321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, b.a aVar, j.a aVar2, Continuation<? super d> continuation) {
        super(1, continuation);
        this.f64319b = bVar;
        this.f64320c = aVar;
        this.f64321d = aVar2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new d(this.f64319b, this.f64320c, this.f64321d, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Bag> continuation) {
        return ((d) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f64318a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        this.f64318a = 1;
        Object objA = this.f64319b.f64294a.a(this.f64320c, this.f64321d, this);
        return objA == aVar ? aVar : objA;
    }
}
