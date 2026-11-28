package com.apple.android.music.download.views;

import android.content.Context;
import android.util.AttributeSet;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AbstractC12138i0;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.utils.C15557f1;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25927m;
import p126Fh.C1434a;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadProgressButton extends AbstractC12138i0 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44271e = 0;

    public DownloadProgressButton(Context context) {
        super(context);
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getLayoutResource() {
        return R.layout.view_download_progress;
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getPauseIconResource() {
        return R.drawable.download_pause;
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getPressedColor() {
        return getResources().getColor(R.color.color_primary);
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getProgressIconResource() {
        return R.drawable.download_play;
    }

    @Override // com.apple.android.music.common.views.AbstractC12138i0
    public int getTintColor() {
        return getResources().getColor(R.color.color_primary);
    }

    public void setDownloadProgress(final float f10) {
        if (f10 > 0.0f) {
            AbstractC25927m.m32287g(0).m32296l(C25431a.m31570a()).m32295j(new InterfaceC0873e() { // from class: K8.a
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    int i10 = DownloadProgressButton.f44271e;
                    DownloadProgressButton downloadProgressButton = this.f10826a;
                    C15557f1.m19410n(downloadProgressButton.f43803b);
                    downloadProgressButton.setProgress(f10);
                }
            }, C1434a.f4452e);
        } else {
            setProgress(0.0f);
            C15557f1.m19409m(this.f43803b);
        }
    }

    public void setLoading(boolean z10) {
        if (z10) {
            this.f43805d.setVisibility(0);
        } else {
            this.f43805d.setVisibility(8);
        }
    }

    public DownloadProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DownloadProgressButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
