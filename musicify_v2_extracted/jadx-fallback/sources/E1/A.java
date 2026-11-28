package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends E1.C1064x {
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r1, java.util.concurrent.Executor r2, java.util.function.IntConsumer r3) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L7
            E1.C1065y.a(r0, r1, r2, r3)
        L7:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(android.view.inputmethod.PreviewableHandwritingGesture r1, android.os.CancellationSignal r2) {
            r0 = this;
            android.view.inputmethod.InputConnection r0 = r0.f3161b
            if (r0 == 0) goto L9
            boolean r0 = E1.C1066z.a(r0, r1, r2)
            return r0
        L9:
            r0 = 0
            return r0
    }
}
