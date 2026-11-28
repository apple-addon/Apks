package com.apple.android.music.library3;

import java.util.List;
import p480X2.C7622y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12948R0 implements InterfaceC21233l<Integer, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7622y f45739a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f45740b;

    public C12948R0(C7622y c7622y, List list) {
        this.f45739a = c7622y;
        this.f45740b = list;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        return this.f45739a.invoke(Integer.valueOf(iIntValue), this.f45740b.get(iIntValue));
    }
}
