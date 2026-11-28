package p243lb;

import com.apple.android.music.storeapi.model.ErrorCode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.api.StoreApi$signIn$errorCode$1", f = "StoreApi.kt", l = {200}, m = "invokeSuspend")
public final class f extends i implements l<Continuation<? super ErrorCode>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f64328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f64329c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b bVar, boolean z10, Continuation continuation) {
        super(1, continuation);
        this.f64328b = bVar;
        this.f64329c = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new f(this.f64328b, this.f64329c, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super ErrorCode> continuation) {
        return ((f) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f64327a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        p203jb.a aVar2 = this.f64328b.f64295b;
        this.f64327a = 1;
        Object objB = aVar2.b(this.f64329c, this);
        return objB == aVar ? aVar : objB;
    }
}
