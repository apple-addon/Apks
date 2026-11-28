package com.apple.android.music.library3;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R0 implements p308oi.l<Integer, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X2.y f44509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f44510b;

    public R0(X2.y yVar, List list) {
        this.f44509a = yVar;
        this.f44510b = list;
    }

    @Override // p308oi.l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        return this.f44509a.invoke(Integer.valueOf(iIntValue), this.f44510b.get(iIntValue));
    }
}
