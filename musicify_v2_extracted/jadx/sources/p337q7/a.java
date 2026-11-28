package p337q7;

import android.view.View;
import android.widget.ImageView;
import com.airbnb.epoxy.AbstractC3243u;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.IndexDancingBarView;
import com.apple.android.music.download.views.DownloadProgressButton;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends AbstractC3243u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f69401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CustomTextView f69402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CustomTextView f69403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f69404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f69405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IndexDancingBarView f69406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public DownloadProgressButton f69407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f69408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f69409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f69410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public DownloadProgressButton f69411k;
    public CustomCheckBox l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f69412m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CustomTextView f69413n;

    @Override // com.airbnb.epoxy.AbstractC3243u
    public final void a(View itemView) {
        l.g(itemView, "itemView");
        CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.title);
        l.g(customTextView, "<set-?>");
        this.f69402b = customTextView;
        CustomTextView customTextView2 = (CustomTextView) itemView.findViewById(R.id.subtitle);
        l.g(customTextView2, "<set-?>");
        this.f69403c = customTextView2;
        ImageView imageView = (ImageView) itemView.findViewById(R.id.popularity_indicator);
        l.g(imageView, "<set-?>");
        this.f69404d = imageView;
        ImageView imageView2 = (ImageView) itemView.findViewById(R.id.in_favorites_indicator);
        l.g(imageView2, "<set-?>");
        this.f69405e = imageView2;
        IndexDancingBarView indexDancingBarView = (IndexDancingBarView) itemView.findViewById(R.id.song_index);
        l.g(indexDancingBarView, "<set-?>");
        this.f69406f = indexDancingBarView;
        DownloadProgressButton downloadProgressButton = (DownloadProgressButton) itemView.findViewById(R.id.preview_progress);
        l.g(downloadProgressButton, "<set-?>");
        this.f69407g = downloadProgressButton;
        ImageView imageView3 = (ImageView) itemView.findViewById(R.id.track_action_button);
        l.g(imageView3, "<set-?>");
        this.f69408h = imageView3;
        ImageView imageView4 = (ImageView) itemView.findViewById(R.id.menu_action_button);
        l.g(imageView4, "<set-?>");
        this.f69409i = imageView4;
        ImageView imageView5 = (ImageView) itemView.findViewById(R.id.video_glyph);
        l.g(imageView5, "<set-?>");
        this.f69410j = imageView5;
        DownloadProgressButton downloadProgressButton2 = (DownloadProgressButton) itemView.findViewById(R.id.download_progress);
        l.g(downloadProgressButton2, "<set-?>");
        this.f69411k = downloadProgressButton2;
        CustomCheckBox customCheckBox = (CustomCheckBox) itemView.findViewById(R.id.edit_mode_item_check);
        l.g(customCheckBox, "<set-?>");
        this.l = customCheckBox;
        CustomTextView customTextView3 = (CustomTextView) itemView.findViewById(R.id.track_duration);
        if (customTextView3 == null) {
            customTextView3 = null;
        }
        this.f69413n = customTextView3;
        View viewFindViewById = itemView.findViewById(R.id.collection_list_item);
        l.g(viewFindViewById, "<set-?>");
        this.f69401a = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.divider);
        l.g(viewFindViewById2, "<set-?>");
        this.f69412m = viewFindViewById2;
    }

    public final DownloadProgressButton b() {
        DownloadProgressButton downloadProgressButton = this.f69411k;
        if (downloadProgressButton != null) {
            return downloadProgressButton;
        }
        l.m("downloadProgressView");
        throw null;
    }

    public final CustomCheckBox c() {
        CustomCheckBox customCheckBox = this.l;
        if (customCheckBox != null) {
            return customCheckBox;
        }
        l.m("editCheckBox");
        throw null;
    }

    public final ImageView d() {
        ImageView imageView = this.f69409i;
        if (imageView != null) {
            return imageView;
        }
        l.m("menuActionButton");
        throw null;
    }

    public final IndexDancingBarView e() {
        IndexDancingBarView indexDancingBarView = this.f69406f;
        if (indexDancingBarView != null) {
            return indexDancingBarView;
        }
        l.m("showPlayingView");
        throw null;
    }

    public final CustomTextView f() {
        CustomTextView customTextView = this.f69403c;
        if (customTextView != null) {
            return customTextView;
        }
        l.m("subtitle");
        throw null;
    }

    public final CustomTextView g() {
        CustomTextView customTextView = this.f69402b;
        if (customTextView != null) {
            return customTextView;
        }
        l.m("title");
        throw null;
    }

    public final ImageView h() {
        ImageView imageView = this.f69408h;
        if (imageView != null) {
            return imageView;
        }
        l.m("trackActionButton");
        throw null;
    }

    public final View i() {
        View view = this.f69401a;
        if (view != null) {
            return view;
        }
        l.m("view");
        throw null;
    }
}
