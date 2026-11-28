package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.tileTitle, C13449BR.useWidePointer, 546, 468}, m24906m = "invokeSuspend")
public final class C3131l extends AbstractC18781i implements InterfaceC21233l<Continuation<? super C3115d<Object>>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f10146a;

    /* JADX INFO: renamed from: b */
    public Serializable f10147b;

    /* JADX INFO: renamed from: c */
    public Object f10148c;

    /* JADX INFO: renamed from: d */
    public Object f10149d;

    /* JADX INFO: renamed from: e */
    public Iterator f10150e;

    /* JADX INFO: renamed from: f */
    public int f10151f;

    /* JADX INFO: renamed from: g */
    public int f10152g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C3133m<Object> f10153h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3133m<Object>.a f10154j;

    /* JADX INFO: renamed from: K2.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC3106X<Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8346a f10155a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19960B f10156b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<Object> f10157c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3133m<Object> f10158d;

        public a(InterfaceC8346a interfaceC8346a, C19960B c19960b, C19964F<Object> c19964f, C3133m<Object> c3133m) {
            this.f10155a = interfaceC8346a;
            this.f10156b = c19960b;
            this.f10157c = c19964f;
            this.f10158d = c3133m;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00b2 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:35:0x00aa, B:37:0x00b2), top: B:52:0x0050 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p215K2.InterfaceC3106X
        /* JADX INFO: renamed from: a */
        public final Object mo4908a(C3123h c3123h, AbstractC18775c abstractC18775c) throws Throwable {
            C3129k c3129k;
            InterfaceC8346a interfaceC8346a;
            C19960B c19960b;
            C19964F<Object> c19964f;
            C3133m<Object> c3133m;
            InterfaceC21237p interfaceC21237p;
            InterfaceC8346a interfaceC8346a2;
            InterfaceC8346a interfaceC8346a3;
            C19964F<Object> c19964f2;
            T t9;
            if (abstractC18775c instanceof C3129k) {
                c3129k = (C3129k) abstractC18775c;
                int i10 = c3129k.f10144h;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c3129k.f10144h = i10 - Integer.MIN_VALUE;
                } else {
                    c3129k = new C3129k(this, abstractC18775c);
                }
            } else {
                c3129k = new C3129k(this, abstractC18775c);
            }
            Object obj = c3129k.f10142f;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c3129k.f10144h;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    c3129k.f10137a = c3123h;
                    interfaceC8346a = this.f10155a;
                    c3129k.f10138b = interfaceC8346a;
                    c19960b = this.f10156b;
                    c3129k.f10139c = c19960b;
                    c19964f = this.f10157c;
                    c3129k.f10140d = c19964f;
                    c3133m = this.f10158d;
                    c3129k.f10141e = c3133m;
                    c3129k.f10144h = 1;
                    interfaceC21237p = c3123h;
                    if (interfaceC8346a.mo10873a(c3129k) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj2 = c3129k.f10139c;
                        c19964f2 = (C19964F) c3129k.f10138b;
                        interfaceC8346a2 = (InterfaceC8346a) c3129k.f10137a;
                        try {
                            C8541r.m11034b(obj);
                            t9 = obj2;
                            c19964f2.f64587a = t9;
                            Object obj3 = c19964f2.f64587a;
                            interfaceC8346a2.mo10874b(null);
                            return obj3;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC8346a2.mo10874b(null);
                            throw th;
                        }
                    }
                    c3133m = (C3133m) c3129k.f10139c;
                    c19964f2 = (C19964F) c3129k.f10138b;
                    interfaceC8346a3 = (InterfaceC8346a) c3129k.f10137a;
                    try {
                        C8541r.m11034b(obj);
                        if (!C19981l.m26521c(obj, c19964f2.f64587a)) {
                            c3129k.f10137a = interfaceC8346a3;
                            c3129k.f10138b = c19964f2;
                            c3129k.f10139c = obj;
                            c3129k.f10144h = 3;
                            if (c3133m.m4929j(obj, false, c3129k) != enumC18475a) {
                                t9 = obj;
                                interfaceC8346a2 = interfaceC8346a3;
                                c19964f2.f64587a = t9;
                            }
                            return enumC18475a;
                        }
                        interfaceC8346a2 = interfaceC8346a3;
                        Object obj4 = c19964f2.f64587a;
                        interfaceC8346a2.mo10874b(null);
                        return obj4;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC8346a2 = interfaceC8346a3;
                        interfaceC8346a2.mo10874b(null);
                        throw th;
                    }
                }
                c3133m = c3129k.f10141e;
                C19964F<Object> c19964f3 = c3129k.f10140d;
                c19960b = (C19960B) c3129k.f10139c;
                InterfaceC8346a interfaceC8346a4 = (InterfaceC8346a) c3129k.f10138b;
                InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) c3129k.f10137a;
                C8541r.m11034b(obj);
                c19964f = c19964f3;
                interfaceC21237p = interfaceC21237p2;
                interfaceC8346a = interfaceC8346a4;
                if (c19960b.f64583a) {
                    throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                }
                Object obj5 = c19964f.f64587a;
                c3129k.f10137a = interfaceC8346a;
                c3129k.f10138b = c19964f;
                c3129k.f10139c = c3133m;
                c3129k.f10140d = null;
                c3129k.f10141e = null;
                c3129k.f10144h = 2;
                Object objInvoke = interfaceC21237p.invoke(obj5, c3129k);
                if (objInvoke != enumC18475a) {
                    interfaceC8346a3 = interfaceC8346a;
                    obj = objInvoke;
                    c19964f2 = c19964f;
                    if (!C19981l.m26521c(obj, c19964f2.f64587a)) {
                        c3129k.f10137a = interfaceC8346a3;
                        c3129k.f10138b = c19964f2;
                        c3129k.f10139c = obj;
                        c3129k.f10144h = 3;
                        if (c3133m.m4929j(obj, false, c3129k) != enumC18475a) {
                            t9 = obj;
                            interfaceC8346a2 = interfaceC8346a3;
                            c19964f2.f64587a = t9;
                        }
                    } else {
                        interfaceC8346a2 = interfaceC8346a3;
                    }
                    Object obj6 = c19964f2.f64587a;
                    interfaceC8346a2.mo10874b(null);
                    return obj6;
                }
                return enumC18475a;
            } catch (Throwable th4) {
                th = th4;
                interfaceC8346a2 = interfaceC8346a;
                interfaceC8346a2.mo10874b(null);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3131l(C3133m<Object> c3133m, C3133m<Object>.a aVar, Continuation<? super C3131l> continuation) {
        super(1, continuation);
        this.f10153h = c3133m;
        this.f10154j = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C3131l(this.f10153h, this.f10154j, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super C3115d<Object>> continuation) {
        return ((C3131l) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x00a0->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws C3111b {
        InterfaceC8346a interfaceC8346aM10877a;
        C19960B c19960b;
        C19964F c19964f;
        C19964F c19964f2;
        InterfaceC8346a interfaceC8346a;
        Iterator it;
        InterfaceC8346a interfaceC8346a2;
        C19960B c19960b2;
        C19964F c19964f3;
        a aVar;
        C19964F c19964f4;
        C19960B c19960b3;
        InterfaceC21237p interfaceC21237p;
        Object obj2;
        int iHashCode;
        Integer version;
        Object obj3;
        int i10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f10152g;
        C3133m<Object>.a aVar2 = this.f10154j;
        C3133m<Object> c3133m = this.f10153h;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            interfaceC8346aM10877a = C8349d.m10877a();
            c19960b = new C19960B();
            c19964f = new C19964F();
            this.f10146a = interfaceC8346aM10877a;
            this.f10147b = c19960b;
            this.f10148c = c19964f;
            this.f10149d = c19964f;
            this.f10152g = 1;
            obj = C3133m.m4925f(c3133m, true, this);
            if (obj != enumC18475a) {
                c19964f2 = c19964f;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            c19964f = (C19964F) this.f10149d;
            c19964f2 = (C19964F) this.f10148c;
            c19960b = (C19960B) this.f10147b;
            interfaceC8346aM10877a = (InterfaceC8346a) this.f10146a;
            C8541r.m11034b(obj);
        } else {
            if (i11 == 2) {
                it = this.f10150e;
                aVar = (a) this.f10149d;
                c19964f3 = (C19964F) this.f10148c;
                c19960b2 = (C19960B) this.f10147b;
                interfaceC8346a2 = (InterfaceC8346a) this.f10146a;
                C8541r.m11034b(obj);
                while (it.hasNext()) {
                    interfaceC21237p = (InterfaceC21237p) it.next();
                    this.f10146a = interfaceC8346a2;
                    this.f10147b = c19960b2;
                    this.f10148c = c19964f3;
                    this.f10149d = aVar;
                    this.f10150e = it;
                    this.f10152g = 2;
                    if (interfaceC21237p.invoke(aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
                c19964f2 = c19964f3;
                c19960b = c19960b2;
                interfaceC8346a = interfaceC8346a2;
                aVar2.f10171c = null;
                this.f10146a = c19960b;
                this.f10147b = c19964f2;
                this.f10148c = interfaceC8346a;
                this.f10149d = null;
                this.f10150e = null;
                this.f10152g = 3;
                if (interfaceC8346a.mo10873a(this) != enumC18475a) {
                    c19964f4 = c19964f2;
                    c19960b3 = c19960b;
                    c19960b3.f64583a = true;
                    Unit unit = Unit.f64582a;
                    interfaceC8346a.mo10874b(null);
                    obj2 = c19964f4.f64587a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
                    this.f10146a = obj2;
                    this.f10147b = null;
                    this.f10148c = null;
                    this.f10151f = iHashCode;
                    this.f10152g = 4;
                    version = interfaceC3107YM4926g.getVersion();
                    if (version != enumC18475a) {
                        obj = version;
                        obj3 = obj2;
                        i10 = iHashCode;
                    }
                }
                return enumC18475a;
            }
            if (i11 == 3) {
                interfaceC8346a = (InterfaceC8346a) this.f10148c;
                c19964f4 = (C19964F) this.f10147b;
                c19960b3 = (C19960B) this.f10146a;
                C8541r.m11034b(obj);
                try {
                    c19960b3.f64583a = true;
                    Unit unit2 = Unit.f64582a;
                    interfaceC8346a.mo10874b(null);
                    obj2 = c19964f4.f64587a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC3107Y interfaceC3107YM4926g2 = c3133m.m4926g();
                    this.f10146a = obj2;
                    this.f10147b = null;
                    this.f10148c = null;
                    this.f10151f = iHashCode;
                    this.f10152g = 4;
                    version = interfaceC3107YM4926g2.getVersion();
                    if (version != enumC18475a) {
                        obj = version;
                        obj3 = obj2;
                        i10 = iHashCode;
                    }
                    return enumC18475a;
                } catch (Throwable th2) {
                    interfaceC8346a.mo10874b(null);
                    throw th2;
                }
            }
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.f10151f;
            obj3 = this.f10146a;
            C8541r.m11034b(obj);
        }
        return new C3115d(i10, ((Number) obj).intValue(), obj3);
        c19964f.f64587a = ((C3115d) obj).f10092b;
        a aVar3 = new a(interfaceC8346aM10877a, c19960b, c19964f2, c3133m);
        List<? extends InterfaceC21237p<? super InterfaceC3106X<Object>, ? super Continuation<? super Unit>, ? extends Object>> list = aVar2.f10171c;
        if (list != null) {
            it = list.iterator();
            interfaceC8346a2 = interfaceC8346aM10877a;
            c19960b2 = c19960b;
            c19964f3 = c19964f2;
            aVar = aVar3;
            while (it.hasNext()) {
                interfaceC21237p = (InterfaceC21237p) it.next();
                this.f10146a = interfaceC8346a2;
                this.f10147b = c19960b2;
                this.f10148c = c19964f3;
                this.f10149d = aVar;
                this.f10150e = it;
                this.f10152g = 2;
                if (interfaceC21237p.invoke(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
            c19964f2 = c19964f3;
            c19960b = c19960b2;
            interfaceC8346a = interfaceC8346a2;
        } else {
            interfaceC8346a = interfaceC8346aM10877a;
        }
        aVar2.f10171c = null;
        this.f10146a = c19960b;
        this.f10147b = c19964f2;
        this.f10148c = interfaceC8346a;
        this.f10149d = null;
        this.f10150e = null;
        this.f10152g = 3;
        if (interfaceC8346a.mo10873a(this) != enumC18475a) {
            c19964f4 = c19964f2;
            c19960b3 = c19960b;
            c19960b3.f64583a = true;
            Unit unit3 = Unit.f64582a;
            interfaceC8346a.mo10874b(null);
            obj2 = c19964f4.f64587a;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            InterfaceC3107Y interfaceC3107YM4926g3 = c3133m.m4926g();
            this.f10146a = obj2;
            this.f10147b = null;
            this.f10148c = null;
            this.f10151f = iHashCode;
            this.f10152g = 4;
            version = interfaceC3107YM4926g3.getVersion();
            if (version != enumC18475a) {
                obj = version;
                obj3 = obj2;
                i10 = iHashCode;
                return new C3115d(i10, ((Number) obj).intValue(), obj3);
            }
        }
        return enumC18475a;
    }
}
