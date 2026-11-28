package com.apple.android.music.library3;

import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12877A extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActivityC9033t f45533a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12877A(ActivityC9033t activityC9033t) {
        super(0);
        this.f45533a = activityC9033t;
    }

    @Override // p803oi.InterfaceC21222a
    public final C9165e0.c invoke() {
        return this.f45533a.getDefaultViewModelProviderFactory();
    }
}
