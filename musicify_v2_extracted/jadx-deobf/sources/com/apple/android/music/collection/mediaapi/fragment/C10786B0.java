package com.apple.android.music.collection.mediaapi.fragment;

import ai.InterfaceC8534k;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10786B0 extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f39844a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10786B0(InterfaceC8534k interfaceC8534k) {
        super(0);
        this.f39844a = interfaceC8534k;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final AbstractC23015a invoke() {
        InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39844a.getValue();
        InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
        return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
    }
}
