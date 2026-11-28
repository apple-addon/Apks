package p953xc;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p035Bd.C0354c;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p932wc.InterfaceC24677b;

/* JADX INFO: renamed from: xc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifyMessageReceived$1$1", m24904f = "SVGroupActivitiesImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C25095f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte[] f85627a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25093d f85628b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25095f(byte[] bArr, C25093d c25093d, Continuation<? super C25095f> continuation) {
        super(2, continuation);
        this.f85627a = bArr;
        this.f85628b = c25093d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25095f(this.f85627a, this.f85628b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25095f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        byte[] bArr = this.f85627a;
        C25093d c25093d = this.f85628b;
        c25093d.f85621n.mo6950e(new C0354c(12));
        Iterator it = c25093d.f85613f.iterator();
        while (it.hasNext()) {
            ((InterfaceC24677b.a) it.next()).mo29466c(bArr);
        }
        return Unit.f64582a;
    }
}
