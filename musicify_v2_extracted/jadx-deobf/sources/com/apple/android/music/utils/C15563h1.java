package com.apple.android.music.utils;

import android.content.Context;
import android.graphics.fonts.Font;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.utils.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15563h1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f52664a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f52665b;

    public /* synthetic */ C15563h1(Context context, int i10) {
        this.f52664a = context;
        this.f52665b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Integer it = (Integer) obj;
        C19981l.m26525g(it, "it");
        return new Font.Builder(this.f52664a.getResources(), this.f52665b).build();
    }
}
