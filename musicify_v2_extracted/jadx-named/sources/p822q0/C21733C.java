package p822q0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q0.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1$1", m24904f = "FloatingActionButton.kt", m24905l = {C13449BR.lineSpacing}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21733C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70628a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21774X f70629b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21739F f70630c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21733C(C21774X c21774x, C21739F c21739f, Continuation<? super C21733C> continuation) {
        super(2, continuation);
        this.f70629b = c21774x;
        this.f70630c = c21739f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21733C(this.f70629b, this.f70630c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21733C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70628a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21739F c21739f = this.f70630c;
            float f10 = c21739f.f70645a;
            this.f70628a = 1;
            C21774X c21774x = this.f70629b;
            c21774x.f70742a = f10;
            c21774x.f70743b = c21739f.f70646b;
            c21774x.f70744c = c21739f.f70647c;
            c21774x.f70745d = c21739f.f70648d;
            Object objM28479b = c21774x.m28479b(this);
            if (objM28479b != enumC18475a) {
                objM28479b = Unit.f64582a;
            }
            if (objM28479b == enumC18475a) {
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
