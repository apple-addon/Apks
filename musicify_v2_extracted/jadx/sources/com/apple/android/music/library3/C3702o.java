package com.apple.android.music.library3;

import Nj.C1732x;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.library3.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3702o implements p308oi.l<Integer, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1732x f44741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f44742b;

    public C3702o(C1732x c1732x, List list) {
        this.f44741a = c1732x;
        this.f44742b = list;
    }

    @Override // p308oi.l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        return this.f44741a.invoke(Integer.valueOf(iIntValue), this.f44742b.get(iIntValue));
    }
}
