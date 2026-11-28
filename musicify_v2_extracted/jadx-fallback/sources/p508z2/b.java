package p508z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends android.view.inputmethod.InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p508z2.c f86431a;

    public b(android.view.inputmethod.InputConnection r1, p508z2.c r2) {
            r0 = this;
            r0.f86431a = r2
            r2 = 0
            r0.<init>(r1, r2)
            return
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(android.view.inputmethod.InputContentInfo r3, int r4, android.os.Bundle r5) {
            r2 = this;
            if (r3 != 0) goto L4
            r0 = 0
            goto Le
        L4:
            z2.d r0 = new z2.d
            z2.d$a r1 = new z2.d$a
            r1.<init>(r3)
            r0.<init>(r1)
        Le:
            z2.c r1 = r2.f86431a
            boolean r0 = r1.a(r0, r4, r5)
            if (r0 == 0) goto L18
            r2 = 1
            return r2
        L18:
            boolean r2 = super.commitContent(r3, r4, r5)
            return r2
    }
}
