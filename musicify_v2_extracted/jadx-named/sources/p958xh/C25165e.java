package p958xh;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: xh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$anchoredDraggable$1", m24904f = "AnchoredDraggable.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C25165e extends AbstractC18781i implements InterfaceC21238q<InterfaceC4052G, Float, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC4052G f85861a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ float f85862b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25175o<Object> f85863c;

    /* JADX INFO: renamed from: xh.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$anchoredDraggable$1$1", m24904f = "AnchoredDraggable.kt", m24905l = {C13449BR.horizontalPadding}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f85864a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C25175o<Object> f85865b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f85866c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C25175o<Object> c25175o, float f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f85865b = c25175o;
            this.f85866c = f10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f85865b, this.f85866c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f85864a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f85864a = 1;
                if (this.f85865b.m31305i(this.f85866c, this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25165e(C25175o<Object> c25175o, Continuation<? super C25165e> continuation) {
        super(3, continuation);
        this.f85863c = c25175o;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4052G interfaceC4052G, Float f10, Continuation<? super Unit> continuation) {
        float fFloatValue = f10.floatValue();
        C25165e c25165e = new C25165e(this.f85863c, continuation);
        c25165e.f85861a = interfaceC4052G;
        c25165e.f85862b = fFloatValue;
        return c25165e.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4101g.m6221c(this.f85861a, null, null, new a(this.f85863c, this.f85862b, null), 3);
        return Unit.f64582a;
    }
}
