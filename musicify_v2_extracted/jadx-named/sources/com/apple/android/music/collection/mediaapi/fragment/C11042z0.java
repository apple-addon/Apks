package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.InterfaceC9169g0;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC19983n;
import p135G5.C1548d;
import p298O4.C4386s;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11042z0 extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1548d f40515a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11042z0(C1548d c1548d) {
        super(0);
        this.f40515a = c1548d;
    }

    @Override // p803oi.InterfaceC21222a
    public final InterfaceC9169g0 invoke() {
        C1548d c1548d = this.f40515a;
        HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
        return (C4386s) c1548d.f5068b;
    }
}
