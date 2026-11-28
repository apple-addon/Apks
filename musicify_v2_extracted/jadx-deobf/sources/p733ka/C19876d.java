package p733ka;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.C10560F0;
import com.apple.android.music.C10591S;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11500F;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import java.text.DateFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p195J3.C2495e;
import p196J4.C2574H;
import p196J4.C2585J0;
import p388Sa.C5807l;
import p388Sa.C5808m;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p712ja.C19465u0;
import p829q8.C22245W2;

/* JADX INFO: renamed from: ka.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19876d {

    /* JADX INFO: renamed from: a */
    public static final C8543t f64268a = C8535l.m11031b(new C5807l(4));

    /* JADX INFO: renamed from: b */
    public static final C8543t f64269b = C8535l.m11031b(new C5808m(2));

    /* JADX INFO: renamed from: ka.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m26333a(AbstractC10449r epoxyCtrl, Context ctx, C22245W2 defaultBindingComponent, final MediaEntity headerItem, MediaEntity mediaEntity, final InterfaceC11585S0 viewCtrl, String str, Boolean bool, boolean z10) {
            SpannableString spannableString;
            Title titleWithoutName;
            C19981l.m26525g(epoxyCtrl, "epoxyCtrl");
            C19981l.m26525g(ctx, "ctx");
            C19981l.m26525g(defaultBindingComponent, "defaultBindingComponent");
            C19981l.m26525g(headerItem, "headerItem");
            C19981l.m26525g(viewCtrl, "viewCtrl");
            if (mediaEntity == null) {
                C10560F0 c10560f0 = new C10560F0();
                c10560f0.m14988p("recommendation:" + headerItem.getId() + ":title");
                Boolean bool2 = Boolean.TRUE;
                if (C19981l.m26521c(bool, bool2)) {
                    C8543t c8543t = C19876d.f64268a;
                    spannableString = m26342j(ctx, str);
                } else {
                    if (str == null) {
                        str = " ";
                    }
                    spannableString = new SpannableString(str);
                }
                c10560f0.m15211N(!z10);
                c10560f0.m15212O(spannableString);
                String subtitle = headerItem.getSubtitle();
                c10560f0.m14991t();
                c10560f0.f38579H = subtitle;
                InterfaceC10419e0 interfaceC10419e0 = C19981l.m26521c(bool, bool2) ? new InterfaceC10419e0() { // from class: ka.a
                    @Override // com.airbnb.epoxy.InterfaceC10419e0
                    /* JADX INFO: renamed from: i */
                    public final void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
                        viewCtrl.mo2716A(headerItem, view);
                    }
                } : null;
                c10560f0.m14991t();
                if (interfaceC10419e0 == null) {
                    c10560f0.f38586W = null;
                } else {
                    c10560f0.f38586W = new ViewOnClickListenerC10448q0(interfaceC10419e0);
                }
                C2574H c2574h = new C2574H(bool, headerItem);
                c10560f0.m14991t();
                c10560f0.f38587k = c2574h;
                epoxyCtrl.add(c10560f0);
                return;
            }
            C10591S c10591s = new C10591S();
            c10591s.m14988p("recommendation:" + headerItem.getId() + ":title");
            String imageUrl = mediaEntity.getImageUrl();
            c10591s.m14991t();
            c10591s.f39340l = imageUrl;
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            c10591s.m14991t();
            c10591s.f39341x = artworkBGColor;
            Integer numValueOf = Integer.valueOf(defaultBindingComponent.mo16509b(mediaEntity.toCollectionItemView(null, false)));
            c10591s.m14991t();
            c10591s.f39342y = numValueOf;
            EnumC12444i0 enumC12444i0 = mediaEntity.getContentType() == 6 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
            c10591s.m14991t();
            c10591s.f39332H = enumC12444i0;
            float imageAspectRatio = mediaEntity.getImageAspectRatio();
            c10591s.m14991t();
            c10591s.f39333L = imageAspectRatio;
            Integer numValueOf2 = Integer.valueOf(mediaEntity.getContentType());
            c10591s.m14991t();
            c10591s.f39334M = numValueOf2;
            Attributes attributes = headerItem.getAttributes();
            String stringForDisplay = (attributes == null || (titleWithoutName = attributes.getTitleWithoutName()) == null) ? null : titleWithoutName.getStringForDisplay();
            c10591s.m14991t();
            c10591s.f39336T = stringForDisplay;
            C8543t c8543t2 = C19876d.f64268a;
            Attributes attributes2 = mediaEntity.getAttributes();
            SpannableString spannableStringM26342j = m26342j(ctx, attributes2 != null ? attributes2.getName() : null);
            c10591s.m14991t();
            c10591s.f39335Q = spannableStringM26342j;
            c10591s.m14991t();
            c10591s.f39337U = !z10;
            C11500F c11500f = new C11500F(headerItem, viewCtrl, mediaEntity);
            c10591s.m14991t();
            c10591s.f39338V = new ViewOnClickListenerC10448q0(c11500f);
            C2585J0 c2585j0 = new C2585J0(mediaEntity, headerItem);
            c10591s.m14991t();
            c10591s.f39339k = c2585j0;
            epoxyCtrl.add(c10591s);
        }

        /* JADX INFO: renamed from: b */
        public static Artwork m26334b(MediaEntity mediaEntity, String str) {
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

        /* JADX INFO: renamed from: c */
        public static EditorialVideo.Flavor m26335c(Context context, MediaEntity mediaEntity) {
            Map<String, EditorialVideo> editorialVideo;
            C19981l.m26525g(mediaEntity, "mediaEntity");
            EditorialVideo.Flavor flavor = C15557f1.m19406j(context) ? EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9 : EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1;
            Attributes attributes = mediaEntity.getAttributes();
            return (attributes == null || (editorialVideo = attributes.getEditorialVideo()) == null || !editorialVideo.containsKey(flavor.getTitle())) ? EditorialVideo.Flavor.MOTION_ARTIST_SINGULAR_16X9 : flavor;
        }

        /* JADX INFO: renamed from: d */
        public static String m26336d(Context context, MediaEntity mediaEntity) {
            String previewFrameArtworkBGColor;
            if (mediaEntity == null) {
                return null;
            }
            if (!C19465u0.m25821c()) {
                C8543t c8543t = C19876d.f64268a;
                return m26340h(context, mediaEntity);
            }
            C8543t c8543t2 = C19876d.f64268a;
            EditorialVideo editorialVideo = mediaEntity.getEditorialVideo(m26335c(context, mediaEntity));
            return (editorialVideo == null || (previewFrameArtworkBGColor = editorialVideo.getPreviewFrameArtworkBGColor()) == null) ? m26340h(context, mediaEntity) : previewFrameArtworkBGColor;
        }

        /* JADX INFO: renamed from: e */
        public static String m26337e(Context ctx, MediaEntity entity) {
            Date releaseDate;
            C19981l.m26525g(ctx, "ctx");
            C19981l.m26525g(entity, "entity");
            Attributes attributes = entity.getAttributes();
            if (attributes == null || (releaseDate = attributes.getReleaseDate()) == null) {
                return null;
            }
            if (releaseDate.before(new Date())) {
                C15564i c15564i = C15564i.f52666a;
                return DateFormat.getDateInstance(2, Locale.getDefault()).format(releaseDate);
            }
            Resources resources = ctx.getResources();
            C15564i c15564i2 = C15564i.f52666a;
            return resources.getString(R.string.pre_release_album_coming_date, DateFormat.getDateInstance(2, Locale.getDefault()).format(releaseDate));
        }

        /* JADX INFO: renamed from: f */
        public static String m26338f(Date date) {
            if (date == null) {
                return null;
            }
            Object value = C19876d.f64269b.getValue();
            C19981l.m26524f(value, "getValue(...)");
            String str = ((DateTimeFormatter) value).format(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
            C19981l.m26524f(str, "format(...)");
            return str;
        }

        /* JADX INFO: renamed from: g */
        public static String m26339g(Context context, MediaEntity mediaEntity) {
            Artwork hero;
            Artwork hero2;
            C19981l.m26525g(mediaEntity, "mediaEntity");
            String url = null;
            if (C15557f1.m19406j(context)) {
                Artwork artworkM26334b = m26334b(mediaEntity, EditorialImageType.CENTERED_FULLSCREEN);
                String strM25349j = C19120e.m25349j(artworkM26334b != null ? artworkM26334b.getUrl() : null, EnumC19326a.EDITORIAL_OVERRIDE);
                if (strM25349j == null) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null && (hero2 = attributes.getHero()) != null) {
                        url = hero2.getUrl();
                    }
                    strM25349j = C19120e.m25349j(url, EnumC19326a.vc);
                }
                C8543t c8543t = C19876d.f64268a;
                return strM25349j;
            }
            Artwork artworkM26334b2 = m26334b(mediaEntity, EditorialImageType.VIP_SQUARE);
            String url2 = artworkM26334b2 != null ? artworkM26334b2.getUrl() : null;
            if (url2 == null) {
                Attributes attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null && (hero = attributes2.getHero()) != null) {
                    url = hero.getUrl();
                }
                url2 = url;
            }
            String strM25349j2 = C19120e.m25349j(url2, EnumC19326a.SPECIFIC_RECTANGLE);
            C8543t c8543t2 = C19876d.f64268a;
            return strM25349j2;
        }

        /* JADX INFO: renamed from: h */
        public static String m26340h(Context context, MediaEntity mediaEntity) {
            Artwork hero;
            Artwork hero2;
            C19981l.m26525g(mediaEntity, "mediaEntity");
            String bgColor = null;
            if (C15557f1.m19406j(context)) {
                Artwork artworkM26334b = m26334b(mediaEntity, EditorialImageType.CENTERED_FULLSCREEN);
                String bgColor2 = artworkM26334b != null ? artworkM26334b.getBgColor() : null;
                if (bgColor2 == null) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null && (hero2 = attributes.getHero()) != null) {
                        bgColor = hero2.getBgColor();
                    }
                    bgColor2 = bgColor;
                }
                C8543t c8543t = C19876d.f64268a;
                return bgColor2;
            }
            Artwork artworkM26334b2 = m26334b(mediaEntity, EditorialImageType.VIP_SQUARE);
            String bgColor3 = artworkM26334b2 != null ? artworkM26334b2.getBgColor() : null;
            if (bgColor3 == null) {
                Attributes attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null && (hero = attributes2.getHero()) != null) {
                    bgColor = hero.getBgColor();
                }
                bgColor3 = bgColor;
            }
            C8543t c8543t2 = C19876d.f64268a;
            return bgColor3;
        }

        /* JADX INFO: renamed from: i */
        public static String m26341i(Context ctx, MediaEntity mediaEntity) {
            Integer trackCount;
            C19981l.m26525g(ctx, "ctx");
            if (!(mediaEntity instanceof Album)) {
                return null;
            }
            Attributes attributes = mediaEntity.getAttributes();
            int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
            return ctx.getResources().getQuantityString(R.plurals.song_number, iIntValue, Integer.valueOf(iIntValue));
        }

        /* JADX INFO: renamed from: j */
        public static SpannableString m26342j(Context context, String str) {
            C19981l.m26525g(context, "context");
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

        /* JADX INFO: renamed from: k */
        public static String m26343k(MediaEntity entity) {
            String albumName;
            String str;
            Date releaseDate;
            C19981l.m26525g(entity, "entity");
            Attributes attributes = entity.getAttributes();
            if (attributes == null || (albumName = attributes.getAlbumName()) == null) {
                albumName = "";
            }
            Attributes attributes2 = entity.getAttributes();
            if (attributes2 == null || (releaseDate = attributes2.getReleaseDate()) == null) {
                str = null;
            } else {
                Object value = C19876d.f64268a.getValue();
                C19981l.m26524f(value, "getValue(...)");
                str = ((DateTimeFormatter) value).format(releaseDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
                C19981l.m26524f(str, "format(...)");
            }
            if (albumName.length() == 0) {
                return str;
            }
            return str == null ? albumName : C2495e.m3980a(albumName, " • ", str);
        }
    }
}
