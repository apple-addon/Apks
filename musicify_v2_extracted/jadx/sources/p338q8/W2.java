package p338q8;

import D1.v;
import K.V0;
import R6.b;
import Sa.C2130d;
import Sa.C2131e;
import Sa.C2132f;
import Sa.C2135i;
import Sa.C2136j;
import Ua.N;
import Ua.Q;
import Ua.S;
import Z6.f;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.x;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.G;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.r;
import com.apple.android.music.common.views.CustomTextView;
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
import com.apple.android.music.utils.C4153i;
import kotlin.jvm.internal.l;
import p020ai.t;
import p033b9.C3101o;
import p202ja.L0;
import p308oi.a;
import p398t8.d;
import p398t8.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class W2 implements InterfaceC6171w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f71416a = new b(6);

    public static int A(int i10) {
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

    public static String B(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof RadioStation) {
            return ((RadioStation) collectionItemView).getStationProviderName();
        }
        return null;
    }

    public static void N(TextView textView, String str) {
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

    public static int O(MediaEntity mediaEntity, final boolean z10) {
        if (mediaEntity == null) {
            return z10 ? R.drawable.ic_missingartwork_music3_4_dark : R.drawable.ic_missingartwork_music3_4_light;
        }
        int contentType = mediaEntity.getContentType();
        return contentType != 4 ? ((Integer) ContentTypeAware.executeByContentType(contentType, new a() { // from class: q8.M2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_people3_4_dark : R.drawable.ic_missingartwork_people3_4_light);
            }
        }, new a() { // from class: q8.N2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_artist3_4_dark : R.drawable.ic_missingartwork_artist3_4_light);
            }
        }, new S(7), new a() { // from class: q8.O2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_musicvideo3_4_dark : R.drawable.ic_missingartwork_musicvideo3_4_light);
            }
        }, new a() { // from class: q8.P2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_movie3_4_dark : R.drawable.ic_missingartwork_movie3_4_light);
            }
        }, new S(7), new a() { // from class: q8.Q2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_music3_4_dark : R.drawable.ic_missingartwork_music3_4_light);
            }
        })).intValue() : ((Integer) ContentTypeAware.executeByPlaylistType(mediaEntity, new a() { // from class: q8.R2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_folder3_4_dark : R.drawable.ic_missingartwork_folder3_4_light);
            }
        }, new a() { // from class: q8.S2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_gear3_4_dark : R.drawable.ic_missingartwork_gear3_4_light);
            }
        }, new a() { // from class: q8.T2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_smartplaylist3_4_dark : R.drawable.ic_missingartwork_smartplaylist3_4_light);
            }
        }, new a() { // from class: q8.U2
            @Override // p308oi.a
            public final Object invoke() {
                return Integer.valueOf(z10 ? R.drawable.ic_missingartwork_playlist3_4_dark : R.drawable.ic_missingartwork_playlist3_4_light);
            }
        })).intValue();
    }

    public void C(ImageView imageView, CollectionItemView collectionItemView, boolean z10) {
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
        boolean zB = e.a().b(baseContentItem.getId());
        e eVarA = e.a();
        String id2 = baseContentItem.getId();
        l.g(id2, "id");
        d dVar = eVarA.f76166a.get(id2);
        boolean z12 = dVar != null && dVar == d.REQUEST_RECEIVED;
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
            imageView.setAccessibilityDelegate(new V2());
        }
        if (collectionItemView.isDownloaded()) {
            collectionItemView.getTitle();
            imageView.setImageResource(R.drawable.ic_actionitem_downloaded);
            return;
        }
        if ((baseContentItem.isDownloading() || zB || z12) && com.apple.android.music.download.controller.a.m()) {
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

    public final void D(CheckBox checkBox, boolean z10) {
        if (checkBox.isEnabled()) {
            checkBox.setChecked(z10);
            checkBox.jumpDrawablesToCurrentState();
        }
    }

    public final void E(CustomTextView customTextView, CollectionItemView collectionItemView) {
        if (collectionItemView == null || collectionItemView.getDescription() == null) {
            customTextView.setVisibility(8);
        } else {
            customTextView.setText(collectionItemView.getDescription() != null ? Html.fromHtml(collectionItemView.getDescription()) : "");
        }
    }

    public final void F(View view, int i10, boolean z10) {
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

    public final void G(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        if (!z10) {
            textView.setText(collectionItemView.getTitle());
            return;
        }
        Context context = textView.getContext();
        String title = collectionItemView.getTitle();
        t tVar = p223ka.d.f62653a;
        textView.setText(ka.d.a.j(context, title));
    }

    public final void H(CustomTextView customTextView, CollectionItemView collectionItemView) {
        int i10 = I8.f70159b;
        customTextView.setVisibility((collectionItemView == null || collectionItemView.getSubTitle() == null || collectionItemView.getSubTitle().isEmpty()) ? 8 : 0);
    }

    public final void I(View view, int i10, boolean z10) {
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

    public final void J(TextView textView, CollectionItemView collectionItemView) {
        textView.getContext();
        String strB = B(collectionItemView);
        textView.setVisibility((strB == null || strB.isEmpty()) ? 8 : 0);
        Context context = textView.getContext();
        textView.getContext();
        textView.setText(context.getString(R.string.station_provider_from, B(collectionItemView)));
    }

    public void K(ImageView imageView, CollectionItemView collectionItemView, boolean z10, boolean z11) {
        if (!z10) {
            C(imageView, collectionItemView, z11);
        } else {
            imageView.setImageResource(R.drawable.actionitemhandle);
            imageView.setContentDescription(imageView.getContext().getString(R.string.ax_drag_instructions));
        }
    }

    public final void L(TextView textView, CollectionItemView collectionItemView) {
        if (collectionItemView.getSecondarySubTitle() != null) {
            textView.setText(Html.fromHtml(collectionItemView.getSecondarySubTitle()));
        }
    }

    public final void M(CustomTextView customTextView, CollectionItemView collectionItemView) {
        String title = collectionItemView.getTitle();
        String subTitle = collectionItemView.getSubTitle();
        if (G0.l(collectionItemView)) {
            title = subTitle;
        }
        if (title == null) {
            customTextView.setVisibility(8);
            return;
        }
        customTextView.setVisibility(0);
        customTextView.setMaxLines(G0.l(collectionItemView) ? 2 : 1);
        customTextView.setText(Html.fromHtml(title));
    }

    @Override // p338q8.InterfaceC6171w0
    public void a(int i10, View view, CollectionItemView collectionItemView) {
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
            int i12 = PageHeaderActionButton.f40611y;
            if (baseContentItem != null && baseContentItem.isDownloaded() && !baseContentItem.isLoading() && baseContentItem.isInLibrary()) {
                i11 = 0;
            }
            view.setVisibility(i11);
        }
    }

    @Override // p338q8.InterfaceC6171w0
    public int b(ContentTypeAware contentTypeAware) {
        if (contentTypeAware == null) {
            return R.drawable.placeholder_music_default_artwork;
        }
        int contentType = contentTypeAware.getContentType();
        return contentType != 4 ? t(contentType) : ((Integer) ContentTypeAware.executeByPlaylistType(contentTypeAware, new N(5), new C2130d(6), new C2131e(5), new C2132f(4))).intValue();
    }

    @Override // p338q8.InterfaceC6171w0
    public void c(CustomTextView customTextView, CollectionItemView collectionItemView) {
        if (collectionItemView.getTitle() == null) {
            customTextView.setVisibility(8);
        } else {
            customTextView.setText(collectionItemView.getTitle());
            customTextView.setVisibility(0);
        }
    }

    @Override // p338q8.InterfaceC6171w0
    public void d(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        N(textView, q(textView, collectionItemView, z10));
    }

    @Override // p338q8.InterfaceC6171w0
    public void e(InterfaceC6171w0 interfaceC6171w0, TextView textView, CollectionItemView collectionItemView) {
        textView.setMaxLines(1);
    }

    @Override // p338q8.InterfaceC6171w0
    public R0 f(Context context, f fVar) {
        return new r(context, fVar);
    }

    @Override // p338q8.InterfaceC6171w0
    public int g() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a().getResources().getInteger(R.integer.limited_datasource_itemcount);
    }

    @Override // p338q8.InterfaceC6171w0
    public void h(View view, CollectionItemView collectionItemView) {
        view.setVisibility((collectionItemView == null || !collectionItemView.isAvailable() || (collectionItemView.isExplicit() && !L0.d())) ? 4 : 0);
    }

    @Override // p338q8.InterfaceC6171w0
    public void i(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        textView.setVisibility(8);
    }

    @Override // p338q8.InterfaceC6171w0
    public void j(CustomTextView customTextView, int i10) {
        customTextView.setVisibility(8);
    }

    @Override // p338q8.InterfaceC6171w0
    public p199j7.a k(CollectionItemView collectionItemView) {
        return G.b(collectionItemView.getContentType());
    }

    @Override // p338q8.InterfaceC6171w0
    public void l(CustomTextView customTextView, CollectionItemView collectionItemView) {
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
        if (collectionItemView instanceof D8) {
            if (((D8) collectionItemView).f22217a.getContentIds().size() > D8.f69773c) {
                customTextView.setText(customTextView.getContext().getString(R.string.see_all));
            }
        } else {
            if (!w(pageModule)) {
                customTextView.setText("");
                return;
            }
            if (pageModule.getGroupedItemCountForIds() > g()) {
                customTextView.setText(customTextView.getContext().getString(R.string.see_all));
            }
        }
    }

    @Override // p338q8.InterfaceC6171w0
    public void m(TextView textView, CollectionItemView collectionItemView) {
        s(textView, collectionItemView);
    }

    @Override // p338q8.InterfaceC6171w0
    public final boolean n(f fVar) {
        return fVar.isGroupedCollectionItemDataSource();
    }

    @Override // androidx.databinding.f
    public InterfaceC5979kb o() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    @Override // p338q8.InterfaceC6171w0
    public String q(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        String string;
        String stationProviderName;
        if (z10 && (collectionItemView instanceof Playlist)) {
            string = C4153i.k(textView.getContext(), ((Playlist) collectionItemView).getLastModifiedDate());
        } else if (textView.getId() != R.id.feature_b_body) {
            if (collectionItemView == null || collectionItemView.getSubTitle() == null) {
                string = null;
            } else {
                string = collectionItemView.getSubTitle();
                if (collectionItemView instanceof Show) {
                    int episodeCount = ((Show) collectionItemView).getEpisodeCount();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    string = AppleMusicApplication.a.a().getResources().getQuantityString(R.plurals.show_episodes, episodeCount, Integer.valueOf(episodeCount));
                } else if ((collectionItemView instanceof ArtistCollectionItem) || (collectionItemView instanceof SocialProfile)) {
                    string = null;
                }
            }
            if (collectionItemView != null && (collectionItemView instanceof RadioStation) && (stationProviderName = ((RadioStation) collectionItemView).getStationProviderName()) != null) {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                string = AppleMusicApplication.a.a().getResources().getString(R.string.radio_provider_name_format, stationProviderName);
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
            return ((string == null || string.isEmpty()) && ((Playlist) collectionItemView).isOwner()) ? v.e().a().userName(v.e().k()) : string;
        }
        return string;
    }

    @Override // p338q8.InterfaceC6171w0
    public final int t(int i10) {
        return ((Integer) ContentTypeAware.executeByContentType(i10, new C2135i(6), new C2136j(5), new x(4), new V0(7), new Q(4), new S(7), new C3101o(4))).intValue();
    }

    @Override // p338q8.InterfaceC6171w0
    public void u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
        view.setPaddingRelative(f10 == 0.0f ? view.getPaddingLeft() : (int) f10, view.getPaddingTop(), f11 == 0.0f ? view.getPaddingRight() : (int) f11, view.getPaddingBottom());
    }

    @Override // p338q8.InterfaceC6171w0
    public void v(CustomImageView customImageView, float f10, CollectionItemView collectionItemView) {
        customImageView.setAspectRatio(f10);
    }

    @Override // p338q8.InterfaceC6171w0
    public boolean w(PageModule pageModule) {
        return pageModule instanceof D8;
    }

    @Override // p338q8.InterfaceC6171w0
    public void y(ImageView imageView, CollectionItemView collectionItemView) {
        imageView.setVisibility(8);
    }

    public int z() {
        return 2;
    }

    @Override // androidx.databinding.f
    public final W2 p() {
        return this;
    }

    @Override // p338q8.InterfaceC6171w0
    public void x(View view) {
    }

    @Override // p338q8.InterfaceC6171w0
    public void r(View view, CollectionItemView collectionItemView) {
    }

    @Override // p338q8.InterfaceC6171w0
    public void s(TextView textView, CollectionItemView collectionItemView) {
    }
}
