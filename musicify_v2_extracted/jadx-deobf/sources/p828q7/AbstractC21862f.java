package p828q7;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.AbstractC9138H;
import bi.C10075n;
import com.airbnb.epoxy.AbstractC10467u;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.EnumC12444i0;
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
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p579c8.AbstractC10157h;
import p619e9.C18259a;
import p658gc.C18715d;
import p709j7.EnumC19326a;
import p829q8.C21972G0;

/* JADX INFO: renamed from: q7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21862f extends AbstractC10157h<a> {

    /* JADX INFO: renamed from: H */
    public String f71197H;

    /* JADX INFO: renamed from: L */
    public boolean f71198L;

    /* JADX INFO: renamed from: M */
    public int f71199M;

    /* JADX INFO: renamed from: Q */
    public boolean f71200Q;

    /* JADX INFO: renamed from: T */
    public DelegatingCollectionItemView f71201T;

    /* JADX INFO: renamed from: x */
    public final MediaEntity f71202x;

    /* JADX INFO: renamed from: y */
    public String f71203y;

    /* JADX INFO: renamed from: q7.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC10467u {

        /* JADX INFO: renamed from: a */
        public View f71204a;

        /* JADX INFO: renamed from: b */
        public CustomTextView f71205b;

        /* JADX INFO: renamed from: c */
        public TextView f71206c;

        /* JADX INFO: renamed from: d */
        public CustomImageView f71207d;

        /* JADX INFO: renamed from: e */
        public ContentArtDancingBarView f71208e;

        /* JADX INFO: renamed from: f */
        public CustomCheckBox f71209f;

        /* JADX INFO: renamed from: g */
        public CustomImageView f71210g;

        /* JADX INFO: renamed from: h */
        public Monogram f71211h;

        @Override // com.airbnb.epoxy.AbstractC10467u
        /* JADX INFO: renamed from: a */
        public final void mo2335a(View itemView) {
            C19981l.m26525g(itemView, "itemView");
            CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.title);
            C19981l.m26525g(customTextView, "<set-?>");
            this.f71205b = customTextView;
            TextView textView = (TextView) itemView.findViewById(R.id.subtitle);
            C19981l.m26525g(textView, "<set-?>");
            this.f71206c = textView;
            CustomImageView customImageView = (CustomImageView) itemView.findViewById(R.id.image_view);
            C19981l.m26525g(customImageView, "<set-?>");
            this.f71207d = customImageView;
            CustomImageView customImageView2 = (CustomImageView) itemView.findViewById(R.id.track_badge);
            C19981l.m26525g(customImageView2, "<set-?>");
            this.f71210g = customImageView2;
            View viewFindViewById = itemView.findViewById(R.id.item_play_view);
            C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.ContentArtDancingBarView");
            this.f71208e = (ContentArtDancingBarView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.list_right_icon);
            C19981l.m26523e(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            View viewFindViewById3 = itemView.findViewById(R.id.collection_list_item);
            C19981l.m26525g(viewFindViewById3, "<set-?>");
            this.f71204a = viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.edit_mode_item_check);
            C19981l.m26523e(viewFindViewById4, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomCheckBox");
            this.f71209f = (CustomCheckBox) viewFindViewById4;
            Monogram monogram = (Monogram) itemView.findViewById(R.id.track_badge_monogram);
            C19981l.m26525g(monogram, "<set-?>");
            this.f71211h = monogram;
            C19981l.m26525g((FrameLayout) itemView.findViewById(R.id.item_artwork_area), "<set-?>");
        }

        /* JADX INFO: renamed from: b */
        public final CustomImageView m28554b() {
            CustomImageView customImageView = this.f71207d;
            if (customImageView != null) {
                return customImageView;
            }
            C19981l.m26531m("imageView");
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public final ContentArtDancingBarView m28555c() {
            ContentArtDancingBarView contentArtDancingBarView = this.f71208e;
            if (contentArtDancingBarView != null) {
                return contentArtDancingBarView;
            }
            C19981l.m26531m("showPlayingView");
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public final CustomImageView m28556d() {
            CustomImageView customImageView = this.f71210g;
            if (customImageView != null) {
                return customImageView;
            }
            C19981l.m26531m("trackBadgeView");
            throw null;
        }
    }

    public AbstractC21862f(MediaEntity mediaEntity) {
        this.f71202x = mediaEntity;
    }

    /* JADX INFO: renamed from: K */
    public static void m28551K(a holder) {
        C19981l.m26525g(holder, "holder");
        holder.m28554b().setImageDrawable(null);
        holder.m28554b().m15765k();
        holder.m28556d().setImageDrawable(null);
        holder.m28556d().m15765k();
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(a holder) {
        AbstractC9138H<String[]> liveImageUrls;
        Map<String, Association> associations;
        Association association;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        CollectionItemView collectionItemView$default;
        C19981l.m26525g(holder, "holder");
        super.mo2334i(holder);
        MediaEntity mediaEntity2 = this.f71202x;
        boolean z10 = false;
        if (mediaEntity2.isAvailable()) {
            CustomTextView customTextView = holder.f71205b;
            if (customTextView == null) {
                C19981l.m26531m("title");
                throw null;
            }
            String str = this.f71203y;
            if (str == null) {
                C19981l.m26531m("itemTitle");
                throw null;
            }
            C15566i1.m19451s(customTextView, str, mediaEntity2.isExplicit());
            CustomTextView customTextView2 = holder.f71205b;
            if (customTextView2 == null) {
                C19981l.m26531m("title");
                throw null;
            }
            C18715d c18715dM24829d = C18715d.m24829d();
            CustomTextView customTextView3 = holder.f71205b;
            if (customTextView3 == null) {
                C19981l.m26531m("title");
                throw null;
            }
            Context context = customTextView3.getContext();
            c18715dM24829d.getClass();
            C21972G0.m28628s(customTextView2, mediaEntity2, !C18715d.m24828c(context));
        } else {
            CustomTextView customTextView4 = holder.f71205b;
            if (customTextView4 == null) {
                C19981l.m26531m("title");
                throw null;
            }
            String str2 = this.f71203y;
            if (str2 == null) {
                C19981l.m26531m("itemTitle");
                throw null;
            }
            customTextView4.setText(str2);
            View view = holder.f71204a;
            if (view == null) {
                C19981l.m26531m("view");
                throw null;
            }
            view.setEnabled(false);
        }
        TextView textView = holder.f71206c;
        if (textView == null) {
            C19981l.m26531m("subtitle");
            throw null;
        }
        String str3 = this.f71197H;
        if (str3 == null) {
            C19981l.m26531m("itemSubTitle");
            throw null;
        }
        textView.setText(str3);
        Meta meta = mediaEntity2.getMeta();
        if (meta == null || (associations = meta.getAssociations()) == null || (association = associations.get("collaborators")) == null || (entities = association.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14363W(0, entities)) == null || (collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null)) == null) {
            m28551K(holder);
        } else {
            boolean zM19437t = C15564i.m19437t();
            m28551K(holder);
            holder.m28554b().setAspectRatio(mediaEntity2.getImageAspectRatio());
            String imageUrl = collectionItemView$default.getImageUrl();
            if (imageUrl == null) {
                holder.m28556d().setVisibility(8);
                Monogram monogram = holder.f71211h;
                if (monogram == null) {
                    C19981l.m26531m("trackBadgeMonogram");
                    throw null;
                }
                monogram.setVisibility(0);
                Monogram monogram2 = holder.f71211h;
                if (monogram2 == null) {
                    C19981l.m26531m("trackBadgeMonogram");
                    throw null;
                }
                monogram2.setUserName(collectionItemView$default.getTitle());
            } else {
                holder.m28556d().setVisibility(0);
                C21972G0.m28622m(new C18259a(), holder.m28556d(), imageUrl, collectionItemView$default, EnumC19326a.BOUNDED_BOX, EnumC12444i0.CIRCLE, null, 0, null, 0.0f, null);
            }
            z10 = zM19437t;
        }
        if (z10) {
            CustomImageView customImageViewM28554b = holder.m28554b();
            ViewGroup.LayoutParams layoutParams = customImageViewM28554b.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            marginLayoutParams.height = AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.social_badge_diameter);
            marginLayoutParams.setMarginEnd(AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.default_padding));
            customImageViewM28554b.setLayoutParams(marginLayoutParams);
            holder.m28555c().getLayoutParams().height = AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.social_badge_diameter);
        } else {
            CustomImageView customImageViewM28554b2 = holder.m28554b();
            ViewGroup.LayoutParams layoutParams2 = customImageViewM28554b2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            marginLayoutParams2.height = AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.small_list_image_height);
            marginLayoutParams2.setMarginEnd(AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.small_list_image_end_margin));
            customImageViewM28554b2.setLayoutParams(marginLayoutParams2);
            holder.m28555c().getLayoutParams().height = AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.small_list_image_height);
            holder.m28556d().setVisibility(8);
            Monogram monogram3 = holder.f71211h;
            if (monogram3 == null) {
                C19981l.m26531m("trackBadgeMonogram");
                throw null;
            }
            monogram3.setVisibility(8);
        }
        CollectionItemView collectionItemView = mediaEntity2.toCollectionItemView(null);
        if (collectionItemView != null) {
            DelegatingCollectionItemView delegatingCollectionItemView = this.f71201T;
            if (delegatingCollectionItemView != null && (liveImageUrls = delegatingCollectionItemView.getLiveImageUrls()) != null) {
                liveImageUrls.removeObservers(this);
            }
            DelegatingCollectionItemView delegatingCollectionItemView2 = new DelegatingCollectionItemView(collectionItemView);
            this.f71201T = delegatingCollectionItemView2;
            AbstractC9138H<String[]> liveImageUrls2 = delegatingCollectionItemView2.getLiveImageUrls();
            if (liveImageUrls2 != null) {
                CustomImageView customImageViewM28554b3 = holder.m28554b();
                DelegatingCollectionItemView delegatingCollectionItemView3 = this.f71201T;
                C19981l.m26522d(delegatingCollectionItemView3);
                liveImageUrls2.observe(this, new MLArtworkObserver(customImageViewM28554b3, delegatingCollectionItemView3, EnumC19326a.BOUNDED_BOX));
            }
            DelegatingCollectionItemView delegatingCollectionItemView4 = this.f71201T;
            if (delegatingCollectionItemView4 != null) {
                delegatingCollectionItemView4.notifyInitialImageUrl();
            }
        }
        CustomCheckBox customCheckBox = holder.f71209f;
        if (customCheckBox != null) {
            customCheckBox.setChecked(mo28553L());
        } else {
            C19981l.m26531m("checkBox");
            throw null;
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean mo28553L() {
        return this.f71200Q;
    }
}
