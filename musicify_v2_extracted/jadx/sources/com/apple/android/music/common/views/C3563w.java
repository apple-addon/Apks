package com.apple.android.music.common.views;

import Nj.C1709l;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3563w extends androidx.databinding.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.databinding.h f42673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42674b;

    public C3563w(androidx.databinding.h hVar, C1709l c1709l) {
        this.f42673a = hVar;
        this.f42674b = c1709l;
    }

    @Override // androidx.databinding.h.a
    public final void a(int i10, androidx.databinding.h hVar) {
        if (i10 == 363) {
            this.f42673a.removeOnPropertyChangedCallback(this);
            this.f42674b.resumeWith(Unit.f62964a);
        }
    }
}
