package Fa;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.D;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.utils.f1;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends D<C0048a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaEntity f4140k;

    /* JADX INFO: renamed from: Fa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0048a extends AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CustomImageView f4141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f4142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f4143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public TextView f4144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public TextView f4145e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ImageView f4146f;

        public C0048a() {
            throw null;
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(View itemView) {
            kotlin.jvm.internal.l.g(itemView, "itemView");
            CustomImageView customImageView = (CustomImageView) itemView.findViewById(R.id.search_upsell_imageview);
            kotlin.jvm.internal.l.g(customImageView, "<set-?>");
            this.f4141a = customImageView;
            TextView textView = (TextView) itemView.findViewById(R.id.search_upsell_title);
            kotlin.jvm.internal.l.g(textView, "<set-?>");
            this.f4142b = textView;
            TextView textView2 = (TextView) itemView.findViewById(R.id.search_upsell_subtitle);
            kotlin.jvm.internal.l.g(textView2, "<set-?>");
            this.f4143c = textView2;
            TextView textView3 = (TextView) itemView.findViewById(R.id.search_upsell_cta_button);
            kotlin.jvm.internal.l.g(textView3, "<set-?>");
            this.f4144d = textView3;
            TextView textView4 = (TextView) itemView.findViewById(R.id.search_secondary_cta);
            kotlin.jvm.internal.l.g(textView4, "<set-?>");
            this.f4145e = textView4;
            ImageView imageView = (ImageView) itemView.findViewById(R.id.search_upsell_close_button);
            kotlin.jvm.internal.l.g(imageView, "<set-?>");
            this.f4146f = imageView;
        }

        public final TextView b() {
            TextView textView = this.f4145e;
            if (textView != null) {
                return textView;
            }
            kotlin.jvm.internal.l.m("ctaSecondaryButton");
            throw null;
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(C0048a holder) {
        Attributes attributes;
        Map<String, Offer> offers;
        Map<String, Offer> offers2;
        Offer offer;
        Map<String, Offer> offers3;
        Map<String, Offer> offers4;
        Offer offer2;
        Map<String, Offer> offers5;
        Attributes attributes2;
        Map<String, Offer> offers6;
        String string;
        Map<String, Offer> offers7;
        Offer offer3;
        Map<String, Offer> offers8;
        Map<String, Offer> offers9;
        Offer offer4;
        Map<String, Offer> offers10;
        Attributes attributes3;
        Attributes attributes4;
        Title title;
        Attributes attributes5;
        Map<String, Artwork> marketingArtwork;
        Artwork artwork;
        kotlin.jvm.internal.l.g(holder, "holder");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        String str = f1.j(contextA) ? "searchLandingWide" : "searchLandingTall";
        CustomImageView customImageView = holder.f4141a;
        String string2 = null;
        if (customImageView == null) {
            kotlin.jvm.internal.l.m("artworkImageView");
            throw null;
        }
        p199j7.a aVar = p199j7.a.SPECIFIC_RECTANGLE;
        MediaEntity mediaEntity = this.f4140k;
        customImageView.h(null, aVar, (mediaEntity == null || (attributes5 = mediaEntity.getAttributes()) == null || (marketingArtwork = attributes5.getMarketingArtwork()) == null || (artwork = marketingArtwork.get(str)) == null) ? null : artwork.getUrl());
        TextView textView = holder.f4142b;
        if (textView == null) {
            kotlin.jvm.internal.l.m("titleTextView");
            throw null;
        }
        textView.setText((mediaEntity == null || (attributes4 = mediaEntity.getAttributes()) == null || (title = attributes4.getTitle()) == null) ? null : title.getStringForDisplay());
        TextView textView2 = holder.f4143c;
        if (textView2 == null) {
            kotlin.jvm.internal.l.m("subtitleTextView");
            throw null;
        }
        textView2.setText((mediaEntity == null || (attributes3 = mediaEntity.getAttributes()) == null) ? null : attributes3.getSubtitle());
        if (mediaEntity != null && (attributes2 = mediaEntity.getAttributes()) != null && (offers6 = attributes2.getOffers()) != null && offers6.size() == 2) {
            TextView textView3 = holder.f4144d;
            if (textView3 == null) {
                kotlin.jvm.internal.l.m("ctaButton");
                throw null;
            }
            Attributes attributes6 = mediaEntity.getAttributes();
            if (((attributes6 == null || (offers10 = attributes6.getOffers()) == null) ? null : offers10.get(OfferKt.BUY_OFFER)) != null) {
                Attributes attributes7 = mediaEntity.getAttributes();
                string = (attributes7 == null || (offers9 = attributes7.getOffers()) == null || (offer4 = offers9.get(OfferKt.BUY_OFFER)) == null) ? null : offer4.getCallToActionLabel();
            } else {
                string = contextA.getResources().getString(R.string.default_welcome_button);
            }
            textView3.setText(string);
            TextView textViewB = holder.b();
            Attributes attributes8 = mediaEntity.getAttributes();
            if (((attributes8 == null || (offers8 = attributes8.getOffers()) == null) ? null : offers8.get(OfferKt.LINK_OFFER)) != null) {
                Attributes attributes9 = mediaEntity.getAttributes();
                if (attributes9 != null && (offers7 = attributes9.getOffers()) != null && (offer3 = offers7.get(OfferKt.LINK_OFFER)) != null) {
                    string2 = offer3.getCallToActionLabel();
                }
            } else {
                string2 = "";
            }
            textViewB.setText(string2);
            CharSequence text = holder.b().getText();
            kotlin.jvm.internal.l.f(text, "getText(...)");
            if (text.length() == 0) {
                holder.b().setVisibility(8);
                return;
            }
            return;
        }
        if (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (offers = attributes.getOffers()) == null || offers.size() != 1) {
            return;
        }
        TextView textView4 = holder.f4144d;
        if (textView4 == null) {
            kotlin.jvm.internal.l.m("ctaButton");
            throw null;
        }
        Attributes attributes10 = mediaEntity.getAttributes();
        if (((attributes10 == null || (offers5 = attributes10.getOffers()) == null) ? null : offers5.get(OfferKt.BUY_OFFER)) != null) {
            Attributes attributes11 = mediaEntity.getAttributes();
            if (attributes11 != null && (offers4 = attributes11.getOffers()) != null && (offer2 = offers4.get(OfferKt.BUY_OFFER)) != null) {
                string2 = offer2.getCallToActionLabel();
            }
        } else {
            Attributes attributes12 = mediaEntity.getAttributes();
            if (((attributes12 == null || (offers3 = attributes12.getOffers()) == null) ? null : offers3.get(OfferKt.LINK_OFFER)) != null) {
                Attributes attributes13 = mediaEntity.getAttributes();
                if (attributes13 != null && (offers2 = attributes13.getOffers()) != null && (offer = offers2.get(OfferKt.LINK_OFFER)) != null) {
                    string2 = offer.getCallToActionLabel();
                }
            } else {
                string2 = contextA.getResources().getString(R.string.default_welcome_button);
            }
        }
        textView4.setText(string2);
        holder.b().setVisibility(8);
    }
}
