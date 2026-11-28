package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.secondarySubTitle, C13449BR.secondarySubtitle}, m24906m = "invokeSuspend")
public final class C3152z extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super C3115d<Object>>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f10246a;

    /* JADX INFO: renamed from: b */
    public int f10247b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ boolean f10248c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3133m<Object> f10249d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f10250e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3152z(C3133m<Object> c3133m, int i10, Continuation<? super C3152z> continuation) {
        super(2, continuation);
        this.f10249d = c3133m;
        this.f10250e = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3152z c3152z = new C3152z(this.f10249d, this.f10250e, continuation);
        c3152z.f10248c = ((Boolean) obj).booleanValue();
        return c3152z;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Boolean bool, Continuation<? super C3115d<Object>> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C3152z) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        int iIntValue;
        Object obj2;
        int iHashCode;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10247b;
        C3133m<Object> c3133m = this.f10249d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            z10 = this.f10248c;
            this.f10248c = z10;
            this.f10247b = 1;
            obj = c3133m.m4928i(this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            z10 = this.f10248c;
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f10246a;
            C8541r.m11034b(obj);
        }
        iIntValue = ((Number) obj).intValue();
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C3115d(iHashCode, iIntValue, obj2);
        if (z10) {
            InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
            this.f10246a = obj;
            this.f10247b = 2;
            Integer version = interfaceC3107YM4926g.getVersion();
            if (version != enumC18475a) {
                Object obj3 = obj;
                obj = version;
                obj2 = obj3;
                iIntValue = ((Number) obj).intValue();
            }
            return enumC18475a;
        }
        Object obj4 = obj;
        iIntValue = this.f10250e;
        obj2 = obj4;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C3115d(iHashCode, iIntValue, obj2);
    }
}
