package com.apple.android.music.library2;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12862l implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12863m f45493a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f45494b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f45495c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f45496d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bundle f45497e;

    public /* synthetic */ C12862l(C12863m c12863m, MediaEntity mediaEntity, View view, int i10, Bundle bundle) {
        this.f45493a = c12863m;
        this.f45494b = mediaEntity;
        this.f45495c = view;
        this.f45496d = i10;
        this.f45497e = bundle;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        return C12863m.m16642F0(this.f45493a, this.f45494b, this.f45495c, this.f45496d, this.f45497e, zBooleanValue);
    }
}
