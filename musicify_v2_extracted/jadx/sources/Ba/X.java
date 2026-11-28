package Ba;

import I.C1231c;
import V0.C2554u;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.browse.TopChartsFragment;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.fragments.PlayBillingFragment;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C3716v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder;
import com.apple.android.music.model.Link;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p242la.C5332e0;
import p242la.C5335f0;
import p242la.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class X implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1061b;

    public /* synthetic */ X(Object obj, int i10) {
        this.f1060a = i10;
        this.f1061b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        List<FuseSkuDetails> skuList;
        String string;
        List<FuseSkuDetails> skuList2;
        List<FuseSkuDetails> skuList3;
        Attributes attributes;
        Attributes attributes2;
        Title title;
        String[] genreNames;
        FuseSkuDetails fuseSkuDetails = null;
        C2554u c2554u = null;
        fuseSkuDetails = null;
        fuseSkuDetails = null;
        fuseSkuDetails = null;
        fuseSkuDetails = null;
        fuseSkuDetails = null;
        Object obj2 = this.f1061b;
        switch (this.f1060a) {
            case 0:
                ((FloatingElementsViewModel) obj2).setBottomGradientVisible(!((Boolean) obj).booleanValue());
                return Unit.f62964a;
            case 1:
                String key = (String) obj;
                kotlin.jvm.internal.l.g(key, "key");
                Bundle source = (Bundle) obj2;
                kotlin.jvm.internal.l.g(source, "source");
                return Boolean.valueOf(!source.containsKey(key));
            case 2:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                try {
                    cVarJ0.J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        arrayList.add(cVarJ0.y0(0));
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            case 3:
                Link selectedGenre = (Link) obj;
                kotlin.jvm.internal.l.g(selectedGenre, "selectedGenre");
                TopChartsFragment topChartsFragment = (TopChartsFragment) obj2;
                topChartsFragment.f38352d.setUrl(selectedGenre.getUrl());
                topChartsFragment.f38352d.setSelectedChartGenre(selectedGenre);
                topChartsFragment.f38352d.invalidate();
                topChartsFragment.f38357j = null;
                topChartsFragment.reload();
                return Unit.f62964a;
            case 4:
                FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                PlayBillingFragment playBillingFragment = (PlayBillingFragment) obj2;
                List<FuseSkuDetails> skuList4 = fuseSkuDetailsResponse != null ? fuseSkuDetailsResponse.getSkuList() : null;
                playBillingFragment.toString();
                Objects.toString(fuseSkuDetailsResponse);
                Objects.toString(skuList4);
                Bundle arguments = playBillingFragment.getArguments();
                Serializable serializable = arguments != null ? arguments.getSerializable("pageParams") : null;
                HashMap map = serializable instanceof HashMap ? (HashMap) serializable : null;
                String str2 = map != null ? (String) map.get("sku_to_buy") : null;
                Bundle arguments2 = playBillingFragment.getArguments();
                String string2 = arguments2 != null ? arguments2.getString("sku_to_buy") : null;
                if (fuseSkuDetailsResponse != null && (skuList3 = fuseSkuDetailsResponse.getSkuList()) != null) {
                    skuList3.size();
                }
                if (str2 == null) {
                    String str3 = map != null ? (String) map.get("adamId_to_buy") : null;
                    if (fuseSkuDetailsResponse != null && (skuList = fuseSkuDetailsResponse.getSkuList()) != null) {
                        for (FuseSkuDetails fuseSkuDetails2 : skuList) {
                            fuseSkuDetails2.getId();
                            fuseSkuDetails2.getSku();
                            if (Gj.w.y(fuseSkuDetails2.getId(), str3, false)) {
                                fuseSkuDetails2.getSku();
                                fuseSkuDetails = fuseSkuDetails2;
                            }
                        }
                    }
                } else if (fuseSkuDetailsResponse != null && (skuList2 = fuseSkuDetailsResponse.getSkuList()) != null) {
                    for (FuseSkuDetails fuseSkuDetails3 : skuList2) {
                        Objects.toString(fuseSkuDetails3);
                        fuseSkuDetails3.getSku();
                        if (!str2.equals("family")) {
                            if (!Gj.w.y(fuseSkuDetailsResponse.getDefaultSkuId(), fuseSkuDetails3.getSku(), false)) {
                                if (string2 != null && string2.equals(fuseSkuDetails3.getSku())) {
                                    fuseSkuDetails3.getSku();
                                    fuseSkuDetails3.toString();
                                }
                            }
                            fuseSkuDetails = fuseSkuDetails3;
                        } else if (fuseSkuDetails3.isFamily()) {
                            fuseSkuDetails = fuseSkuDetails3;
                        }
                    }
                }
                Bundle arguments3 = playBillingFragment.getArguments();
                if (arguments3 != null && (string = arguments3.getString("externa_offer_id")) != null && fuseSkuDetails != null) {
                    fuseSkuDetails.setExternalOfferId(string);
                }
                if (fuseSkuDetails != null) {
                    fuseSkuDetails.getDeveloperDeterminedOfferTag();
                }
                Objects.toString(fuseSkuDetails);
                if (fuseSkuDetails != null) {
                    fuseSkuDetails.getDeveloperDeterminedOfferTag();
                }
                FuseSkuDetails selectedOffer = playBillingFragment.n1().getSelectedOffer();
                if (selectedOffer != null) {
                    selectedOffer.getSku();
                }
                if (fuseSkuDetails != null) {
                    fuseSkuDetails.getProrationMode();
                }
                playBillingFragment.n1().setSelectedOffer(fuseSkuDetails);
                Objects.toString(playBillingFragment.n1().getSelectedOffer());
                if (playBillingFragment.n1().getSelectedOffer() != null) {
                    FuseSkuDetails selectedOffer2 = playBillingFragment.n1().getSelectedOffer();
                    if (selectedOffer2 != null) {
                        selectedOffer2.getSku();
                    }
                    if (fuseSkuDetails != null) {
                        fuseSkuDetails.getProrationMode();
                    }
                    GoogleBillingViewModel googleBillingViewModelN1 = playBillingFragment.n1();
                    ActivityC2871t activityC2871tRequireActivity = playBillingFragment.requireActivity();
                    kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                    FuseSkuDetails selectedOffer3 = playBillingFragment.n1().getSelectedOffer();
                    kotlin.jvm.internal.l.d(selectedOffer3);
                    googleBillingViewModelN1.launchBillingFlow(activityC2871tRequireActivity, selectedOffer3, playBillingFragment.getArguments());
                } else {
                    playBillingFragment.j1(false, false);
                }
                return Unit.f62964a;
            case 5:
                U.E LazyColumn = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                com.apple.android.music.library3.H h3 = (com.apple.android.music.library3.H) obj2;
                String str4 = h3.f44341a;
                if (str4 != null && !Gj.A.Q(str4)) {
                    U.E.f(LazyColumn, null, new H0.h(1069336872, new C3716v0.a(h3), true), 3);
                }
                String str5 = h3.f44342b;
                if (str5 != null && !Gj.A.Q(str5)) {
                    U.E.f(LazyColumn, null, new H0.h(1343848657, new C3716v0.b(h3), true), 3);
                }
                String str6 = h3.f44344d;
                if (str6 != null && str6.length() != 0) {
                    U.E.f(LazyColumn, null, new H0.h(998932912, new C3716v0.c(h3), true), 3);
                }
                return Unit.f62964a;
            case 6:
                return MediaLibraryFacadeHolder.getMediaApiResponse$lambda$44((N6.h.b) obj2, (Throwable) obj);
            case 7:
                String result = (String) obj;
                kotlin.jvm.internal.l.g(result, "result");
                ((p308oi.l) obj2).invoke(result);
                return Unit.f62964a;
            case 8:
                O1.c offset = (O1.c) obj;
                kotlin.jvm.internal.l.g(offset, "$this$offset");
                return new O1.j((((long) p347qi.a.b(((Number) ((C1231c) obj2).d()).floatValue())) << 32) | (((long) 0) & 4294967295L));
            case 9:
                return BarImage.SFDrawable.Render_Iv8Zu3U$lambda$1$lambda$0((BarImage.SFDrawable) obj2, (p447w1.L) obj);
            case 10:
                MediaEntity it = (MediaEntity) obj;
                int i10 = ArtistFragment.f47871f;
                kotlin.jvm.internal.l.g(it, "it");
                ArtistFragment artistFragment = (ArtistFragment) obj2;
                if (!artistFragment.isFragmentFinishing()) {
                    Attributes attributes3 = it.getAttributes();
                    MediaEntity mediaEntityC = C5335f0.c(it);
                    MediaEntity[] mediaEntityArrS = C5335f0.s(it, C5332e0.f63924a);
                    MediaEntity mediaEntity = mediaEntityArrS != null ? (MediaEntity) p042bi.n.S(mediaEntityArrS) : null;
                    String id2 = it.getId();
                    String title2 = it.getTitle();
                    p020ai.t tVar = artistFragment.f47875d;
                    ((com.apple.android.music.collection.mediaapi.controller.b) tVar.getValue()).getClass();
                    Artwork.EditorialFlavor editorialFlavor = Artwork.EditorialFlavor.VIP_SQUARE;
                    Artwork editorialArtwork$default = MediaEntity.getEditorialArtwork$default(it, editorialFlavor, false, 2, null);
                    if (editorialArtwork$default == null) {
                        Attributes attributes4 = it.getAttributes();
                        editorialArtwork$default = attributes4 != null ? attributes4.getHero() : null;
                    }
                    String url = editorialArtwork$default != null ? editorialArtwork$default.getUrl() : null;
                    String bornOrFormed = attributes3 != null ? attributes3.getBornOrFormed() : null;
                    Boolean isGroup = attributes3 != null ? attributes3.getIsGroup() : null;
                    String origin = attributes3 != null ? attributes3.getOrigin() : null;
                    List listM0 = (attributes3 == null || (genreNames = attributes3.getGenreNames()) == null) ? null : p042bi.n.m0(genreNames);
                    String stringForDisplay = (mediaEntityC == null || (attributes2 = mediaEntityC.getAttributes()) == null || (title = attributes2.getTitle()) == null) ? null : title.getStringForDisplay();
                    String text = (mediaEntityC == null || (attributes = mediaEntityC.getAttributes()) == null) ? null : attributes.getText();
                    String artworkBGColor = mediaEntity != null ? mediaEntity.getArtworkBGColor() : null;
                    String imageUrl = mediaEntity != null ? mediaEntity.getImageUrl() : null;
                    ((com.apple.android.music.collection.mediaapi.controller.b) tVar.getValue()).getClass();
                    Artwork editorialArtwork$default2 = MediaEntity.getEditorialArtwork$default(it, editorialFlavor, false, 2, null);
                    if (editorialArtwork$default2 == null) {
                        Attributes attributes5 = it.getAttributes();
                        editorialArtwork$default2 = attributes5 != null ? attributes5.getHero() : null;
                    }
                    U0 u9 = new U0(id2, title2, url, bornOrFormed, isGroup, origin, listM0, stringForDisplay, text, artworkBGColor, imageUrl, editorialArtwork$default2 != null ? editorialArtwork$default2.getBgColor() : null, attributes3 != null ? attributes3.getKeyColor() : null);
                    Context context = artistFragment.getContext();
                    if (context != null) {
                        com.apple.android.music.metrics.b.v(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ArtistBiography", null);
                    }
                    M9.p.p(E1.M.g(artistFragment), R.id.artist_info_fragment, p352r2.c.a(new Pair("artist_info_data", u9)), null, new M9.n.a(M9.n.b.ADD), 4);
                }
                return Unit.f62964a;
            case 11:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                p397t7.b bVar = (p397t7.b) ((p308oi.a) obj2).invoke();
                graphicsLayer.r(bVar.f76112c);
                float f10 = bVar.f76113d;
                if (f10 > 0.0f) {
                    float fA1 = graphicsLayer.A1(50 * f10);
                    c2554u = new C2554u(fA1, fA1, 3);
                }
                graphicsLayer.L(c2554u);
                return Unit.f62964a;
            default:
                p447w1.H.h((String) ((Pair) obj2).getFirst(), (p447w1.L) obj);
                return Unit.f62964a;
        }
    }
}
