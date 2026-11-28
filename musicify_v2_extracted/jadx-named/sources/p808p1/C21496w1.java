package p808p1;

import ai.C8541r;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.C25554U0;
import p984z0.C25556V0;

/* JADX INFO: renamed from: p1.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", m24904f = "WindowRecomposer.android.kt", m24905l = {C13449BR.isGreyedOut}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21496w1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69735a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25554U0 f69736b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f69737c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21496w1(C25554U0 c25554u0, View view, Continuation<? super C21496w1> continuation) {
        super(2, continuation);
        this.f69736b = c25554u0;
        this.f69737c = view;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21496w1(this.f69736b, this.f69737c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21496w1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69735a;
        View view = this.f69737c;
        C25554U0 c25554u0 = this.f69736b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f69735a = 1;
                Object objM16693w = C12947Q0.m16693w(c25554u0.f87856v, new C25556V0(2, null), this);
                if (objM16693w != obj2) {
                    objM16693w = Unit.f64582a;
                }
                if (objM16693w == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (C21382C1.m28145b(view) == c25554u0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            if (C21382C1.m28145b(view) == c25554u0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th2;
        }
    }
}
