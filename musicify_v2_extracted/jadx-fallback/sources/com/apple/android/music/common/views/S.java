package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42472c;

    public /* synthetic */ S(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f42470a = r2
            r0.f42471b = r1
            r0.f42472c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r2 = r1.f42470a
            switch(r2) {
                case 0: goto L2e;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r1.f42472c
            com.apple.android.music.player.viewmodel.EmojiBar r2 = (com.apple.android.music.player.viewmodel.EmojiBar) r2
            java.lang.String r0 = r2.f47109d
            java.lang.Object r1 = r1.f42471b
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L1a
            r0 = 0
            r2.setSelectedEmoji(r0)
            goto L28
        L1a:
            java.lang.String[] r0 = r2.f47111f
            boolean r0 = p042bi.n.N(r0, r1)
            if (r0 == 0) goto L28
            r0 = 0
            r2.f47114j = r0
            r2.a()
        L28:
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r2.f47113h
            r2.postValue(r1)
            return
        L2e:
            java.lang.Object r2 = r1.f42471b
            com.apple.android.music.common.views.EmojiKeyboard r2 = (com.apple.android.music.common.views.EmojiKeyboard) r2
            java.lang.Object r1 = r1.f42472c
            q8.u3 r1 = (p338q8.AbstractC6140u3) r1
            r2.e1(r1)
            return
    }
}
