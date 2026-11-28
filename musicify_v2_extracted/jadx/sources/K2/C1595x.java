package K2;

import com.apple.android.music.playback.BR;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {BR.nrPlayShareParticipants, BR.numberSongs}, m = "invokeSuspend")
public final class C1595x extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Pair<? extends k0<Object>, ? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f10119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f10121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10123e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1595x(C1585m<Object> c1585m, int i10, Continuation<? super C1595x> continuation) {
        super(2, continuation);
        this.f10122d = c1585m;
        this.f10123e = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1595x c1595x = new C1595x(this.f10122d, this.f10123e, continuation);
        c1595x.f10121c = ((Boolean) obj).booleanValue();
        return c1595x;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Pair<? extends k0<Object>, ? extends Boolean>> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C1595x) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Throwable th2;
        boolean z10;
        k0 a0Var;
        ?? r10;
        ?? r11;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        ?? r12 = this.f10120b;
        C1585m<Object> c1585m = this.f10122d;
        try {
            if (r12 == 0) {
                p020ai.r.b(obj);
                boolean z11 = this.f10121c;
                this.f10121c = z11;
                this.f10120b = 1;
                obj = C1585m.f(c1585m, z11, this);
                r12 = z11;
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (r12 != 1) {
                    if (r12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = this.f10121c;
                    th2 = this.f10119a;
                    p020ai.r.b(obj);
                    iIntValue = ((Number) obj).intValue();
                    r11 = z10;
                    a0Var = new a0(iIntValue, th2);
                    r10 = r11;
                    return new Pair(a0Var, Boolean.valueOf((boolean) r10));
                }
                boolean z12 = this.f10121c;
                p020ai.r.b(obj);
                r12 = z12;
            }
            a0Var = (k0) obj;
            r10 = r12;
        } catch (Throwable th3) {
            if (r12 != 0) {
                Y yG = c1585m.g();
                this.f10119a = th3;
                this.f10121c = r12;
                this.f10120b = 2;
                Integer version = yG.getVersion();
                if (version != aVar) {
                    obj = version;
                    th2 = th3;
                    z10 = r12 == true ? 1 : 0;
                }
                return aVar;
            }
            iIntValue = this.f10123e;
            th2 = th3;
            r11 = r12;
        }
        return new Pair(a0Var, Boolean.valueOf((boolean) r10));
    }
}
