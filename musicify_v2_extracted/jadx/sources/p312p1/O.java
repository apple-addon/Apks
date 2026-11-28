package p312p1;

import B0.c;
import E1.E;
import E1.InterfaceInputConnectionC1063w;
import E1.N;
import E1.X;
import Nj.C1709l;
import com.apple.android.music.library3.W;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n;
import p020ai.h;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p291o1.O0;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", f = "AndroidPlatformTextInputSession.android.kt", l = {BR.icon}, m = "invokeSuspend", v = 1)
public final class O extends i implements p<F0, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f67825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P f67826c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F0 f67827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ P f67828b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(F0 f10, P p8) {
            super(1);
            this.f67827a = f10;
            this.f67828b = p8;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            F0 f10 = this.f67827a;
            synchronized (f10.f67794c) {
                try {
                    f10.f67796e = true;
                    c<O0<InterfaceInputConnectionC1063w>> cVar = f10.f67795d;
                    O0<InterfaceInputConnectionC1063w>[] o0Arr = cVar.f755a;
                    int i10 = cVar.f757c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        InterfaceInputConnectionC1063w interfaceInputConnectionC1063w = o0Arr[i11].get();
                        if (interfaceInputConnectionC1063w != null) {
                            interfaceInputConnectionC1063w.a();
                        }
                    }
                    f10.f67795d.o();
                    Unit unit = Unit.f62964a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            N n10 = this.f67828b.f67830b;
            n10.f3076b.set(null);
            n10.f3075a.c();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(P p8, Continuation<? super O> continuation) {
        super(2, continuation);
        this.f67826c = p8;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        O o10 = new O(this.f67826c, continuation);
        o10.f67825b = obj;
        return o10;
    }

    @Override // p308oi.p
    public final Object invoke(F0 f10, Continuation<?> continuation) {
        return ((O) create(f10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f67824a;
        if (i10 == 0) {
            r.b(obj);
            F0 f10 = (F0) this.f67825b;
            this.f67825b = f10;
            P p8 = this.f67826c;
            this.f67824a = 1;
            C1709l c1709l = new C1709l(1, W.c(this));
            c1709l.s();
            N n10 = p8.f67830b;
            E e10 = n10.f3075a;
            e10.a();
            n10.f3076b.set(new X(n10, e10));
            c1709l.u(new a(f10, p8));
            if (c1709l.r() == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
