package com.apple.android.music.common.views;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.apple.android.music.common.views.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3539f0 {

    /* JADX INFO: renamed from: com.apple.android.music.common.views.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void c();

        void d(Bitmap bitmap);

        void invalidate(int i10, int i11, int i12, int i13);
    }

    void a(Canvas canvas);

    void b(ImageView imageView, int i10, int i11, String... strArr);

    boolean c();

    void d(int i10, int i11);
}
