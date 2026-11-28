package p828q7;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.lifecycle.AbstractC9138H;
import bi.C10075n;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.model.PreviewProgressView;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.MLArtworkObserver;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CircleProgressView;
import com.apple.android.music.common.views.CircleView;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p028B6.EnumC0244a;
import p149Gj.C1708A;
import p240L7.C3479b;
import p579c8.AbstractC10157h;
import p619e9.C18259a;
import p709j7.EnumC19326a;
import p763m7.C20585d;
import p763m7.C20587f;
import p829q8.AbstractC22469ie;
import p829q8.C21972G0;

/* JADX INFO: renamed from: q7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21860d extends AbstractC10157h<a> {

    /* JADX INFO: renamed from: H */
    public int f71148H;

    /* JADX INFO: renamed from: L */
    public final int f71149L;

    /* JADX INFO: renamed from: M */
    public String f71150M;

    /* JADX INFO: renamed from: Q */
    public String f71151Q;

    /* JADX INFO: renamed from: T */
    public String f71152T;

    /* JADX INFO: renamed from: U */
    public boolean f71153U;

    /* JADX INFO: renamed from: V */
    public boolean f71154V;

    /* JADX INFO: renamed from: W */
    public boolean f71155W;

    /* JADX INFO: renamed from: X */
    public boolean f71156X;

    /* JADX INFO: renamed from: Y */
    public boolean f71157Y;

    /* JADX INFO: renamed from: Z */
    public C20587f f71158Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f71159a0;

    /* JADX INFO: renamed from: b0 */
    public int f71160b0;

    /* JADX INFO: renamed from: c0 */
    public float f71161c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f71162d0;

    /* JADX INFO: renamed from: e0 */
    public float f71163e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f71164f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f71165g0;

    /* JADX INFO: renamed from: h0 */
    public ViewOnClickListenerC10448q0 f71166h0;

    /* JADX INFO: renamed from: i0 */
    public ViewOnClickListenerC10448q0 f71167i0;

    /* JADX INFO: renamed from: j0 */
    public ViewOnClickListenerC10448q0 f71168j0;

    /* JADX INFO: renamed from: k0 */
    public ViewOnClickListenerC10448q0 f71169k0;

    /* JADX INFO: renamed from: l0 */
    public DelegatingCollectionItemView f71170l0;

    /* JADX INFO: renamed from: x */
    public final MediaEntity f71171x;

    /* JADX INFO: renamed from: y */
    public final String f71172y;

    /* JADX INFO: renamed from: q7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC10467u {

        /* JADX INFO: renamed from: a */
        public View f71173a;

        /* JADX INFO: renamed from: b */
        public int f71174b;

        /* JADX INFO: renamed from: c */
        public View f71175c;

        /* JADX INFO: renamed from: d */
        public PreviewProgressView f71176d;

        /* JADX INFO: renamed from: e */
        public CustomTextView f71177e;

        /* JADX INFO: renamed from: f */
        public CustomTextView f71178f;

        /* JADX INFO: renamed from: g */
        public TextView f71179g;

        /* JADX INFO: renamed from: h */
        public CustomImageView f71180h;

        /* JADX INFO: renamed from: i */
        public ContentArtDancingBarView f71181i;

        /* JADX INFO: renamed from: j */
        public ContentArtDancingBarView f71182j;

        /* JADX INFO: renamed from: k */
        public ImageView f71183k;

        /* JADX INFO: renamed from: l */
        public ImageView f71184l;

        /* JADX INFO: renamed from: m */
        public DownloadProgressButton f71185m;

        /* JADX INFO: renamed from: n */
        public CustomCheckBox f71186n;

        /* JADX INFO: renamed from: o */
        public View f71187o;

        /* JADX INFO: renamed from: p */
        public ImageView f71188p;

        /* JADX INFO: renamed from: q */
        public CustomTextView f71189q;

        /* JADX INFO: renamed from: r */
        public CustomImageView f71190r;

        /* JADX INFO: renamed from: s */
        public CustomImageView f71191s;

        /* JADX INFO: renamed from: t */
        public Monogram f71192t;

        /* JADX INFO: renamed from: u */
        public ConstraintLayout f71193u;

        /* JADX INFO: renamed from: v */
        public ConstraintLayout f71194v;

        @Override // com.airbnb.epoxy.AbstractC10467u
        /* JADX INFO: renamed from: a */
        public final void mo2335a(View itemView) {
            C19981l.m26525g(itemView, "itemView");
            CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.chart_playlist_track_position);
            C19981l.m26525g(customTextView, "<set-?>");
            this.f71177e = customTextView;
            CustomTextView customTextView2 = (CustomTextView) itemView.findViewById(R.id.title);
            C19981l.m26525g(customTextView2, "<set-?>");
            this.f71178f = customTextView2;
            TextView textView = (TextView) itemView.findViewById(R.id.subtitle);
            C19981l.m26525g(textView, "<set-?>");
            this.f71179g = textView;
            CustomImageView customImageView = (CustomImageView) itemView.findViewById(R.id.image_view);
            C19981l.m26525g(customImageView, "<set-?>");
            this.f71180h = customImageView;
            CustomImageView customImageView2 = (CustomImageView) itemView.findViewById(R.id.image_view_with_badge);
            C19981l.m26525g(customImageView2, "<set-?>");
            this.f71190r = customImageView2;
            CustomImageView customImageView3 = (CustomImageView) itemView.findViewById(R.id.track_badge);
            C19981l.m26525g(customImageView3, "<set-?>");
            this.f71191s = customImageView3;
            PreviewProgressView previewProgressView = (PreviewProgressView) itemView.findViewById(R.id.preview_progress);
            C19981l.m26525g(previewProgressView, "<set-?>");
            this.f71176d = previewProgressView;
            this.f71181i = (ContentArtDancingBarView) itemView.findViewById(R.id.item_play_view);
            ImageView imageView = (ImageView) itemView.findViewById(R.id.track_action_button);
            C19981l.m26525g(imageView, "<set-?>");
            this.f71183k = imageView;
            ImageView imageView2 = (ImageView) itemView.findViewById(R.id.menu_action_button);
            C19981l.m26525g(imageView2, "<set-?>");
            this.f71184l = imageView2;
            DownloadProgressButton downloadProgressButton = (DownloadProgressButton) itemView.findViewById(R.id.download_progress);
            C19981l.m26525g(downloadProgressButton, "<set-?>");
            this.f71185m = downloadProgressButton;
            CustomCheckBox customCheckBox = (CustomCheckBox) itemView.findViewById(R.id.edit_mode_item_check);
            C19981l.m26525g(customCheckBox, "<set-?>");
            this.f71186n = customCheckBox;
            CustomTextView customTextView3 = (CustomTextView) itemView.findViewById(R.id.track_duration);
            if (customTextView3 == null) {
                customTextView3 = null;
            }
            this.f71189q = customTextView3;
            View viewFindViewById = itemView.findViewById(R.id.collection_list_item);
            C19981l.m26525g(viewFindViewById, "<set-?>");
            this.f71173a = viewFindViewById;
            this.f71174b = m28549k().getPaddingStart();
            m28549k().getPaddingEnd();
            View viewFindViewById2 = itemView.findViewById(R.id.item_artwork_area);
            C19981l.m26525g(viewFindViewById2, "<set-?>");
            this.f71175c = viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.divider);
            C19981l.m26525g(viewFindViewById3, "<set-?>");
            this.f71187o = viewFindViewById3;
            ImageView imageView3 = (ImageView) itemView.findViewById(R.id.list_favorite_icon_status);
            C19981l.m26525g(imageView3, "<set-?>");
            this.f71188p = imageView3;
            Monogram monogram = (Monogram) itemView.findViewById(R.id.track_badge_monogram);
            C19981l.m26525g(monogram, "<set-?>");
            this.f71192t = monogram;
            ConstraintLayout constraintLayout = (ConstraintLayout) itemView.findViewById(R.id.badge_artworkarea);
            C19981l.m26525g(constraintLayout, "<set-?>");
            this.f71193u = constraintLayout;
            this.f71182j = (ContentArtDancingBarView) itemView.findViewById(R.id.item_play_view_badge);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) itemView.findViewById(R.id.stacked_reactions);
            C19981l.m26525g(constraintLayout2, "<set-?>");
            this.f71194v = constraintLayout2;
        }

        /* JADX INFO: renamed from: b */
        public final CustomTextView m28540b() {
            CustomTextView customTextView = this.f71177e;
            if (customTextView != null) {
                return customTextView;
            }
            C19981l.m26531m("chartNumber");
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public final DownloadProgressButton m28541c() {
            DownloadProgressButton downloadProgressButton = this.f71185m;
            if (downloadProgressButton != null) {
                return downloadProgressButton;
            }
            C19981l.m26531m("downloadProgressView");
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public final CustomCheckBox m28542d() {
            CustomCheckBox customCheckBox = this.f71186n;
            if (customCheckBox != null) {
                return customCheckBox;
            }
            C19981l.m26531m("editCheckBox");
            throw null;
        }

        /* JADX INFO: renamed from: e */
        public final CustomImageView m28543e() {
            CustomImageView customImageView = this.f71180h;
            if (customImageView != null) {
                return customImageView;
            }
            C19981l.m26531m("imageView");
            throw null;
        }

        /* JADX INFO: renamed from: f */
        public final CustomImageView m28544f(boolean z10) {
            if (!z10) {
                m28543e().setVisibility(0);
                ConstraintLayout constraintLayout = this.f71193u;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                    return m28543e();
                }
                C19981l.m26531m("badgeArtworkArea");
                throw null;
            }
            m28543e().setVisibility(8);
            ConstraintLayout constraintLayout2 = this.f71193u;
            if (constraintLayout2 == null) {
                C19981l.m26531m("badgeArtworkArea");
                throw null;
            }
            constraintLayout2.setVisibility(0);
            CustomImageView customImageView = this.f71190r;
            if (customImageView != null) {
                return customImageView;
            }
            C19981l.m26531m("imageViewWithBadge");
            throw null;
        }

        /* JADX INFO: renamed from: g */
        public final ConstraintLayout m28545g() {
            ConstraintLayout constraintLayout = this.f71194v;
            if (constraintLayout != null) {
                return constraintLayout;
            }
            C19981l.m26531m(Association.REACTIONS_ASSOCIATION_KEY);
            throw null;
        }

        /* JADX INFO: renamed from: h */
        public final CustomTextView m28546h() {
            CustomTextView customTextView = this.f71178f;
            if (customTextView != null) {
                return customTextView;
            }
            C19981l.m26531m("title");
            throw null;
        }

        /* JADX INFO: renamed from: i */
        public final ImageView m28547i() {
            ImageView imageView = this.f71183k;
            if (imageView != null) {
                return imageView;
            }
            C19981l.m26531m("trackActionButton");
            throw null;
        }

        /* JADX INFO: renamed from: j */
        public final CustomImageView m28548j() {
            CustomImageView customImageView = this.f71191s;
            if (customImageView != null) {
                return customImageView;
            }
            C19981l.m26531m("trackBadgeView");
            throw null;
        }

        /* JADX INFO: renamed from: k */
        public final View m28549k() {
            View view = this.f71173a;
            if (view != null) {
                return view;
            }
            C19981l.m26531m("view");
            throw null;
        }
    }

    public AbstractC21860d(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        this.f71171x = mediaEntity;
        this.f71172y = mediaEntity.getId();
        this.f71148H = -1;
        this.f71149L = 100;
        this.f71150M = "";
        this.f71151Q = "";
        this.f71152T = "";
        this.f71157Y = true;
    }

    /* JADX INFO: renamed from: K */
    public static void m28532K(a holder, boolean z10) {
        C19981l.m26525g(holder, "holder");
        holder.m28544f(z10).setImageDrawable(null);
        holder.m28544f(z10).m15765k();
        holder.m28548j().setImageDrawable(null);
        holder.m28548j().m15765k();
    }

    /* JADX WARN: Code duplicated, block: B:179:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:193:0x0424  */
    /* JADX WARN: Code duplicated, block: B:269:0x0580  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v110 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32, types: [com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes] */
    /* JADX WARN: Type inference failed for: r5v42, types: [q8.ie] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(a holder) throws Throwable {
        ContentArtDancingBarView contentArtDancingBarView;
        boolean z10;
        boolean z11;
        Map<String, Association> associations;
        Association association;
        boolean z12;
        Attributes attributes;
        Map<String, Association> associations2;
        Association association2;
        AbstractC9138H<String[]> liveImageUrls;
        AbstractC9138H<String[]> liveImageUrls2;
        boolean z13;
        Map<String, Association> associations3;
        Association association3;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Map<String, Association> associations4;
        Association association4;
        MediaEntity[] entities2;
        C19981l.m26525g(holder, "holder");
        super.mo2334i(holder);
        C20587f c20587fM27135d = this.f71158Z;
        if (c20587fM27135d == null) {
            int i10 = C20587f.f66800k;
            c20587fM27135d = C20587f.a.m27135d();
        }
        String strM19354r = "";
        if (this.f71148H > 0) {
            holder.m28540b().setText(String.valueOf(this.f71148H));
            holder.m28540b().setVisibility(0);
        } else {
            holder.m28540b().setText("");
            holder.m28540b().setVisibility(8);
        }
        if (mo28535M()) {
            holder.m28542d().setEnabled(true);
            holder.m28546h().setEnabled(true);
            holder.m28549k().setEnabled(true);
        } else {
            holder.m28542d().setEnabled(false);
            holder.m28546h().setEnabled(false);
            holder.m28549k().setEnabled(false);
        }
        CustomTextView customTextViewM28546h = holder.m28546h();
        String str = this.f71150M;
        MediaEntity mediaEntity2 = this.f71171x;
        C15566i1.m19451s(customTextViewM28546h, str, mediaEntity2.isExplicit());
        Throwable th2 = null;
        if (C1708A.m2860Q(this.f71151Q)) {
            TextView textView = holder.f71179g;
            if (textView == null) {
                C19981l.m26531m("subtitle");
                throw null;
            }
            textView.setVisibility(8);
        } else {
            TextView textView2 = holder.f71179g;
            if (textView2 == null) {
                C19981l.m26531m("subtitle");
                throw null;
            }
            textView2.setText(this.f71151Q);
        }
        CustomTextView customTextView = holder.f71189q;
        if (customTextView != null) {
            customTextView.setText(this.f71152T);
            List listM2870a0 = C1708A.m2870a0(this.f71152T, new String[]{":"}, 6);
            int size = listM2870a0.size();
            if (size != 1) {
                if (size == 2) {
                    int i11 = Integer.parseInt((String) listM2870a0.get(0));
                    int i12 = Integer.parseInt((String) listM2870a0.get(1));
                    Context context = customTextView.getContext();
                    C19981l.m26524f(context, "getContext(...)");
                    strM19354r = C15501J.m19354r(context, i11, i12);
                } else if (size == 3) {
                    int i13 = Integer.parseInt((String) listM2870a0.get(0));
                    int i14 = Integer.parseInt((String) listM2870a0.get(1));
                    int i15 = Integer.parseInt((String) listM2870a0.get(2));
                    Context context2 = customTextView.getContext();
                    C19981l.m26524f(context2, "getContext(...)");
                    strM19354r = C15501J.m19353q(context2, i13, i14, i15);
                }
            }
            customTextView.setContentDescription(strM19354r);
        }
        mediaEntity2.getTitle();
        System.identityHashCode(mediaEntity2);
        Meta meta = mediaEntity2.getMeta();
        Objects.toString((meta == null || (associations4 = meta.getAssociations()) == null || (association4 = associations4.get("collaborators")) == null || (entities2 = association4.getEntities()) == null) ? null : (MediaEntity) C10075n.m14363W(0, entities2));
        Meta meta2 = mediaEntity2.getMeta();
        CollectionItemView collectionItemView$default = (meta2 == null || (associations3 = meta2.getAssociations()) == null || (association3 = associations3.get("collaborators")) == null || (entities = association3.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14363W(0, entities)) == null) ? null : MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
        if (collectionItemView$default == null || !(z13 = this.f71165g0)) {
            m28532K(holder, this.f71165g0);
        } else {
            m28532K(holder, z13);
            holder.m28544f(this.f71165g0).setAspectRatio(mediaEntity2.getImageAspectRatio());
            String imageUrl = collectionItemView$default.getImageUrl();
            if (imageUrl == null) {
                holder.m28548j().setVisibility(8);
                Monogram monogram = holder.f71192t;
                if (monogram == null) {
                    C19981l.m26531m("trackBadgeMonogram");
                    throw null;
                }
                monogram.setVisibility(0);
                Monogram monogram2 = holder.f71192t;
                if (monogram2 == null) {
                    C19981l.m26531m("trackBadgeMonogram");
                    throw null;
                }
                monogram2.setUserName(collectionItemView$default.getTitle());
            } else {
                holder.m28548j().setVisibility(0);
                C21972G0.m28622m(new C18259a(), holder.m28548j(), imageUrl, collectionItemView$default, EnumC19326a.BOUNDED_BOX, EnumC12444i0.CIRCLE, null, 0, null, 0.0f, null);
            }
        }
        if (mo28536N()) {
            ImageView imageView = holder.f71188p;
            if (imageView == null) {
                C19981l.m26531m("favoriteImageView");
                throw null;
            }
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = holder.f71188p;
            if (imageView2 == null) {
                C19981l.m26531m("favoriteImageView");
                throw null;
            }
            imageView2.setVisibility(4);
        }
        holder.m28543e().setAspectRatio(mediaEntity2.getImageAspectRatio());
        holder.m28543e().setImageDrawable(null);
        holder.m28543e().m15765k();
        CollectionItemView collectionItemView = mediaEntity2.toCollectionItemView(null);
        if (collectionItemView != null) {
            DelegatingCollectionItemView delegatingCollectionItemView = this.f71170l0;
            if (delegatingCollectionItemView != null && (liveImageUrls = delegatingCollectionItemView.getLiveImageUrls()) != null) {
                liveImageUrls.removeObservers(this);
            }
            this.f71170l0 = new DelegatingCollectionItemView(collectionItemView);
            DelegatingCollectionItemView delegatingCollectionItemView2 = this.f71170l0;
            if (delegatingCollectionItemView2 != null && (liveImageUrls2 = delegatingCollectionItemView2.getLiveImageUrls()) != null) {
                CustomImageView customImageViewM28544f = holder.m28544f(this.f71165g0);
                DelegatingCollectionItemView delegatingCollectionItemView3 = this.f71170l0;
                C19981l.m26522d(delegatingCollectionItemView3);
                liveImageUrls2.observe(this, new MLArtworkObserver(customImageViewM28544f, delegatingCollectionItemView3, EnumC19326a.BOUNDED_BOX));
            }
            DelegatingCollectionItemView delegatingCollectionItemView4 = this.f71170l0;
            if (delegatingCollectionItemView4 != null) {
                delegatingCollectionItemView4.notifyInitialImageUrl();
            }
        } else {
            th2 = null;
        }
        if (this.f71165g0) {
            contentArtDancingBarView = holder.f71182j;
            if (contentArtDancingBarView == null) {
                C19981l.m26531m("showPlayingViewWithBadge");
                throw th2;
            }
        } else {
            contentArtDancingBarView = holder.f71181i;
            if (contentArtDancingBarView == null) {
                C19981l.m26531m("showPlayingView");
                throw th2;
            }
        }
        contentArtDancingBarView.setPlaying(this.f71153U);
        if (mo28534L()) {
            holder.m28542d().setVisibility(0);
            holder.m28542d().setChecked(mo28538P());
            holder.m28545g().setVisibility(8);
            if (mo28537O()) {
                PreviewProgressView previewProgressView = holder.f71176d;
                if (previewProgressView == null) {
                    C19981l.m26531m("previewProgressView");
                    throw th2;
                }
                previewProgressView.setVisibility(0);
                PreviewProgressView previewProgressView2 = holder.f71176d;
                if (previewProgressView2 == null) {
                    C19981l.m26531m("previewProgressView");
                    throw th2;
                }
                previewProgressView2.setPreviewProgress(this.f71163e0);
            } else {
                PreviewProgressView previewProgressView3 = holder.f71176d;
                if (previewProgressView3 == null) {
                    C19981l.m26531m("previewProgressView");
                    throw th2;
                }
                previewProgressView3.setVisibility(8);
            }
        } else {
            holder.m28542d().setVisibility(8);
        }
        if (mo28534L()) {
            holder.m28547i().setVisibility(8);
            holder.m28541c().setVisibility(8);
        } else {
            C12357a c12357a = C12357a.f44236a;
            int i16 = this.f71160b0;
            c12357a.getClass();
            int iM16312h = C12357a.m16312h(i16);
            if (this.f71161c0 > 0.0f || this.f71160b0 == 2) {
                holder.m28547i().setVisibility(4);
                holder.m28541c().setVisibility(0);
                holder.m28541c().setDownloadProgress(this.f71161c0);
                holder.m28541c().setContentDescription(TrackActionButton.m15877i(this.f71161c0, holder.m28541c().getContext()));
            } else if (iM16312h != 0) {
                holder.m28547i().setVisibility(0);
                holder.m28547i().setImageDrawable(holder.m28547i().getContext().getDrawable(iM16312h));
                ImageView imageViewM28547i = holder.m28547i();
                C3479b c3479b = C3479b.f11759a;
                Context context3 = holder.m28547i().getContext();
                C19981l.m26524f(context3, "getContext(...)");
                int i17 = this.f71160b0;
                c3479b.getClass();
                imageViewM28547i.setContentDescription(C3479b.m5405a(context3, i17));
                holder.m28541c().setVisibility(8);
                C3479b.m5406b(holder.m28547i());
            } else {
                holder.m28547i().setVisibility(8);
                holder.m28541c().setVisibility(8);
            }
            Meta meta3 = mediaEntity2.getMeta();
            ?? entities3 = (meta3 == null || (associations2 = meta3.getAssociations()) == null || (association2 = associations2.get(Association.REACTIONS_ASSOCIATION_KEY)) == null) ? th2 : association2.getEntities();
            LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
            ?? r10 = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : th2;
            int containerCollaboratorStatus = r10 != 0 ? r10.getContainerCollaboratorStatus() : 0;
            LibraryAttributes libraryAttributes2 = mediaEntity2.getLibraryAttributes();
            ?? r11 = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : th2;
            boolean z14 = (r11 != 0 ? r11.getIsFromCollaborativeContainer() : false) && (EnumC0244a.Host.m508a() == containerCollaboratorStatus || EnumC0244a.ActiveCollaborator.m508a() == containerCollaboratorStatus);
            if (C15564i.m19437t() && z14) {
                if (entities3 == 0) {
                    z12 = true;
                } else {
                    if (entities3.length == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                if (z12) {
                    holder.m28545g().setVisibility(8);
                } else {
                    holder.m28545g().setVisibility(0);
                    ?? r12 = (AbstractC22469ie) C8878g.m11712a(holder.m28545g());
                    if (r12 != 0) {
                        MediaEntity mediaEntity3 = (MediaEntity) C10075n.m14363W(0, entities3);
                        r12.mo28934q0((mediaEntity3 == null || (attributes = mediaEntity3.getAttributes()) == null) ? th2 : attributes.getReaction());
                    }
                    if (r12 != 0) {
                        r12.mo28935r0(Math.min(entities3.length, 3));
                    }
                    holder.m28545g().setOnClickListener(this.f71169k0);
                }
            } else {
                holder.m28545g().setVisibility(8);
            }
        }
        holder.m28549k().setOnClickListener(this.f71166h0);
        holder.m28549k().setOnLongClickListener(this.f71167i0);
        if (mo28534L()) {
            ImageView imageView3 = holder.f71184l;
            if (imageView3 == null) {
                C19981l.m26531m("menuActionButton");
                throw th2;
            }
            imageView3.setVisibility(8);
        } else {
            ImageView imageView4 = holder.f71184l;
            if (imageView4 == null) {
                C19981l.m26531m("menuActionButton");
                throw th2;
            }
            imageView4.setVisibility(0);
            ImageView imageView5 = holder.f71184l;
            if (imageView5 == null) {
                C19981l.m26531m("menuActionButton");
                throw th2;
            }
            imageView5.setOnClickListener(this.f71168j0);
        }
        if (mo28534L()) {
            TypedValue typedValue = new TypedValue();
            z10 = true;
            holder.m28549k().getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
            holder.m28549k().setBackground(holder.m28549k().getContext().getDrawable(typedValue.resourceId));
        } else {
            C20585d.a aVarM27127c = c20587fM27135d.m27127c();
            C20585d c20585dMo26707a = c20587fM27135d.mo26707a();
            holder.m28549k().setBackground(C15566i1.m19447C(holder.m28549k(), c20585dMo26707a.f66783h));
            CustomTextView customTextViewM28546h2 = holder.m28546h();
            ColorStateList colorStateList = aVarM27127c.f66792f;
            customTextViewM28546h2.setTextColor(colorStateList);
            holder.m28540b().setTextColor(colorStateList);
            TextView textView3 = holder.f71179g;
            if (textView3 == null) {
                C19981l.m26531m("subtitle");
                throw th2;
            }
            ColorStateList colorStateList2 = aVarM27127c.f66793g;
            textView3.setTextColor(colorStateList2);
            CustomTextView customTextView2 = holder.f71189q;
            if (customTextView2 != null) {
                customTextView2.setTextColor(colorStateList2);
            }
            View view = holder.f71187o;
            if (view == null) {
                C19981l.m26531m("divider");
                throw th2;
            }
            view.setBackgroundColor(c20585dMo26707a.f66786k);
            DownloadProgressButton downloadProgressButtonM28541c = holder.m28541c();
            CircleView circleView = downloadProgressButtonM28541c.f43803b;
            int i18 = aVarM27127c.f66788b;
            if (circleView != null) {
                circleView.setColor(i18);
            }
            CircleProgressView circleProgressView = downloadProgressButtonM28541c.f43804c;
            int i19 = aVarM27127c.f66787a;
            if (circleProgressView != null) {
                circleProgressView.setTintColor(i19);
            }
            ProgressBar progressBar = downloadProgressButtonM28541c.f43805d;
            if (progressBar != null) {
                progressBar.getIndeterminateDrawable().setColorFilter(i19, PorterDuff.Mode.SRC_ATOP);
            }
            holder.m28546h().setExplicitBadgeColor(Integer.valueOf(i18));
            int i20 = C20587f.f66800k;
            ImageView imageView6 = holder.f71184l;
            if (imageView6 == null) {
                C19981l.m26531m("menuActionButton");
                throw th2;
            }
            ColorStateList colorStateList3 = aVarM27127c.f66794h;
            C20587f.a.m27133b(colorStateList3, imageView6);
            C20587f.a.m27133b(colorStateList3, holder.m28547i());
            ImageView imageView7 = holder.f71188p;
            if (imageView7 == null) {
                C19981l.m26531m("favoriteImageView");
                throw th2;
            }
            C20587f.a.m27133b(colorStateList3, imageView7);
            Meta meta4 = mediaEntity2.getMeta();
            ?? entities4 = (meta4 == null || (associations = meta4.getAssociations()) == null || (association = associations.get(Association.REACTIONS_ASSOCIATION_KEY)) == null) ? th2 : association.getEntities();
            LibraryAttributes libraryAttributes3 = mediaEntity2.getLibraryAttributes();
            ?? r13 = libraryAttributes3 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes3 : th2;
            int containerCollaboratorStatus2 = r13 != 0 ? r13.getContainerCollaboratorStatus() : 0;
            LibraryAttributes libraryAttributes4 = mediaEntity2.getLibraryAttributes();
            ?? r14 = libraryAttributes4 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes4 : th2;
            boolean z15 = (r14 != 0 ? r14.getIsFromCollaborativeContainer() : false) && (EnumC0244a.Host.m508a() == containerCollaboratorStatus2 || EnumC0244a.ActiveCollaborator.m508a() == containerCollaboratorStatus2);
            if (C15564i.m19437t() && z15) {
                if (entities4 == 0) {
                    z11 = true;
                } else {
                    if (entities4.length == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                if (!z11) {
                    List listM14356P = C10075n.m14356P(new ImageView[]{(ImageView) holder.m28545g().findViewById(R.id.reaction_bottom), (ImageView) holder.m28545g().findViewById(R.id.reaction_mid), (ImageView) holder.m28545g().findViewById(R.id.platter_top)});
                    if (!listM14356P.isEmpty()) {
                        ImageView[] imageViewArr = (ImageView[]) listM14356P.toArray(new ImageView[0]);
                        C20587f.a.m27133b(aVarM27127c.f66795i, (ImageView[]) Arrays.copyOf(imageViewArr, imageViewArr.length));
                    }
                }
            }
            z10 = true;
        }
        C21972G0.m28628s(holder.m28546h(), mediaEntity2, (mo28539Q() || !mo28535M()) ? z10 : false);
        TextView textView4 = holder.f71179g;
        if (textView4 != null) {
            C21972G0.m28628s(textView4, mediaEntity2, (mo28539Q() || !mo28535M()) ? z10 : false);
        } else {
            C19981l.m26531m("subtitle");
            throw th2;
        }
    }

    /* JADX INFO: renamed from: L */
    public abstract boolean mo28534L();

    /* JADX INFO: renamed from: M */
    public abstract boolean mo28535M();

    /* JADX INFO: renamed from: N */
    public abstract boolean mo28536N();

    /* JADX INFO: renamed from: O */
    public abstract boolean mo28537O();

    /* JADX INFO: renamed from: P */
    public abstract boolean mo28538P();

    /* JADX INFO: renamed from: Q */
    public abstract boolean mo28539Q();
}
