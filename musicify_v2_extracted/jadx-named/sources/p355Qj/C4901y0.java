package p355Qj;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p292Nj.C4111l;
import p292Nj.InterfaceC4124r0;
import p334Pj.EnumC4675a;
import p376Rj.AbstractC5487b;
import p376Rj.AbstractC5489d;
import p376Rj.C5506u;
import p376Rj.InterfaceC5503r;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Qj.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4901y0<T> extends AbstractC5487b<C4823A0> implements InterfaceC4871j0<T>, InterfaceC4864g, InterfaceC5503r<T> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16462f = AtomicReferenceFieldUpdater.newUpdater(C4901y0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e */
    public int f16463e;

    /* JADX INFO: renamed from: Qj.y0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.StateFlowImpl", m24904f = "StateFlow.kt", m24905l = {389, 401, C13449BR.softKeyboardHeight}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C4901y0 f16464a;

        /* JADX INFO: renamed from: b */
        public InterfaceC4866h f16465b;

        /* JADX INFO: renamed from: c */
        public C4823A0 f16466c;

        /* JADX INFO: renamed from: d */
        public InterfaceC4124r0 f16467d;

        /* JADX INFO: renamed from: e */
        public Object f16468e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ Object f16469f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C4901y0<T> f16470g;

        /* JADX INFO: renamed from: h */
        public int f16471h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4901y0<T> c4901y0, Continuation<? super a> continuation) {
            super(continuation);
            this.f16470g = c4901y0;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16469f = obj;
            this.f16471h |= Integer.MIN_VALUE;
            return this.f16470g.collect(null, this);
        }
    }

    public C4901y0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // p355Qj.InterfaceC4869i0
    /* JADX INFO: renamed from: a */
    public final boolean mo7104a(T t9) {
        setValue(t9);
        return true;
    }

    @Override // p376Rj.InterfaceC5503r
    /* JADX INFO: renamed from: c */
    public final InterfaceC4864g<T> mo7108c(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || enumC4675a != EnumC4675a.DROP_OLDEST) ? C4885q0.m7127d(this, interfaceC18310e, i10, enumC4675a) : this;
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
    @Override // p355Qj.InterfaceC4864g
    public final java.lang.Object collect(p355Qj.InterfaceC4866h<? super T> r14, kotlin.coroutines.Continuation<?> r15) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p355Qj.C4901y0.collect(Qj.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p355Qj.InterfaceC4871j0
    public final boolean compareAndSet(T t9, T t10) {
        C6898y c6898y = C5506u.f18773a;
        if (t9 == null) {
            t9 = (T) c6898y;
        }
        if (t10 == null) {
            t10 = (T) c6898y;
        }
        return m7131j(t9, t10);
    }

    @Override // p355Qj.InterfaceC4879n0
    /* JADX INFO: renamed from: d */
    public final List<T> mo7097d() {
        return C0354c.m568l(getValue());
    }

    @Override // p355Qj.InterfaceC4869i0, p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        setValue(t9);
        return Unit.f64582a;
    }

    @Override // p376Rj.AbstractC5487b
    /* JADX INFO: renamed from: f */
    public final AbstractC5489d mo7110f() {
        return new C4823A0();
    }

    @Override // p376Rj.AbstractC5487b
    /* JADX INFO: renamed from: g */
    public final AbstractC5489d[] mo7111g() {
        return new C4823A0[2];
    }

    @Override // p355Qj.InterfaceC4871j0, p355Qj.InterfaceC4899x0
    public final T getValue() {
        C6898y c6898y = C5506u.f18773a;
        T t9 = (T) f16462f.get(this);
        if (t9 == c6898y) {
            return null;
        }
        return t9;
    }

    @Override // p355Qj.InterfaceC4869i0
    /* JADX INFO: renamed from: h */
    public final void mo7106h() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7131j(Object obj, Object obj2) {
        int i10;
        Object obj3;
        C6898y c6898y;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16462f;
            Object obj4 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !C19981l.m26521c(obj4, obj)) {
                return false;
            }
            if (C19981l.m26521c(obj4, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.f16463e;
            if ((i11 & 1) != 0) {
                this.f16463e = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f16463e = i12;
            Object obj5 = this.f18703a;
            Unit unit = Unit.f64582a;
            while (true) {
                C4823A0[] c4823a0Arr = (C4823A0[]) obj5;
                if (c4823a0Arr != null) {
                    for (C4823A0 c4823a0 : c4823a0Arr) {
                        if (c4823a0 != null) {
                            AtomicReference<Object> atomicReference = c4823a0.f16119a;
                            while (true) {
                                Object obj6 = atomicReference.get();
                                if (obj6 == null || obj6 == (c6898y = C4903z0.f16480b)) {
                                    break;
                                }
                                C6898y c6898y2 = C4903z0.f16479a;
                                if (obj6 != c6898y2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj6, c6898y2)) {
                                            ((C4111l) obj6).resumeWith(Unit.f64582a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj6);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj6, c6898y)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj6);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f16463e;
                    if (i10 == i12) {
                        this.f16463e = i12 + 1;
                        return true;
                    }
                    obj3 = this.f18703a;
                    Unit unit2 = Unit.f64582a;
                }
                obj5 = obj3;
                i12 = i10;
            }
        }
    }

    @Override // p355Qj.InterfaceC4871j0
    public final void setValue(T t9) {
        if (t9 == null) {
            t9 = (T) C5506u.f18773a;
        }
        m7131j(null, t9);
    }
}
