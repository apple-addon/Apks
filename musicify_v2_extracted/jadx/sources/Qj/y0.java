package Qj;

import Nj.C1709l;
import Nj.InterfaceC1721r0;
import Rj.AbstractC2044b;
import com.apple.android.music.playback.BR;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y0<T> extends AbstractC2044b<A0> implements j0<T>, InterfaceC1832g, Rj.r<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16262f = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16263e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {389, 401, BR.softKeyboardHeight}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public y0 f16264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public InterfaceC1833h f16265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A0 f16266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public InterfaceC1721r0 f16267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f16268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f16269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ y0<T> f16270g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f16271h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y0<T> y0Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f16270g = y0Var;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16269f = obj;
            this.f16271h |= Integer.MIN_VALUE;
            return this.f16270g.collect(null, this);
        }
    }

    public y0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // Qj.i0
    public final boolean a(T t9) {
        setValue(t9);
        return true;
    }

    @Override // Rj.r
    public final InterfaceC1832g<T> c(p108ei.e eVar, int i10, Pj.a aVar) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != Pj.a.DROP_OLDEST) ? q0.d(this, eVar, i10, aVar) : this;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:35:0x0093, B:37:0x009b, B:40:0x00a2, B:41:0x00a6, B:43:0x00a9, B:54:0x00ce, B:57:0x00de, B:58:0x00f8, B:64:0x010a, B:67:0x0113, B:61:0x00ff, B:63:0x0105, B:45:0x00af, B:49:0x00b6, B:24:0x005a, B:34:0x0084, B:29:0x006d, B:31:0x0071), top: B:73:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:0: B:58:0x00f8->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [Qj.A0] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [Rj.d] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [Qj.A0] */
    /* JADX WARN: Type inference failed for: r2v7, types: [Qj.A0] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [Qj.h] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [Qj.h] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6, types: [Qj.h] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00dd -> B:35:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r14, kotlin.coroutines.Continuation<?> r15) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.y0.collect(Qj.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Qj.j0
    public final boolean compareAndSet(T t9, T t10) {
        Uj.y yVar = Rj.u.f18532a;
        if (t9 == null) {
            t9 = (T) yVar;
        }
        if (t10 == null) {
            t10 = (T) yVar;
        }
        return j(t9, t10);
    }

    @Override // Qj.n0
    public final List<T> d() {
        return Bd.c.l(getValue());
    }

    @Override // Qj.i0, Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        setValue(t9);
        return Unit.f62964a;
    }

    @Override // Rj.AbstractC2044b
    public final Rj.d f() {
        return new A0();
    }

    @Override // Rj.AbstractC2044b
    public final Rj.d[] g() {
        return new A0[2];
    }

    @Override // Qj.j0, Qj.x0
    public final T getValue() {
        Uj.y yVar = Rj.u.f18532a;
        T t9 = (T) f16262f.get(this);
        if (t9 == yVar) {
            return null;
        }
        return t9;
    }

    @Override // Qj.i0
    public final void h() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    public final boolean j(Object obj, Object obj2) {
        int i10;
        Object obj3;
        Uj.y yVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16262f;
            Object obj4 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.l.c(obj4, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.l.c(obj4, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.f16263e;
            if ((i11 & 1) != 0) {
                this.f16263e = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f16263e = i12;
            Object obj5 = this.f18462a;
            Unit unit = Unit.f62964a;
            while (true) {
                A0[] a0Arr = (A0[]) obj5;
                if (a0Arr != null) {
                    for (A0 a10 : a0Arr) {
                        if (a10 != null) {
                            AtomicReference<Object> atomicReference = a10.f15920a;
                            while (true) {
                                Object obj6 = atomicReference.get();
                                if (obj6 == null || obj6 == (yVar = z0.f16280b)) {
                                    break;
                                }
                                Uj.y yVar2 = z0.f16279a;
                                if (obj6 != yVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj6, yVar2)) {
                                            ((C1709l) obj6).resumeWith(Unit.f62964a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj6);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj6, yVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj6);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f16263e;
                    if (i10 == i12) {
                        this.f16263e = i12 + 1;
                        return true;
                    }
                    obj3 = this.f18462a;
                    Unit unit2 = Unit.f62964a;
                }
                obj5 = obj3;
                i12 = i10;
            }
        }
    }

    @Override // Qj.j0
    public final void setValue(T t9) {
        if (t9 == null) {
            t9 = (T) Rj.u.f18532a;
        }
        j(null, t9);
    }
}
