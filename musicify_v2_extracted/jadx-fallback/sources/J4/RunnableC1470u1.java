package J4;

/* JADX INFO: renamed from: J4.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1470u1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9034c;

    public /* synthetic */ RunnableC1470u1(J4.C1391e1 r2, J4.BinderC1495z1.a r3) {
            r1 = this;
            r0 = 0
            r1.f9032a = r0
            r1.<init>()
            r1.f9033b = r2
            r1.f9034c = r3
            return
    }

    public /* synthetic */ RunnableC1470u1(com.apple.android.music.collection.fragment.DialogHostFragment r1, p338q8.AbstractC6074q4 r2, java.lang.String r3) {
            r0 = this;
            r1 = 1
            r0.f9032a = r1
            r0.<init>()
            r0.f9033b = r2
            r0.f9034c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Object r0 = r4.f9034c
            java.lang.Object r1 = r4.f9033b
            int r4 = r4.f9032a
            switch(r4) {
                case 0: goto L60;
                default: goto L9;
            }
        L9:
            java.lang.String r4 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            q8.q4 r1 = (p338q8.AbstractC6074q4) r1
            java.lang.String r4 = "prompt"
            com.apple.android.music.common.views.CustomTextView r1 = r1.f73251e0
            kotlin.jvm.internal.l.f(r1, r4)
            android.text.Layout r4 = r1.getLayout()
            if (r4 != 0) goto L1b
            goto L5f
        L1b:
            android.text.Layout r4 = r1.getLayout()
            int r2 = r4.getLineCount()
            if (r2 != 0) goto L26
            goto L5f
        L26:
            int r2 = r2 + (-1)
            int r4 = r4.getEllipsisStart(r2)
            if (r4 <= 0) goto L5f
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = "\""
            r3 = 0
            boolean r2 = Gj.w.x(r0, r2, r3)
            if (r2 == 0) goto L5f
            int r4 = r4 + (-2)
            int r4 = java.lang.Math.max(r3, r4)
            java.lang.String r4 = r0.substring(r3, r4)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.String r0 = "…\""
            java.lang.String r4 = r4.concat(r0)
            java.lang.CharSequence r0 = r1.getText()
            java.lang.String r0 = r0.toString()
            boolean r0 = kotlin.jvm.internal.l.c(r4, r0)
            if (r0 != 0) goto L5f
            r1.setText(r4)
        L5f:
            return
        L60:
            J4.e1 r1 = (J4.C1391e1) r1
            boolean r4 = r1.f8511p
            if (r4 == 0) goto L67
            goto L6c
        L67:
            J4.z1$a r0 = (J4.BinderC1495z1.a) r0
            r0.f(r1)
        L6c:
            return
    }
}
