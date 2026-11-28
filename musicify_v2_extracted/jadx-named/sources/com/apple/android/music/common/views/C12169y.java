package com.apple.android.music.common.views;

import androidx.databinding.AbstractC8886m;
import androidx.databinding.C8874c;
import androidx.databinding.ViewDataBinding;
import kotlin.Unit;
import p292Nj.C4111l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12169y extends AbstractC8886m<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewDataBinding f43885a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43886b;

    public C12169y(ViewDataBinding viewDataBinding, C4111l c4111l) {
        this.f43885a = viewDataBinding;
        this.f43886b = c4111l;
    }

    @Override // androidx.databinding.AbstractC8886m
    /* JADX INFO: renamed from: a */
    public final void mo11718a(Object obj) {
        C8874c<AbstractC8886m, ViewDataBinding, Void> c8874c = this.f43885a.f31018e;
        if (c8874c != null) {
            c8874c.m11707g(this);
        }
        this.f43886b.resumeWith(Unit.f64582a);
    }
}
