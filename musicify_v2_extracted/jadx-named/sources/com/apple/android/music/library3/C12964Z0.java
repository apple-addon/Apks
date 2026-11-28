package com.apple.android.music.library3;

import java.util.List;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library3.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12964Z0 implements InterfaceC21237p<InterfaceC6952x, Integer, C6929c> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12953U f45777a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f45778b;

    public C12964Z0(C12953U c12953u, List list) {
        this.f45777a = c12953u;
        this.f45778b = list;
    }

    @Override // p803oi.InterfaceC21237p
    public final C6929c invoke(InterfaceC6952x interfaceC6952x, Integer num) {
        int iIntValue = num.intValue();
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object obj = this.f45778b.get(iIntValue);
        return new C6929c(((C6929c) this.f45777a.invoke(interfaceC6952x, numValueOf, obj)).f23412a);
    }
}
