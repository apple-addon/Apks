package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3530b implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42552b;

    public /* synthetic */ RunnableC3530b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f42551a = r2
            r0.f42552b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f42551a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f42552b
            com.google.android.gms.internal.cast.d0 r2 = (com.google.android.gms.internal.cast.C4377d0) r2
            r2.getClass()
            com.google.android.gms.internal.cast.b0 r0 = new com.google.android.gms.internal.cast.b0
            r0.<init>(r2)
            ce.j r2 = r2.f53107g
            p283ne.C5538m.h(r2)
            java.lang.Class<ce.e> r1 = p060ce.C3205e.class
            r2.a(r0, r1)
            return
        L1c:
            java.lang.Object r2 = r2.f42552b
            com.apple.android.music.common.views.AutosizeTextView r2 = (com.apple.android.music.common.views.AutosizeTextView) r2
            android.text.Spanned r0 = r2.f42197W
            r2.setText(r0)
            return
    }
}
