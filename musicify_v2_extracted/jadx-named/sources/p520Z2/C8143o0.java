package p520Z2;

import ai.C8541r;
import bi.C10060L;
import bi.C10087z;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetManager$updateReceiver$2", m24904f = "GlanceAppWidgetManager.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8143o0 extends AbstractC18781i implements InterfaceC21237p<AbstractC4310e, Continuation<? super AbstractC4310e>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f28231a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f28232b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f28233c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8143o0(String str, String str2, Continuation<? super C8143o0> continuation) {
        super(2, continuation);
        this.f28232b = str;
        this.f28233c = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C8143o0 c8143o0 = new C8143o0(this.f28232b, this.f28233c, continuation);
        c8143o0.f28231a = obj;
        return c8143o0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC4310e abstractC4310e, Continuation<? super AbstractC4310e> continuation) {
        return ((C8143o0) create(abstractC4310e, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        AbstractC4310e abstractC4310e = (AbstractC4310e) this.f28231a;
        C4306a c4306aM6539d = abstractC4310e.m6539d();
        AbstractC4310e.a<Set<String>> aVar = C8128j0.f28173g;
        Set set = (Set) abstractC4310e.mo6534c(aVar);
        if (set == null) {
            set = C10087z.f36821a;
        }
        String str = this.f28232b;
        c4306aM6539d.m6538i(aVar, C10060L.m14339v(set, str));
        c4306aM6539d.m6538i(C8128j0.a.m10654a(C8128j0.f28170d, str), this.f28233c);
        return c4306aM6539d.m6540e();
    }
}
