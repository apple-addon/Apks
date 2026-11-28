package p293O;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p212K.C2974Q0;
import p212K.C2977S0;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;

/* JADX INFO: renamed from: O.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4149D implements InterfaceC4208e1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<Float, Float> f13890a;

    /* JADX INFO: renamed from: b */
    public final b f13891b = new b();

    /* JADX INFO: renamed from: c */
    public final C2974Q0 f13892c = new C2974Q0();

    /* JADX INFO: renamed from: d */
    public final C25512C0 f13893d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f13894e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f13895f;

    /* JADX INFO: renamed from: O.D$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2", m24904f = "ScrollableState.kt", m24905l = {C13449BR.isButtonEnabled}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f13896a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EnumC2970O0 f13898c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> f13899d;

        /* JADX INFO: renamed from: O.D$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1", m24904f = "ScrollableState.kt", m24905l = {C13449BR.isDarkArtwork}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C25991a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f13900a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f13901b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C4149D f13902c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> f13903d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C25991a(C4149D c4149d, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C25991a> continuation) {
                super(2, continuation);
                this.f13902c = c4149d;
                this.f13903d = interfaceC21237p;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C25991a c25991a = new C25991a(this.f13902c, this.f13903d, continuation);
                c25991a.f13901b = obj;
                return c25991a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
                return ((C25991a) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f13900a;
                C4149D c4149d = this.f13902c;
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        InterfaceC4172O0 interfaceC4172O0 = (InterfaceC4172O0) this.f13901b;
                        c4149d.f13893d.setValue(Boolean.TRUE);
                        InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> interfaceC21237p = this.f13903d;
                        this.f13900a = 1;
                        if (interfaceC21237p.invoke(interfaceC4172O0, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    c4149d.f13893d.setValue(Boolean.FALSE);
                    return Unit.f64582a;
                } catch (Throwable th2) {
                    c4149d.f13893d.setValue(Boolean.FALSE);
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC2970O0 enumC2970O0, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13898c = enumC2970O0;
            this.f13899d = interfaceC21237p;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C4149D.this.new a(this.f13898c, this.f13899d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f13896a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4149D c4149d = C4149D.this;
                C2974Q0 c2974q0 = c4149d.f13892c;
                b bVar = c4149d.f13891b;
                C25991a c25991a = new C25991a(c4149d, this.f13899d, null);
                this.f13896a = 1;
                c2974q0.getClass();
                if (C4054H.m6146e(new C2977S0(this.f13898c, c2974q0, c25991a, bVar, null), this) == enumC18475a) {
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

    /* JADX INFO: renamed from: O.D$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4172O0 {
        public b() {
        }

        @Override // p293O.InterfaceC4172O0
        /* JADX INFO: renamed from: c */
        public final float mo6310c(float f10) {
            if (Float.isNaN(f10)) {
                return 0.0f;
            }
            C4149D c4149d = C4149D.this;
            float fFloatValue = c4149d.f13890a.invoke(Float.valueOf(f10)).floatValue();
            c4149d.f13894e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
            c4149d.f13895f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
            return fFloatValue;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4149D(InterfaceC21233l<? super Float, Float> interfaceC21233l) {
        this.f13890a = interfaceC21233l;
        Boolean bool = Boolean.FALSE;
        this.f13893d = C0558f.m1093h(bool);
        this.f13894e = C0558f.m1093h(bool);
        this.f13895f = C0558f.m1093h(bool);
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: a */
    public final Object mo4863a(EnumC2970O0 enumC2970O0, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new a(enumC2970O0, interfaceC21237p, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: b */
    public final boolean mo4864b() {
        return ((Boolean) this.f13893d.getValue()).booleanValue();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: e */
    public final float mo4867e(float f10) {
        return this.f13890a.invoke(Float.valueOf(f10)).floatValue();
    }
}
