package p558b0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p089E1.C0954N;
import p089E1.C0982q;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p807p0.C21353p0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1", m24904f = "CoreTextField.kt", m24905l = {367}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9726v0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f35232a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9641U0 f35233b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f35234c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0954N f35235d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21353p0 f35236e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0982q f35237f;

    /* JADX INFO: renamed from: b0.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9641U0 f35238a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0954N f35239b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21353p0 f35240c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C0982q f35241d;

        public a(C9641U0 c9641u0, C0954N c0954n, C21353p0 c21353p0, C0982q c0982q) {
            this.f35238a = c9641u0;
            this.f35239b = c0954n;
            this.f35240c = c21353p0;
            this.f35241d = c0982q;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C9641U0 c9641u0 = this.f35238a;
            if (zBooleanValue && c9641u0.m14002b()) {
                C21353p0 c21353p0 = this.f35240c;
                C9585B0.m13966g(this.f35239b, c9641u0, c21353p0.m28121n(), this.f35241d, c21353p0.f69340b);
            } else {
                C9585B0.m13964e(c9641u0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9726v0(C9641U0 c9641u0, InterfaceC25623t0 interfaceC25623t0, C0954N c0954n, C21353p0 c21353p0, C0982q c0982q, Continuation continuation) {
        super(2, continuation);
        this.f35233b = c9641u0;
        this.f35234c = interfaceC25623t0;
        this.f35235d = c0954n;
        this.f35236e = c21353p0;
        this.f35237f = c0982q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9726v0(this.f35233b, this.f35234c, this.f35235d, this.f35236e, this.f35237f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9726v0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f35232a;
        C9641U0 c9641u0 = this.f35233b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C9723u0(this.f35234c, 0));
                a aVar = new a(c9641u0, this.f35235d, this.f35236e, this.f35237f);
                this.f35232a = 1;
                if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C9585B0.m13964e(c9641u0);
            return Unit.f64582a;
        } catch (Throwable th2) {
            C9585B0.m13964e(c9641u0);
            throw th2;
        }
    }
}
