package com.apple.android.music.download.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AbstractC12158s0;
import com.apple.android.music.utils.C15557f1;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25927m;
import p126Fh.C1434a;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;", "Lcom/apple/android/music/common/views/s0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "loading", "", "setLoading", "(Z)V", "", "progress", "setDownloadProgress", "(F)V", "getLayoutResource", "()I", "layoutResource", "getProgressIconResource", "progressIconResource", "getPauseIconResource", "pauseIconResource", "getTintColor", "tintColor", "getPressedColor", "pressedColor", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SwipingDownloadProgressButton extends AbstractC12158s0 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f44272d = 0;

    /* JADX INFO: renamed from: com.apple.android.music.download.views.SwipingDownloadProgressButton$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12369a<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ float f44274b;

        public C12369a(float f10) {
            this.f44274b = f10;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            int i10 = SwipingDownloadProgressButton.f44272d;
            SwipingDownloadProgressButton swipingDownloadProgressButton = SwipingDownloadProgressButton.this;
            C15557f1.m19410n(swipingDownloadProgressButton.f43869a);
            swipingDownloadProgressButton.setProgress(this.f44274b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingDownloadProgressButton(Context context) {
        super(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    @Override // com.apple.android.music.common.views.AbstractC12158s0
    public int getLayoutResource() {
        return R.layout.swiping_view_download_progress;
    }

    @Override // com.apple.android.music.common.views.AbstractC12158s0
    public int getPauseIconResource() {
        return R.drawable.download_pause;
    }

    @Override // com.apple.android.music.common.views.AbstractC12158s0
    public int getPressedColor() {
        return getContext().getColor(R.color.color_primary);
    }

    @Override // com.apple.android.music.common.views.AbstractC12158s0
    public int getProgressIconResource() {
        return R.drawable.download_play;
    }

    @Override // com.apple.android.music.common.views.AbstractC12158s0
    public int getTintColor() {
        return getContext().getColor(R.color.color_primary);
    }

    public final void setDownloadProgress(float progress) {
        if (progress > 0.0f) {
            AbstractC25927m.m32287g(0).m32296l(C25431a.m31570a()).m32295j(new C12369a(progress), C1434a.f4452e);
        } else {
            setProgress(0.0f);
            C15557f1.m19409m(this.f43869a);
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
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingDownloadProgressButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
    }
}
