package com.apple.android.music.common.views;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.apple.android.music.common.views.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12132f0 {

    /* JADX INFO: renamed from: com.apple.android.music.common.views.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo15763c();

        /* JADX INFO: renamed from: d */
        void mo15764d(Bitmap bitmap);

        void invalidate(int i10, int i11, int i12, int i13);
    }

    /* JADX INFO: renamed from: a */
    void mo16150a(Canvas canvas);

    /* JADX INFO: renamed from: b */
    void mo16151b(ImageView imageView, int i10, int i11, String... strArr);

    /* JADX INFO: renamed from: c */
    boolean mo16152c();

    /* JADX INFO: renamed from: d */
    void mo16153d(int i10, int i11);
}
