package com.apple.android.music.radio2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f48217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f48218c;

    public /* synthetic */ s(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f48216a = r2
            r0.f48217b = r1
            r0.f48218c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f48216a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f48217b
            vg.z r0 = (p443vg.z) r0
            java.lang.Object r2 = r2.f48218c
            Dg.h r2 = (Dg.h) r2
            r0.a(r2)
            return
        L11:
            java.lang.Object r0 = r2.f48218c
            q8.Me r0 = (p338q8.Me) r0
            com.apple.android.music.common.views.CustomTextView r1 = r0.f70585b0
            int r1 = r1.getLineCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r2 = r2.f48217b
            com.apple.android.music.radio2.RadioEpoxyController$M r2 = (com.apple.android.music.radio2.RadioEpoxyController.M) r2
            r2.f48038b = r1
            java.lang.Integer r1 = r2.f48037a
            if (r1 == 0) goto L2c
            r2.a(r0)
        L2c:
            return
    }
}
