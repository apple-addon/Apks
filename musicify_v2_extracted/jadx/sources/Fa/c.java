package Fa;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC3243u;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC3243u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CustomImageView f4147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CustomTextView f4148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f4149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CustomTextView f4150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f4151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TintableImageView f4152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f4153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CustomCheckBox f4154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Monogram f4155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DownloadProgressButton f4156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CustomTextView f4157k;
    public ImageView l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ContentArtDancingBarView f4158m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f4159n;

    @Override // com.airbnb.epoxy.AbstractC3243u
    public final void a(View itemView) {
        kotlin.jvm.internal.l.g(itemView, "itemView");
        FrameLayout frameLayout = (FrameLayout) itemView.findViewById(R.id.list_profile_icon);
        kotlin.jvm.internal.l.g(frameLayout, "<set-?>");
        this.f4151e = frameLayout;
        CustomImageView customImageView = (CustomImageView) itemView.findViewById(R.id.image);
        kotlin.jvm.internal.l.g(customImageView, "<set-?>");
        this.f4147a = customImageView;
        CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.title);
        kotlin.jvm.internal.l.g(customTextView, "<set-?>");
        this.f4148b = customTextView;
        TextView textView = (TextView) itemView.findViewById(R.id.subtitle);
        kotlin.jvm.internal.l.g(textView, "<set-?>");
        this.f4149c = textView;
        CustomTextView customTextView2 = (CustomTextView) itemView.findViewById(R.id.secondary_subtitle);
        kotlin.jvm.internal.l.g(customTextView2, "<set-?>");
        this.f4150d = customTextView2;
        TintableImageView tintableImageView = (TintableImageView) itemView.findViewById(R.id.track_action_button);
        kotlin.jvm.internal.l.g(tintableImageView, "<set-?>");
        this.f4152f = tintableImageView;
        ImageView imageView = (ImageView) itemView.findViewById(R.id.menu_action_button);
        kotlin.jvm.internal.l.g(imageView, "<set-?>");
        this.f4153g = imageView;
        CustomCheckBox customCheckBox = (CustomCheckBox) itemView.findViewById(R.id.edit_mode_item_check);
        kotlin.jvm.internal.l.g(customCheckBox, "<set-?>");
        this.f4154h = customCheckBox;
        Monogram monogram = (Monogram) itemView.findViewById(R.id.monogram);
        kotlin.jvm.internal.l.g(monogram, "<set-?>");
        this.f4155i = monogram;
        View viewFindViewById = itemView.findViewById(R.id.download_progress);
        kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.download.views.DownloadProgressButton");
        this.f4156j = (DownloadProgressButton) viewFindViewById;
        CustomTextView customTextView3 = (CustomTextView) itemView.findViewById(R.id.eyebrow);
        kotlin.jvm.internal.l.g(customTextView3, "<set-?>");
        this.f4157k = customTextView3;
        ImageView imageView2 = (ImageView) itemView.findViewById(R.id.list_favorite_icon_status);
        kotlin.jvm.internal.l.g(imageView2, "<set-?>");
        this.l = imageView2;
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) itemView.findViewById(R.id.dancing_bar);
        kotlin.jvm.internal.l.g(contentArtDancingBarView, "<set-?>");
        this.f4158m = contentArtDancingBarView;
        this.f4159n = itemView;
    }

    public final void b(float f10, boolean z10) {
        if (z10) {
            ContentArtDancingBarView contentArtDancingBarView = this.f4158m;
            if (contentArtDancingBarView == null) {
                kotlin.jvm.internal.l.m("dancingBar");
                throw null;
            }
            contentArtDancingBarView.setAspectRatio(f10);
        }
        ContentArtDancingBarView contentArtDancingBarView2 = this.f4158m;
        if (contentArtDancingBarView2 == null) {
            kotlin.jvm.internal.l.m("dancingBar");
            throw null;
        }
        contentArtDancingBarView2.setVisibility(z10 ? 0 : 8);
        ContentArtDancingBarView contentArtDancingBarView3 = this.f4158m;
        if (contentArtDancingBarView3 != null) {
            contentArtDancingBarView3.setPlaying(z10);
        } else {
            kotlin.jvm.internal.l.m("dancingBar");
            throw null;
        }
    }

    public final DownloadProgressButton c() {
        DownloadProgressButton downloadProgressButton = this.f4156j;
        if (downloadProgressButton != null) {
            return downloadProgressButton;
        }
        kotlin.jvm.internal.l.m("downloadProgressView");
        throw null;
    }

    public final CustomCheckBox d() {
        CustomCheckBox customCheckBox = this.f4154h;
        if (customCheckBox != null) {
            return customCheckBox;
        }
        kotlin.jvm.internal.l.m("editCheckBox");
        throw null;
    }

    public final CustomTextView e() {
        CustomTextView customTextView = this.f4157k;
        if (customTextView != null) {
            return customTextView;
        }
        kotlin.jvm.internal.l.m("eyeBrow");
        throw null;
    }

    public final ImageView f() {
        ImageView imageView = this.l;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.l.m("favoriteIcon");
        throw null;
    }

    public final CustomImageView g() {
        CustomImageView customImageView = this.f4147a;
        if (customImageView != null) {
            return customImageView;
        }
        kotlin.jvm.internal.l.m(TtmlNode.TAG_IMAGE);
        throw null;
    }

    public final FrameLayout h() {
        FrameLayout frameLayout = this.f4151e;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.l.m("imageContainer");
        throw null;
    }

    public final ImageView i() {
        ImageView imageView = this.f4153g;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.l.m("menuActionButton");
        throw null;
    }

    public final Monogram j() {
        Monogram monogram = this.f4155i;
        if (monogram != null) {
            return monogram;
        }
        kotlin.jvm.internal.l.m("monogram");
        throw null;
    }

    public final CustomTextView k() {
        CustomTextView customTextView = this.f4150d;
        if (customTextView != null) {
            return customTextView;
        }
        kotlin.jvm.internal.l.m("secondarySubtitle");
        throw null;
    }

    public final TextView l() {
        TextView textView = this.f4149c;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.l.m("subTitle");
        throw null;
    }

    public final CustomTextView m() {
        CustomTextView customTextView = this.f4148b;
        if (customTextView != null) {
            return customTextView;
        }
        kotlin.jvm.internal.l.m("title");
        throw null;
    }

    public final TintableImageView n() {
        TintableImageView tintableImageView = this.f4152f;
        if (tintableImageView != null) {
            return tintableImageView;
        }
        kotlin.jvm.internal.l.m("trackActionButton");
        throw null;
    }
}
