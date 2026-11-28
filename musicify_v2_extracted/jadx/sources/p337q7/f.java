package p337q7;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.H;
import com.airbnb.epoxy.AbstractC3243u;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.MLArtworkObserver;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.i1;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.n;
import p054c8.h;
import p144gc.d;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends h<a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f69489H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f69490L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f69491M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f69492Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public DelegatingCollectionItemView f69493T;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MediaEntity f69494x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f69495y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f69496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CustomTextView f69497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f69498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CustomImageView f69499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ContentArtDancingBarView f69500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CustomCheckBox f69501f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CustomImageView f69502g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Monogram f69503h;

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(View itemView) {
            l.g(itemView, "itemView");
            CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.title);
            l.g(customTextView, "<set-?>");
            this.f69497b = customTextView;
            TextView textView = (TextView) itemView.findViewById(R.id.subtitle);
            l.g(textView, "<set-?>");
            this.f69498c = textView;
            CustomImageView customImageView = (CustomImageView) itemView.findViewById(R.id.image_view);
            l.g(customImageView, "<set-?>");
            this.f69499d = customImageView;
            CustomImageView customImageView2 = (CustomImageView) itemView.findViewById(R.id.track_badge);
            l.g(customImageView2, "<set-?>");
            this.f69502g = customImageView2;
            View viewFindViewById = itemView.findViewById(R.id.item_play_view);
            l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.ContentArtDancingBarView");
            this.f69500e = (ContentArtDancingBarView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.list_right_icon);
            l.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            View viewFindViewById3 = itemView.findViewById(R.id.collection_list_item);
            l.g(viewFindViewById3, "<set-?>");
            this.f69496a = viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.edit_mode_item_check);
            l.e(viewFindViewById4, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomCheckBox");
            this.f69501f = (CustomCheckBox) viewFindViewById4;
            Monogram monogram = (Monogram) itemView.findViewById(R.id.track_badge_monogram);
            l.g(monogram, "<set-?>");
            this.f69503h = monogram;
            l.g((FrameLayout) itemView.findViewById(R.id.item_artwork_area), "<set-?>");
        }

        public final CustomImageView b() {
            CustomImageView customImageView = this.f69499d;
            if (customImageView != null) {
                return customImageView;
            }
            l.m("imageView");
            throw null;
        }

        public final ContentArtDancingBarView c() {
            ContentArtDancingBarView contentArtDancingBarView = this.f69500e;
            if (contentArtDancingBarView != null) {
                return contentArtDancingBarView;
            }
            l.m("showPlayingView");
            throw null;
        }

        public final CustomImageView d() {
            CustomImageView customImageView = this.f69502g;
            if (customImageView != null) {
                return customImageView;
            }
            l.m("trackBadgeView");
            throw null;
        }
    }

    public f(MediaEntity mediaEntity) {
        this.f69494x = mediaEntity;
    }

    public static void K(a holder) {
        l.g(holder, "holder");
        holder.b().setImageDrawable(null);
        holder.b().k();
        holder.d().setImageDrawable(null);
        holder.d().k();
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(a holder) {
        H<String[]> liveImageUrls;
        Map<String, Association> associations;
        Association association;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        CollectionItemView collectionItemView$default;
        l.g(holder, "holder");
        super.i(holder);
        MediaEntity mediaEntity2 = this.f69494x;
        boolean z10 = false;
        if (mediaEntity2.isAvailable()) {
            CustomTextView customTextView = holder.f69497b;
            if (customTextView == null) {
                l.m("title");
                throw null;
            }
            String str = this.f69495y;
            if (str == null) {
                l.m("itemTitle");
                throw null;
            }
            i1.s(customTextView, str, mediaEntity2.isExplicit());
            CustomTextView customTextView2 = holder.f69497b;
            if (customTextView2 == null) {
                l.m("title");
                throw null;
            }
            d dVarD = d.d();
            CustomTextView customTextView3 = holder.f69497b;
            if (customTextView3 == null) {
                l.m("title");
                throw null;
            }
            Context context = customTextView3.getContext();
            dVarD.getClass();
            G0.s(customTextView2, mediaEntity2, !d.c(context));
        } else {
            CustomTextView customTextView4 = holder.f69497b;
            if (customTextView4 == null) {
                l.m("title");
                throw null;
            }
            String str2 = this.f69495y;
            if (str2 == null) {
                l.m("itemTitle");
                throw null;
            }
            customTextView4.setText(str2);
            View view = holder.f69496a;
            if (view == null) {
                l.m("view");
                throw null;
            }
            view.setEnabled(false);
        }
        TextView textView = holder.f69498c;
        if (textView == null) {
            l.m("subtitle");
            throw null;
        }
        String str3 = this.f69489H;
        if (str3 == null) {
            l.m("itemSubTitle");
            throw null;
        }
        textView.setText(str3);
        Meta meta = mediaEntity2.getMeta();
        if (meta == null || (associations = meta.getAssociations()) == null || (association = associations.get("collaborators")) == null || (entities = association.getEntities()) == null || (mediaEntity = (MediaEntity) n.W(0, entities)) == null || (collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null)) == null) {
            K(holder);
        } else {
            boolean zT = C4153i.t();
            K(holder);
            holder.b().setAspectRatio(mediaEntity2.getImageAspectRatio());
            String imageUrl = collectionItemView$default.getImageUrl();
            if (imageUrl == null) {
                holder.d().setVisibility(8);
                Monogram monogram = holder.f69503h;
                if (monogram == null) {
                    l.m("trackBadgeMonogram");
                    throw null;
                }
                monogram.setVisibility(0);
                Monogram monogram2 = holder.f69503h;
                if (monogram2 == null) {
                    l.m("trackBadgeMonogram");
                    throw null;
                }
                monogram2.setUserName(collectionItemView$default.getTitle());
            } else {
                holder.d().setVisibility(0);
                G0.m(new p099e9.a(), holder.d(), imageUrl, collectionItemView$default, p199j7.a.BOUNDED_BOX, EnumC3607i0.CIRCLE, null, 0, null, 0.0f, null);
            }
            z10 = zT;
        }
        if (z10) {
            CustomImageView customImageViewB = holder.b();
            ViewGroup.LayoutParams layoutParams = customImageViewB.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            marginLayoutParams.height = AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.social_badge_diameter);
            marginLayoutParams.setMarginEnd(AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.default_padding));
            customImageViewB.setLayoutParams(marginLayoutParams);
            holder.c().getLayoutParams().height = AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.social_badge_diameter);
        } else {
            CustomImageView customImageViewB2 = holder.b();
            ViewGroup.LayoutParams layoutParams2 = customImageViewB2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            marginLayoutParams2.height = AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.small_list_image_height);
            marginLayoutParams2.setMarginEnd(AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.small_list_image_end_margin));
            customImageViewB2.setLayoutParams(marginLayoutParams2);
            holder.c().getLayoutParams().height = AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.small_list_image_height);
            holder.d().setVisibility(8);
            Monogram monogram3 = holder.f69503h;
            if (monogram3 == null) {
                l.m("trackBadgeMonogram");
                throw null;
            }
            monogram3.setVisibility(8);
        }
        CollectionItemView collectionItemView = mediaEntity2.toCollectionItemView(null);
        if (collectionItemView != null) {
            DelegatingCollectionItemView delegatingCollectionItemView = this.f69493T;
            if (delegatingCollectionItemView != null && (liveImageUrls = delegatingCollectionItemView.getLiveImageUrls()) != null) {
                liveImageUrls.removeObservers(this);
            }
            DelegatingCollectionItemView delegatingCollectionItemView2 = new DelegatingCollectionItemView(collectionItemView);
            this.f69493T = delegatingCollectionItemView2;
            H<String[]> liveImageUrls2 = delegatingCollectionItemView2.getLiveImageUrls();
            if (liveImageUrls2 != null) {
                CustomImageView customImageViewB3 = holder.b();
                DelegatingCollectionItemView delegatingCollectionItemView3 = this.f69493T;
                l.d(delegatingCollectionItemView3);
                liveImageUrls2.observe(this, new MLArtworkObserver(customImageViewB3, delegatingCollectionItemView3, p199j7.a.BOUNDED_BOX));
            }
            DelegatingCollectionItemView delegatingCollectionItemView4 = this.f69493T;
            if (delegatingCollectionItemView4 != null) {
                delegatingCollectionItemView4.notifyInitialImageUrl();
            }
        }
        CustomCheckBox customCheckBox = holder.f69501f;
        if (customCheckBox != null) {
            customCheckBox.setChecked(L());
        } else {
            l.m("checkBox");
            throw null;
        }
    }

    public boolean L() {
        return this.f69492Q;
    }
}
