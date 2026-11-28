package p116F7;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p029B7.C0264i;
import p029B7.InterfaceC0263h;
import p073D7.InterfaceC0798d;
import p095E7.C1010g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: F7.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$3", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C1312F extends AbstractC18781i implements InterfaceC21237p<LibraryAttributes, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1341x f3986a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312F(C1341x c1341x, Continuation<? super C1312F> continuation) {
        super(2, continuation);
        this.f3986a = c1341x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1312F(this.f3986a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(LibraryAttributes libraryAttributes, Continuation<? super Unit> continuation) {
        return ((C1312F) create(libraryAttributes, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        boolean zM26521c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC0798d interfaceC0798d = ((C0264i) this.f3986a.f4046h.getValue()).f944d;
        if (!this.f3986a.f4050l && interfaceC0798d == null) {
            C1341x c1341x = this.f3986a;
            C1010g c1010g = c1341x.f4041c;
            MediaEntity mediaEntityCurrentContainer = c1341x.f4040b.currentContainer();
            int iLaunchMode = this.f3986a.f4040b.launchMode();
            c1010g.getClass();
            c1341x.m2261h(C1010g.m1735c(mediaEntityCurrentContainer, iLaunchMode));
        }
        this.f3986a.m2258e();
        if (interfaceC0798d != null) {
            C1341x c1341x2 = this.f3986a;
            InterfaceC0263h interfaceC0263h = ((C0264i) c1341x2.f4046h.getValue()).f942b;
            if (interfaceC0798d.equals(InterfaceC0798d.a.f2683a)) {
                if (C19981l.m26521c(interfaceC0263h, InterfaceC0263h.e.f940a)) {
                    zM26521c = false;
                } else {
                    zM26521c = true;
                }
            } else if (interfaceC0798d.equals(InterfaceC0798d.d.f2686a)) {
                zM26521c = C19981l.m26521c(interfaceC0263h, InterfaceC0263h.e.f940a);
            } else if (interfaceC0798d.equals(InterfaceC0798d.b.f2684a)) {
                if (C19981l.m26521c(interfaceC0263h, InterfaceC0263h.b.f937a) || C19981l.m26521c(interfaceC0263h, InterfaceC0263h.a.f936a)) {
                    zM26521c = true;
                } else {
                    zM26521c = false;
                }
            } else {
                if (!interfaceC0798d.equals(InterfaceC0798d.c.f2685a)) {
                    throw new C8537n();
                }
                zM26521c = C19981l.m26521c(interfaceC0263h, InterfaceC0263h.c.f938a);
            }
            if (zM26521c) {
                c1341x2.m2260g(interfaceC0798d);
                c1341x2.m2258e();
            }
        }
        return Unit.f64582a;
    }
}
