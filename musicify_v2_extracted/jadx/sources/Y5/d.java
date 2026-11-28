package Y5;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.y0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC1832g<p198j6.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f26741a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f26742a;

        /* JADX INFO: renamed from: Y5.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2", f = "AsyncImagePainter.kt", l = {BR.isFirst}, m = "emit")
        public static final class C0293a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f26743a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f26744b;

            public C0293a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f26743a = obj;
                this.f26744b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h) {
            this.f26742a = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            C0293a c0293a;
            p198j6.g gVar;
            if (continuation instanceof C0293a) {
                c0293a = (C0293a) continuation;
                int i10 = c0293a.f26744b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0293a.f26744b = i10 - Integer.MIN_VALUE;
                } else {
                    c0293a = new C0293a(continuation);
                }
            } else {
                c0293a = new C0293a(continuation);
            }
            Object obj2 = c0293a.f26743a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0293a.f26744b;
            if (i11 == 0) {
                p020ai.r.b(obj2);
                long j10 = ((U0.f) obj).f21757a;
                if (j10 == 9205357640488583168L) {
                    gVar = p198j6.g.f60224c;
                } else {
                    p198j6.d dVar = w.f26788b;
                    if (U0.f.d(j10) < 0.5d || U0.f.b(j10) < 0.5d) {
                        gVar = null;
                    } else {
                        float fD = U0.f.d(j10);
                        p198j6.a c0719a = (Float.isInfinite(fD) || Float.isNaN(fD)) ? j6.a.b.f60220a : new p198j6.a.C0719a(p347qi.a.b(U0.f.d(j10)));
                        float fB = U0.f.b(j10);
                        gVar = new p198j6.g(c0719a, (Float.isInfinite(fB) || Float.isNaN(fB)) ? j6.a.b.f60220a : new p198j6.a.C0719a(p347qi.a.b(U0.f.b(j10))));
                    }
                }
                if (gVar != null) {
                    c0293a.f26744b = 1;
                    if (this.f26742a.emit(gVar, c0293a) == aVar) {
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

    public d(y0 y0Var) {
        this.f26741a = y0Var;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super p198j6.g> interfaceC1833h, Continuation continuation) throws Throwable {
        Object objCollect = this.f26741a.collect(new a(interfaceC1833h), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
