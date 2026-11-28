package mc;

import ai.C8541r;
import android.content.Context;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p480X2.InterfaceC7615r;
import p520Z2.AbstractC8116f0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: mc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$setDataSource$3", m24904f = "BaseConfigurableWidgetRepository.kt", m24905l = {96}, m24906m = "invokeSuspend")
public final class C20632g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f67019a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC20633h f67020b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f67021c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC7615r f67022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20632g(AbstractC20633h abstractC20633h, Context context, InterfaceC7615r interfaceC7615r, Continuation<? super C20632g> continuation) {
        super(2, continuation);
        this.f67020b = abstractC20633h;
        this.f67021c = context;
        this.f67022d = interfaceC7615r;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20632g(this.f67020b, this.f67021c, this.f67022d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20632g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f67019a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC8116f0 abstractC8116f0Mo27194e = this.f67020b.mo27194e();
            this.f67019a = 1;
            if (abstractC8116f0Mo27194e.m10644f(this.f67021c, this.f67022d, this) == enumC18475a) {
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
