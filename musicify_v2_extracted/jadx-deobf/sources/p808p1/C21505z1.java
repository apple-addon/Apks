package p808p1;

import ai.C8531h;
import ai.C8537n;
import ai.C8541r;
import android.view.View;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4107j;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p436Uj.C6877d;
import p803oi.InterfaceC21237p;
import p984z0.C25518E0;
import p984z0.C25554U0;
import p984z0.C25584g0;

/* JADX INFO: renamed from: p1.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21505z1 implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6877d f69751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25518E0 f69752b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25554U0 f69753c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19964F<C21398K0> f69754d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ View f69755e;

    /* JADX INFO: renamed from: p1.z1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69756a;

        static {
            int[] iArr = new int[AbstractC9187u.a.values().length];
            try {
                iArr[AbstractC9187u.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC9187u.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC9187u.a.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC9187u.a.ON_DESTROY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC9187u.a.ON_PAUSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC9187u.a.ON_RESUME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC9187u.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f69756a = iArr;
        }
    }

    /* JADX INFO: renamed from: p1.z1$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", m24904f = "WindowRecomposer.android.kt", m24905l = {389}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f69757a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f69758b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<C21398K0> f69759c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C25554U0 f69760d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC9131C f69761e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C21505z1 f69762f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ View f69763g;

        /* JADX INFO: renamed from: p1.z1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1", m24904f = "WindowRecomposer.android.kt", m24905l = {C13449BR.showDescription}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f69764a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4899x0<Float> f69765b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C21398K0 f69766c;

            /* JADX INFO: renamed from: p1.z1$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26260a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C21398K0 f69767a;

                public C26260a(C21398K0 c21398k0) {
                    this.f69767a = c21398k0;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    this.f69767a.f69498a.mo31896o(((Number) obj).floatValue());
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC4899x0<Float> interfaceC4899x0, C21398K0 c21398k0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f69765b = interfaceC4899x0;
                this.f69766c = c21398k0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f69765b, this.f69766c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f69764a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C26260a c26260a = new C26260a(this.f69766c);
                    this.f69764a = 1;
                    if (this.f69765b.collect(c26260a, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                throw new C8531h();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C19964F<C21398K0> c19964f, C25554U0 c25554u0, InterfaceC9131C interfaceC9131C, C21505z1 c21505z1, View view, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f69759c = c19964f;
            this.f69760d = c25554u0;
            this.f69761e = interfaceC9131C;
            this.f69762f = c21505z1;
            this.f69763g = view;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f69759c, this.f69760d, this.f69761e, this.f69762f, this.f69763g, continuation);
            bVar.f69758b = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0070  */
        /* JADX WARN: Code duplicated, block: B:37:0x0085  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4124r0 interfaceC4124r0;
            C4059J0 c4059j0M6221c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f69757a;
            InterfaceC9131C interfaceC9131C = this.f69761e;
            C21505z1 c21505z1 = this.f69762f;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4124r0 = (InterfaceC4124r0) this.f69758b;
                try {
                    C8541r.m11034b(obj);
                    if (interfaceC4124r0 != null) {
                        interfaceC4124r0.mo6132a(null);
                    }
                    interfaceC9131C.getLifecycle().mo12772d(c21505z1);
                    return Unit.f64582a;
                } catch (Throwable th2) {
                    th = th2;
                    if (interfaceC4124r0 != null) {
                        interfaceC4124r0.mo6132a(null);
                    }
                    interfaceC9131C.getLifecycle().mo12772d(c21505z1);
                    throw th;
                }
            }
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f69758b;
            try {
                C21398K0 c21398k0 = this.f69759c.f64587a;
                if (c21398k0 != null) {
                    InterfaceC4899x0 interfaceC4899x0M28144a = C21382C1.m28144a(this.f69763g.getContext().getApplicationContext());
                    try {
                        c21398k0.f69498a.mo31896o(((Number) interfaceC4899x0M28144a.getValue()).floatValue());
                        c4059j0M6221c = C4101g.m6221c(interfaceC4052G, null, null, new a(interfaceC4899x0M28144a, c21398k0, null), 3);
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC4124r0 = null;
                        if (interfaceC4124r0 != null) {
                            interfaceC4124r0.mo6132a(null);
                        }
                        interfaceC9131C.getLifecycle().mo12772d(c21505z1);
                        throw th;
                    }
                } else {
                    c4059j0M6221c = null;
                }
                try {
                    C25554U0 c25554u0 = this.f69760d;
                    this.f69758b = c4059j0M6221c;
                    this.f69757a = 1;
                    if (c25554u0.m31727P(this) == enumC18475a) {
                        return enumC18475a;
                    }
                    interfaceC4124r0 = c4059j0M6221c;
                    if (interfaceC4124r0 != null) {
                        interfaceC4124r0.mo6132a(null);
                    }
                    interfaceC9131C.getLifecycle().mo12772d(c21505z1);
                    return Unit.f64582a;
                } catch (Throwable th4) {
                    C4059J0 c4059j0 = c4059j0M6221c;
                    th = th4;
                    interfaceC4124r0 = c4059j0;
                    if (interfaceC4124r0 != null) {
                        interfaceC4124r0.mo6132a(null);
                    }
                    interfaceC9131C.getLifecycle().mo12772d(c21505z1);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public C21505z1(C6877d c6877d, C25518E0 c25518e0, C25554U0 c25554u0, C19964F c19964f, View view) {
        this.f69751a = c6877d;
        this.f69752b = c25518e0;
        this.f69753c = c25554u0;
        this.f69754d = c19964f;
        this.f69755e = view;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        boolean z10;
        InterfaceC4107j<Unit> interfaceC4107jM31714B = null;
        switch (a.f69756a[aVar.ordinal()]) {
            case 1:
                C4101g.m6221c(this.f69751a, null, EnumC4056I.UNDISPATCHED, new b(this.f69754d, this.f69753c, interfaceC9131C, this, this.f69755e, null), 1);
                return;
            case 2:
                C25518E0 c25518e0 = this.f69752b;
                if (c25518e0 != null) {
                    C25584g0 c25584g0 = c25518e0.f87770b;
                    synchronized (c25584g0.f87937a) {
                        try {
                            synchronized (c25584g0.f87937a) {
                                z10 = c25584g0.f87940d;
                            }
                            if (!z10) {
                                ArrayList arrayList = c25584g0.f87938b;
                                c25584g0.f87938b = c25584g0.f87939c;
                                c25584g0.f87939c = arrayList;
                                c25584g0.f87940d = true;
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    ((Continuation) arrayList.get(i10)).resumeWith(Unit.f64582a);
                                }
                                arrayList.clear();
                                Unit unit = Unit.f64582a;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                C25554U0 c25554u0 = this.f69753c;
                synchronized (c25554u0.f87838d) {
                    if (c25554u0.f87855u) {
                        c25554u0.f87855u = false;
                        interfaceC4107jM31714B = c25554u0.m31714B();
                    }
                    break;
                }
                if (interfaceC4107jM31714B != null) {
                    ((C4111l) interfaceC4107jM31714B).resumeWith(Unit.f64582a);
                    return;
                }
                return;
            case 3:
                C25554U0 c25554u1 = this.f69753c;
                synchronized (c25554u1.f87838d) {
                    c25554u1.f87855u = true;
                    Unit unit2 = Unit.f64582a;
                }
                return;
            case 4:
                this.f69753c.m31747z();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new C8537n();
        }
    }
}
