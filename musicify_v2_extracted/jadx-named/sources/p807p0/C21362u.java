package p807p0;

import ai.C8541r;
import android.view.textclassifier.TextClassifier;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenuOrSelectionToolbar$2", m24904f = "PlatformSelectionBehaviors.android.kt", m24905l = {172}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21362u extends AbstractC18781i implements InterfaceC21237p<TextClassifier, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69390a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69391b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21368x f69392c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ CharSequence f69393d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f69394e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21362u(long j10, CharSequence charSequence, Continuation continuation, C21368x c21368x) {
        super(2, continuation);
        this.f69392c = c21368x;
        this.f69393d = charSequence;
        this.f69394e = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21362u c21362u = new C21362u(this.f69394e, this.f69393d, continuation, this.f69392c);
        c21362u.f69391b = obj;
        return c21362u;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(TextClassifier textClassifier, Continuation<? super Unit> continuation) {
        return ((C21362u) create(textClassifier, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69390a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            TextClassifier textClassifier = (TextClassifier) this.f69391b;
            this.f69390a = 1;
            if (C21368x.m28134d(this.f69392c, this.f69393d, this.f69394e, textClassifier, this) == enumC18475a) {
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
