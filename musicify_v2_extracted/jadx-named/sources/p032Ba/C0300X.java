package p032Ba;

import ai.C8543t;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.browse.TopChartsFragment;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.fragments.PlayBillingFragment;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C12891H;
import com.apple.android.music.library3.C13039v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder;
import com.apple.android.music.metrics.EnumC13331b;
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
import kotlin.jvm.internal.C19981l;
import la.C20198U0;
import la.C20232e0;
import la.C20236f0;
import p089E1.C0953M;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p151H0.C1852h;
import p170I.C2098c;
import p262M9.C3669n;
import p262M9.C3671p;
import p280N6.AbstractC3920h;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p418U.InterfaceC6502E;
import p438V0.C7013u;
import p438V0.InterfaceC6967M;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p843r2.C22902c;
import p880t7.C23292b;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Ba.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0300X implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1042a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1043b;

    public /* synthetic */ C0300X(Object obj, int i10) {
        this.f1042a = i10;
        this.f1043b = obj;
    }

    @Override // p803oi.InterfaceC21233l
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
        C7013u c7013u = null;
        fuseSkuDetails = null;
        fuseSkuDetails = null;
        fuseSkuDetails = null;
        fuseSkuDetails = null;
        fuseSkuDetails = null;
        Object obj2 = this.f1043b;
        switch (this.f1042a) {
            case 0:
                ((FloatingElementsViewModel) obj2).setBottomGradientVisible(!((Boolean) obj).booleanValue());
                return Unit.f64582a;
            case 1:
                String key = (String) obj;
                C19981l.m26525g(key, "key");
                Bundle source = (Bundle) obj2;
                C19981l.m26525g(source, "source");
                return Boolean.valueOf(!source.containsKey(key));
            case 2:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        arrayList.add(interfaceC21052cMo24558J0.mo13849y0(0));
                    }
                    interfaceC21052cMo24558J0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            case 3:
                Link selectedGenre = (Link) obj;
                C19981l.m26525g(selectedGenre, "selectedGenre");
                TopChartsFragment topChartsFragment = (TopChartsFragment) obj2;
                topChartsFragment.f39518d.setUrl(selectedGenre.getUrl());
                topChartsFragment.f39518d.setSelectedChartGenre(selectedGenre);
                topChartsFragment.f39518d.invalidate();
                topChartsFragment.f39523j = null;
                topChartsFragment.reload();
                return Unit.f64582a;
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
                            if (C1732w.m2980y(fuseSkuDetails2.getId(), str3, false)) {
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
                            if (!C1732w.m2980y(fuseSkuDetailsResponse.getDefaultSkuId(), fuseSkuDetails3.getSku(), false)) {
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
                FuseSkuDetails selectedOffer = playBillingFragment.m15695n1().getSelectedOffer();
                if (selectedOffer != null) {
                    selectedOffer.getSku();
                }
                if (fuseSkuDetails != null) {
                    fuseSkuDetails.getProrationMode();
                }
                playBillingFragment.m15695n1().setSelectedOffer(fuseSkuDetails);
                Objects.toString(playBillingFragment.m15695n1().getSelectedOffer());
                if (playBillingFragment.m15695n1().getSelectedOffer() != null) {
                    FuseSkuDetails selectedOffer2 = playBillingFragment.m15695n1().getSelectedOffer();
                    if (selectedOffer2 != null) {
                        selectedOffer2.getSku();
                    }
                    if (fuseSkuDetails != null) {
                        fuseSkuDetails.getProrationMode();
                    }
                    GoogleBillingViewModel googleBillingViewModelM15695n1 = playBillingFragment.m15695n1();
                    ActivityC9033t activityC9033tRequireActivity = playBillingFragment.requireActivity();
                    C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                    FuseSkuDetails selectedOffer3 = playBillingFragment.m15695n1().getSelectedOffer();
                    C19981l.m26522d(selectedOffer3);
                    googleBillingViewModelM15695n1.launchBillingFlow(activityC9033tRequireActivity, selectedOffer3, playBillingFragment.getArguments());
                } else {
                    playBillingFragment.m15730j1(false, false);
                }
                return Unit.f64582a;
            case 5:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                C12891H c12891h = (C12891H) obj2;
                String str4 = c12891h.f45570a;
                if (str4 != null && !C1708A.m2860Q(str4)) {
                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1069336872, new C13039v0.a(c12891h), true), 3);
                }
                String str5 = c12891h.f45571b;
                if (str5 != null && !C1708A.m2860Q(str5)) {
                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1343848657, new C13039v0.b(c12891h), true), 3);
                }
                String str6 = c12891h.f45573d;
                if (str6 != null && str6.length() != 0) {
                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(998932912, new C13039v0.c(c12891h), true), 3);
                }
                return Unit.f64582a;
            case 6:
                return MediaLibraryFacadeHolder.getMediaApiResponse$lambda$44((AbstractC3920h.b) obj2, (Throwable) obj);
            case 7:
                String result = (String) obj;
                C19981l.m26525g(result, "result");
                ((InterfaceC21233l) obj2).invoke(result);
                return Unit.f64582a;
            case 8:
                InterfaceC4289c offset = (InterfaceC4289c) obj;
                C19981l.m26525g(offset, "$this$offset");
                return new C4296j((((long) C22829a.m29134b(((Number) ((C2098c) obj2).m3481d()).floatValue())) << 32) | (((long) 0) & 4294967295L));
            case 9:
                return BarImage.SFDrawable.Render_Iv8Zu3U$lambda$1$lambda$0((BarImage.SFDrawable) obj2, (InterfaceC24253L) obj);
            case 10:
                MediaEntity it = (MediaEntity) obj;
                int i10 = ArtistFragment.f49161f;
                C19981l.m26525g(it, "it");
                ArtistFragment artistFragment = (ArtistFragment) obj2;
                if (!artistFragment.isFragmentFinishing()) {
                    Attributes attributes3 = it.getAttributes();
                    MediaEntity mediaEntityM26721c = C20236f0.m26721c(it);
                    MediaEntity[] mediaEntityArrM26737s = C20236f0.m26737s(it, C20232e0.f65559a);
                    MediaEntity mediaEntity = mediaEntityArrM26737s != null ? (MediaEntity) C10075n.m14359S(mediaEntityArrM26737s) : null;
                    String id2 = it.getId();
                    String title2 = it.getTitle();
                    C8543t c8543t = artistFragment.f49165d;
                    ((C10746b) c8543t.getValue()).getClass();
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
                    List listM14379m0 = (attributes3 == null || (genreNames = attributes3.getGenreNames()) == null) ? null : C10075n.m14379m0(genreNames);
                    String stringForDisplay = (mediaEntityM26721c == null || (attributes2 = mediaEntityM26721c.getAttributes()) == null || (title = attributes2.getTitle()) == null) ? null : title.getStringForDisplay();
                    String text = (mediaEntityM26721c == null || (attributes = mediaEntityM26721c.getAttributes()) == null) ? null : attributes.getText();
                    String artworkBGColor = mediaEntity != null ? mediaEntity.getArtworkBGColor() : null;
                    String imageUrl = mediaEntity != null ? mediaEntity.getImageUrl() : null;
                    ((C10746b) c8543t.getValue()).getClass();
                    Artwork editorialArtwork$default2 = MediaEntity.getEditorialArtwork$default(it, editorialFlavor, false, 2, null);
                    if (editorialArtwork$default2 == null) {
                        Attributes attributes5 = it.getAttributes();
                        editorialArtwork$default2 = attributes5 != null ? attributes5.getHero() : null;
                    }
                    C20198U0 c20198u0 = new C20198U0(id2, title2, url, bornOrFormed, isGroup, origin, listM14379m0, stringForDisplay, text, artworkBGColor, imageUrl, editorialArtwork$default2 != null ? editorialArtwork$default2.getBgColor() : null, attributes3 != null ? attributes3.getKeyColor() : null);
                    Context context = artistFragment.getContext();
                    if (context != null) {
                        EnumC13331b.m16923v(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ArtistBiography", null);
                    }
                    C3671p.m5699p(C0953M.m1666g(artistFragment), R.id.artist_info_fragment, C22902c.m29230a(new Pair("artist_info_data", c20198u0)), null, new C3669n.a(C3669n.b.ADD), 4);
                }
                return Unit.f64582a;
            case 11:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                C23292b c23292b = (C23292b) ((InterfaceC21222a) obj2).invoke();
                graphicsLayer.mo9354r(c23292b.f77857c);
                float f10 = c23292b.f77858d;
                if (f10 > 0.0f) {
                    float fMo6312A1 = graphicsLayer.mo6312A1(50 * f10);
                    c7013u = new C7013u(fMo6312A1, fMo6312A1, 3);
                }
                graphicsLayer.mo9342L(c7013u);
                return Unit.f64582a;
            default:
                C24249H.m30468h((String) ((Pair) obj2).getFirst(), (InterfaceC24253L) obj);
                return Unit.f64582a;
        }
    }
}
