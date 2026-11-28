package p740l0;

import ai.C8541r;
import android.view.inputmethod.CursorAnchorInfo;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p279N5.C3847B;
import p292Nj.InterfaceC4052G;
import p355Qj.C4828D;
import p355Qj.C4853a0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: l0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1", m24904f = "CursorAnchorInfoController.android.kt", m24905l = {C13449BR.hasArtistLink}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19996A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64607a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19998B f64608b;

    /* JADX INFO: renamed from: l0.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19998B f64609a;

        public a(C19998B c19998b) {
            this.f64609a = c19998b;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            this.f64609a.f64613c.m26640c((CursorAnchorInfo) obj);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19996A(C19998B c19998b, Continuation<? super C19996A> continuation) {
        super(2, continuation);
        this.f64608b = c19998b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19996A(this.f64608b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19996A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64607a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19998B c19998b = this.f64608b;
            C4828D c4828dM16686p = C12947Q0.m16686p(C0558f.m1097l(new C3847B(c19998b, 11)), 1);
            a aVar = new a(c19998b);
            this.f64607a = 1;
            Object objCollect = c4828dM16686p.collect(new C4853a0.a(aVar), this);
            if (objCollect != enumC18475a) {
                objCollect = Unit.f64582a;
            }
            if (objCollect == enumC18475a) {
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
