package p828q7;

import android.view.View;
import android.widget.ImageView;
import com.airbnb.epoxy.AbstractC10467u;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.IndexDancingBarView;
import com.apple.android.music.download.views.DownloadProgressButton;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: q7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21857a extends AbstractC10467u {

    /* JADX INFO: renamed from: a */
    public View f71106a;

    /* JADX INFO: renamed from: b */
    public CustomTextView f71107b;

    /* JADX INFO: renamed from: c */
    public CustomTextView f71108c;

    /* JADX INFO: renamed from: d */
    public ImageView f71109d;

    /* JADX INFO: renamed from: e */
    public ImageView f71110e;

    /* JADX INFO: renamed from: f */
    public IndexDancingBarView f71111f;

    /* JADX INFO: renamed from: g */
    public DownloadProgressButton f71112g;

    /* JADX INFO: renamed from: h */
    public ImageView f71113h;

    /* JADX INFO: renamed from: i */
    public ImageView f71114i;

    /* JADX INFO: renamed from: j */
    public ImageView f71115j;

    /* JADX INFO: renamed from: k */
    public DownloadProgressButton f71116k;

    /* JADX INFO: renamed from: l */
    public CustomCheckBox f71117l;

    /* JADX INFO: renamed from: m */
    public View f71118m;

    /* JADX INFO: renamed from: n */
    public CustomTextView f71119n;

    @Override // com.airbnb.epoxy.AbstractC10467u
    /* JADX INFO: renamed from: a */
    public final void mo2335a(View itemView) {
        C19981l.m26525g(itemView, "itemView");
        CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.title);
        C19981l.m26525g(customTextView, "<set-?>");
        this.f71107b = customTextView;
        CustomTextView customTextView2 = (CustomTextView) itemView.findViewById(R.id.subtitle);
        C19981l.m26525g(customTextView2, "<set-?>");
        this.f71108c = customTextView2;
        ImageView imageView = (ImageView) itemView.findViewById(R.id.popularity_indicator);
        C19981l.m26525g(imageView, "<set-?>");
        this.f71109d = imageView;
        ImageView imageView2 = (ImageView) itemView.findViewById(R.id.in_favorites_indicator);
        C19981l.m26525g(imageView2, "<set-?>");
        this.f71110e = imageView2;
        IndexDancingBarView indexDancingBarView = (IndexDancingBarView) itemView.findViewById(R.id.song_index);
        C19981l.m26525g(indexDancingBarView, "<set-?>");
        this.f71111f = indexDancingBarView;
        DownloadProgressButton downloadProgressButton = (DownloadProgressButton) itemView.findViewById(R.id.preview_progress);
        C19981l.m26525g(downloadProgressButton, "<set-?>");
        this.f71112g = downloadProgressButton;
        ImageView imageView3 = (ImageView) itemView.findViewById(R.id.track_action_button);
        C19981l.m26525g(imageView3, "<set-?>");
        this.f71113h = imageView3;
        ImageView imageView4 = (ImageView) itemView.findViewById(R.id.menu_action_button);
        C19981l.m26525g(imageView4, "<set-?>");
        this.f71114i = imageView4;
        ImageView imageView5 = (ImageView) itemView.findViewById(R.id.video_glyph);
        C19981l.m26525g(imageView5, "<set-?>");
        this.f71115j = imageView5;
        DownloadProgressButton downloadProgressButton2 = (DownloadProgressButton) itemView.findViewById(R.id.download_progress);
        C19981l.m26525g(downloadProgressButton2, "<set-?>");
        this.f71116k = downloadProgressButton2;
        CustomCheckBox customCheckBox = (CustomCheckBox) itemView.findViewById(R.id.edit_mode_item_check);
        C19981l.m26525g(customCheckBox, "<set-?>");
        this.f71117l = customCheckBox;
        CustomTextView customTextView3 = (CustomTextView) itemView.findViewById(R.id.track_duration);
        if (customTextView3 == null) {
            customTextView3 = null;
        }
        this.f71119n = customTextView3;
        View viewFindViewById = itemView.findViewById(R.id.collection_list_item);
        C19981l.m26525g(viewFindViewById, "<set-?>");
        this.f71106a = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.divider);
        C19981l.m26525g(viewFindViewById2, "<set-?>");
        this.f71118m = viewFindViewById2;
    }

    /* JADX INFO: renamed from: b */
    public final DownloadProgressButton m28514b() {
        DownloadProgressButton downloadProgressButton = this.f71116k;
        if (downloadProgressButton != null) {
            return downloadProgressButton;
        }
        C19981l.m26531m("downloadProgressView");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final CustomCheckBox m28515c() {
        CustomCheckBox customCheckBox = this.f71117l;
        if (customCheckBox != null) {
            return customCheckBox;
        }
        C19981l.m26531m("editCheckBox");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final ImageView m28516d() {
        ImageView imageView = this.f71114i;
        if (imageView != null) {
            return imageView;
        }
        C19981l.m26531m("menuActionButton");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final IndexDancingBarView m28517e() {
        IndexDancingBarView indexDancingBarView = this.f71111f;
        if (indexDancingBarView != null) {
            return indexDancingBarView;
        }
        C19981l.m26531m("showPlayingView");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final CustomTextView m28518f() {
        CustomTextView customTextView = this.f71108c;
        if (customTextView != null) {
            return customTextView;
        }
        C19981l.m26531m("subtitle");
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public final CustomTextView m28519g() {
        CustomTextView customTextView = this.f71107b;
        if (customTextView != null) {
            return customTextView;
        }
        C19981l.m26531m("title");
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final ImageView m28520h() {
        ImageView imageView = this.f71113h;
        if (imageView != null) {
            return imageView;
        }
        C19981l.m26531m("trackActionButton");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public final View m28521i() {
        View view = this.f71106a;
        if (view != null) {
            return view;
        }
        C19981l.m26531m("view");
        throw null;
    }
}
