package com.apple.android.music.common;

import ad.C8488h;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: com.apple.android.music.common.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC11819b {
    /* JADX INFO: renamed from: e */
    void mo15757e();

    /* JADX INFO: renamed from: f */
    void mo15758f(C8488h c8488h, EnumC19326a enumC19326a, String str, String str2);

    /* JADX INFO: renamed from: g */
    void mo15759g(C8488h c8488h, String... strArr);

    Context getContext();

    /* JADX INFO: renamed from: h */
    void mo15760h(C8488h c8488h, EnumC19326a enumC19326a, String str);

    void setBackgroundColor(String str);

    void setCircularImage(boolean z10);

    void setImageDrawable(Drawable drawable);

    void setPlaceholderId(int i10);

    void setScaleType(ImageView.ScaleType scaleType);
}
