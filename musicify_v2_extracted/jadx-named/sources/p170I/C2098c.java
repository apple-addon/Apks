package p170I;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.AbstractC2146s;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;
import p984z0.C25512C0;

/* JADX INFO: renamed from: I.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2098c<T, V extends AbstractC2146s> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2077S0<T, V> f6780a;

    /* JADX INFO: renamed from: b */
    public final T f6781b;

    /* JADX INFO: renamed from: c */
    public final C2131n<T, V> f6782c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f6783d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f6784e;

    /* JADX INFO: renamed from: f */
    public final C2105e0 f6785f;

    /* JADX INFO: renamed from: g */
    public final C2126l0<T> f6786g;

    /* JADX INFO: renamed from: h */
    public final V f6787h;

    /* JADX INFO: renamed from: i */
    public final V f6788i;

    /* JADX INFO: renamed from: j */
    public final V f6789j;

    /* JADX INFO: renamed from: k */
    public final V f6790k;

    /* JADX INFO: renamed from: I.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.animation.core.Animatable$snapTo$2", m24904f = "Animatable.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2098c<T, V> f6791a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ T f6792b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2098c<T, V> c2098c, T t9, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f6791a = c2098c;
            this.f6792b = t9;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f6791a, this.f6792b, continuation);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C2098c<T, V> c2098c = this.f6791a;
            C2098c.m3479b(c2098c);
            Object objM3478a = C2098c.m3478a(c2098c, this.f6792b);
            c2098c.f6782c.f6868b.setValue(objM3478a);
            c2098c.f6784e.setValue(objM3478a);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2098c(Object obj, InterfaceC2077S0 interfaceC2077S0, Object obj2) {
        this.f6780a = interfaceC2077S0;
        this.f6781b = obj2;
        C2131n<T, V> c2131n = new C2131n<>(interfaceC2077S0, obj, null, 60);
        this.f6782c = c2131n;
        this.f6783d = C0558f.m1093h(Boolean.FALSE);
        this.f6784e = C0558f.m1093h(obj);
        this.f6785f = new C2105e0();
        this.f6786g = new C2126l0<>(obj2, 3);
        V v9 = c2131n.f6869c;
        V v10 = v9 instanceof C2134o ? C2104e.f6800e : v9 instanceof C2137p ? C2104e.f6801f : v9 instanceof C2140q ? C2104e.f6802g : C2104e.f6803h;
        C19981l.m26523e(v10, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f6787h = v10;
        V v11 = c2131n.f6869c;
        V v12 = v11 instanceof C2134o ? C2104e.f6796a : v11 instanceof C2137p ? C2104e.f6797b : v11 instanceof C2140q ? C2104e.f6798c : C2104e.f6799d;
        C19981l.m26523e(v12, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f6788i = v12;
        this.f6789j = v10;
        this.f6790k = v12;
    }

    /* JADX INFO: renamed from: a */
    public static final Object m3478a(C2098c c2098c, Object obj) {
        V v9 = c2098c.f6787h;
        V v10 = c2098c.f6789j;
        boolean zM26521c = C19981l.m26521c(v10, v9);
        V v11 = c2098c.f6790k;
        if (!zM26521c || !C19981l.m26521c(v11, c2098c.f6788i)) {
            InterfaceC2077S0<T, V> interfaceC2077S0 = c2098c.f6780a;
            V vInvoke = interfaceC2077S0.mo3465a().invoke(obj);
            int iMo3515b = vInvoke.mo3515b();
            boolean z10 = false;
            for (int i10 = 0; i10 < iMo3515b; i10++) {
                if (vInvoke.mo3514a(i10) < v10.mo3514a(i10) || vInvoke.mo3514a(i10) > v11.mo3514a(i10)) {
                    vInvoke.mo3518e(C23539j.m29859g(vInvoke.mo3514a(i10), v10.mo3514a(i10), v11.mo3514a(i10)), i10);
                    z10 = true;
                }
            }
            if (z10) {
                return interfaceC2077S0.mo3466b().invoke(vInvoke);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static final void m3479b(C2098c c2098c) {
        C2131n<T, V> c2131n = c2098c.f6782c;
        c2131n.f6869c.mo3517d();
        c2131n.f6870d = Long.MIN_VALUE;
        c2098c.f6783d.setValue(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: c */
    public static Object m3480c(C2098c c2098c, Object obj, InterfaceC2125l interfaceC2125l, InterfaceC21233l interfaceC21233l, Continuation continuation, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC2125l = c2098c.f6786g;
        }
        InterfaceC2125l interfaceC2125l2 = interfaceC2125l;
        T tInvoke = c2098c.f6780a.mo3466b().invoke(c2098c.f6782c.f6869c);
        if ((i10 & 8) != 0) {
            interfaceC21233l = null;
        }
        Object objM3481d = c2098c.m3481d();
        InterfaceC2077S0<T, V> interfaceC2077S0 = c2098c.f6780a;
        return C2105e0.m3485a(c2098c.f6785f, new C2095b(c2098c, tInvoke, new C2159w0(interfaceC2125l2, interfaceC2077S0, objM3481d, obj, interfaceC2077S0.mo3465a().invoke(tInvoke)), c2098c.f6782c.f6870d, interfaceC21233l, null), continuation);
    }

    /* JADX INFO: renamed from: d */
    public final T m3481d() {
        return this.f6782c.f6868b.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final Object m3482e(T t9, Continuation<? super Unit> continuation) {
        Object objM3485a = C2105e0.m3485a(this.f6785f, new a(this, t9, null), continuation);
        return objM3485a == EnumC18475a.COROUTINE_SUSPENDED ? objM3485a : Unit.f64582a;
    }

    /* JADX INFO: renamed from: f */
    public final Object m3483f(AbstractC18781i abstractC18781i) {
        Object objM3485a = C2105e0.m3485a(this.f6785f, new C2101d(this, null), abstractC18781i);
        return objM3485a == EnumC18475a.COROUTINE_SUSPENDED ? objM3485a : Unit.f64582a;
    }

    public /* synthetic */ C2098c(Object obj, InterfaceC2077S0 interfaceC2077S0, Object obj2, int i10) {
        this(obj, interfaceC2077S0, (i10 & 4) != 0 ? null : obj2);
    }
}
