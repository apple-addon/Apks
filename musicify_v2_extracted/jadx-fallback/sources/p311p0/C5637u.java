package p311p0;

/* JADX INFO: renamed from: p0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenuOrSelectionToolbar$2", f = "PlatformSelectionBehaviors.android.kt", l = {172}, m = "invokeSuspend", v = 1)
public final class C5637u extends p150gi.i implements p308oi.p<android.view.textclassifier.TextClassifier, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f67708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p311p0.C5640x f67709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.CharSequence f67710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f67711e;

    public C5637u(long r1, java.lang.CharSequence r3, kotlin.coroutines.Continuation r4, p311p0.C5640x r5) {
            r0 = this;
            r0.f67709c = r5
            r0.f67710d = r3
            r0.f67711e = r1
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            p0.u r0 = new p0.u
            java.lang.CharSequence r3 = r6.f67710d
            long r1 = r6.f67711e
            p0.x r5 = r6.f67709c
            r4 = r8
            r0.<init>(r1, r3, r4, r5)
            r0.f67708b = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(android.view.textclassifier.TextClassifier r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            android.view.textclassifier.TextClassifier r1 = (android.view.textclassifier.TextClassifier) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.u r0 = (p311p0.C5637u) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f67707a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L2d
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f67708b
            r7 = r10
            android.view.textclassifier.TextClassifier r7 = (android.view.textclassifier.TextClassifier) r7
            r9.f67707a = r2
            java.lang.CharSequence r4 = r9.f67710d
            long r5 = r9.f67711e
            p0.x r3 = r9.f67709c
            r8 = r9
            java.lang.Object r9 = p311p0.C5640x.d(r3, r4, r5, r7, r8)
            if (r9 != r0) goto L2d
            return r0
        L2d:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
