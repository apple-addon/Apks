package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2", f = "TextFieldSelectionManager.android.kt", l = {}, m = "invokeSuspend", v = 1)
public final class v0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f67722a;

    public v0(p311p0.p0 r1, kotlin.coroutines.Continuation<? super p311p0.v0> r2) {
            r0 = this;
            r0.f67722a = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            p0.v0 r0 = new p0.v0
            p0.p0 r1 = r1.f67722a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            p0.v0 r0 = (p311p0.v0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            p0.p0 r1 = r1.f67722a
            boolean r2 = r1.f67657C
            r1.d(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
