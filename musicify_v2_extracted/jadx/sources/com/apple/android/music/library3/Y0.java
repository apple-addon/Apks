package com.apple.android.music.library3;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y0 implements p308oi.l<Integer, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T f44541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f44542b;

    public Y0(T t9, List list) {
        this.f44541a = t9;
        this.f44542b = list;
    }

    @Override // p308oi.l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        return this.f44541a.invoke(Integer.valueOf(iIntValue), this.f44542b.get(iIntValue));
    }
}
