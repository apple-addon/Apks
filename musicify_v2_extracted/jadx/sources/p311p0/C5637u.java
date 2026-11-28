package p311p0;

import android.view.textclassifier.TextClassifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: p0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenuOrSelectionToolbar$2", f = "PlatformSelectionBehaviors.android.kt", l = {172}, m = "invokeSuspend", v = 1)
public final class C5637u extends i implements p<TextClassifier, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f67708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5640x f67709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CharSequence f67710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f67711e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5637u(long j10, CharSequence charSequence, Continuation continuation, C5640x c5640x) {
        super(2, continuation);
        this.f67709c = c5640x;
        this.f67710d = charSequence;
        this.f67711e = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5637u c5637u = new C5637u(this.f67711e, this.f67710d, continuation, this.f67709c);
        c5637u.f67708b = obj;
        return c5637u;
    }

    @Override // p308oi.p
    public final Object invoke(TextClassifier textClassifier, Continuation<? super Unit> continuation) {
        return ((C5637u) create(textClassifier, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f67707a;
        if (i10 == 0) {
            r.b(obj);
            TextClassifier textClassifier = (TextClassifier) this.f67708b;
            this.f67707a = 1;
            if (C5640x.d(this.f67709c, this.f67710d, this.f67711e, textClassifier, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
