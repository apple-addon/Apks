package p953xc;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p371Re.C5173M;
import p803oi.InterfaceC21237p;
import p932wc.InterfaceC24677b;

/* JADX INFO: renamed from: xc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$setAndNotifyParticipantsSyncList$1$1", m24904f = "SVGroupActivitiesImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C25097h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25093d f85632a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25097h(C25093d c25093d, Continuation<? super C25097h> continuation) {
        super(2, continuation);
        this.f85632a = c25093d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25097h(this.f85632a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25097h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C25093d c25093d = this.f85632a;
        int length = c25093d.f85617j.length;
        c25093d.f85621n.mo6950e(new C5173M(10));
        Iterator it = c25093d.f85613f.iterator();
        while (it.hasNext()) {
            ((InterfaceC24677b.a) it.next()).mo29467d(c25093d.f85617j);
        }
        return Unit.f64582a;
    }
}
