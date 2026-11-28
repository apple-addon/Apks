package com.google.android.material.tabs;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f55172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.tabs.TabLayout.i f55173b;

    public b(com.google.android.material.tabs.TabLayout.i r1, android.view.View r2) {
            r0 = this;
            r0.<init>()
            r0.f55173b = r1
            r0.f55172a = r2
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            android.view.View r1 = r0.f55172a
            int r2 = r1.getVisibility()
            if (r2 != 0) goto Ld
            com.google.android.material.tabs.TabLayout$i r0 = r0.f55173b
            r0.c(r1)
        Ld:
            return
    }
}
