package com.apple.android.music.utils;

import android.content.Context;
import android.graphics.fonts.Font;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f51283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51284b;

    public /* synthetic */ h1(Context context, int i10) {
        this.f51283a = context;
        this.f51284b = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Integer it = (Integer) obj;
        kotlin.jvm.internal.l.g(it, "it");
        return new Font.Builder(this.f51283a.getResources(), this.f51284b).build();
    }
}
