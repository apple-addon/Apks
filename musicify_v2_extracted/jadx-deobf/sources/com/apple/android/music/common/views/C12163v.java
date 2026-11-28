package com.apple.android.music.common.views;

import androidx.databinding.InterfaceC8879h;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12163v implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC8879h f43876a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12165w f43877b;

    public C12163v(InterfaceC8879h interfaceC8879h, C12165w c12165w) {
        this.f43876a = interfaceC8879h;
        this.f43877b = c12165w;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f43876a.removeOnPropertyChangedCallback(this.f43877b);
        return Unit.f64582a;
    }
}
