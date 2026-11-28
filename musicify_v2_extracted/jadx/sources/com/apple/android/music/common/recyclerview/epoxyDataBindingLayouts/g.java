package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.f0;
import com.apple.android.music.common.MainActivity;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends n implements p308oi.a<f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f41754a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(MainActivity mainActivity) {
        super(0);
        this.f41754a = mainActivity;
    }

    @Override // p308oi.a
    public final f0 invoke() {
        return this.f41754a.getViewModelStore();
    }
}
