package p119Fa;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC10467u;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Fa.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1375c extends AbstractC10467u {

    /* JADX INFO: renamed from: a */
    public CustomImageView f4162a;

    /* JADX INFO: renamed from: b */
    public CustomTextView f4163b;

    /* JADX INFO: renamed from: c */
    public TextView f4164c;

    /* JADX INFO: renamed from: d */
    public CustomTextView f4165d;

    /* JADX INFO: renamed from: e */
    public FrameLayout f4166e;

    /* JADX INFO: renamed from: f */
    public TintableImageView f4167f;

    /* JADX INFO: renamed from: g */
    public ImageView f4168g;

    /* JADX INFO: renamed from: h */
    public CustomCheckBox f4169h;

    /* JADX INFO: renamed from: i */
    public Monogram f4170i;

    /* JADX INFO: renamed from: j */
    public DownloadProgressButton f4171j;

    /* JADX INFO: renamed from: k */
    public CustomTextView f4172k;

    /* JADX INFO: renamed from: l */
    public ImageView f4173l;

    /* JADX INFO: renamed from: m */
    public ContentArtDancingBarView f4174m;

    /* JADX INFO: renamed from: n */
    public View f4175n;

    @Override // com.airbnb.epoxy.AbstractC10467u
    /* JADX INFO: renamed from: a */
    public final void mo2335a(View itemView) {
        C19981l.m26525g(itemView, "itemView");
        FrameLayout frameLayout = (FrameLayout) itemView.findViewById(R.id.list_profile_icon);
        C19981l.m26525g(frameLayout, "<set-?>");
        this.f4166e = frameLayout;
        CustomImageView customImageView = (CustomImageView) itemView.findViewById(R.id.image);
        C19981l.m26525g(customImageView, "<set-?>");
        this.f4162a = customImageView;
        CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.title);
        C19981l.m26525g(customTextView, "<set-?>");
        this.f4163b = customTextView;
        TextView textView = (TextView) itemView.findViewById(R.id.subtitle);
        C19981l.m26525g(textView, "<set-?>");
        this.f4164c = textView;
        CustomTextView customTextView2 = (CustomTextView) itemView.findViewById(R.id.secondary_subtitle);
        C19981l.m26525g(customTextView2, "<set-?>");
        this.f4165d = customTextView2;
        TintableImageView tintableImageView = (TintableImageView) itemView.findViewById(R.id.track_action_button);
        C19981l.m26525g(tintableImageView, "<set-?>");
        this.f4167f = tintableImageView;
        ImageView imageView = (ImageView) itemView.findViewById(R.id.menu_action_button);
        C19981l.m26525g(imageView, "<set-?>");
        this.f4168g = imageView;
        CustomCheckBox customCheckBox = (CustomCheckBox) itemView.findViewById(R.id.edit_mode_item_check);
        C19981l.m26525g(customCheckBox, "<set-?>");
        this.f4169h = customCheckBox;
        Monogram monogram = (Monogram) itemView.findViewById(R.id.monogram);
        C19981l.m26525g(monogram, "<set-?>");
        this.f4170i = monogram;
        View viewFindViewById = itemView.findViewById(R.id.download_progress);
        C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.download.views.DownloadProgressButton");
        this.f4171j = (DownloadProgressButton) viewFindViewById;
        CustomTextView customTextView3 = (CustomTextView) itemView.findViewById(R.id.eyebrow);
        C19981l.m26525g(customTextView3, "<set-?>");
        this.f4172k = customTextView3;
        ImageView imageView2 = (ImageView) itemView.findViewById(R.id.list_favorite_icon_status);
        C19981l.m26525g(imageView2, "<set-?>");
        this.f4173l = imageView2;
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) itemView.findViewById(R.id.dancing_bar);
        C19981l.m26525g(contentArtDancingBarView, "<set-?>");
        this.f4174m = contentArtDancingBarView;
        this.f4175n = itemView;
    }

    /* JADX INFO: renamed from: b */
    public final void m2349b(float f10, boolean z10) {
        if (z10) {
            ContentArtDancingBarView contentArtDancingBarView = this.f4174m;
            if (contentArtDancingBarView == null) {
                C19981l.m26531m("dancingBar");
                throw null;
            }
            contentArtDancingBarView.setAspectRatio(f10);
        }
        ContentArtDancingBarView contentArtDancingBarView2 = this.f4174m;
        if (contentArtDancingBarView2 == null) {
            C19981l.m26531m("dancingBar");
            throw null;
        }
        contentArtDancingBarView2.setVisibility(z10 ? 0 : 8);
        ContentArtDancingBarView contentArtDancingBarView3 = this.f4174m;
        if (contentArtDancingBarView3 != null) {
            contentArtDancingBarView3.setPlaying(z10);
        } else {
            C19981l.m26531m("dancingBar");
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final DownloadProgressButton m2350c() {
        DownloadProgressButton downloadProgressButton = this.f4171j;
        if (downloadProgressButton != null) {
            return downloadProgressButton;
        }
        C19981l.m26531m("downloadProgressView");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final CustomCheckBox m2351d() {
        CustomCheckBox customCheckBox = this.f4169h;
        if (customCheckBox != null) {
            return customCheckBox;
        }
        C19981l.m26531m("editCheckBox");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final CustomTextView m2352e() {
        CustomTextView customTextView = this.f4172k;
        if (customTextView != null) {
            return customTextView;
        }
        C19981l.m26531m("eyeBrow");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final ImageView m2353f() {
        ImageView imageView = this.f4173l;
        if (imageView != null) {
            return imageView;
        }
        C19981l.m26531m("favoriteIcon");
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public final CustomImageView m2354g() {
        CustomImageView customImageView = this.f4162a;
        if (customImageView != null) {
            return customImageView;
        }
        C19981l.m26531m(TtmlNode.TAG_IMAGE);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final FrameLayout m2355h() {
        FrameLayout frameLayout = this.f4166e;
        if (frameLayout != null) {
            return frameLayout;
        }
        C19981l.m26531m("imageContainer");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public final ImageView m2356i() {
        ImageView imageView = this.f4168g;
        if (imageView != null) {
            return imageView;
        }
        C19981l.m26531m("menuActionButton");
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final Monogram m2357j() {
        Monogram monogram = this.f4170i;
        if (monogram != null) {
            return monogram;
        }
        C19981l.m26531m("monogram");
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public final CustomTextView m2358k() {
        CustomTextView customTextView = this.f4165d;
        if (customTextView != null) {
            return customTextView;
        }
        C19981l.m26531m("secondarySubtitle");
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public final TextView m2359l() {
        TextView textView = this.f4164c;
        if (textView != null) {
            return textView;
        }
        C19981l.m26531m("subTitle");
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public final CustomTextView m2360m() {
        CustomTextView customTextView = this.f4163b;
        if (customTextView != null) {
            return customTextView;
        }
        C19981l.m26531m("title");
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final TintableImageView m2361n() {
        TintableImageView tintableImageView = this.f4167f;
        if (tintableImageView != null) {
            return tintableImageView;
        }
        C19981l.m26531m("trackActionButton");
        throw null;
    }
}
