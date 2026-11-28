package p920w0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p089E1.C0952L;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p377S.C5559T0;
import p803oi.InterfaceC21237p;
import p941x0.AbstractC24786M;
import p941x0.C24792T;
import p984z0.InterfaceC25623t0;
import p985z1.C25664W;

/* JADX INFO: renamed from: w0.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.DateInputKt$DateInputTextField$5$1", m24904f = "DateInput.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C23879C0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Long f79781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC24786M f79782b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24792T f79783c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Locale f79784d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<C0952L> f79785e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23879C0(Long l, AbstractC24786M abstractC24786M, C24792T c24792t, Locale locale, InterfaceC25623t0<C0952L> interfaceC25623t0, Continuation<? super C23879C0> continuation) {
        super(2, continuation);
        this.f79781a = l;
        this.f79782b = abstractC24786M;
        this.f79783c = c24792t;
        this.f79784d = locale;
        this.f79785e = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23879C0(this.f79781a, this.f79782b, this.f79783c, this.f79784d, this.f79785e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23879C0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Long l = this.f79781a;
        if (l != null) {
            String strMo30863a = this.f79782b.mo30863a(l.longValue(), this.f79783c.f84407c, this.f79784d);
            C0952L c0952l = new C0952L(4, strMo30863a.length() == 0 ? C25664W.f88245b : C4130u0.m6260d(strMo30863a.length(), strMo30863a.length()), strMo30863a);
            C5559T0 c5559t0 = C23886D0.f79814a;
            this.f79785e.setValue(c0952l);
        }
        return Unit.f64582a;
    }
}
