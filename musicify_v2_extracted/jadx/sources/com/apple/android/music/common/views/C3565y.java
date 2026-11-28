package com.apple.android.music.common.views;

import Nj.C1709l;
import androidx.databinding.ViewDataBinding;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3565y extends androidx.databinding.m<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewDataBinding f42679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42680b;

    public C3565y(ViewDataBinding viewDataBinding, C1709l c1709l) {
        this.f42679a = viewDataBinding;
        this.f42680b = c1709l;
    }

    @Override // androidx.databinding.m
    public final void a(Object obj) {
        androidx.databinding.c<androidx.databinding.m, ViewDataBinding, Void> cVar = this.f42679a.f30565e;
        if (cVar != null) {
            cVar.g(this);
        }
        this.f42680b.resumeWith(Unit.f62964a);
    }
}
