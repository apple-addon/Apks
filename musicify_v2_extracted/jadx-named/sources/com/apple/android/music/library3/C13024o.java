package com.apple.android.music.library3;

import java.util.List;
import p292Nj.C4135x;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13024o implements InterfaceC21233l<Integer, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4135x f45972a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f45973b;

    public C13024o(C4135x c4135x, List list) {
        this.f45972a = c4135x;
        this.f45973b = list;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        return this.f45972a.invoke(Integer.valueOf(iIntValue), this.f45973b.get(iIntValue));
    }
}
