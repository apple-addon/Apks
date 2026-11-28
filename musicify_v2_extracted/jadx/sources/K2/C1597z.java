package K2;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {BR.secondarySubTitle, BR.secondarySubtitle}, m = "invokeSuspend")
public final class C1597z extends p150gi.i implements p308oi.p<Boolean, Continuation<? super C1576d<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f10135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10137e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1597z(C1585m<Object> c1585m, int i10, Continuation<? super C1597z> continuation) {
        super(2, continuation);
        this.f10136d = c1585m;
        this.f10137e = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1597z c1597z = new C1597z(this.f10136d, this.f10137e, continuation);
        c1597z.f10135c = ((Boolean) obj).booleanValue();
        return c1597z;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super C1576d<Object>> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C1597z) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        int iIntValue;
        Object obj2;
        int iHashCode;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f10134b;
        C1585m<Object> c1585m = this.f10136d;
        if (i10 == 0) {
            p020ai.r.b(obj);
            z10 = this.f10135c;
            this.f10135c = z10;
            this.f10134b = 1;
            obj = c1585m.i(this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            z10 = this.f10135c;
            p020ai.r.b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f10133a;
            p020ai.r.b(obj);
        }
        iIntValue = ((Number) obj).intValue();
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C1576d(iHashCode, iIntValue, obj2);
        if (z10) {
            Y yG = c1585m.g();
            this.f10133a = obj;
            this.f10134b = 2;
            Integer version = yG.getVersion();
            if (version != aVar) {
                Object obj3 = obj;
                obj = version;
                obj2 = obj3;
                iIntValue = ((Number) obj).intValue();
            }
            return aVar;
        }
        Object obj4 = obj;
        iIntValue = this.f10137e;
        obj2 = obj4;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C1576d(iHashCode, iIntValue, obj2);
    }
}
