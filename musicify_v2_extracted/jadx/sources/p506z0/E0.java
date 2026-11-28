package p506z0;

import Nj.C1709l;
import com.apple.android.music.library3.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 implements InterfaceC6983k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC6983k0 f85864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6972g0 f85865b = new C6972g0();

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.runtime.PausableMonotonicFrameClock", f = "PausableMonotonicFrameClock.kt", l = {61, 62}, m = "withFrameNanos", v = 1)
    public static final class a<R> extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f85866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f85867b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85869d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f85867b = obj;
            this.f85869d |= Integer.MIN_VALUE;
            return E0.this.o(null, this);
        }
    }

    public E0(InterfaceC6983k0 interfaceC6983k0) {
        this.f85864a = interfaceC6983k0;
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super ei.e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
        return (E) ei.e.a.C0675a.a(this, bVar);
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> bVar) {
        return ei.e.a.C0675a.b(this, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p506z0.InterfaceC6983k0
    public final <R> Object o(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) throws Throwable {
        a aVar;
        boolean z10;
        Object objR;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f85869d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f85869d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f85867b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f85869d;
        if (i11 == 0) {
            r.b(obj);
            C6972g0 c6972g0 = this.f85865b;
            aVar.f85866a = lVar;
            aVar.f85869d = 1;
            synchronized (c6972g0.f86028a) {
                z10 = c6972g0.f86031d;
            }
            if (z10) {
                objR = Unit.f62964a;
            } else {
                C1709l c1709l = new C1709l(1, W.c(aVar));
                c1709l.s();
                synchronized (c6972g0.f86028a) {
                    c6972g0.f86029b.add(c1709l);
                }
                c1709l.u(new C6969f0(c6972g0, c1709l));
                objR = c1709l.r();
                if (objR != aVar2) {
                    objR = Unit.f62964a;
                }
            }
            if (objR != aVar2) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        lVar = aVar.f85866a;
        r.b(obj);
        InterfaceC6983k0 interfaceC6983k0 = this.f85864a;
        aVar.f85866a = null;
        aVar.f85869d = 2;
        Object objO = interfaceC6983k0.o(lVar, aVar);
        return objO == aVar2 ? aVar2 : objO;
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e eVar) {
        return ei.e.a.C0675a.c(this, eVar);
    }
}
