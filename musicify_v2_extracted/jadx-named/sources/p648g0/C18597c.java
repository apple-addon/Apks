package p648g0;

import ai.C8541r;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import com.apple.android.music.commerce.fragments.RunnableC11329L;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p196J4.RunnableC2709g4;
import p212K.C3061x;
import p388Sa.C5812q;
import p682i0.InterfaceC19036h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: g0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2", m24904f = "AndroidTextContextMenuToolbarProvider.android.kt", m24905l = {C13449BR.horizontalMarginOverride}, m24906m = "invokeSuspend", m24907v = 1)
public final class C18597c extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f59958a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18596b f59959b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC19036h f59960c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18597c(C18596b c18596b, InterfaceC19036h interfaceC19036h, Continuation<? super C18597c> continuation) {
        super(1, continuation);
        this.f59959b = c18596b;
        this.f59960c = interfaceC19036h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C18597c(this.f59959b, this.f59960c, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C18597c) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC18616v interfaceC18616vInvoke;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f59958a;
        C18596b c18596b = this.f59959b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C18596b.b bVar = new C18596b.b();
                c18596b.getClass();
                InterfaceC19036h interfaceC19036h = this.f59960c;
                C5812q c5812q = new C5812q(c18596b, 4, interfaceC19036h);
                C3061x c3061x = new C3061x(c18596b, 3, interfaceC19036h);
                View view = c18596b.f59943a;
                InterfaceC18616v aVar = new C18596b.a(bVar, c5812q, c3061x, view);
                InterfaceC21233l<InterfaceC18616v, InterfaceC18616v> interfaceC21233l = c18596b.f59944b;
                if (interfaceC21233l != null && (interfaceC18616vInvoke = interfaceC21233l.invoke(aVar)) != null) {
                    aVar = interfaceC18616vInvoke;
                }
                Looper looperMyLooper = Looper.myLooper();
                Handler handler = view.getHandler();
                if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                    RunnableC2709g4 runnableC2709g4 = c18596b.f59951i;
                    if (runnableC2709g4 == null) {
                        runnableC2709g4 = new RunnableC2709g4(c18596b, aVar, bVar, 2);
                        c18596b.f59951i = runnableC2709g4;
                    }
                    view.post(runnableC2709g4);
                } else {
                    ActionMode actionModeStartActionMode = view.startActionMode(new ActionModeCallbackC18610p(aVar), 1);
                    if (actionModeStartActionMode == null) {
                        return Unit.f64582a;
                    }
                    c18596b.f59950h = actionModeStartActionMode;
                }
                this.f59958a = 1;
                Object objMo6939F = bVar.f59957a.mo6939F(this);
                if (objMo6939F != enumC18475a) {
                    objMo6939F = Unit.f64582a;
                }
                if (objMo6939F == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c18596b.f59947e.m5561a();
            Looper looperMyLooper2 = Looper.myLooper();
            View view2 = c18596b.f59943a;
            Handler handler2 = view2.getHandler();
            if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                Runnable runnableC11329L = c18596b.f59952j;
                if (runnableC11329L == null) {
                    runnableC11329L = new RunnableC11329L(c18596b, 2);
                    c18596b.f59952j = runnableC11329L;
                }
                view2.post(runnableC11329L);
            } else {
                ActionMode actionMode = c18596b.f59950h;
                if (actionMode != null) {
                    actionMode.finish();
                }
            }
            RunnableC2709g4 runnableC2709g5 = c18596b.f59951i;
            if (runnableC2709g5 != null) {
                view2.removeCallbacks(runnableC2709g5);
            }
            c18596b.f59950h = null;
            return Unit.f64582a;
        } catch (Throwable th2) {
            c18596b.f59947e.m5561a();
            Looper looperMyLooper3 = Looper.myLooper();
            View view3 = c18596b.f59943a;
            Handler handler3 = view3.getHandler();
            if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                Runnable runnableC11329L2 = c18596b.f59952j;
                if (runnableC11329L2 == null) {
                    runnableC11329L2 = new RunnableC11329L(c18596b, 2);
                    c18596b.f59952j = runnableC11329L2;
                }
                view3.post(runnableC11329L2);
            } else {
                ActionMode actionMode2 = c18596b.f59950h;
                if (actionMode2 != null) {
                    actionMode2.finish();
                }
            }
            RunnableC2709g4 runnableC2709g6 = c18596b.f59951i;
            if (runnableC2709g6 != null) {
                view3.removeCallbacks(runnableC2709g6);
            }
            c18596b.f59950h = null;
            throw th2;
        }
    }
}
