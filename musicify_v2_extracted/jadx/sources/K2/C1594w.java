package K2;

import com.apple.android.music.playback.BR;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {BR.navTabsHeight, BR.negativeOptionDrawable}, m = "invokeSuspend")
public final class C1594w extends p150gi.i implements p308oi.l<Continuation<? super Pair<? extends k0<Object>, ? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f10116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10118c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1594w(C1585m<Object> c1585m, Continuation<? super C1594w> continuation) {
        super(1, continuation);
        this.f10118c = c1585m;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C1594w(this.f10118c, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Pair<? extends k0<Object>, ? extends Boolean>> continuation) {
        return ((C1594w) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        k0 a0Var;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f10117b;
        C1585m<Object> c1585m = this.f10118c;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f10117b = 1;
                obj = C1585m.f(c1585m, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = this.f10116a;
                    p020ai.r.b(obj);
                    a0Var = new a0(((Number) obj).intValue(), th2);
                    return new Pair(a0Var, Boolean.TRUE);
                }
                p020ai.r.b(obj);
            }
            a0Var = (k0) obj;
        } catch (Throwable th3) {
            Y yG = c1585m.g();
            this.f10116a = th3;
            this.f10117b = 2;
            Integer version = yG.getVersion();
            if (version != aVar) {
                obj = version;
                th2 = th3;
            }
            return aVar;
        }
        return new Pair(a0Var, Boolean.TRUE);
    }
}
