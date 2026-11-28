package p215K2;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", m24904f = "DataStoreImpl.kt", m24905l = {134, 135}, m24906m = "invokeSuspend")
public final class C3146t extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f10215a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3133m<Object> f10216b;

    /* JADX INFO: renamed from: K2.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3133m<T> f10217a;

        public a(C3133m<T> c3133m) {
            this.f10217a = c3133m;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C3133m<T> c3133m = this.f10217a;
            if (c3133m.f10166h.m4900a() instanceof C3105W) {
                return Unit.f64582a;
            }
            Object objM4924e = C3133m.m4924e(c3133m, true, continuation);
            return objM4924e == EnumC18475a.COROUTINE_SUSPENDED ? objM4924e : Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3146t(C3133m<Object> c3133m, Continuation<? super C3146t> continuation) {
        super(2, continuation);
        this.f10216b = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3146t(this.f10216b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3146t) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r6.collect(r1, r5) == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10215a;
        C3133m<Object> c3133m = this.f10216b;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        this.f10215a = 1;
        Object objM6278O = ((C4125s) c3133m.f10167i.f472b).m6278O(this);
        if (objM6278O != enumC18475a) {
            objM6278O = Unit.f64582a;
        }
        if (objM6278O != enumC18475a) {
        }
        return enumC18475a;
        InterfaceC4864g interfaceC4864gM16677g = C12947Q0.m16677g(c3133m.m4926g().mo4910b(), -1);
        a aVar = new a(c3133m);
        this.f10215a = 2;
    }
}
