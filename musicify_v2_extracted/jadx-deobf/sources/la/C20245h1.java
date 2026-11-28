package la;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p112F3.C1255m;
import p170I.C2162x0;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p438V0.C7017y;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: la.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistInfoSheetKt$ArtistInfoScrollableContent$1$1", m24904f = "ArtistInfoSheet.kt", m24905l = {338}, m24906m = "invokeSuspend")
public final class C20245h1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f65628a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25516D1<Float> f65629b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FloatingElementsViewModel f65630c;

    /* JADX INFO: renamed from: la.h1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FloatingElementsViewModel f65631a;

        public a(FloatingElementsViewModel floatingElementsViewModel) {
            this.f65631a = floatingElementsViewModel;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            int iIntValue = ((Number) obj).intValue();
            FloatingElementsViewModel floatingElementsViewModel = this.f65631a;
            floatingElementsViewModel.setContainerTopGradientOverlayColor(iIntValue);
            floatingElementsViewModel.setContainerBottomGradientOverlayColor(iIntValue);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: la.h1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4864g<Integer> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4877m0 f65632a;

        /* JADX INFO: renamed from: la.h1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f65633a;

            /* JADX INFO: renamed from: la.h1$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistInfoSheetKt$ArtistInfoScrollableContent$1$1$invokeSuspend$$inlined$map$1$2", m24904f = "ArtistInfoSheet.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26246a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f65634a;

                /* JADX INFO: renamed from: b */
                public int f65635b;

                public C26246a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f65634a = obj;
                    this.f65635b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h) {
                this.f65633a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26246a c26246a;
                if (continuation instanceof C26246a) {
                    c26246a = (C26246a) continuation;
                    int i10 = c26246a.f65635b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26246a.f65635b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26246a = new C26246a(continuation);
                    }
                } else {
                    c26246a = new C26246a(continuation);
                }
                Object obj2 = c26246a.f65634a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26246a.f65635b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    float fFloatValue = ((Number) obj).floatValue();
                    Integer num = new Integer(fFloatValue > 0.0f ? C1255m.m2187L(C7017y.m9469b(C7017y.f23605b, fFloatValue)) : C1255m.m2187L(C7017y.f23611h));
                    c26246a.f65635b = 1;
                    if (this.f65633a.emit(num, c26246a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public b(C4877m0 c4877m0) {
            this.f65632a = c4877m0;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super Integer> interfaceC4866h, Continuation continuation) throws Throwable {
            Object objCollect = this.f65632a.collect(new a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20245h1(InterfaceC25516D1<Float> interfaceC25516D1, FloatingElementsViewModel floatingElementsViewModel, Continuation<? super C20245h1> continuation) {
        super(2, continuation);
        this.f65629b = interfaceC25516D1;
        this.f65630c = floatingElementsViewModel;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20245h1(this.f65629b, this.f65630c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20245h1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f65628a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new b(C0558f.m1097l(new C2162x0(this.f65629b, 10))));
            a aVar = new a(this.f65630c);
            this.f65628a = 1;
            if (interfaceC4864gM16685o.collect(aVar, this) == enumC18475a) {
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
