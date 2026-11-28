package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends n implements p308oi.a<p374s3.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f41755a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MainActivity mainActivity) {
        super(0);
        this.f41755a = mainActivity;
    }

    @Override // p308oi.a
    public final p374s3.a invoke() {
        return this.f41755a.getDefaultViewModelCreationExtras();
    }
}
