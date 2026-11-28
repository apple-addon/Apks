package com.apple.android.music.download.views;

import Dh.e;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.apple.android.music.R;
import com.apple.android.music.common.views.s0;
import com.apple.android.music.utils.f1;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016¨\u0006 "}, d2 = {"Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;", "Lcom/apple/android/music/common/views/s0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "loading", "", "setLoading", "(Z)V", "", "progress", "setDownloadProgress", "(F)V", "getLayoutResource", "()I", "layoutResource", "getProgressIconResource", "progressIconResource", "getPauseIconResource", "pauseIconResource", "getTintColor", "tintColor", "getPressedColor", "pressedColor", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SwipingDownloadProgressButton extends s0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f43061d = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f43063b;

        public a(float f10) {
            this.f43063b = f10;
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            int i10 = SwipingDownloadProgressButton.f43061d;
            SwipingDownloadProgressButton swipingDownloadProgressButton = SwipingDownloadProgressButton.this;
            f1.n(swipingDownloadProgressButton.f42663a);
            swipingDownloadProgressButton.setProgress(this.f43063b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingDownloadProgressButton(Context context) {
        super(context, null, 6, 0);
        l.g(context, "context");
    }

    @Override // com.apple.android.music.common.views.s0
    public int getLayoutResource() {
        return R.layout.swiping_view_download_progress;
    }

    @Override // com.apple.android.music.common.views.s0
    public int getPauseIconResource() {
        return R.drawable.download_pause;
    }

    @Override // com.apple.android.music.common.views.s0
    public int getPressedColor() {
        return getContext().getColor(R.color.color_primary);
    }

    @Override // com.apple.android.music.common.views.s0
    public int getProgressIconResource() {
        return R.drawable.download_play;
    }

    @Override // com.apple.android.music.common.views.s0
    public int getTintColor() {
        return getContext().getColor(R.color.color_primary);
    }

    public final void setDownloadProgress(float progress) {
        if (progress > 0.0f) {
            m.g(0).l(p502yh.a.a()).j(new a(progress), Fh.a.f4432e);
        } else {
            setProgress(0.0f);
            f1.m(this.f42663a);
        }
    }

    public final void setLoading(boolean loading) {
        ProgressBar progressBar;
        if (loading || (progressBar = this.bufferingLoader) == null) {
            return;
        }
        progressBar.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingDownloadProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
        l.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingDownloadProgressButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        l.g(context, "context");
    }
}
