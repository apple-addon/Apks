package androidx.room;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.room.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.InvalidationTracker$addObserver$1", m24904f = "InvalidationTracker.android.kt", m24905l = {C13449BR.isSelected}, m24906m = "invokeSuspend")
public final class C9492k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f34279a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9491j f34280b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9492k(C9491j c9491j, Continuation<? super C9492k> continuation) {
        super(2, continuation);
        this.f34280b = c9491j;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9492k(this.f34280b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9492k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f34279a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C9491j c9491j = this.f34280b;
            this.f34279a = 1;
            if (c9491j.f34268c.m13821f(this) == enumC18475a) {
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
