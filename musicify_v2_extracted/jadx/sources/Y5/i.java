package Y5;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.y0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC1832g<p198j6.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f26753a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f26754a;

        /* JADX INFO: renamed from: Y5.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "coil.compose.ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2", f = "ConstraintsSizeResolver.kt", l = {BR.isFirst}, m = "emit")
        public static final class C0294a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f26755a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f26756b;

            public C0294a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f26755a = obj;
                this.f26756b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h) {
            this.f26754a = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            C0294a c0294a;
            p198j6.g gVar;
            if (continuation instanceof C0294a) {
                c0294a = (C0294a) continuation;
                int i10 = c0294a.f26756b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0294a.f26756b = i10 - Integer.MIN_VALUE;
                } else {
                    c0294a = new C0294a(continuation);
                }
            } else {
                c0294a = new C0294a(continuation);
            }
            Object obj2 = c0294a.f26755a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0294a.f26756b;
            if (i11 == 0) {
                p020ai.r.b(obj2);
                long j10 = ((O1.a) obj).f14391a;
                p198j6.d dVar = w.f26788b;
                int i12 = (int) (3 & j10);
                int i13 = (((i12 & 2) >> 1) * 3) + ((i12 & 1) << 1);
                if (((((int) (j10 >> 33)) & ((1 << (i13 + 13)) - 1)) - 1 == 0) || ((((1 << (18 - i13)) - 1) & ((int) (j10 >> (i13 + 46)))) - 1 == 0)) {
                    gVar = null;
                } else {
                    gVar = new p198j6.g(O1.a.d(j10) ? new p198j6.a.C0719a(O1.a.h(j10)) : j6.a.b.f60220a, O1.a.c(j10) ? new p198j6.a.C0719a(O1.a.g(j10)) : j6.a.b.f60220a);
                }
                if (gVar != null) {
                    c0294a.f26756b = 1;
                    if (this.f26754a.emit(gVar, c0294a) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj2);
            }
            return Unit.f62964a;
        }
    }

    public i(y0 y0Var) {
        this.f26753a = y0Var;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super p198j6.g> interfaceC1833h, Continuation continuation) throws Throwable {
        Object objCollect = this.f26753a.collect(new a(interfaceC1833h), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
