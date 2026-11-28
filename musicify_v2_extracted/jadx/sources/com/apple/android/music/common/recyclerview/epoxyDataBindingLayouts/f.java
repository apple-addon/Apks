package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.e0;
import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends n implements p308oi.a<e0.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f41753a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MainActivity mainActivity) {
        super(0);
        this.f41753a = mainActivity;
    }

    @Override // p308oi.a
    public final e0.c invoke() {
        return this.f41753a.getDefaultViewModelProviderFactory();
    }
}
