package Qj;

import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.measurement.C4625j2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1846v implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f16220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16221b;

    /* JADX INFO: renamed from: Qj.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {110, BR.downloaded, 124}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16223b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f16225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InterfaceC1833h f16226e;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16222a = obj;
            this.f16223b |= Integer.MIN_VALUE;
            return C1846v.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1846v(InterfaceC1832g interfaceC1832g, p308oi.q qVar) {
        this.f16220a = interfaceC1832g;
        this.f16221b = (p150gi.i) qVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v5, types: [gi.i, oi.q] */
    /* JADX WARN: Type inference failed for: r9v3, types: [gi.i, oi.q] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        Rj.w wVar;
        Rj.w wVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16223b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16223b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f16222a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16223b;
        try {
            try {
                if (i11 == 0) {
                    p020ai.r.b(obj);
                    InterfaceC1832g interfaceC1832g = this.f16220a;
                    aVar.f16225d = this;
                    aVar.f16226e = interfaceC1833h;
                    aVar.f16223b = 1;
                    if (interfaceC1832g.collect(interfaceC1833h, aVar) != aVar2) {
                    }
                    return aVar2;
                }
                if (i11 != 1) {
                    if (i11 == 2) {
                        Throwable th2 = (Throwable) aVar.f16225d;
                        p020ai.r.b(obj);
                        throw th2;
                    }
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wVar2 = (Rj.w) aVar.f16225d;
                    try {
                        p020ai.r.b(obj);
                        wVar2.releaseIntercepted();
                        return Unit.f62964a;
                    } catch (Throwable th3) {
                        th = th3;
                        wVar2.releaseIntercepted();
                        throw th;
                    }
                }
                interfaceC1833h = aVar.f16226e;
                this = (C1846v) aVar.f16225d;
                p020ai.r.b(obj);
                ?? r10 = this.f16221b;
                aVar.f16225d = wVar;
                aVar.f16226e = null;
                aVar.f16223b = 3;
                if (r10.invoke(wVar, null, aVar) != aVar2) {
                    wVar2 = wVar;
                    wVar2.releaseIntercepted();
                    return Unit.f62964a;
                }
            } catch (Throwable th4) {
                th = th4;
                wVar2 = wVar;
                wVar2.releaseIntercepted();
                throw th;
            }
            wVar = new Rj.w(interfaceC1833h, aVar.getContext());
        } catch (Throwable th5) {
            C1846v c1846v = this;
            E0 e10 = new E0(th5);
            ?? r11 = c1846v.f16221b;
            aVar.f16225d = th5;
            aVar.f16226e = null;
            aVar.f16223b = 2;
            if (C4625j2.c(e10, r11, th5, aVar) != aVar2) {
                throw th5;
            }
        }
        return aVar2;
    }
}
