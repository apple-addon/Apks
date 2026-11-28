package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/common/SwipingPageHeaderActionButton;", "Lcom/apple/android/music/common/SwipingAddDownloadStateButton;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getBindingLayoutId", "()I", "", "isDownloading", "", "setDownloading", "(Z)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class SwipingPageHeaderActionButton extends SwipingAddDownloadStateButton {

    /* JADX INFO: renamed from: M */
    public View f41885M;

    /* JADX INFO: renamed from: Q */
    public TintableImageView f41886Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingPageHeaderActionButton(Context context) {
        super(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    /* JADX INFO: renamed from: e */
    public final void mo15860e() {
        m15875r();
        View view = this.f41885M;
        if (view != null && view != null) {
            view.setBackground(getContext().getDrawable(R.drawable.rounded_corners_textview_disabled));
        }
        TintableImageView tintableImageView = this.f41886Q;
        if (tintableImageView == null || tintableImageView == null) {
            return;
        }
        tintableImageView.setTintColor(getContext().getColor(R.color.system_light_gray_2));
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    /* JADX INFO: renamed from: f */
    public final void mo15861f() {
        MediaEntity item;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        MediaEntity item2 = getItem();
        if ((item2 == null || (libraryAttributes2 = item2.getLibraryAttributes()) == null || !libraryAttributes2.getIsDownloaded()) && (item = getItem()) != null && (libraryAttributes = item.getLibraryAttributes()) != null && libraryAttributes.getInMyLibrary()) {
            setNewState(2);
        }
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    /* JADX INFO: renamed from: g */
    public final void mo15862g() {
        m15875r();
        View view = this.f41885M;
        if (view != null && view != null) {
            view.setBackground(getContext().getDrawable(R.drawable.rounded_corners_textview));
        }
        TintableImageView tintableImageView = this.f41886Q;
        if (tintableImageView == null || tintableImageView == null) {
            return;
        }
        tintableImageView.setTintColor(getContext().getColor(R.color.color_primary));
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public int getBindingLayoutId() {
        return R.layout.swiping_view_page_header_action_button;
    }

    /* JADX INFO: renamed from: r */
    public final void m15875r() {
        if (this.f41885M == null) {
            this.f41885M = findViewById(R.id.headers_multistate_pink_button);
        }
        if (this.f41886Q == null) {
            View viewFindViewById = findViewById(R.id.state_download);
            C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.TintableImageView");
            this.f41886Q = (TintableImageView) viewFindViewById;
        }
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public void setDownloading(boolean isDownloading) {
        LibraryAttributes libraryAttributes;
        MediaEntity item = getItem();
        if (item == null || (libraryAttributes = item.getLibraryAttributes()) == null || !libraryAttributes.getInMyLibrary()) {
            return;
        }
        super.setDownloading(isDownloading);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingPageHeaderActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipingPageHeaderActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
    }
}
