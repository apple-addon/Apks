package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3565y extends androidx.databinding.m<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.databinding.ViewDataBinding f42679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42680b;

    public C3565y(androidx.databinding.ViewDataBinding r1, Nj.C1709l r2) {
            r0 = this;
            r0.f42679a = r1
            r0.f42680b = r2
            r0.<init>()
            return
    }

    @Override // androidx.databinding.m
    public final void a(java.lang.Object r1) {
            r0 = this;
            androidx.databinding.ViewDataBinding r1 = r0.f42679a
            androidx.databinding.c<androidx.databinding.m, androidx.databinding.ViewDataBinding, java.lang.Void> r1 = r1.f30565e
            if (r1 == 0) goto L9
            r1.g(r0)
        L9:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            Nj.l r0 = r0.f42680b
            r0.resumeWith(r1)
            return
    }
}
