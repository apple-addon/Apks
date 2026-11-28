package p095E7;

import ai.C8537n;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p073D7.C0802h;
import p073D7.InterfaceC0804j;
import p073D7.InterfaceC0810p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: E7.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$2$2", m24904f = "CollectionTrackListHelper.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C1018o extends AbstractC18781i implements InterfaceC21238q<InterfaceC0810p, InterfaceC0810p, Continuation<? super InterfaceC0810p>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC0810p f3242a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC0810p f3243b;

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC0810p interfaceC0810p, InterfaceC0810p interfaceC0810p2, Continuation<? super InterfaceC0810p> continuation) {
        C1018o c1018o = new C1018o(3, continuation);
        c1018o.f3242a = interfaceC0810p;
        c1018o.f3243b = interfaceC0810p2;
        return c1018o.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC0810p interfaceC0810p = this.f3242a;
        InterfaceC0810p interfaceC0810p2 = this.f3243b;
        if (!(interfaceC0810p2 instanceof InterfaceC0810p.b)) {
            return null;
        }
        C0802h c0802h = ((InterfaceC0810p.b) interfaceC0810p2).f2736a;
        boolean z10 = interfaceC0810p != null;
        InterfaceC0804j interfaceC0804j = c0802h.f2697e;
        if (interfaceC0804j instanceof InterfaceC0804j.b) {
            InterfaceC0804j.b bVar = (InterfaceC0804j.b) interfaceC0804j;
            return new InterfaceC0810p.c(bVar.f2707a, bVar.f2708b, z10);
        }
        if (interfaceC0804j instanceof InterfaceC0804j.a) {
            InterfaceC0804j.a aVar = (InterfaceC0804j.a) interfaceC0804j;
            return new InterfaceC0810p.a(aVar.f2705a, aVar.f2706b, z10);
        }
        if (interfaceC0804j == null) {
            return null;
        }
        throw new C8537n();
    }
}
