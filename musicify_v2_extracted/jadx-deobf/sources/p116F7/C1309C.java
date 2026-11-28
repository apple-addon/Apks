package p116F7;

import ai.C8541r;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4059J0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: F7.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$onRemoveFromLibrarySuccess$3", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {763}, m24906m = "invokeSuspend")
public final class C1309C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3976a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4059J0 f3977b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1341x f3978c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ RemoveFromLibrarySuccessMLEvent f3979d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1309C(C4059J0 c4059j0, C1341x c1341x, RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent, Continuation continuation) {
        super(2, continuation);
        this.f3977b = c4059j0;
        this.f3978c = c1341x;
        this.f3979d = removeFromLibrarySuccessMLEvent;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1309C(this.f3977b, this.f3978c, this.f3979d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1309C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3976a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f3976a = 1;
            if (this.f3977b.mo6130L(this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f3978c.f4040b.onTracksRemovedFromLibrary(this.f3979d);
        return Unit.f64582a;
    }
}
