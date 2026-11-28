package p095E7;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.C4881o0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: E7.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.ContainerLibraryAttributesRefresher$reload$1", m24904f = "ContainerLibraryAttributesRefresher.kt", m24905l = {41}, m24906m = "invokeSuspend")
public final class C1020q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3247a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1021r f3248b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LibraryAttributes f3249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1020q(C1021r c1021r, LibraryAttributes libraryAttributes, Continuation<? super C1020q> continuation) {
        super(2, continuation);
        this.f3248b = c1021r;
        this.f3249c = libraryAttributes;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1020q(this.f3248b, this.f3249c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1020q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3247a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4881o0 c4881o0 = this.f3248b.f3253d;
            this.f3247a = 1;
            if (c4881o0.emit(this.f3249c, this) == enumC18475a) {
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
