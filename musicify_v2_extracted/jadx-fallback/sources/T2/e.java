package T2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements android.text.method.KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.text.method.KeyListener f20801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T2.e.a f20802b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    public e(android.text.method.KeyListener r2) {
            r1 = this;
            T2.e$a r0 = new T2.e$a
            r0.<init>()
            r1.<init>()
            r1.f20801a = r2
            r1.f20802b = r0
            return
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(android.view.View r1, android.text.Editable r2, int r3) {
            r0 = this;
            android.text.method.KeyListener r0 = r0.f20801a
            r0.clearMetaKeyState(r1, r2, r3)
            return
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
            r0 = this;
            android.text.method.KeyListener r0 = r0.f20801a
            int r0 = r0.getInputType()
            return r0
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(android.view.View r4, android.text.Editable r5, int r6, android.view.KeyEvent r7) {
            r3 = this;
            T2.e$a r0 = r3.f20802b
            r0.getClass()
            r0 = 67
            r1 = 0
            r2 = 1
            if (r6 == r0) goto L16
            r0 = 112(0x70, float:1.57E-43)
            if (r6 == r0) goto L11
            r0 = r1
            goto L1a
        L11:
            boolean r0 = R2.h.a(r5, r7, r2)
            goto L1a
        L16:
            boolean r0 = R2.h.a(r5, r7, r1)
        L1a:
            if (r0 == 0) goto L21
            android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(r5)
            r0 = r2
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 != 0) goto L2e
            android.text.method.KeyListener r3 = r3.f20801a
            boolean r3 = r3.onKeyDown(r4, r5, r6, r7)
            if (r3 == 0) goto L2d
            goto L2e
        L2d:
            return r1
        L2e:
            return r2
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(android.view.View r1, android.text.Editable r2, android.view.KeyEvent r3) {
            r0 = this;
            android.text.method.KeyListener r0 = r0.f20801a
            boolean r0 = r0.onKeyOther(r1, r2, r3)
            return r0
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(android.view.View r1, android.text.Editable r2, int r3, android.view.KeyEvent r4) {
            r0 = this;
            android.text.method.KeyListener r0 = r0.f20801a
            boolean r0 = r0.onKeyUp(r1, r2, r3, r4)
            return r0
    }
}
