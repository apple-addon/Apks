package com.apple.android.music.commerce.fragments;

import android.view.View;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11379b0 implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f41416a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewOnLayoutChangeListenerC11381c0 f41417b;

    public C11379b0(View view, ViewOnLayoutChangeListenerC11381c0 viewOnLayoutChangeListenerC11381c0) {
        this.f41416a = view;
        this.f41417b = viewOnLayoutChangeListenerC11381c0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f41416a.removeOnLayoutChangeListener(this.f41417b);
        return Unit.f64582a;
    }
}
