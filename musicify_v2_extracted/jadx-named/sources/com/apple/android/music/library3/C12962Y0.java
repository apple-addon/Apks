package com.apple.android.music.library3;

import java.util.List;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12962Y0 implements InterfaceC21233l<Integer, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12951T f45771a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f45772b;

    public C12962Y0(C12951T c12951t, List list) {
        this.f45771a = c12951t;
        this.f45772b = list;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        return this.f45771a.invoke(Integer.valueOf(iIntValue), this.f45772b.get(iIntValue));
    }
}
