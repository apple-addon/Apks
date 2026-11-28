package androidx.room;

import ai.C8531h;
import ai.C8541r;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p082Dg.C0865i;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p899ue.C23512a;

/* JADX INFO: renamed from: androidx.room.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.isItemSelected, C13449BR.isItemSelected, C13449BR.isLoading}, m24906m = "invokeSuspend")
public final class C9468K extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Set<? extends String>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f34151a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f34152b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9466I f34153c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int[] f34154d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String[] f34155e;

    /* JADX INFO: renamed from: androidx.room.K$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.isItemSelected}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34156a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9466I f34157b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C9466I c9466i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34157b = c9466i;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f34157b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34156a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f34156a = 1;
                if (this.f34157b.m13821f(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.K$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<int[]> f34158a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4866h<Set<String>> f34159b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String[] f34160c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int[] f34161d;

        /* JADX INFO: renamed from: androidx.room.K$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.isPageHeader, C13449BR.isSeeAllInvisible}, m24906m = "emit")
        public static final class a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public b f34162a;

            /* JADX INFO: renamed from: b */
            public int[] f34163b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f34164c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ b<T> f34165d;

            /* JADX INFO: renamed from: e */
            public int f34166e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f34165d = bVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f34164c = obj;
                this.f34166e |= Integer.MIN_VALUE;
                return this.f34165d.emit(null, this);
            }
        }

        public b(C19964F c19964f, InterfaceC4866h interfaceC4866h, String[] strArr, int[] iArr) {
            this.f34158a = c19964f;
            this.f34159b = interfaceC4866h;
            this.f34160c = strArr;
            this.f34161d = iArr;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
        
            if (r6.emit(r15, r0) == r1) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
        
            if (r6.emit(r15, r0) == r1) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0098, code lost:
        
            return r1;
         */
        @Override // p355Qj.InterfaceC4866h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(int[] iArr, Continuation<? super Unit> continuation) {
            a aVar;
            Object obj;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f34166e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f34166e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object obj2 = aVar.f34164c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = aVar.f34166e;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                C19964F<int[]> c19964f = this.f34158a;
                int[] iArr2 = c19964f.f64587a;
                String[] strArr = this.f34160c;
                InterfaceC4866h<Set<String>> interfaceC4866h = this.f34159b;
                if (iArr2 == null) {
                    Set<String> setM14383q0 = C10075n.m14383q0(strArr);
                    aVar.f34162a = this;
                    aVar.f34163b = iArr;
                    aVar.f34166e = 1;
                    obj = iArr;
                } else {
                    ArrayList arrayList = new ArrayList();
                    int length = strArr.length;
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < length) {
                        String str = strArr[i12];
                        int i14 = i13 + 1;
                        int[] iArr3 = c19964f.f64587a;
                        if (iArr3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        int i15 = this.f34161d[i13];
                        if (iArr3[i15] != iArr[i15]) {
                            arrayList.add(str);
                        }
                        i12++;
                        i13 = i14;
                    }
                    obj = iArr;
                    if (!arrayList.isEmpty()) {
                        Set<String> setM14433R0 = C10083v.m14433R0(arrayList);
                        aVar.f34162a = this;
                        aVar.f34163b = iArr;
                        aVar.f34166e = 2;
                        obj = iArr;
                    }
                }
            } else {
                if (i11 != 1 && i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = (T) aVar.f34163b;
                this = aVar.f34162a;
                C8541r.m11034b(obj2);
                obj = obj3;
            }
            this.f34158a.f64587a = (T) obj;
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9468K(C9466I c9466i, int[] iArr, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.f34153c = c9466i;
        this.f34154d = iArr;
        this.f34155e = strArr;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        String[] strArr = this.f34155e;
        C9468K c9468k = new C9468K(this.f34153c, this.f34154d, strArr, continuation);
        c9468k.f34152b = obj;
        return c9468k;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super Set<? extends String>> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C9468K) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (p292Nj.C4101g.m6224f((p625ei.InterfaceC18310e) r11, r6, r10) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r5.m1531f(r6, r10) == r0) goto L27;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        InterfaceC4866h interfaceC4866h2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f34151a;
        int[] iArr = this.f34154d;
        C9466I c9466i = this.f34153c;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4866h2 = (InterfaceC4866h) this.f34152b;
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    interfaceC4866h2 = (InterfaceC4866h) this.f34152b;
                    C8541r.m11034b(obj);
                    interfaceC4866h = interfaceC4866h2;
                    C19964F c19964f = new C19964F();
                    C0865i c0865i = c9466i.f34144i;
                    b bVar = new b(c19964f, interfaceC4866h, this.f34155e, iArr);
                    this.f34152b = null;
                    this.f34151a = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                throw new C8531h();
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f34152b;
            if (c9466i.f34143h.m13854a(iArr)) {
                AbstractC9504w abstractC9504w = c9466i.f34136a;
                this.f34152b = interfaceC4866h;
                this.f34151a = 1;
                InterfaceC18310e interfaceC18310eM29828h = C23512a.m29828h(abstractC9504w, false, this);
                if (interfaceC18310eM29828h != enumC18475a) {
                    interfaceC4866h2 = interfaceC4866h;
                    obj = interfaceC18310eM29828h;
                }
            } else {
                C19964F c19964f2 = new C19964F();
                C0865i c0865i2 = c9466i.f34144i;
                b bVar2 = new b(c19964f2, interfaceC4866h, this.f34155e, iArr);
                this.f34152b = null;
                this.f34151a = 3;
            }
            return enumC18475a;
            a aVar = new a(c9466i, null);
            this.f34152b = interfaceC4866h2;
            this.f34151a = 2;
        } catch (Throwable th2) {
            c9466i.f34143h.m13855b(iArr);
            throw th2;
        }
    }
}
