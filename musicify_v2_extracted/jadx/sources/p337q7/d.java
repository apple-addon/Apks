package p337q7;

import Gj.A;
import L7.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.lifecycle.H;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.q0;
import com.apple.android.music.EnumC3607i0;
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
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.J;
import com.apple.android.music.utils.i1;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p042bi.n;
import p054c8.h;
import p258m7.f;
import p338q8.AbstractC5949ie;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends h<a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f69441H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f69442L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f69443M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f69444Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f69445T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f69446U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f69447V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f69448W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f69449X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f69450Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public f f69451Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f69452a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f69453b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f69454c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f69455d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f69456e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f69457f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f69458g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public q0 f69459h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public q0 f69460i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public q0 f69461j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public q0 f69462k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public DelegatingCollectionItemView f69463l0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MediaEntity f69464x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f69465y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f69466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f69467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public View f69468c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PreviewProgressView f69469d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CustomTextView f69470e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CustomTextView f69471f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TextView f69472g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CustomImageView f69473h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public ContentArtDancingBarView f69474i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ContentArtDancingBarView f69475j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ImageView f69476k;
        public ImageView l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public DownloadProgressButton f69477m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public CustomCheckBox f69478n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public View f69479o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public ImageView f69480p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public CustomTextView f69481q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public CustomImageView f69482r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public CustomImageView f69483s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Monogram f69484t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public ConstraintLayout f69485u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public ConstraintLayout f69486v;

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(View itemView) {
            l.g(itemView, "itemView");
            CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.chart_playlist_track_position);
            l.g(customTextView, "<set-?>");
            this.f69470e = customTextView;
            CustomTextView customTextView2 = (CustomTextView) itemView.findViewById(R.id.title);
            l.g(customTextView2, "<set-?>");
            this.f69471f = customTextView2;
            TextView textView = (TextView) itemView.findViewById(R.id.subtitle);
            l.g(textView, "<set-?>");
            this.f69472g = textView;
            CustomImageView customImageView = (CustomImageView) itemView.findViewById(R.id.image_view);
            l.g(customImageView, "<set-?>");
            this.f69473h = customImageView;
            CustomImageView customImageView2 = (CustomImageView) itemView.findViewById(R.id.image_view_with_badge);
            l.g(customImageView2, "<set-?>");
            this.f69482r = customImageView2;
            CustomImageView customImageView3 = (CustomImageView) itemView.findViewById(R.id.track_badge);
            l.g(customImageView3, "<set-?>");
            this.f69483s = customImageView3;
            PreviewProgressView previewProgressView = (PreviewProgressView) itemView.findViewById(R.id.preview_progress);
            l.g(previewProgressView, "<set-?>");
            this.f69469d = previewProgressView;
            this.f69474i = (ContentArtDancingBarView) itemView.findViewById(R.id.item_play_view);
            ImageView imageView = (ImageView) itemView.findViewById(R.id.track_action_button);
            l.g(imageView, "<set-?>");
            this.f69476k = imageView;
            ImageView imageView2 = (ImageView) itemView.findViewById(R.id.menu_action_button);
            l.g(imageView2, "<set-?>");
            this.l = imageView2;
            DownloadProgressButton downloadProgressButton = (DownloadProgressButton) itemView.findViewById(R.id.download_progress);
            l.g(downloadProgressButton, "<set-?>");
            this.f69477m = downloadProgressButton;
            CustomCheckBox customCheckBox = (CustomCheckBox) itemView.findViewById(R.id.edit_mode_item_check);
            l.g(customCheckBox, "<set-?>");
            this.f69478n = customCheckBox;
            CustomTextView customTextView3 = (CustomTextView) itemView.findViewById(R.id.track_duration);
            if (customTextView3 == null) {
                customTextView3 = null;
            }
            this.f69481q = customTextView3;
            View viewFindViewById = itemView.findViewById(R.id.collection_list_item);
            l.g(viewFindViewById, "<set-?>");
            this.f69466a = viewFindViewById;
            this.f69467b = k().getPaddingStart();
            k().getPaddingEnd();
            View viewFindViewById2 = itemView.findViewById(R.id.item_artwork_area);
            l.g(viewFindViewById2, "<set-?>");
            this.f69468c = viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.divider);
            l.g(viewFindViewById3, "<set-?>");
            this.f69479o = viewFindViewById3;
            ImageView imageView3 = (ImageView) itemView.findViewById(R.id.list_favorite_icon_status);
            l.g(imageView3, "<set-?>");
            this.f69480p = imageView3;
            Monogram monogram = (Monogram) itemView.findViewById(R.id.track_badge_monogram);
            l.g(monogram, "<set-?>");
            this.f69484t = monogram;
            ConstraintLayout constraintLayout = (ConstraintLayout) itemView.findViewById(R.id.badge_artworkarea);
            l.g(constraintLayout, "<set-?>");
            this.f69485u = constraintLayout;
            this.f69475j = (ContentArtDancingBarView) itemView.findViewById(R.id.item_play_view_badge);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) itemView.findViewById(R.id.stacked_reactions);
            l.g(constraintLayout2, "<set-?>");
            this.f69486v = constraintLayout2;
        }

        public final CustomTextView b() {
            CustomTextView customTextView = this.f69470e;
            if (customTextView != null) {
                return customTextView;
            }
            l.m("chartNumber");
            throw null;
        }

        public final DownloadProgressButton c() {
            DownloadProgressButton downloadProgressButton = this.f69477m;
            if (downloadProgressButton != null) {
                return downloadProgressButton;
            }
            l.m("downloadProgressView");
            throw null;
        }

        public final CustomCheckBox d() {
            CustomCheckBox customCheckBox = this.f69478n;
            if (customCheckBox != null) {
                return customCheckBox;
            }
            l.m("editCheckBox");
            throw null;
        }

        public final CustomImageView e() {
            CustomImageView customImageView = this.f69473h;
            if (customImageView != null) {
                return customImageView;
            }
            l.m("imageView");
            throw null;
        }

        public final CustomImageView f(boolean z10) {
            if (!z10) {
                e().setVisibility(0);
                ConstraintLayout constraintLayout = this.f69485u;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                    return e();
                }
                l.m("badgeArtworkArea");
                throw null;
            }
            e().setVisibility(8);
            ConstraintLayout constraintLayout2 = this.f69485u;
            if (constraintLayout2 == null) {
                l.m("badgeArtworkArea");
                throw null;
            }
            constraintLayout2.setVisibility(0);
            CustomImageView customImageView = this.f69482r;
            if (customImageView != null) {
                return customImageView;
            }
            l.m("imageViewWithBadge");
            throw null;
        }

        public final ConstraintLayout g() {
            ConstraintLayout constraintLayout = this.f69486v;
            if (constraintLayout != null) {
                return constraintLayout;
            }
            l.m(Association.REACTIONS_ASSOCIATION_KEY);
            throw null;
        }

        public final CustomTextView h() {
            CustomTextView customTextView = this.f69471f;
            if (customTextView != null) {
                return customTextView;
            }
            l.m("title");
            throw null;
        }

        public final ImageView i() {
            ImageView imageView = this.f69476k;
            if (imageView != null) {
                return imageView;
            }
            l.m("trackActionButton");
            throw null;
        }

        public final CustomImageView j() {
            CustomImageView customImageView = this.f69483s;
            if (customImageView != null) {
                return customImageView;
            }
            l.m("trackBadgeView");
            throw null;
        }

        public final View k() {
            View view = this.f69466a;
            if (view != null) {
                return view;
            }
            l.m("view");
            throw null;
        }
    }

    public d(MediaEntity mediaEntity) {
        l.g(mediaEntity, "mediaEntity");
        this.f69464x = mediaEntity;
        this.f69465y = mediaEntity.getId();
        this.f69441H = -1;
        this.f69442L = 100;
        this.f69443M = "";
        this.f69444Q = "";
        this.f69445T = "";
        this.f69450Y = true;
    }

    public static void K(a holder, boolean z10) {
        l.g(holder, "holder");
        holder.f(z10).setImageDrawable(null);
        holder.f(z10).k();
        holder.j().setImageDrawable(null);
        holder.j().k();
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
    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(a holder) throws Throwable {
        ContentArtDancingBarView contentArtDancingBarView;
        boolean z10;
        boolean z11;
        Map<String, Association> associations;
        Association association;
        boolean z12;
        Attributes attributes;
        Map<String, Association> associations2;
        Association association2;
        H<String[]> liveImageUrls;
        H<String[]> liveImageUrls2;
        boolean z13;
        Map<String, Association> associations3;
        Association association3;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Map<String, Association> associations4;
        Association association4;
        MediaEntity[] entities2;
        l.g(holder, "holder");
        super.i(holder);
        f fVarD = this.f69451Z;
        if (fVarD == null) {
            int i10 = f.f65148k;
            fVarD = f.a.d();
        }
        String strR = "";
        if (this.f69441H > 0) {
            holder.b().setText(String.valueOf(this.f69441H));
            holder.b().setVisibility(0);
        } else {
            holder.b().setText("");
            holder.b().setVisibility(8);
        }
        if (M()) {
            holder.d().setEnabled(true);
            holder.h().setEnabled(true);
            holder.k().setEnabled(true);
        } else {
            holder.d().setEnabled(false);
            holder.h().setEnabled(false);
            holder.k().setEnabled(false);
        }
        CustomTextView customTextViewH = holder.h();
        String str = this.f69443M;
        MediaEntity mediaEntity2 = this.f69464x;
        i1.s(customTextViewH, str, mediaEntity2.isExplicit());
        Throwable th2 = null;
        if (A.Q(this.f69444Q)) {
            TextView textView = holder.f69472g;
            if (textView == null) {
                l.m("subtitle");
                throw null;
            }
            textView.setVisibility(8);
        } else {
            TextView textView2 = holder.f69472g;
            if (textView2 == null) {
                l.m("subtitle");
                throw null;
            }
            textView2.setText(this.f69444Q);
        }
        CustomTextView customTextView = holder.f69481q;
        if (customTextView != null) {
            customTextView.setText(this.f69445T);
            List listA0 = A.a0(this.f69445T, new String[]{":"}, 6);
            int size = listA0.size();
            if (size != 1) {
                if (size == 2) {
                    int i11 = Integer.parseInt((String) listA0.get(0));
                    int i12 = Integer.parseInt((String) listA0.get(1));
                    Context context = customTextView.getContext();
                    l.f(context, "getContext(...)");
                    strR = J.r(context, i11, i12);
                } else if (size == 3) {
                    int i13 = Integer.parseInt((String) listA0.get(0));
                    int i14 = Integer.parseInt((String) listA0.get(1));
                    int i15 = Integer.parseInt((String) listA0.get(2));
                    Context context2 = customTextView.getContext();
                    l.f(context2, "getContext(...)");
                    strR = J.q(context2, i13, i14, i15);
                }
            }
            customTextView.setContentDescription(strR);
        }
        mediaEntity2.getTitle();
        System.identityHashCode(mediaEntity2);
        Meta meta = mediaEntity2.getMeta();
        Objects.toString((meta == null || (associations4 = meta.getAssociations()) == null || (association4 = associations4.get("collaborators")) == null || (entities2 = association4.getEntities()) == null) ? null : (MediaEntity) n.W(0, entities2));
        Meta meta2 = mediaEntity2.getMeta();
        CollectionItemView collectionItemView$default = (meta2 == null || (associations3 = meta2.getAssociations()) == null || (association3 = associations3.get("collaborators")) == null || (entities = association3.getEntities()) == null || (mediaEntity = (MediaEntity) n.W(0, entities)) == null) ? null : MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
        if (collectionItemView$default == null || !(z13 = this.f69458g0)) {
            K(holder, this.f69458g0);
        } else {
            K(holder, z13);
            holder.f(this.f69458g0).setAspectRatio(mediaEntity2.getImageAspectRatio());
            String imageUrl = collectionItemView$default.getImageUrl();
            if (imageUrl == null) {
                holder.j().setVisibility(8);
                Monogram monogram = holder.f69484t;
                if (monogram == null) {
                    l.m("trackBadgeMonogram");
                    throw null;
                }
                monogram.setVisibility(0);
                Monogram monogram2 = holder.f69484t;
                if (monogram2 == null) {
                    l.m("trackBadgeMonogram");
                    throw null;
                }
                monogram2.setUserName(collectionItemView$default.getTitle());
            } else {
                holder.j().setVisibility(0);
                G0.m(new p099e9.a(), holder.j(), imageUrl, collectionItemView$default, p199j7.a.BOUNDED_BOX, EnumC3607i0.CIRCLE, null, 0, null, 0.0f, null);
            }
        }
        if (N()) {
            ImageView imageView = holder.f69480p;
            if (imageView == null) {
                l.m("favoriteImageView");
                throw null;
            }
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = holder.f69480p;
            if (imageView2 == null) {
                l.m("favoriteImageView");
                throw null;
            }
            imageView2.setVisibility(4);
        }
        holder.e().setAspectRatio(mediaEntity2.getImageAspectRatio());
        holder.e().setImageDrawable(null);
        holder.e().k();
        CollectionItemView collectionItemView = mediaEntity2.toCollectionItemView(null);
        if (collectionItemView != null) {
            DelegatingCollectionItemView delegatingCollectionItemView = this.f69463l0;
            if (delegatingCollectionItemView != null && (liveImageUrls = delegatingCollectionItemView.getLiveImageUrls()) != null) {
                liveImageUrls.removeObservers(this);
            }
            this.f69463l0 = new DelegatingCollectionItemView(collectionItemView);
            DelegatingCollectionItemView delegatingCollectionItemView2 = this.f69463l0;
            if (delegatingCollectionItemView2 != null && (liveImageUrls2 = delegatingCollectionItemView2.getLiveImageUrls()) != null) {
                CustomImageView customImageViewF = holder.f(this.f69458g0);
                DelegatingCollectionItemView delegatingCollectionItemView3 = this.f69463l0;
                l.d(delegatingCollectionItemView3);
                liveImageUrls2.observe(this, new MLArtworkObserver(customImageViewF, delegatingCollectionItemView3, p199j7.a.BOUNDED_BOX));
            }
            DelegatingCollectionItemView delegatingCollectionItemView4 = this.f69463l0;
            if (delegatingCollectionItemView4 != null) {
                delegatingCollectionItemView4.notifyInitialImageUrl();
            }
        } else {
            th2 = null;
        }
        if (this.f69458g0) {
            contentArtDancingBarView = holder.f69475j;
            if (contentArtDancingBarView == null) {
                l.m("showPlayingViewWithBadge");
                throw th2;
            }
        } else {
            contentArtDancingBarView = holder.f69474i;
            if (contentArtDancingBarView == null) {
                l.m("showPlayingView");
                throw th2;
            }
        }
        contentArtDancingBarView.setPlaying(this.f69446U);
        if (L()) {
            holder.d().setVisibility(0);
            holder.d().setChecked(P());
            holder.g().setVisibility(8);
            if (O()) {
                PreviewProgressView previewProgressView = holder.f69469d;
                if (previewProgressView == null) {
                    l.m("previewProgressView");
                    throw th2;
                }
                previewProgressView.setVisibility(0);
                PreviewProgressView previewProgressView2 = holder.f69469d;
                if (previewProgressView2 == null) {
                    l.m("previewProgressView");
                    throw th2;
                }
                previewProgressView2.setPreviewProgress(this.f69456e0);
            } else {
                PreviewProgressView previewProgressView3 = holder.f69469d;
                if (previewProgressView3 == null) {
                    l.m("previewProgressView");
                    throw th2;
                }
                previewProgressView3.setVisibility(8);
            }
        } else {
            holder.d().setVisibility(8);
        }
        if (L()) {
            holder.i().setVisibility(8);
            holder.c().setVisibility(8);
        } else {
            com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
            int i16 = this.f69453b0;
            aVar.getClass();
            int iH = com.apple.android.music.download.controller.a.h(i16);
            if (this.f69454c0 > 0.0f || this.f69453b0 == 2) {
                holder.i().setVisibility(4);
                holder.c().setVisibility(0);
                holder.c().setDownloadProgress(this.f69454c0);
                holder.c().setContentDescription(TrackActionButton.i(this.f69454c0, holder.c().getContext()));
            } else if (iH != 0) {
                holder.i().setVisibility(0);
                holder.i().setImageDrawable(holder.i().getContext().getDrawable(iH));
                ImageView imageViewI = holder.i();
                b bVar = b.f11625a;
                Context context3 = holder.i().getContext();
                l.f(context3, "getContext(...)");
                int i17 = this.f69453b0;
                bVar.getClass();
                imageViewI.setContentDescription(b.a(context3, i17));
                holder.c().setVisibility(8);
                b.b(holder.i());
            } else {
                holder.i().setVisibility(8);
                holder.c().setVisibility(8);
            }
            Meta meta3 = mediaEntity2.getMeta();
            ?? entities3 = (meta3 == null || (associations2 = meta3.getAssociations()) == null || (association2 = associations2.get(Association.REACTIONS_ASSOCIATION_KEY)) == null) ? th2 : association2.getEntities();
            LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
            ?? r10 = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : th2;
            int containerCollaboratorStatus = r10 != 0 ? r10.getContainerCollaboratorStatus() : 0;
            LibraryAttributes libraryAttributes2 = mediaEntity2.getLibraryAttributes();
            ?? r11 = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : th2;
            boolean z14 = (r11 != 0 ? r11.getIsFromCollaborativeContainer() : false) && (B6.a.Host.a() == containerCollaboratorStatus || B6.a.ActiveCollaborator.a() == containerCollaboratorStatus);
            if (C4153i.t() && z14) {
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
                    holder.g().setVisibility(8);
                } else {
                    holder.g().setVisibility(0);
                    ?? r12 = (AbstractC5949ie) g.a(holder.g());
                    if (r12 != 0) {
                        MediaEntity mediaEntity3 = (MediaEntity) n.W(0, entities3);
                        r12.q0((mediaEntity3 == null || (attributes = mediaEntity3.getAttributes()) == null) ? th2 : attributes.getReaction());
                    }
                    if (r12 != 0) {
                        r12.r0(Math.min(entities3.length, 3));
                    }
                    holder.g().setOnClickListener(this.f69462k0);
                }
            } else {
                holder.g().setVisibility(8);
            }
        }
        holder.k().setOnClickListener(this.f69459h0);
        holder.k().setOnLongClickListener(this.f69460i0);
        if (L()) {
            ImageView imageView3 = holder.l;
            if (imageView3 == null) {
                l.m("menuActionButton");
                throw th2;
            }
            imageView3.setVisibility(8);
        } else {
            ImageView imageView4 = holder.l;
            if (imageView4 == null) {
                l.m("menuActionButton");
                throw th2;
            }
            imageView4.setVisibility(0);
            ImageView imageView5 = holder.l;
            if (imageView5 == null) {
                l.m("menuActionButton");
                throw th2;
            }
            imageView5.setOnClickListener(this.f69461j0);
        }
        if (L()) {
            TypedValue typedValue = new TypedValue();
            z10 = true;
            holder.k().getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
            holder.k().setBackground(holder.k().getContext().getDrawable(typedValue.resourceId));
        } else {
            m7.d.a aVarC = fVarD.c();
            p258m7.d dVarA = fVarD.a();
            holder.k().setBackground(i1.C(holder.k(), dVarA.f65131h));
            CustomTextView customTextViewH2 = holder.h();
            ColorStateList colorStateList = aVarC.f65140f;
            customTextViewH2.setTextColor(colorStateList);
            holder.b().setTextColor(colorStateList);
            TextView textView3 = holder.f69472g;
            if (textView3 == null) {
                l.m("subtitle");
                throw th2;
            }
            ColorStateList colorStateList2 = aVarC.f65141g;
            textView3.setTextColor(colorStateList2);
            CustomTextView customTextView2 = holder.f69481q;
            if (customTextView2 != null) {
                customTextView2.setTextColor(colorStateList2);
            }
            View view = holder.f69479o;
            if (view == null) {
                l.m("divider");
                throw th2;
            }
            view.setBackgroundColor(dVarA.f65134k);
            DownloadProgressButton downloadProgressButtonC = holder.c();
            CircleView circleView = downloadProgressButtonC.f42597b;
            int i18 = aVarC.f65136b;
            if (circleView != null) {
                circleView.setColor(i18);
            }
            CircleProgressView circleProgressView = downloadProgressButtonC.f42598c;
            int i19 = aVarC.f65135a;
            if (circleProgressView != null) {
                circleProgressView.setTintColor(i19);
            }
            ProgressBar progressBar = downloadProgressButtonC.f42599d;
            if (progressBar != null) {
                progressBar.getIndeterminateDrawable().setColorFilter(i19, PorterDuff.Mode.SRC_ATOP);
            }
            holder.h().setExplicitBadgeColor(Integer.valueOf(i18));
            int i20 = f.f65148k;
            ImageView imageView6 = holder.l;
            if (imageView6 == null) {
                l.m("menuActionButton");
                throw th2;
            }
            ColorStateList colorStateList3 = aVarC.f65142h;
            f.a.b(colorStateList3, imageView6);
            f.a.b(colorStateList3, holder.i());
            ImageView imageView7 = holder.f69480p;
            if (imageView7 == null) {
                l.m("favoriteImageView");
                throw th2;
            }
            f.a.b(colorStateList3, imageView7);
            Meta meta4 = mediaEntity2.getMeta();
            ?? entities4 = (meta4 == null || (associations = meta4.getAssociations()) == null || (association = associations.get(Association.REACTIONS_ASSOCIATION_KEY)) == null) ? th2 : association.getEntities();
            LibraryAttributes libraryAttributes3 = mediaEntity2.getLibraryAttributes();
            ?? r13 = libraryAttributes3 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes3 : th2;
            int containerCollaboratorStatus2 = r13 != 0 ? r13.getContainerCollaboratorStatus() : 0;
            LibraryAttributes libraryAttributes4 = mediaEntity2.getLibraryAttributes();
            ?? r14 = libraryAttributes4 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes4 : th2;
            boolean z15 = (r14 != 0 ? r14.getIsFromCollaborativeContainer() : false) && (B6.a.Host.a() == containerCollaboratorStatus2 || B6.a.ActiveCollaborator.a() == containerCollaboratorStatus2);
            if (C4153i.t() && z15) {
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
                    List listP = n.P(new ImageView[]{(ImageView) holder.g().findViewById(R.id.reaction_bottom), (ImageView) holder.g().findViewById(R.id.reaction_mid), (ImageView) holder.g().findViewById(R.id.platter_top)});
                    if (!listP.isEmpty()) {
                        ImageView[] imageViewArr = (ImageView[]) listP.toArray(new ImageView[0]);
                        f.a.b(aVarC.f65143i, (ImageView[]) Arrays.copyOf(imageViewArr, imageViewArr.length));
                    }
                }
            }
            z10 = true;
        }
        G0.s(holder.h(), mediaEntity2, (Q() || !M()) ? z10 : false);
        TextView textView4 = holder.f69472g;
        if (textView4 != null) {
            G0.s(textView4, mediaEntity2, (Q() || !M()) ? z10 : false);
        } else {
            l.m("subtitle");
            throw th2;
        }
    }

    public abstract boolean L();

    public abstract boolean M();

    public abstract boolean N();

    public abstract boolean O();

    public abstract boolean P();

    public abstract boolean Q();
}
