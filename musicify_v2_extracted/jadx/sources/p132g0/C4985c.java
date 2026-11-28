package p132g0;

import J4.g4;
import K.C1567x;
import Sa.C2143q;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import com.apple.android.music.commerce.fragments.L;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p172i0.h;
import p308oi.l;

/* JADX INFO: renamed from: g0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2", f = "AndroidTextContextMenuToolbarProvider.android.kt", l = {BR.horizontalMarginOverride}, m = "invokeSuspend", v = 1)
public final class C4985c extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4984b f58408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f58409c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4985c(C4984b c4984b, h hVar, Continuation<? super C4985c> continuation) {
        super(1, continuation);
        this.f58408b = c4984b;
        this.f58409c = hVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C4985c(this.f58408b, this.f58409c, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C4985c) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        v vVarInvoke;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f58407a;
        C4984b c4984b = this.f58408b;
        try {
            if (i10 == 0) {
                r.b(obj);
                C4984b.C0689b c0689b = new C4984b.C0689b();
                c4984b.getClass();
                h hVar = this.f58409c;
                C2143q c2143q = new C2143q(c4984b, 4, hVar);
                C1567x c1567x = new C1567x(c4984b, 3, hVar);
                View view = c4984b.f58392a;
                v aVar2 = new C4984b.a(c0689b, c2143q, c1567x, view);
                l<v, v> lVar = c4984b.f58393b;
                if (lVar != null && (vVarInvoke = lVar.invoke(aVar2)) != null) {
                    aVar2 = vVarInvoke;
                }
                Looper looperMyLooper = Looper.myLooper();
                Handler handler = view.getHandler();
                if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                    g4 g4Var = c4984b.f58400i;
                    if (g4Var == null) {
                        g4Var = new g4(c4984b, aVar2, c0689b, 2);
                        c4984b.f58400i = g4Var;
                    }
                    view.post(g4Var);
                } else {
                    ActionMode actionModeStartActionMode = view.startActionMode(new p(aVar2), 1);
                    if (actionModeStartActionMode == null) {
                        return Unit.f62964a;
                    }
                    c4984b.f58399h = actionModeStartActionMode;
                }
                this.f58407a = 1;
                Object objF = c0689b.f58406a.F(this);
                if (objF != aVar) {
                    objF = Unit.f62964a;
                }
                if (objF == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            c4984b.f58396e.a();
            Looper looperMyLooper2 = Looper.myLooper();
            View view2 = c4984b.f58392a;
            Handler handler2 = view2.getHandler();
            if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                Runnable l = c4984b.f58401j;
                if (l == null) {
                    l = new L(c4984b, 2);
                    c4984b.f58401j = l;
                }
                view2.post(l);
            } else {
                ActionMode actionMode = c4984b.f58399h;
                if (actionMode != null) {
                    actionMode.finish();
                }
            }
            g4 g4Var2 = c4984b.f58400i;
            if (g4Var2 != null) {
                view2.removeCallbacks(g4Var2);
            }
            c4984b.f58399h = null;
            return Unit.f62964a;
        } catch (Throwable th2) {
            c4984b.f58396e.a();
            Looper looperMyLooper3 = Looper.myLooper();
            View view3 = c4984b.f58392a;
            Handler handler3 = view3.getHandler();
            if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                Runnable l10 = c4984b.f58401j;
                if (l10 == null) {
                    l10 = new L(c4984b, 2);
                    c4984b.f58401j = l10;
                }
                view3.post(l10);
            } else {
                ActionMode actionMode2 = c4984b.f58399h;
                if (actionMode2 != null) {
                    actionMode2.finish();
                }
            }
            g4 g4Var3 = c4984b.f58400i;
            if (g4Var3 != null) {
                view3.removeCallbacks(g4Var3);
            }
            c4984b.f58399h = null;
            throw th2;
        }
    }
}
