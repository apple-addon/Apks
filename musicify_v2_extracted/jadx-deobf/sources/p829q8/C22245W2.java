package p829q8;

import ai.C8543t;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11170x;
import com.apple.android.music.common.C11502G;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentTypeAware;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.utils.C15564i;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p212K.C2983V0;
import p363R6.C5033b;
import p388Sa.C5795d;
import p388Sa.C5797e;
import p388Sa.C5799f;
import p388Sa.C5804i;
import p388Sa.C5805j;
import p429Ua.C6689N;
import p429Ua.C6692Q;
import p429Ua.C6693S;
import p524Z6.InterfaceC8239f;
import p567b9.C9894o;
import p709j7.EnumC19326a;
import p712ja.C19388L0;
import p733ka.C19876d;
import p803oi.InterfaceC21222a;
import p881t8.C23304e;
import p881t8.EnumC23303d;

/* JADX INFO: renamed from: q8.W2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C22245W2 implements InterfaceC22696w0 {

    /* JADX INFO: renamed from: a */
    public static final C5033b f73124a = new C5033b(6);

    /* JADX INFO: renamed from: A */
    public static int m28821A(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 26;
        }
        if (i10 == 3) {
            return 27;
        }
        if (i10 != 4) {
            return i10 != 5 ? 0 : 33;
        }
        return 30;
    }

    /* JADX INFO: renamed from: B */
    public static String m28822B(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof RadioStation) {
            return ((RadioStation) collectionItemView).getStationProviderName();
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public static void m28823N(TextView textView, String str) {
        if (str == null) {
            textView.setText((CharSequence) null);
            textView.setVisibility(4);
            return;
        }
        textView.setVisibility(0);
        textView.setText(Html.fromHtml(str));
        if (str.isEmpty()) {
            textView.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: O */
    public static int m28824O(MediaEntity mediaEntity, final boolean z10) {
        if (mediaEntity == null) {
            return z10 ? R.drawable.ic_missingartwork_music3_4_dark : R.drawable.ic_missingartwork_music3_4_light;
        }
        int contentType = mediaEntity.getContentType();
        return contentType != 4 ? ((Integer) ContentTypeAware.executeByContentType(contentType, new InterfaceC21222a() { // from class: q8.M2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_people3_4_dark : R.drawable.ic_missingartwork_people3_4_light);
            }
        }, new InterfaceC21222a() { // from class: q8.N2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_artist3_4_dark : R.drawable.ic_missingartwork_artist3_4_light);
            }
        }, new C6693S(7), new InterfaceC21222a() { // from class: q8.O2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_musicvideo3_4_dark : R.drawable.ic_missingartwork_musicvideo3_4_light);
            }
        }, new InterfaceC21222a() { // from class: q8.P2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_movie3_4_dark : R.drawable.ic_missingartwork_movie3_4_light);
            }
        }, new C6693S(7), new InterfaceC21222a() { // from class: q8.Q2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_music3_4_dark : R.drawable.ic_missingartwork_music3_4_light);
            }
        })).intValue() : ((Integer) ContentTypeAware.executeByPlaylistType(mediaEntity, new InterfaceC21222a() { // from class: q8.R2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_folder3_4_dark : R.drawable.ic_missingartwork_folder3_4_light);
            }
        }, new InterfaceC21222a() { // from class: q8.S2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_gear3_4_dark : R.drawable.ic_missingartwork_gear3_4_light);
            }
        }, new InterfaceC21222a() { // from class: q8.T2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_smartplaylist3_4_dark : R.drawable.ic_missingartwork_smartplaylist3_4_light);
            }
        }, new InterfaceC21222a() { // from class: q8.U2
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_playlist3_4_dark : R.drawable.ic_missingartwork_playlist3_4_light);
            }
        })).intValue();
    }

    /* JADX INFO: renamed from: C */
    public void mo15906C(ImageView imageView, CollectionItemView collectionItemView, boolean z10) {
        if (collectionItemView == null) {
            return;
        }
        int contentType = collectionItemView.getContentType();
        boolean z11 = true;
        if (contentType != 1 && contentType != 2 && contentType != 30 && contentType != 27 && contentType != 4 && contentType != 3 && contentType != 5 && contentType != 36) {
            collectionItemView.getTitle();
            imageView.setImageDrawable(null);
            return;
        }
        BaseContentItem baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
        boolean zM29608b = C23304e.m29607a().m29608b(baseContentItem.getId());
        C23304e c23304eM29607a = C23304e.m29607a();
        String id2 = baseContentItem.getId();
        C19981l.m26525g(id2, "id");
        EnumC23303d enumC23303d = c23304eM29607a.f77911a.get(id2);
        boolean z12 = enumC23303d != null && enumC23303d == EnumC23303d.REQUEST_RECEIVED;
        collectionItemView.getTitle();
        if (collectionItemView.isDownloaded()) {
            imageView.setContentDescription(imageView.getContext().getString(R.string.ax_downloaded_song));
            z11 = false;
        } else if (collectionItemView.isInLibrary()) {
            imageView.setContentDescription(imageView.getContext().getString(R.string.ax_download_song));
        } else {
            imageView.setContentDescription(imageView.getContext().getString(R.string.ax_add_to_library));
        }
        if (!z10 && z11) {
            imageView.setAccessibilityDelegate(new C22228V2());
        }
        if (collectionItemView.isDownloaded()) {
            collectionItemView.getTitle();
            imageView.setImageResource(R.drawable.ic_actionitem_downloaded);
            return;
        }
        if ((baseContentItem.isDownloading() || zM29608b || z12) && C12357a.m16317m()) {
            collectionItemView.getTitle();
            imageView.setImageResource(R.drawable.ic_actionitem_pause);
        } else if (z10) {
            collectionItemView.getTitle();
            imageView.setImageDrawable(null);
        } else if (collectionItemView.isInLibrary()) {
            imageView.setImageResource(R.drawable.ic_navbar_platter_download);
        } else {
            imageView.setImageResource(R.drawable.ic_navbar_platter_add);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m28825D(CheckBox checkBox, boolean z10) {
        if (checkBox.isEnabled()) {
            checkBox.setChecked(z10);
            checkBox.jumpDrawablesToCurrentState();
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m28826E(CustomTextView customTextView, CollectionItemView collectionItemView) {
        if (collectionItemView == null || collectionItemView.getDescription() == null) {
            customTextView.setVisibility(8);
        } else {
            customTextView.setText(collectionItemView.getDescription() != null ? Html.fromHtml(collectionItemView.getDescription()) : "");
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m28827F(View view, int i10, boolean z10) {
        if (i10 != 4) {
            if (z10) {
                view.setVisibility(8);
            }
        } else if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m28828G(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        if (!z10) {
            textView.setText(collectionItemView.getTitle());
            return;
        }
        Context context = textView.getContext();
        String title = collectionItemView.getTitle();
        C8543t c8543t = C19876d.f64268a;
        textView.setText(C19876d.a.m26342j(context, title));
    }

    /* JADX INFO: renamed from: H */
    public final void m28829H(CustomTextView customTextView, CollectionItemView collectionItemView) {
        int i10 = C22014I8.f71867b;
        customTextView.setVisibility((collectionItemView == null || collectionItemView.getSubTitle() == null || collectionItemView.getSubTitle().isEmpty()) ? 8 : 0);
    }

    /* JADX INFO: renamed from: I */
    public final void m28830I(View view, int i10, boolean z10) {
        if (i10 == 2) {
            if (!z10) {
                view.setVisibility(4);
                return;
            }
            if (view instanceof TextView) {
                ((TextView) view).setText(R.string.player_lossless_indicator);
            }
            view.setVisibility(0);
            return;
        }
        if (i10 != 3) {
            if (z10) {
                view.setVisibility(8);
            }
        } else {
            if (!z10) {
                view.setVisibility(4);
                return;
            }
            if (view instanceof TextView) {
                ((TextView) view).setText(R.string.player_hi_res_lossless_indicator);
            }
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m28831J(TextView textView, CollectionItemView collectionItemView) {
        textView.getContext();
        String strM28822B = m28822B(collectionItemView);
        textView.setVisibility((strM28822B == null || strM28822B.isEmpty()) ? 8 : 0);
        Context context = textView.getContext();
        textView.getContext();
        textView.setText(context.getString(R.string.station_provider_from, m28822B(collectionItemView)));
    }

    /* JADX INFO: renamed from: K */
    public void mo15907K(ImageView imageView, CollectionItemView collectionItemView, boolean z10, boolean z11) {
        if (!z10) {
            mo15906C(imageView, collectionItemView, z11);
        } else {
            imageView.setImageResource(R.drawable.actionitemhandle);
            imageView.setContentDescription(imageView.getContext().getString(R.string.ax_drag_instructions));
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m28832L(TextView textView, CollectionItemView collectionItemView) {
        if (collectionItemView.getSecondarySubTitle() != null) {
            textView.setText(Html.fromHtml(collectionItemView.getSecondarySubTitle()));
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m28833M(CustomTextView customTextView, CollectionItemView collectionItemView) {
        String title = collectionItemView.getTitle();
        String subTitle = collectionItemView.getSubTitle();
        if (C21972G0.m28621l(collectionItemView)) {
            title = subTitle;
        }
        if (title == null) {
            customTextView.setVisibility(8);
            return;
        }
        customTextView.setVisibility(0);
        customTextView.setMaxLines(C21972G0.m28621l(collectionItemView) ? 2 : 1);
        customTextView.setText(Html.fromHtml(title));
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: a */
    public void mo16523a(int i10, View view, CollectionItemView collectionItemView) {
        int i11 = 8;
        if (view.getId() == R.id.top_divider_optional) {
            view.setVisibility(8);
            return;
        }
        if (view.getId() == R.id.divider && collectionItemView != null) {
            view.setVisibility(collectionItemView.isDividerVisible() ? 0 : 8);
            return;
        }
        if (view.getId() == R.id.downloaded_view) {
            BaseContentItem baseContentItem = (BaseContentItem) collectionItemView;
            int i12 = PageHeaderActionButton.f41797y;
            if (baseContentItem != null && baseContentItem.isDownloaded() && !baseContentItem.isLoading() && baseContentItem.isInLibrary()) {
                i11 = 0;
            }
            view.setVisibility(i11);
        }
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: b */
    public int mo16509b(ContentTypeAware contentTypeAware) {
        if (contentTypeAware == null) {
            return R.drawable.placeholder_music_default_artwork;
        }
        int contentType = contentTypeAware.getContentType();
        return contentType != 4 ? mo28835t(contentType) : ((Integer) ContentTypeAware.executeByPlaylistType(contentTypeAware, new C6689N(5), new C5795d(6), new C5797e(5), new C5799f(4))).intValue();
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: c */
    public void mo17204c(CustomTextView customTextView, CollectionItemView collectionItemView) {
        if (collectionItemView.getTitle() == null) {
            customTextView.setVisibility(8);
        } else {
            customTextView.setText(collectionItemView.getTitle());
            customTextView.setVisibility(0);
        }
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: d */
    public void mo18848d(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        m28823N(textView, mo16496q(textView, collectionItemView, z10));
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: e */
    public void mo16495e(InterfaceC22696w0 interfaceC22696w0, TextView textView, CollectionItemView collectionItemView) {
        textView.setMaxLines(1);
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: f */
    public InterfaceC11571R0 mo15248f(Context context, InterfaceC8239f interfaceC8239f) {
        return new C11931r(context, interfaceC8239f);
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: g */
    public int mo15249g() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a().getResources().getInteger(R.integer.limited_datasource_itemcount);
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: h */
    public void mo15908h(View view, CollectionItemView collectionItemView) {
        view.setVisibility((collectionItemView == null || !collectionItemView.isAvailable() || (collectionItemView.isExplicit() && !C19388L0.m25697d())) ? 4 : 0);
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: i */
    public void mo24259i(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        textView.setVisibility(8);
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: j */
    public void mo15250j(CustomTextView customTextView, int i10) {
        customTextView.setVisibility(8);
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: k */
    public EnumC19326a mo16510k(CollectionItemView collectionItemView) {
        return C11502G.m15776b(collectionItemView.getContentType());
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: l */
    public void mo16511l(CustomTextView customTextView, CollectionItemView collectionItemView) {
        if (!(collectionItemView instanceof PageModule)) {
            customTextView.setText("");
            return;
        }
        PageModule pageModule = (PageModule) collectionItemView;
        if (pageModule.getGroupedItemCountForIds() <= 1) {
            customTextView.setText("");
            return;
        }
        String roomUrl = collectionItemView.getRoomUrl();
        if (roomUrl != null && !roomUrl.isEmpty()) {
            customTextView.setText(customTextView.getContext().getString(R.string.see_all));
            return;
        }
        if (collectionItemView instanceof C21929D8) {
            if (((C21929D8) collectionItemView).f22503a.getContentIds().size() > C21929D8.f71481c) {
                customTextView.setText(customTextView.getContext().getString(R.string.see_all));
            }
        } else {
            if (!mo15251w(pageModule)) {
                customTextView.setText("");
                return;
            }
            if (pageModule.getGroupedItemCountForIds() > mo15249g()) {
                customTextView.setText(customTextView.getContext().getString(R.string.see_all));
            }
        }
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: m */
    public void mo24262m(TextView textView, CollectionItemView collectionItemView) {
        mo15909s(textView, collectionItemView);
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: n */
    public final boolean mo28834n(InterfaceC8239f interfaceC8239f) {
        return interfaceC8239f.isGroupedCollectionItemDataSource();
    }

    @Override // androidx.databinding.InterfaceC8877f
    /* JADX INFO: renamed from: o */
    public InterfaceC22502kb mo11710o() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: q */
    public String mo16496q(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        String string;
        String stationProviderName;
        if (z10 && (collectionItemView instanceof Playlist)) {
            string = C15564i.m19428k(textView.getContext(), ((Playlist) collectionItemView).getLastModifiedDate());
        } else if (textView.getId() != R.id.feature_b_body) {
            if (collectionItemView == null || collectionItemView.getSubTitle() == null) {
                string = null;
            } else {
                string = collectionItemView.getSubTitle();
                if (collectionItemView instanceof Show) {
                    int episodeCount = ((Show) collectionItemView).getEpisodeCount();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    string = AppleMusicApplication.C10541a.m15193a().getResources().getQuantityString(R.plurals.show_episodes, episodeCount, Integer.valueOf(episodeCount));
                } else if ((collectionItemView instanceof ArtistCollectionItem) || (collectionItemView instanceof SocialProfile)) {
                    string = null;
                }
            }
            if (collectionItemView != null && (collectionItemView instanceof RadioStation) && (stationProviderName = ((RadioStation) collectionItemView).getStationProviderName()) != null) {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                string = AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.radio_provider_name_format, stationProviderName);
            }
        } else if (collectionItemView == null) {
            string = null;
        } else if (collectionItemView.getContentType() == 4) {
            string = collectionItemView.getShortDescription();
            if (TextUtils.isEmpty(string)) {
                string = (collectionItemView.getDescription() != null ? Html.fromHtml(collectionItemView.getDescription()) : "").toString();
            }
        } else {
            string = collectionItemView.getSubTitle();
        }
        if (textView.getId() == R.id.swiping_chart_item_a2_subtitle) {
            string = collectionItemView.getSubTitle();
        }
        if (collectionItemView instanceof Playlist) {
            return ((string == null || string.isEmpty()) && ((Playlist) collectionItemView).isOwner()) ? C0767v.m1394e().m26791a().userName(C0767v.m1394e().m26799k()) : string;
        }
        return string;
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: t */
    public final int mo28835t(int i10) {
        return ((Integer) ContentTypeAware.executeByContentType(i10, new C5804i(6), new C5805j(5), new C11170x(4), new C2983V0(7), new C6692Q(4), new C6693S(7), new C9894o(4))).intValue();
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: u */
    public void mo17205u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
        view.setPaddingRelative(f10 == 0.0f ? view.getPaddingLeft() : (int) f10, view.getPaddingTop(), f11 == 0.0f ? view.getPaddingRight() : (int) f11, view.getPaddingBottom());
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: v */
    public void mo16512v(CustomImageView customImageView, float f10, CollectionItemView collectionItemView) {
        customImageView.setAspectRatio(f10);
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: w */
    public boolean mo15251w(PageModule pageModule) {
        return pageModule instanceof C21929D8;
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: y */
    public void mo15910y(ImageView imageView, CollectionItemView collectionItemView) {
        imageView.setVisibility(8);
    }

    /* JADX INFO: renamed from: z */
    public int mo18849z() {
        return 2;
    }

    @Override // androidx.databinding.InterfaceC8877f
    /* JADX INFO: renamed from: p */
    public final C22245W2 mo11711p() {
        return this;
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: x */
    public void mo24260x(View view) {
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: r */
    public void mo19134r(View view, CollectionItemView collectionItemView) {
    }

    @Override // p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: s */
    public void mo15909s(TextView textView, CollectionItemView collectionItemView) {
    }
}
