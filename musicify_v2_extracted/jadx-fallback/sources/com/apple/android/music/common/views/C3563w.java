package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3563w extends androidx.databinding.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.databinding.h f42673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42674b;

    public C3563w(androidx.databinding.h r1, Nj.C1709l r2) {
            r0 = this;
            r0.f42673a = r1
            r0.f42674b = r2
            r0.<init>()
            return
    }

    @Override // androidx.databinding.h.a
    public final void a(int r1, androidx.databinding.h r2) {
            r0 = this;
            r2 = 363(0x16b, float:5.09E-43)
            if (r1 != r2) goto L10
            androidx.databinding.h r1 = r0.f42673a
            r1.removeOnPropertyChangedCallback(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            Nj.l r0 = r0.f42674b
            r0.resumeWith(r1)
        L10:
            return
    }
}
