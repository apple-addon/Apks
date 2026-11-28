package bh;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: bh.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", m24904f = "SettingsCache.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C10048j extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f36765a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36766b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC4310e.a<Object> f36767c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C10046h f36768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10048j(Object obj, AbstractC4310e.a<Object> aVar, C10046h c10046h, Continuation<? super C10048j> continuation) {
        super(2, continuation);
        this.f36766b = obj;
        this.f36767c = aVar;
        this.f36768d = c10046h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C10048j c10048j = new C10048j(this.f36766b, this.f36767c, this.f36768d, continuation);
        c10048j.f36765a = obj;
        return c10048j;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C10048j) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306a = (C4306a) this.f36765a;
        Object obj2 = this.f36766b;
        AbstractC4310e.a<Object> aVar = this.f36767c;
        if (obj2 != null) {
            c4306a.m6537h(aVar, obj2);
        } else {
            c4306a.m6536g(aVar);
        }
        C10046h.m14312a(this.f36768d, c4306a);
        return Unit.f64582a;
    }
}
