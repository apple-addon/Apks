package com.apple.android.music.download.views;

import Dh.e;
import android.content.Context;
import android.util.AttributeSet;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AbstractC3545i0;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.utils.f1;
import p502yh.a;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadProgressButton extends AbstractC3545i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43060e = 0;

    public DownloadProgressButton(Context context) {
        super(context);
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getLayoutResource() {
        return R.layout.view_download_progress;
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getPauseIconResource() {
        return R.drawable.download_pause;
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getPressedColor() {
        return getResources().getColor(R.color.color_primary);
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getProgressIconResource() {
        return R.drawable.download_play;
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getTintColor() {
        return getResources().getColor(R.color.color_primary);
    }

    public void setDownloadProgress(final float f10) {
        if (f10 > 0.0f) {
            m.g(0).l(a.a()).j(new e() { // from class: K8.a
                @Override // Dh.e
                public final void accept(Object obj) {
                    int i10 = DownloadProgressButton.f43060e;
                    DownloadProgressButton downloadProgressButton = this.f10704a;
                    f1.n(downloadProgressButton.f42597b);
                    downloadProgressButton.setProgress(f10);
                }
            }, Fh.a.f4432e);
        } else {
            setProgress(0.0f);
            f1.m(this.f42597b);
        }
    }

    public void setLoading(boolean z10) {
        if (z10) {
            this.f42599d.setVisibility(0);
        } else {
            this.f42599d.setVisibility(8);
        }
    }

    public DownloadProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DownloadProgressButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
