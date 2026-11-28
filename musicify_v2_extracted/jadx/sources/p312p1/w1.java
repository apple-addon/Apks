package p312p1;

import Nj.G;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.U0;
import p506z0.V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", f = "WindowRecomposer.android.kt", l = {BR.isGreyedOut}, m = "invokeSuspend", v = 1)
public final class w1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U0 f68049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f68050c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(U0 u9, View view, Continuation<? super w1> continuation) {
        super(2, continuation);
        this.f68049b = u9;
        this.f68050c = view;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w1(this.f68049b, this.f68050c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((w1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = a.COROUTINE_SUSPENDED;
        int i10 = this.f68048a;
        View view = this.f68050c;
        U0 u9 = this.f68049b;
        try {
            if (i10 == 0) {
                r.b(obj);
                this.f68048a = 1;
                Object objW = Q0.w(u9.f85949v, new V0(2, null), this);
                if (objW != obj2) {
                    objW = Unit.f62964a;
                }
                if (objW == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            if (C1.b(view) == u9) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            if (C1.b(view) == u9) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th2;
        }
    }
}
