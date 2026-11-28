package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/common/SwipingTrackActionButton;", "Lcom/apple/android/music/common/SwipingAddDownloadStateButton;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getBindingLayoutId", "()I", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SwipingTrackActionButton extends SwipingAddDownloadStateButton {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f40699Q = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public TintableImageView f40700M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingTrackActionButton(Context context) {
        super(context, null, 6, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    public static final boolean r(long j10, boolean z10, boolean z11, float f10, int i10) {
        if (com.apple.android.music.download.controller.a.m() || z10 || z11 || f10 > 0.0f || i10 == 4 || i10 == 3) {
            return false;
        }
        if (i10 == 2) {
            return f10 <= 0.0f;
        }
        return p398t8.e.f76164b.a().b(String.valueOf(j10));
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public final void e() {
        if (this.f40700M == null) {
            View viewFindViewById = findViewById(R.id.action_button);
            kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.TintableImageView");
            this.f40700M = (TintableImageView) viewFindViewById;
        }
        TintableImageView tintableImageView = this.f40700M;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.tertiary_label_color));
        }
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public final void g() {
        if (this.f40700M == null) {
            View viewFindViewById = findViewById(R.id.action_button);
            kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.TintableImageView");
            this.f40700M = (TintableImageView) viewFindViewById;
        }
        TintableImageView tintableImageView = this.f40700M;
        if (tintableImageView != null) {
            tintableImageView.setTintColor(getContext().getResources().getColor(R.color.color_primary));
        }
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public int getBindingLayoutId() {
        return R.layout.swiping_view_track_action_button;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingTrackActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingTrackActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
    }
}
