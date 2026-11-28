package p822q0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p335Q.InterfaceC4708j;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q0.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1$1$1", m24904f = "FloatingActionButton.kt", m24905l = {C13449BR.nrPlayShareParticipantsText}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21735D extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21774X f70635b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4708j f70636c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21735D(C21774X c21774x, InterfaceC4708j interfaceC4708j, Continuation<? super C21735D> continuation) {
        super(2, continuation);
        this.f70635b = c21774x;
        this.f70636c = interfaceC4708j;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21735D(this.f70635b, this.f70636c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21735D) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70634a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f70634a = 1;
            if (this.f70635b.m28478a(this.f70636c, this) == enumC18475a) {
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
