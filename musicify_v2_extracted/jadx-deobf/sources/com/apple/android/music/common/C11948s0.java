package com.apple.android.music.common;

import ai.InterfaceC8534k;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11948s0 extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseActivityFragment f42958a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42959b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11948s0(BaseActivityFragment baseActivityFragment, InterfaceC8534k interfaceC8534k) {
        super(0);
        this.f42958a = baseActivityFragment;
        this.f42959b = interfaceC8534k;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final C9165e0.c invoke() {
        C9165e0.c defaultViewModelProviderFactory;
        InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42959b.getValue();
        InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
        if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
            return defaultViewModelProviderFactory;
        }
        C9165e0.c defaultViewModelProviderFactory2 = this.f42958a.getDefaultViewModelProviderFactory();
        C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory2;
    }
}
