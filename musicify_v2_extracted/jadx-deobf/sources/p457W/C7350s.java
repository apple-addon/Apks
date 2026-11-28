package p457W;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p170I.C2098c;
import p170I.C2118i1;
import p170I.C2126l0;
import p170I.C2134o;
import p170I.C2137p;
import p279N5.C3861P;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4296j;
import p438V0.InterfaceC6963I;
import p498Y0.C7880e;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;

/* JADX INFO: renamed from: W.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7350s {

    /* JADX INFO: renamed from: s */
    public static final long f24899s;

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ int f24900t = 0;

    /* JADX INFO: renamed from: a */
    public final InterfaceC4052G f24901a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6963I f24902b;

    /* JADX INFO: renamed from: c */
    public final C3861P f24903c;

    /* JADX INFO: renamed from: d */
    public C2126l0 f24904d;

    /* JADX INFO: renamed from: e */
    public C2126l0 f24905e;

    /* JADX INFO: renamed from: f */
    public C2126l0 f24906f;

    /* JADX INFO: renamed from: g */
    public boolean f24907g;

    /* JADX INFO: renamed from: h */
    public final C25512C0 f24908h;

    /* JADX INFO: renamed from: i */
    public final C25512C0 f24909i;

    /* JADX INFO: renamed from: j */
    public final C25512C0 f24910j;

    /* JADX INFO: renamed from: k */
    public final C25512C0 f24911k;

    /* JADX INFO: renamed from: l */
    public long f24912l;

    /* JADX INFO: renamed from: m */
    public long f24913m;

    /* JADX INFO: renamed from: n */
    public C7880e f24914n;

    /* JADX INFO: renamed from: o */
    public final C2098c<C4296j, C2137p> f24915o;

    /* JADX INFO: renamed from: p */
    public final C2098c<Float, C2134o> f24916p;

    /* JADX INFO: renamed from: q */
    public final C25512C0 f24917q;

    /* JADX INFO: renamed from: r */
    public long f24918r;

    /* JADX INFO: renamed from: W.s$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", m24904f = "LazyLayoutItemAnimation.kt", m24905l = {C13449BR.hideEndMargin}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24919a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7350s.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f24919a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2098c<Float, C2134o> c2098c = C7350s.this.f24916p;
                Float f10 = new Float(1.0f);
                this.f24919a = 1;
                if (c2098c.m3482e(f10, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: W.s$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", m24904f = "LazyLayoutItemAnimation.kt", m24905l = {C13449BR.horizontalPaddingOverride, C13449BR.iconDrawable}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24921a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f24922b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C7350s f24923c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2126l0 f24924d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C7880e f24925e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10, C7350s c7350s, C2126l0 c2126l0, C7880e c7880e, Continuation continuation) {
            super(2, continuation);
            this.f24922b = z10;
            this.f24923c = c7350s;
            this.f24924d = c2126l0;
            this.f24925e = c7880e;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f24922b, this.f24923c, this.f24924d, this.f24925e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
        
            if (r13 == r0) goto L22;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i10 = 0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f24921a;
            C7350s c7350s = this.f24923c;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    if (this.f24922b) {
                        C2098c<Float, C2134o> c2098c = c7350s.f24916p;
                        Float f10 = new Float(0.0f);
                        this.f24921a = 1;
                        if (c2098c.m3482e(f10, this) == enumC18475a) {
                        }
                    }
                    return enumC18475a;
                }
                if (i11 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                int i12 = C7350s.f24900t;
                c7350s.m9801d(false);
                return Unit.f64582a;
                C2098c<Float, C2134o> c2098c2 = c7350s.f24916p;
                Float f11 = new Float(1.0f);
                C2126l0 c2126l0 = this.f24924d;
                C7352t c7352t = new C7352t(this.f24925e, i10, c7350s);
                this.f24921a = 2;
                obj = C2098c.m3480c(c2098c2, f11, c2126l0, c7352t, this, 4);
            } catch (Throwable th2) {
                int i13 = C7350s.f24900t;
                c7350s.m9801d(false);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: W.s$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1", m24904f = "LazyLayoutItemAnimation.kt", m24905l = {C13449BR.isDownloading}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24926a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7350s.this.new c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f24926a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2098c<C4296j, C2137p> c2098c = C7350s.this.f24915o;
                this.f24926a = 1;
                if (c2098c.m3483f(this) == enumC18475a) {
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

    /* JADX INFO: renamed from: W.s$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2", m24904f = "LazyLayoutItemAnimation.kt", m24905l = {C13449BR.isExplanationVisible}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24928a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7350s.this.new d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f24928a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2098c<Float, C2134o> c2098c = C7350s.this.f24916p;
                this.f24928a = 1;
                if (c2098c.m3483f(this) == enumC18475a) {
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

    /* JADX INFO: renamed from: W.s$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3", m24904f = "LazyLayoutItemAnimation.kt", m24905l = {C13449BR.isFloatingSearchBarHidden}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24930a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7350s.this.new e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f24930a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2098c<Float, C2134o> c2098c = C7350s.this.f24916p;
                this.f24930a = 1;
                if (c2098c.m3483f(this) == enumC18475a) {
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

    static {
        long j10 = Log.LOG_LEVEL_OFF;
        f24899s = (j10 & 4294967295L) | (j10 << 32);
    }

    public C7350s(InterfaceC4052G interfaceC4052G, InterfaceC6963I interfaceC6963I, C3861P c3861p) {
        this.f24901a = interfaceC4052G;
        this.f24902b = interfaceC6963I;
        this.f24903c = c3861p;
        Boolean bool = Boolean.FALSE;
        this.f24908h = C0558f.m1093h(bool);
        this.f24909i = C0558f.m1093h(bool);
        this.f24910j = C0558f.m1093h(bool);
        this.f24911k = C0558f.m1093h(bool);
        long j10 = f24899s;
        this.f24912l = j10;
        this.f24913m = 0L;
        Object obj = null;
        this.f24914n = interfaceC6963I != null ? interfaceC6963I.mo8266c() : null;
        int i10 = 12;
        this.f24915o = new C2098c<>(new C4296j(0L), C2118i1.f6839g, obj, i10);
        this.f24916p = new C2098c<>(Float.valueOf(1.0f), C2118i1.f6833a, obj, i10);
        this.f24917q = C0558f.m1093h(new C4296j(0L));
        this.f24918r = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m9798a() {
        C7880e c7880e = this.f24914n;
        C2126l0 c2126l0 = this.f24904d;
        boolean zBooleanValue = ((Boolean) this.f24909i.getValue()).booleanValue();
        InterfaceC4052G interfaceC4052G = this.f24901a;
        if (zBooleanValue || c2126l0 == null || c7880e == null) {
            if (m9799b()) {
                if (c7880e != null) {
                    c7880e.m10327h(1.0f);
                }
                C4101g.m6221c(interfaceC4052G, null, null, new a(null), 3);
                return;
            }
            return;
        }
        m9801d(true);
        boolean zM9799b = m9799b();
        boolean z10 = !zM9799b;
        if (!zM9799b) {
            c7880e.m10327h(0.0f);
        }
        C4101g.m6221c(interfaceC4052G, null, null, new b(z10, this, c2126l0, c7880e, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final boolean m9799b() {
        return ((Boolean) this.f24910j.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m9800c() {
        InterfaceC6963I interfaceC6963I;
        boolean zBooleanValue = ((Boolean) this.f24908h.getValue()).booleanValue();
        InterfaceC4052G interfaceC4052G = this.f24901a;
        if (zBooleanValue) {
            m9803f(false);
            C4101g.m6221c(interfaceC4052G, null, null, new c(null), 3);
        }
        if (((Boolean) this.f24909i.getValue()).booleanValue()) {
            m9801d(false);
            C4101g.m6221c(interfaceC4052G, null, null, new d(null), 3);
        }
        if (m9799b()) {
            m9802e(false);
            C4101g.m6221c(interfaceC4052G, null, null, new e(null), 3);
        }
        this.f24907g = false;
        m9804g(0L);
        this.f24912l = f24899s;
        C7880e c7880e = this.f24914n;
        if (c7880e != null && (interfaceC6963I = this.f24902b) != null) {
            interfaceC6963I.mo8264a(c7880e);
        }
        this.f24914n = null;
        this.f24904d = null;
        this.f24906f = null;
        this.f24905e = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m9801d(boolean z10) {
        this.f24909i.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: e */
    public final void m9802e(boolean z10) {
        this.f24910j.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: f */
    public final void m9803f(boolean z10) {
        this.f24908h.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: g */
    public final void m9804g(long j10) {
        this.f24917q.setValue(new C4296j(j10));
    }
}
