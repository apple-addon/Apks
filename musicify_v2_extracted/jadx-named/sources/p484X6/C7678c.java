package p484X6;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p537Zj.C8348c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.account.AccountCoordinator$signIn$3", m24904f = "AccountCoordinator.kt", m24905l = {224}, m24906m = "invokeSuspend")
public final class C7678c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C8348c f26207a;

    /* JADX INFO: renamed from: b */
    public int f26208b;

    public C7678c() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7678c(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7678c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C8348c c8348c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f26208b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C8348c c8348c2 = C7680e.f26218g;
            this.f26207a = c8348c2;
            this.f26208b = 1;
            if (c8348c2.mo10873a(this) == enumC18475a) {
                return enumC18475a;
            }
            c8348c = c8348c2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8348c = this.f26207a;
            C8541r.m11034b(obj);
        }
        try {
            C7680e.f26219h = null;
            Unit unit = Unit.f64582a;
            return Unit.f64582a;
        } finally {
            c8348c.mo10874b(null);
        }
    }
}
