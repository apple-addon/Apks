package p634f5;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: f5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.coroutines.ConnectionPoolImpl$acquireWithTimeout$2", m24904f = "ConnectionPoolImpl.kt", m24905l = {C13449BR.hideEndMargin}, m24906m = "invokeSuspend")
public final class C18394c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19964F f59446a;

    /* JADX INFO: renamed from: b */
    public int f59447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19964F<C18396e> f59448c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C18399h f59449d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18394c(C19964F<C18396e> c19964f, C18399h c18399h, Continuation<? super C18394c> continuation) {
        super(2, continuation);
        this.f59448c = c19964f;
        this.f59449d = c18399h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18394c(this.f59448c, this.f59449d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C18394c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        T t9;
        C19964F<C18396e> c19964f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f59447b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19964F<C18396e> c19964f2 = this.f59448c;
            this.f59446a = c19964f2;
            this.f59447b = 1;
            Object objM24560a = this.f59449d.m24560a(this);
            if (objM24560a == enumC18475a) {
                return enumC18475a;
            }
            t9 = objM24560a;
            c19964f = c19964f2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = this.f59446a;
            C8541r.m11034b(obj);
            t9 = obj;
        }
        c19964f.f64587a = t9;
        return Unit.f64582a;
    }
}
