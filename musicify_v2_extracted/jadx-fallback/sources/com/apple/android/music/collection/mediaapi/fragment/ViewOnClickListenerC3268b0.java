package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3268b0 implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39089b;

    public /* synthetic */ ViewOnClickListenerC3268b0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39088a = r2
            r0.f39089b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r2 = r1.f39088a
            switch(r2) {
                case 0: goto L2c;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f39089b
            com.google.android.material.datepicker.r r1 = (com.google.android.material.datepicker.r) r1
            android.widget.Button r2 = r1.f54709c0
            com.google.android.material.datepicker.d r0 = r1.d1()
            boolean r0 = r0.U()
            r2.setEnabled(r0)
            com.google.android.material.internal.CheckableImageButton r2 = r1.f54705a0
            r2.toggle()
            int r2 = r1.f54693H
            r0 = 1
            if (r2 != r0) goto L21
            r0 = 0
        L21:
            r1.f54693H = r0
            com.google.android.material.internal.CheckableImageButton r2 = r1.f54705a0
            r1.h1(r2)
            r1.g1()
            return
        L2c:
            java.lang.Object r1 = r1.f39089b
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            return
    }
}
