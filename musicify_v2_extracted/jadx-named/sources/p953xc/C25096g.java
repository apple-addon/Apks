package p953xc;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p803oi.InterfaceC21237p;
import p932wc.InterfaceC24677b;
import p975yc.C25374a;

/* JADX INFO: renamed from: xc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifyStateChanged$1$1", m24904f = "SVGroupActivitiesImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C25096g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC24677b.b f85629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC24677b.b f85630b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25093d f85631c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25096g(InterfaceC24677b.b bVar, InterfaceC24677b.b bVar2, C25093d c25093d, Continuation<? super C25096g> continuation) {
        super(2, continuation);
        this.f85629a = bVar;
        this.f85630b = bVar2;
        this.f85631c = c25093d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25096g(this.f85629a, this.f85630b, this.f85631c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25096g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC24677b.b prevState = this.f85629a;
        Objects.toString(prevState);
        InterfaceC24677b.b currState = this.f85630b;
        Objects.toString(currState);
        C25093d c25093d = this.f85631c;
        C4677c c4677c = c25093d.f85621n;
        C19981l.m26525g(prevState, "prevState");
        C19981l.m26525g(currState, "currState");
        c4677c.mo6950e(new C25374a());
        Iterator it = c25093d.f85613f.iterator();
        while (it.hasNext()) {
            ((InterfaceC24677b.a) it.next()).mo29465b(prevState, currState);
        }
        return Unit.f64582a;
    }
}
