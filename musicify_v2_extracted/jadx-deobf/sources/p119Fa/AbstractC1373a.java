package p119Fa;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC10382D;
import com.airbnb.epoxy.AbstractC10467u;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.utils.C15557f1;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: Fa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1373a extends AbstractC10382D<a> {

    /* JADX INFO: renamed from: k */
    public MediaEntity f4155k;

    /* JADX INFO: renamed from: Fa.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC10467u {

        /* JADX INFO: renamed from: a */
        public CustomImageView f4156a;

        /* JADX INFO: renamed from: b */
        public TextView f4157b;

        /* JADX INFO: renamed from: c */
        public TextView f4158c;

        /* JADX INFO: renamed from: d */
        public TextView f4159d;

        /* JADX INFO: renamed from: e */
        public TextView f4160e;

        /* JADX INFO: renamed from: f */
        public ImageView f4161f;

        public a() {
            throw null;
        }

        @Override // com.airbnb.epoxy.AbstractC10467u
        /* JADX INFO: renamed from: a */
        public final void mo2335a(View itemView) {
            C19981l.m26525g(itemView, "itemView");
            CustomImageView customImageView = (CustomImageView) itemView.findViewById(R.id.search_upsell_imageview);
            C19981l.m26525g(customImageView, "<set-?>");
            this.f4156a = customImageView;
            TextView textView = (TextView) itemView.findViewById(R.id.search_upsell_title);
            C19981l.m26525g(textView, "<set-?>");
            this.f4157b = textView;
            TextView textView2 = (TextView) itemView.findViewById(R.id.search_upsell_subtitle);
            C19981l.m26525g(textView2, "<set-?>");
            this.f4158c = textView2;
            TextView textView3 = (TextView) itemView.findViewById(R.id.search_upsell_cta_button);
            C19981l.m26525g(textView3, "<set-?>");
            this.f4159d = textView3;
            TextView textView4 = (TextView) itemView.findViewById(R.id.search_secondary_cta);
            C19981l.m26525g(textView4, "<set-?>");
            this.f4160e = textView4;
            ImageView imageView = (ImageView) itemView.findViewById(R.id.search_upsell_close_button);
            C19981l.m26525g(imageView, "<set-?>");
            this.f4161f = imageView;
        }

        /* JADX INFO: renamed from: b */
        public final TextView m2336b() {
            TextView textView = this.f4160e;
            if (textView != null) {
                return textView;
            }
            C19981l.m26531m("ctaSecondaryButton");
            throw null;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(a holder) {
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
        C19981l.m26525g(holder, "holder");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        String str = C15557f1.m19406j(contextM15193a) ? "searchLandingWide" : "searchLandingTall";
        CustomImageView customImageView = holder.f4156a;
        String string2 = null;
        if (customImageView == null) {
            C19981l.m26531m("artworkImageView");
            throw null;
        }
        EnumC19326a enumC19326a = EnumC19326a.SPECIFIC_RECTANGLE;
        MediaEntity mediaEntity = this.f4155k;
        customImageView.mo15760h(null, enumC19326a, (mediaEntity == null || (attributes5 = mediaEntity.getAttributes()) == null || (marketingArtwork = attributes5.getMarketingArtwork()) == null || (artwork = marketingArtwork.get(str)) == null) ? null : artwork.getUrl());
        TextView textView = holder.f4157b;
        if (textView == null) {
            C19981l.m26531m("titleTextView");
            throw null;
        }
        textView.setText((mediaEntity == null || (attributes4 = mediaEntity.getAttributes()) == null || (title = attributes4.getTitle()) == null) ? null : title.getStringForDisplay());
        TextView textView2 = holder.f4158c;
        if (textView2 == null) {
            C19981l.m26531m("subtitleTextView");
            throw null;
        }
        textView2.setText((mediaEntity == null || (attributes3 = mediaEntity.getAttributes()) == null) ? null : attributes3.getSubtitle());
        if (mediaEntity != null && (attributes2 = mediaEntity.getAttributes()) != null && (offers6 = attributes2.getOffers()) != null && offers6.size() == 2) {
            TextView textView3 = holder.f4159d;
            if (textView3 == null) {
                C19981l.m26531m("ctaButton");
                throw null;
            }
            Attributes attributes6 = mediaEntity.getAttributes();
            if (((attributes6 == null || (offers10 = attributes6.getOffers()) == null) ? null : offers10.get(OfferKt.BUY_OFFER)) != null) {
                Attributes attributes7 = mediaEntity.getAttributes();
                string = (attributes7 == null || (offers9 = attributes7.getOffers()) == null || (offer4 = offers9.get(OfferKt.BUY_OFFER)) == null) ? null : offer4.getCallToActionLabel();
            } else {
                string = contextM15193a.getResources().getString(R.string.default_welcome_button);
            }
            textView3.setText(string);
            TextView textViewM2336b = holder.m2336b();
            Attributes attributes8 = mediaEntity.getAttributes();
            if (((attributes8 == null || (offers8 = attributes8.getOffers()) == null) ? null : offers8.get(OfferKt.LINK_OFFER)) != null) {
                Attributes attributes9 = mediaEntity.getAttributes();
                if (attributes9 != null && (offers7 = attributes9.getOffers()) != null && (offer3 = offers7.get(OfferKt.LINK_OFFER)) != null) {
                    string2 = offer3.getCallToActionLabel();
                }
            } else {
                string2 = "";
            }
            textViewM2336b.setText(string2);
            CharSequence text = holder.m2336b().getText();
            C19981l.m26524f(text, "getText(...)");
            if (text.length() == 0) {
                holder.m2336b().setVisibility(8);
                return;
            }
            return;
        }
        if (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (offers = attributes.getOffers()) == null || offers.size() != 1) {
            return;
        }
        TextView textView4 = holder.f4159d;
        if (textView4 == null) {
            C19981l.m26531m("ctaButton");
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
                string2 = contextM15193a.getResources().getString(R.string.default_welcome_button);
            }
        }
        textView4.setText(string2);
        holder.m2336b().setVisibility(8);
    }
}
