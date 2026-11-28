package p223ka;

import J3.C1334e;
import J4.H;
import J4.J0;
import Sa.C2138l;
import Sa.C2139m;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.e0;
import com.airbnb.epoxy.q0;
import com.airbnb.epoxy.r;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.F0;
import com.apple.android.music.R;
import com.apple.android.music.S;
import com.apple.android.music.common.F;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.f1;
import java.text.DateFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import p020ai.l;
import p020ai.t;
import p179i7.e;
import p202ja.C5143u0;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f62653a = l.b(new C2138l(4));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f62654b = l.b(new C2139m(2));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(r epoxyCtrl, Context ctx, W2 defaultBindingComponent, final MediaEntity headerItem, MediaEntity mediaEntity, final S0 viewCtrl, String str, Boolean bool, boolean z10) {
            SpannableString spannableString;
            Title titleWithoutName;
            kotlin.jvm.internal.l.g(epoxyCtrl, "epoxyCtrl");
            kotlin.jvm.internal.l.g(ctx, "ctx");
            kotlin.jvm.internal.l.g(defaultBindingComponent, "defaultBindingComponent");
            kotlin.jvm.internal.l.g(headerItem, "headerItem");
            kotlin.jvm.internal.l.g(viewCtrl, "viewCtrl");
            if (mediaEntity == null) {
                F0 f10 = new F0();
                f10.p("recommendation:" + headerItem.getId() + ":title");
                Boolean bool2 = Boolean.TRUE;
                if (kotlin.jvm.internal.l.c(bool, bool2)) {
                    t tVar = d.f62653a;
                    spannableString = j(ctx, str);
                } else {
                    if (str == null) {
                        str = " ";
                    }
                    spannableString = new SpannableString(str);
                }
                f10.N(!z10);
                f10.O(spannableString);
                String subtitle = headerItem.getSubtitle();
                f10.t();
                f10.f37974H = subtitle;
                e0 e0Var = kotlin.jvm.internal.l.c(bool, bool2) ? new e0() { // from class: ka.a
                    @Override // com.airbnb.epoxy.e0
                    public final void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
                        viewCtrl.A(headerItem, view);
                    }
                } : null;
                f10.t();
                if (e0Var == null) {
                    f10.f37981W = null;
                } else {
                    f10.f37981W = new q0(e0Var);
                }
                H h3 = new H(bool, headerItem);
                f10.t();
                f10.f37982k = h3;
                epoxyCtrl.add(f10);
                return;
            }
            S s10 = new S();
            s10.p("recommendation:" + headerItem.getId() + ":title");
            String imageUrl = mediaEntity.getImageUrl();
            s10.t();
            s10.l = imageUrl;
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            s10.t();
            s10.f38188x = artworkBGColor;
            Integer numValueOf = Integer.valueOf(defaultBindingComponent.b(mediaEntity.toCollectionItemView(null, false)));
            s10.t();
            s10.f38189y = numValueOf;
            EnumC3607i0 enumC3607i0 = mediaEntity.getContentType() == 6 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
            s10.t();
            s10.f38180H = enumC3607i0;
            float imageAspectRatio = mediaEntity.getImageAspectRatio();
            s10.t();
            s10.f38181L = imageAspectRatio;
            Integer numValueOf2 = Integer.valueOf(mediaEntity.getContentType());
            s10.t();
            s10.f38182M = numValueOf2;
            Attributes attributes = headerItem.getAttributes();
            String stringForDisplay = (attributes == null || (titleWithoutName = attributes.getTitleWithoutName()) == null) ? null : titleWithoutName.getStringForDisplay();
            s10.t();
            s10.f38184T = stringForDisplay;
            t tVar2 = d.f62653a;
            Attributes attributes2 = mediaEntity.getAttributes();
            SpannableString spannableStringJ = j(ctx, attributes2 != null ? attributes2.getName() : null);
            s10.t();
            s10.f38183Q = spannableStringJ;
            s10.t();
            s10.f38185U = !z10;
            F f11 = new F(headerItem, viewCtrl, mediaEntity);
            s10.t();
            s10.f38186V = new q0(f11);
            J0 j10 = new J0(mediaEntity, headerItem);
            s10.t();
            s10.f38187k = j10;
            epoxyCtrl.add(s10);
        }

        public static Artwork b(MediaEntity mediaEntity, String str) {
            Map<String, Artwork> editorialArtwork;
            Map<String, Artwork> editorialArtwork2;
            Attributes attributes = mediaEntity.getAttributes();
            Artwork artwork = (attributes == null || (editorialArtwork = attributes.getEditorialArtwork()) == null || !editorialArtwork.containsKey(str) || (editorialArtwork2 = attributes.getEditorialArtwork()) == null) ? null : editorialArtwork2.get(str);
            if (artwork == null && mediaEntity.getContentType() != 6) {
                if ((attributes != null ? attributes.getArtwork() : null) != null) {
                    return attributes.getArtwork();
                }
            }
            return artwork;
        }

        public static EditorialVideo.Flavor c(Context context, MediaEntity mediaEntity) {
            Map<String, EditorialVideo> editorialVideo;
            kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
            EditorialVideo.Flavor flavor = f1.j(context) ? EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9 : EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1;
            Attributes attributes = mediaEntity.getAttributes();
            return (attributes == null || (editorialVideo = attributes.getEditorialVideo()) == null || !editorialVideo.containsKey(flavor.getTitle())) ? EditorialVideo.Flavor.MOTION_ARTIST_SINGULAR_16X9 : flavor;
        }

        public static String d(Context context, MediaEntity mediaEntity) {
            String previewFrameArtworkBGColor;
            if (mediaEntity == null) {
                return null;
            }
            if (!C5143u0.c()) {
                t tVar = d.f62653a;
                return h(context, mediaEntity);
            }
            t tVar2 = d.f62653a;
            EditorialVideo editorialVideo = mediaEntity.getEditorialVideo(c(context, mediaEntity));
            return (editorialVideo == null || (previewFrameArtworkBGColor = editorialVideo.getPreviewFrameArtworkBGColor()) == null) ? h(context, mediaEntity) : previewFrameArtworkBGColor;
        }

        public static String e(Context ctx, MediaEntity entity) {
            Date releaseDate;
            kotlin.jvm.internal.l.g(ctx, "ctx");
            kotlin.jvm.internal.l.g(entity, "entity");
            Attributes attributes = entity.getAttributes();
            if (attributes == null || (releaseDate = attributes.getReleaseDate()) == null) {
                return null;
            }
            if (releaseDate.before(new Date())) {
                C4153i c4153i = C4153i.f51285a;
                return DateFormat.getDateInstance(2, Locale.getDefault()).format(releaseDate);
            }
            Resources resources = ctx.getResources();
            C4153i c4153i2 = C4153i.f51285a;
            return resources.getString(R.string.pre_release_album_coming_date, DateFormat.getDateInstance(2, Locale.getDefault()).format(releaseDate));
        }

        public static String f(Date date) {
            if (date == null) {
                return null;
            }
            Object value = d.f62654b.getValue();
            kotlin.jvm.internal.l.f(value, "getValue(...)");
            String str = ((DateTimeFormatter) value).format(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
            kotlin.jvm.internal.l.f(str, "format(...)");
            return str;
        }

        public static String g(Context context, MediaEntity mediaEntity) {
            Artwork hero;
            Artwork hero2;
            kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
            String url = null;
            if (f1.j(context)) {
                Artwork artworkB = b(mediaEntity, EditorialImageType.CENTERED_FULLSCREEN);
                String strJ = e.j(artworkB != null ? artworkB.getUrl() : null, p199j7.a.EDITORIAL_OVERRIDE);
                if (strJ == null) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null && (hero2 = attributes.getHero()) != null) {
                        url = hero2.getUrl();
                    }
                    strJ = e.j(url, p199j7.a.vc);
                }
                t tVar = d.f62653a;
                return strJ;
            }
            Artwork artworkB2 = b(mediaEntity, EditorialImageType.VIP_SQUARE);
            String url2 = artworkB2 != null ? artworkB2.getUrl() : null;
            if (url2 == null) {
                Attributes attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null && (hero = attributes2.getHero()) != null) {
                    url = hero.getUrl();
                }
                url2 = url;
            }
            String strJ2 = e.j(url2, p199j7.a.SPECIFIC_RECTANGLE);
            t tVar2 = d.f62653a;
            return strJ2;
        }

        public static String h(Context context, MediaEntity mediaEntity) {
            Artwork hero;
            Artwork hero2;
            kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
            String bgColor = null;
            if (f1.j(context)) {
                Artwork artworkB = b(mediaEntity, EditorialImageType.CENTERED_FULLSCREEN);
                String bgColor2 = artworkB != null ? artworkB.getBgColor() : null;
                if (bgColor2 == null) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null && (hero2 = attributes.getHero()) != null) {
                        bgColor = hero2.getBgColor();
                    }
                    bgColor2 = bgColor;
                }
                t tVar = d.f62653a;
                return bgColor2;
            }
            Artwork artworkB2 = b(mediaEntity, EditorialImageType.VIP_SQUARE);
            String bgColor3 = artworkB2 != null ? artworkB2.getBgColor() : null;
            if (bgColor3 == null) {
                Attributes attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null && (hero = attributes2.getHero()) != null) {
                    bgColor = hero.getBgColor();
                }
                bgColor3 = bgColor;
            }
            t tVar2 = d.f62653a;
            return bgColor3;
        }

        public static String i(Context ctx, MediaEntity mediaEntity) {
            Integer trackCount;
            kotlin.jvm.internal.l.g(ctx, "ctx");
            if (!(mediaEntity instanceof Album)) {
                return null;
            }
            Attributes attributes = mediaEntity.getAttributes();
            int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
            return ctx.getResources().getQuantityString(R.plurals.song_number, iIntValue, Integer.valueOf(iIntValue));
        }

        public static SpannableString j(Context context, String str) {
            kotlin.jvm.internal.l.g(context, "context");
            Drawable drawable = context.getDrawable(R.drawable.ic_chevron_bold);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
            if (str == null) {
                return new SpannableString(" ");
            }
            if (drawable == null) {
                return new SpannableString(str);
            }
            int length = str.length();
            SpannableString spannableString = new SpannableString(str.concat("  "));
            spannableString.setSpan(new ImageSpan(drawable, 1), length + 1, length + 2, 18);
            return spannableString;
        }

        public static String k(MediaEntity entity) {
            String albumName;
            String str;
            Date releaseDate;
            kotlin.jvm.internal.l.g(entity, "entity");
            Attributes attributes = entity.getAttributes();
            if (attributes == null || (albumName = attributes.getAlbumName()) == null) {
                albumName = "";
            }
            Attributes attributes2 = entity.getAttributes();
            if (attributes2 == null || (releaseDate = attributes2.getReleaseDate()) == null) {
                str = null;
            } else {
                Object value = d.f62653a.getValue();
                kotlin.jvm.internal.l.f(value, "getValue(...)");
                str = ((DateTimeFormatter) value).format(releaseDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
                kotlin.jvm.internal.l.f(str, "format(...)");
            }
            if (albumName.length() == 0) {
                return str;
            }
            return str == null ? albumName : C1334e.a(albumName, " • ", str);
        }
    }
}
