package com.apple.android.music.common.views;

import androidx.databinding.AbstractC8886m;
import androidx.databinding.C8874c;
import androidx.databinding.ViewDataBinding;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12167x implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewDataBinding f43882a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12169y f43883b;

    public C12167x(ViewDataBinding viewDataBinding, C12169y c12169y) {
        this.f43882a = viewDataBinding;
        this.f43883b = c12169y;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        C12169y c12169y = this.f43883b;
        C8874c<AbstractC8886m, ViewDataBinding, Void> c8874c = this.f43882a.f31018e;
        if (c8874c != null) {
            c8874c.m11707g(c12169y);
        }
        return Unit.f64582a;
    }
}
