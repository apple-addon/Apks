package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", m24904f = "DataStoreImpl.kt", m24905l = {330, 331, 337}, m24906m = "invokeSuspend")
public final class C3087D extends AbstractC18781i implements InterfaceC21233l<Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f10012a;

    /* JADX INFO: renamed from: b */
    public int f10013b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3133m<Object> f10014c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC18310e f10015d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21237p<Object, Continuation<Object>, Object> f10016e;

    /* JADX INFO: renamed from: K2.D$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", m24904f = "DataStoreImpl.kt", m24905l = {331}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a */
        public int f10017a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21237p<Object, Continuation<Object>, Object> f10018b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3115d<Object> f10019c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21237p<Object, ? super Continuation<Object>, ? extends Object> interfaceC21237p, C3115d<Object> c3115d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10018b = interfaceC21237p;
            this.f10019c = c3115d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f10018b, this.f10019c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f10017a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            Object obj2 = this.f10019c.f10092b;
            this.f10017a = 1;
            Object objInvoke = this.f10018b.invoke(obj2, this);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3087D(C3133m<Object> c3133m, InterfaceC18310e interfaceC18310e, InterfaceC21237p<Object, ? super Continuation<Object>, ? extends Object> interfaceC21237p, Continuation<? super C3087D> continuation) {
        super(1, continuation);
        this.f10014c = c3133m;
        this.f10015d = interfaceC18310e;
        this.f10016e = interfaceC21237p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C3087D(this.f10014c, this.f10015d, this.f10016e, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<Object> continuation) {
        return ((C3087D) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C3115d c3115d;
        T t9;
        int iHashCode;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10013b;
        C3133m<Object> c3133m = this.f10014c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f10013b = 1;
            obj = C3133m.m4925f(c3133m, true, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.f10012a;
                C8541r.m11034b(obj);
                return obj2;
            }
            c3115d = (C3115d) this.f10012a;
            C8541r.m11034b(obj);
        }
        t9 = c3115d.f10092b;
        if (t9 != 0) {
            iHashCode = t9.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode == c3115d.f10093c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
        if (!C19981l.m26521c(c3115d.f10092b, obj)) {
            this.f10012a = obj;
            this.f10013b = 3;
            if (c3133m.m4929j(obj, true, this) == enumC18475a) {
                return enumC18475a;
            }
        }
        return obj;
        c3115d = (C3115d) obj;
        a aVar = new a(this.f10016e, c3115d, null);
        this.f10012a = c3115d;
        this.f10013b = 2;
        obj = C4101g.m6224f(this.f10015d, aVar, this);
        if (obj != enumC18475a) {
            t9 = c3115d.f10092b;
            if (t9 != 0) {
                iHashCode = t9.hashCode();
            } else {
                iHashCode = 0;
            }
            if (iHashCode == c3115d.f10093c) {
                throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
            }
            if (!C19981l.m26521c(c3115d.f10092b, obj)) {
                this.f10012a = obj;
                this.f10013b = 3;
                if (c3133m.m4929j(obj, true, this) == enumC18475a) {
                }
            }
            return obj;
        }
        return enumC18475a;
    }
}
