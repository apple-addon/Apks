package p296O2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", m24904f = "PreferenceDataStoreFactory.kt", m24905l = {94}, m24906m = "invokeSuspend")
public final class C4307b extends AbstractC18781i implements InterfaceC21237p<AbstractC4310e, Continuation<? super AbstractC4310e>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14600a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14601b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<AbstractC4310e, Continuation<? super AbstractC4310e>, Object> f14602c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4307b(InterfaceC21237p<? super AbstractC4310e, ? super Continuation<? super AbstractC4310e>, ? extends Object> interfaceC21237p, Continuation<? super C4307b> continuation) {
        super(2, continuation);
        this.f14602c = interfaceC21237p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4307b c4307b = new C4307b(this.f14602c, continuation);
        c4307b.f14601b = obj;
        return c4307b;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC4310e abstractC4310e, Continuation<? super AbstractC4310e> continuation) {
        return ((C4307b) create(abstractC4310e, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14600a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC4310e abstractC4310e = (AbstractC4310e) this.f14601b;
            this.f14600a = 1;
            obj = this.f14602c.invoke(abstractC4310e, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        AbstractC4310e abstractC4310e2 = (AbstractC4310e) obj;
        C19981l.m26523e(abstractC4310e2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) ((C4306a) abstractC4310e2).f14598b.f5089a).set(true);
        return abstractC4310e2;
    }
}
