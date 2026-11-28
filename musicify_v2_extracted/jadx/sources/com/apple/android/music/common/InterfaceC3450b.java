package com.apple.android.music.common;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.apple.android.music.common.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3450b {
    void e();

    void f(p015ad.h hVar, p199j7.a aVar, String str, String str2);

    void g(p015ad.h hVar, String... strArr);

    Context getContext();

    void h(p015ad.h hVar, p199j7.a aVar, String str);

    void setBackgroundColor(String str);

    void setCircularImage(boolean z10);

    void setImageDrawable(Drawable drawable);

    void setPlaceholderId(int i10);

    void setScaleType(ImageView.ScaleType scaleType);
}
