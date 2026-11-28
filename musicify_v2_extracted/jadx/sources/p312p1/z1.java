package p312p1;

import Nj.C1699g;
import Nj.C1709l;
import Nj.G;
import Nj.I;
import Nj.InterfaceC1705j;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Qj.InterfaceC1833h;
import Qj.x0;
import Uj.C2505d;
import android.view.View;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p020ai.h;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.C6972g0;
import p506z0.E0;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z1 implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2505d f68064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E0 f68065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U0 f68066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F<K0> f68067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f68068e;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68069a;

        static {
            int[] iArr = new int[AbstractC2922u.a.values().length];
            try {
                iArr[AbstractC2922u.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC2922u.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC2922u.a.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC2922u.a.ON_DESTROY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC2922u.a.ON_PAUSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC2922u.a.ON_RESUME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC2922u.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f68069a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", l = {389}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f68070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f68071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F<K0> f68072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ U0 f68073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C f68074e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ z1 f68075f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ View f68076g;

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1", f = "WindowRecomposer.android.kt", l = {BR.showDescription}, m = "invokeSuspend", v = 1)
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f68077a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ x0<Float> f68078b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ K0 f68079c;

            /* JADX INFO: renamed from: p1.z1$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0797a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ K0 f68080a;

                public C0797a(K0 k10) {
                    this.f68080a = k10;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    this.f68080a.f67814a.o(((Number) obj).floatValue());
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(x0<Float> x0Var, K0 k10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f68078b = x0Var;
                this.f68079c = k10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f68078b, this.f68079c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f68077a;
                if (i10 == 0) {
                    r.b(obj);
                    C0797a c0797a = new C0797a(this.f68079c);
                    this.f68077a = 1;
                    if (this.f68078b.collect(c0797a, this) == aVar) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(F<K0> f10, U0 u9, C c10, z1 z1Var, View view, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f68072c = f10;
            this.f68073d = u9;
            this.f68074e = c10;
            this.f68075f = z1Var;
            this.f68076g = view;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f68072c, this.f68073d, this.f68074e, this.f68075f, this.f68076g, continuation);
            bVar.f68071b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0070  */
        /* JADX WARN: Code duplicated, block: B:37:0x0085  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1721r0 interfaceC1721r0;
            J0 j0C;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f68070a;
            C c10 = this.f68074e;
            z1 z1Var = this.f68075f;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1721r0 = (InterfaceC1721r0) this.f68071b;
                try {
                    r.b(obj);
                    if (interfaceC1721r0 != null) {
                        interfaceC1721r0.a(null);
                    }
                    c10.getLifecycle().d(z1Var);
                    return Unit.f62964a;
                } catch (Throwable th2) {
                    th = th2;
                    if (interfaceC1721r0 != null) {
                        interfaceC1721r0.a(null);
                    }
                    c10.getLifecycle().d(z1Var);
                    throw th;
                }
            }
            r.b(obj);
            G g10 = (G) this.f68071b;
            try {
                K0 k10 = this.f68072c.f62969a;
                if (k10 != null) {
                    x0 x0VarA = C1.a(this.f68076g.getContext().getApplicationContext());
                    try {
                        k10.f67814a.o(((Number) x0VarA.getValue()).floatValue());
                        j0C = C1699g.c(g10, null, null, new a(x0VarA, k10, null), 3);
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC1721r0 = null;
                        if (interfaceC1721r0 != null) {
                            interfaceC1721r0.a(null);
                        }
                        c10.getLifecycle().d(z1Var);
                        throw th;
                    }
                } else {
                    j0C = null;
                }
                try {
                    U0 u9 = this.f68073d;
                    this.f68071b = j0C;
                    this.f68070a = 1;
                    if (u9.P(this) == aVar) {
                        return aVar;
                    }
                    interfaceC1721r0 = j0C;
                    if (interfaceC1721r0 != null) {
                        interfaceC1721r0.a(null);
                    }
                    c10.getLifecycle().d(z1Var);
                    return Unit.f62964a;
                } catch (Throwable th4) {
                    J0 j10 = j0C;
                    th = th4;
                    interfaceC1721r0 = j10;
                    if (interfaceC1721r0 != null) {
                        interfaceC1721r0.a(null);
                    }
                    c10.getLifecycle().d(z1Var);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public z1(C2505d c2505d, E0 e10, U0 u9, F f10, View view) {
        this.f68064a = c2505d;
        this.f68065b = e10;
        this.f68066c = u9;
        this.f68067d = f10;
        this.f68068e = view;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        boolean z10;
        InterfaceC1705j<Unit> interfaceC1705jB = null;
        switch (a.f68069a[aVar.ordinal()]) {
            case 1:
                C1699g.c(this.f68064a, null, I.UNDISPATCHED, new b(this.f68067d, this.f68066c, c10, this, this.f68068e, null), 1);
                return;
            case 2:
                E0 e10 = this.f68065b;
                if (e10 != null) {
                    C6972g0 c6972g0 = e10.f85865b;
                    synchronized (c6972g0.f86028a) {
                        try {
                            synchronized (c6972g0.f86028a) {
                                z10 = c6972g0.f86031d;
                            }
                            if (!z10) {
                                ArrayList arrayList = c6972g0.f86029b;
                                c6972g0.f86029b = c6972g0.f86030c;
                                c6972g0.f86030c = arrayList;
                                c6972g0.f86031d = true;
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    ((Continuation) arrayList.get(i10)).resumeWith(Unit.f62964a);
                                }
                                arrayList.clear();
                                Unit unit = Unit.f62964a;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                U0 u9 = this.f68066c;
                synchronized (u9.f85932d) {
                    if (u9.f85948u) {
                        u9.f85948u = false;
                        interfaceC1705jB = u9.B();
                    }
                    break;
                }
                if (interfaceC1705jB != null) {
                    ((C1709l) interfaceC1705jB).resumeWith(Unit.f62964a);
                    return;
                }
                return;
            case 3:
                U0 u10 = this.f68066c;
                synchronized (u10.f85932d) {
                    u10.f85948u = true;
                    Unit unit2 = Unit.f62964a;
                }
                return;
            case 4:
                this.f68066c.z();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new n();
        }
    }
}
