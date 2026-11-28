package p448Va;

import ai.C8543t;
import ai.C8544u;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.InterfaceC10405X;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10590R0;
import com.apple.android.music.C15603v1;
import com.apple.android.music.C15624w1;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15588t0;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p053C9.C0584G;
import p195J3.C2521r;
import p438V0.AbstractC7014v;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p733ka.C19876d;
import p803oi.InterfaceC21233l;
import p973ya.C25349a;
import p973ya.C25352d;
import p973ya.C25353e;
import p973ya.C25354f;
import p973ya.C25357i;
import p973ya.C25358j;
import p973ya.C25359k;

/* JADX INFO: renamed from: Va.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7076r implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23959a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Serializable f23960b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f23961c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f23962d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f23963e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f23964f;

    public /* synthetic */ C7076r(int i10, Serializable serializable, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f23959a = i10;
        this.f23960b = serializable;
        this.f23961c = obj;
        this.f23962d = obj2;
        this.f23963e = obj3;
        this.f23964f = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:18:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:20:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:33:0x0105  */
    /* JADX WARN: Code duplicated, block: B:34:0x010a  */
    /* JADX WARN: Code duplicated, block: B:35:0x010c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0110  */
    /* JADX WARN: Code duplicated, block: B:39:0x0119  */
    /* JADX WARN: Code duplicated, block: B:40:0x0125  */
    /* JADX WARN: Code duplicated, block: B:43:0x012d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0131  */
    /* JADX WARN: Code duplicated, block: B:46:0x0134  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    /* JADX WARN: Code duplicated, block: B:55:0x0157  */
    /* JADX WARN: Code duplicated, block: B:57:0x015c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:61:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0178  */
    /* JADX WARN: Code duplicated, block: B:63:0x017d  */
    /* JADX WARN: Code duplicated, block: B:64:0x017f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    /* JADX WARN: Code duplicated, block: B:68:0x018c  */
    /* JADX WARN: Code duplicated, block: B:69:0x018e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0227  */
    /* JADX WARN: Code duplicated, block: B:73:0x022b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0231  */
    /* JADX WARN: Code duplicated, block: B:77:0x0242  */
    /* JADX WARN: Code duplicated, block: B:87:0x0264  */
    /* JADX WARN: Code duplicated, block: B:90:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:93:0x0309  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Map<String, ? extends List<C15588t0<String, SocialProfile>>> map;
        String str;
        MutableLiveData mutableLiveData;
        String imageUrl;
        String subtitle;
        boolean z10;
        String subtitle2;
        MediaEntity venue;
        boolean z11;
        Concert concert;
        MediaEntity artist;
        LocalDateTime startLocalDateTime;
        String displayName;
        String string;
        String imageUrl2;
        String title;
        Month month;
        Object obj2 = this.f23964f;
        Object obj3 = this.f23963e;
        Object obj4 = this.f23962d;
        Object obj5 = this.f23961c;
        Serializable serializable = this.f23960b;
        switch (this.f23959a) {
            case 0:
                AbstractC7014v abstractC7014v = (AbstractC7014v) obj3;
                AbstractC7014v abstractC7014v2 = (AbstractC7014v) obj2;
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                Pair pair = (Pair) serializable;
                float fFloatValue = ((Number) pair.getFirst()).floatValue() * 0.1f;
                drawWithContent.mo10004E1().f25717a.mo10027a(fFloatValue, 0.0f);
                try {
                    InterfaceC7568e.m10038M1(drawWithContent, abstractC7014v, 0.0f, 0L, null, 14, 62);
                    drawWithContent.mo10004E1().f25717a.mo10027a(-fFloatValue, -0.0f);
                    float fFloatValue2 = (-0.1f) * ((Number) pair.getFirst()).floatValue();
                    drawWithContent.mo10004E1().f25717a.mo10027a(fFloatValue2, 0.0f);
                    try {
                        InterfaceC7568e.m10038M1(drawWithContent, abstractC7014v2, 0.0f, 0L, null, 14, 62);
                        drawWithContent.mo10004E1().f25717a.mo10027a(-fFloatValue2, -0.0f);
                        InterfaceC7568e.m10038M1(drawWithContent, (AbstractC7014v) obj5, 0.0f, 0L, null, 0, 126);
                        InterfaceC7568e.m10038M1(drawWithContent, (AbstractC7014v) obj4, 0.0f, 0L, null, 14, 62);
                        return Unit.f64582a;
                    } catch (Throwable th2) {
                        drawWithContent.mo10004E1().f25717a.mo10027a(-fFloatValue2, -0.0f);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    drawWithContent.mo10004E1().f25717a.mo10027a(-fFloatValue, -0.0f);
                    throw th3;
                }
            default:
                InterfaceC10405X accumulator = (InterfaceC10405X) obj;
                C19981l.m26525g(accumulator, "$this$accumulator");
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                boolean z12 = false;
                boolean zMo15094r = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false;
                MediaEntity mediaEntity = (MediaEntity) serializable;
                C25359k c25359k = (C25359k) obj5;
                C11950t0 c11950t0 = (C11950t0) obj4;
                if (mediaEntity.getContentType() == 6) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    if (C15557f1.m19406j(AppleMusicApplication.C10541a.m15193a())) {
                        map = (Map) obj3;
                        str = (String) obj2;
                        if (C0584G.m1152j(mediaEntity)) {
                            if (zMo15094r) {
                                z12 = true;
                            } else if (mediaEntity.getAttributes() != null) {
                                List<C8544u<String, String, String>> listM10232b = c25359k.f87039a.m10232b(mediaEntity, map);
                                mutableLiveData = new MutableLiveData();
                                imageUrl = mediaEntity.getImageUrl();
                                if (imageUrl != null) {
                                    mutableLiveData.setValue(new String[]{imageUrl});
                                }
                                if ((mediaEntity instanceof Album) || !c25359k.f87046h) {
                                    subtitle = mediaEntity.getSubtitle();
                                } else {
                                    C8543t c8543t = C19876d.f64268a;
                                    Attributes attributes = mediaEntity.getAttributes();
                                    subtitle = C19876d.a.m26338f(attributes != null ? attributes.getReleaseDate() : null);
                                }
                                C15624w1 c15624w1 = new C15624w1();
                                c15624w1.m14988p(c25359k.m31387a(mediaEntity));
                                String artworkBGColor = mediaEntity.getArtworkBGColor();
                                c15624w1.m14991t();
                                c15624w1.f52946M = artworkBGColor;
                                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                                c15624w1.m14991t();
                                c15624w1.f52951W = numValueOf;
                                c15624w1.m14991t();
                                c15624w1.f52959y = mutableLiveData;
                                float imageAspectRatio = mediaEntity.getImageAspectRatio();
                                c15624w1.m14991t();
                                c15624w1.f52952X = imageAspectRatio;
                                Integer numValueOf2 = Integer.valueOf(c25359k.f87041c.mo16509b(mediaEntity.toCollectionItemView(null)));
                                c15624w1.m14991t();
                                c15624w1.f52947Q = numValueOf2;
                                EnumC12444i0 enumC12444i0M16367a = EnumC12444i0.m16367a(mediaEntity);
                                c15624w1.m14991t();
                                c15624w1.f52948T = enumC12444i0M16367a;
                                String strM15592a = UtilsKt.m15592a(mediaEntity);
                                c15624w1.m14991t();
                                c15624w1.f52944H = strM15592a;
                                if (mediaEntity.getUniversalCloudLibraryId() != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                c15624w1.m14991t();
                                c15624w1.f52945L = z10;
                                String title2 = mediaEntity.getTitle();
                                c15624w1.m14991t();
                                c15624w1.f52949U = title2;
                                boolean zIsExplicit = mediaEntity.isExplicit();
                                c15624w1.m14991t();
                                c15624w1.f52954Z = zIsExplicit;
                                boolean zM15436g = C10746b.c.m15436g(mediaEntity);
                                c15624w1.m14991t();
                                c15624w1.f52953Y = zM15436g;
                                c15624w1.m14991t();
                                c15624w1.f52950V = subtitle;
                                c15624w1.m14991t();
                                c15624w1.f52955a0 = listM10232b;
                                C25357i c25357i = new C25357i(c25359k, mediaEntity, c11950t0, str, mutableLiveData);
                                c15624w1.m14991t();
                                c15624w1.f52956k = c25357i;
                                C25358j c25358j = new C25358j(c25359k, mediaEntity);
                                c15624w1.m14991t();
                                c15624w1.f52958x = c25358j;
                                accumulator.add(c15624w1);
                            }
                        } else if (mediaEntity.getAttributes() != null) {
                            List<C8544u<String, String, String>> listM10232b2 = c25359k.f87039a.m10232b(mediaEntity, map);
                            if (!(mediaEntity instanceof Album) && c25359k.f87046h) {
                                C8543t c8543t2 = C19876d.f64268a;
                                Attributes attributes2 = mediaEntity.getAttributes();
                                subtitle2 = C19876d.a.m26338f(attributes2 != null ? attributes2.getReleaseDate() : null);
                            } else if (mediaEntity instanceof Concert) {
                                venue = ((Concert) mediaEntity).getVenue();
                                if (venue != null) {
                                    subtitle2 = venue.getTitle();
                                } else {
                                    subtitle2 = null;
                                }
                            } else if (mediaEntity instanceof RadioStation) {
                                subtitle2 = ((RadioStation) mediaEntity).getSubtitle();
                                if (subtitle2 == null) {
                                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                                    subtitle2 = C2521r.m4026e(R.string.radio_station, "getString(...)");
                                }
                            } else {
                                subtitle2 = mediaEntity.getSubtitle();
                            }
                            z11 = mediaEntity instanceof Concert;
                            if (z11) {
                                concert = (Concert) mediaEntity;
                            } else {
                                concert = null;
                            }
                            if (concert != null) {
                                artist = concert.getArtist();
                            } else {
                                artist = null;
                            }
                            if (concert != null) {
                                startLocalDateTime = concert.getStartLocalDateTime();
                            } else {
                                startLocalDateTime = null;
                            }
                            if (startLocalDateTime != null || (month = startLocalDateTime.getMonth()) == null) {
                                displayName = null;
                            } else {
                                displayName = month.getDisplayName(TextStyle.SHORT_STANDALONE, Locale.getDefault());
                            }
                            if (startLocalDateTime != null) {
                                string = Integer.valueOf(startLocalDateTime.getDayOfMonth()).toString();
                            } else {
                                string = null;
                            }
                            AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                            String strM15431b = C10746b.c.m15431b(AppleMusicApplication.C10541a.m15193a(), concert, false);
                            if (z11) {
                                imageUrl2 = mediaEntity.getImageUrl();
                            } else if (artist != null) {
                                imageUrl2 = artist.getImageUrl();
                            } else {
                                imageUrl2 = null;
                            }
                            if (z11) {
                                title = mediaEntity.getTitle();
                            } else if (artist != null) {
                                title = artist.getTitle();
                            } else {
                                title = null;
                            }
                            C15603v1 c15603v1 = new C15603v1();
                            c15603v1.m14988p(c25359k.m31387a(mediaEntity));
                            String artworkBGColor2 = mediaEntity.getArtworkBGColor();
                            c15603v1.m14991t();
                            c15603v1.f52893H = artworkBGColor2;
                            Integer numValueOf3 = Integer.valueOf(mediaEntity.getContentType());
                            c15603v1.m14991t();
                            c15603v1.f52899V = numValueOf3;
                            c15603v1.m14991t();
                            c15603v1.f52911y = imageUrl2;
                            float imageAspectRatio2 = mediaEntity.getImageAspectRatio();
                            c15603v1.m14991t();
                            c15603v1.f52900W = imageAspectRatio2;
                            Integer numValueOf4 = Integer.valueOf(c25359k.f87041c.mo16509b(mediaEntity.toCollectionItemView(null)));
                            c15603v1.m14991t();
                            c15603v1.f52894L = numValueOf4;
                            EnumC12444i0 enumC12444i0M16367a2 = EnumC12444i0.m16367a(mediaEntity);
                            c15603v1.m14991t();
                            c15603v1.f52895M = enumC12444i0M16367a2;
                            c15603v1.m14991t();
                            c15603v1.f52896Q = title;
                            boolean zIsExplicit2 = mediaEntity.isExplicit();
                            c15603v1.m14991t();
                            c15603v1.f52902Y = zIsExplicit2;
                            boolean zM15436g2 = C10746b.c.m15436g(mediaEntity);
                            c15603v1.m14991t();
                            c15603v1.f52903Z = zM15436g2;
                            c15603v1.m14991t();
                            c15603v1.f52897T = subtitle2;
                            c15603v1.m14991t();
                            c15603v1.f52898U = strM15431b;
                            c15603v1.m14991t();
                            c15603v1.f52905b0 = string;
                            c15603v1.m14991t();
                            c15603v1.f52904a0 = displayName;
                            c15603v1.m14991t();
                            c15603v1.f52901X = listM10232b2;
                            C25353e c25353e = new C25353e(c25359k, c11950t0, mediaEntity, str);
                            c15603v1.m14991t();
                            c15603v1.f52908k = c25353e;
                            C25354f c25354f = new C25354f(c25359k, mediaEntity);
                            c15603v1.m14991t();
                            c15603v1.f52910x = c25354f;
                            accumulator.add(c15603v1);
                        }
                    } else if (mediaEntity.getAttributes() != null) {
                        C10590R0 c10590r0 = new C10590R0();
                        c10590r0.m14988p(c25359k.m31387a(mediaEntity));
                        String artworkBGColor3 = mediaEntity.getArtworkBGColor();
                        c10590r0.m14991t();
                        c10590r0.f39324L = artworkBGColor3;
                        Integer numValueOf5 = Integer.valueOf(mediaEntity.getContentType());
                        c10590r0.m14991t();
                        c10590r0.f39323H = numValueOf5;
                        String imageUrl3 = mediaEntity.getImageUrl();
                        c10590r0.m14991t();
                        c10590r0.f39329l = imageUrl3;
                        boolean zM15436g3 = C10746b.c.m15436g(mediaEntity);
                        c10590r0.m14991t();
                        c10590r0.f39327T = zM15436g3;
                        float imageAspectRatio3 = mediaEntity.getImageAspectRatio();
                        c10590r0.m14991t();
                        c10590r0.f39331y = imageAspectRatio3;
                        Integer numValueOf6 = Integer.valueOf(c25359k.f87041c.mo16509b(mediaEntity.toCollectionItemView(null)));
                        c10590r0.m14991t();
                        c10590r0.f39325M = numValueOf6;
                        String title3 = mediaEntity.getTitle();
                        c10590r0.m14991t();
                        c10590r0.f39330x = title3;
                        boolean zIsExplicit3 = mediaEntity.isExplicit();
                        c10590r0.m14991t();
                        c10590r0.f39326Q = zIsExplicit3;
                        c10590r0.f38188h = new C25349a();
                        C25352d c25352d = new C25352d(c25359k, c11950t0, mediaEntity);
                        c10590r0.m14991t();
                        c10590r0.f39328k = c25352d;
                        accumulator.add(c10590r0);
                    }
                } else {
                    map = (Map) obj3;
                    str = (String) obj2;
                    if (C0584G.m1152j(mediaEntity)) {
                        if (mediaEntity.getAttributes() != null) {
                            List<C8544u<String, String, String>> listM10232b3 = c25359k.f87039a.m10232b(mediaEntity, map);
                            if (!(mediaEntity instanceof Album)) {
                                if (mediaEntity instanceof Concert) {
                                    venue = ((Concert) mediaEntity).getVenue();
                                    if (venue != null) {
                                        subtitle2 = venue.getTitle();
                                    } else {
                                        subtitle2 = null;
                                    }
                                } else if (mediaEntity instanceof RadioStation) {
                                    subtitle2 = ((RadioStation) mediaEntity).getSubtitle();
                                    if (subtitle2 == null) {
                                        AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f38470Q;
                                        subtitle2 = C2521r.m4026e(R.string.radio_station, "getString(...)");
                                    }
                                } else {
                                    subtitle2 = mediaEntity.getSubtitle();
                                }
                            } else if (mediaEntity instanceof Concert) {
                                venue = ((Concert) mediaEntity).getVenue();
                                if (venue != null) {
                                    subtitle2 = venue.getTitle();
                                } else {
                                    subtitle2 = null;
                                }
                            } else if (mediaEntity instanceof RadioStation) {
                                subtitle2 = ((RadioStation) mediaEntity).getSubtitle();
                                if (subtitle2 == null) {
                                    AppleMusicApplication appleMusicApplication5 = AppleMusicApplication.f38470Q;
                                    subtitle2 = C2521r.m4026e(R.string.radio_station, "getString(...)");
                                }
                            } else {
                                subtitle2 = mediaEntity.getSubtitle();
                            }
                            z11 = mediaEntity instanceof Concert;
                            if (z11) {
                                concert = (Concert) mediaEntity;
                            } else {
                                concert = null;
                            }
                            if (concert != null) {
                                artist = concert.getArtist();
                            } else {
                                artist = null;
                            }
                            if (concert != null) {
                                startLocalDateTime = concert.getStartLocalDateTime();
                            } else {
                                startLocalDateTime = null;
                            }
                            if (startLocalDateTime != null) {
                                displayName = null;
                            } else {
                                displayName = null;
                            }
                            if (startLocalDateTime != null) {
                                string = Integer.valueOf(startLocalDateTime.getDayOfMonth()).toString();
                            } else {
                                string = null;
                            }
                            AppleMusicApplication appleMusicApplication6 = AppleMusicApplication.f38470Q;
                            String strM15431b2 = C10746b.c.m15431b(AppleMusicApplication.C10541a.m15193a(), concert, false);
                            if (z11) {
                                imageUrl2 = mediaEntity.getImageUrl();
                            } else if (artist != null) {
                                imageUrl2 = artist.getImageUrl();
                            } else {
                                imageUrl2 = null;
                            }
                            if (z11) {
                                title = mediaEntity.getTitle();
                            } else if (artist != null) {
                                title = artist.getTitle();
                            } else {
                                title = null;
                            }
                            C15603v1 c15603v2 = new C15603v1();
                            c15603v2.m14988p(c25359k.m31387a(mediaEntity));
                            String artworkBGColor4 = mediaEntity.getArtworkBGColor();
                            c15603v2.m14991t();
                            c15603v2.f52893H = artworkBGColor4;
                            Integer numValueOf7 = Integer.valueOf(mediaEntity.getContentType());
                            c15603v2.m14991t();
                            c15603v2.f52899V = numValueOf7;
                            c15603v2.m14991t();
                            c15603v2.f52911y = imageUrl2;
                            float imageAspectRatio4 = mediaEntity.getImageAspectRatio();
                            c15603v2.m14991t();
                            c15603v2.f52900W = imageAspectRatio4;
                            Integer numValueOf8 = Integer.valueOf(c25359k.f87041c.mo16509b(mediaEntity.toCollectionItemView(null)));
                            c15603v2.m14991t();
                            c15603v2.f52894L = numValueOf8;
                            EnumC12444i0 enumC12444i0M16367a3 = EnumC12444i0.m16367a(mediaEntity);
                            c15603v2.m14991t();
                            c15603v2.f52895M = enumC12444i0M16367a3;
                            c15603v2.m14991t();
                            c15603v2.f52896Q = title;
                            boolean zIsExplicit4 = mediaEntity.isExplicit();
                            c15603v2.m14991t();
                            c15603v2.f52902Y = zIsExplicit4;
                            boolean zM15436g4 = C10746b.c.m15436g(mediaEntity);
                            c15603v2.m14991t();
                            c15603v2.f52903Z = zM15436g4;
                            c15603v2.m14991t();
                            c15603v2.f52897T = subtitle2;
                            c15603v2.m14991t();
                            c15603v2.f52898U = strM15431b2;
                            c15603v2.m14991t();
                            c15603v2.f52905b0 = string;
                            c15603v2.m14991t();
                            c15603v2.f52904a0 = displayName;
                            c15603v2.m14991t();
                            c15603v2.f52901X = listM10232b3;
                            C25353e c25353e2 = new C25353e(c25359k, c11950t0, mediaEntity, str);
                            c15603v2.m14991t();
                            c15603v2.f52908k = c25353e2;
                            C25354f c25354f2 = new C25354f(c25359k, mediaEntity);
                            c15603v2.m14991t();
                            c15603v2.f52910x = c25354f2;
                            accumulator.add(c15603v2);
                        }
                    } else if (zMo15094r) {
                        z12 = true;
                    } else if (mediaEntity.getAttributes() != null) {
                        List<C8544u<String, String, String>> listM10232b4 = c25359k.f87039a.m10232b(mediaEntity, map);
                        mutableLiveData = new MutableLiveData();
                        imageUrl = mediaEntity.getImageUrl();
                        if (imageUrl != null) {
                            mutableLiveData.setValue(new String[]{imageUrl});
                        }
                        if (mediaEntity instanceof Album) {
                            subtitle = mediaEntity.getSubtitle();
                        } else {
                            subtitle = mediaEntity.getSubtitle();
                        }
                        C15624w1 c15624w2 = new C15624w1();
                        c15624w2.m14988p(c25359k.m31387a(mediaEntity));
                        String artworkBGColor5 = mediaEntity.getArtworkBGColor();
                        c15624w2.m14991t();
                        c15624w2.f52946M = artworkBGColor5;
                        Integer numValueOf9 = Integer.valueOf(mediaEntity.getContentType());
                        c15624w2.m14991t();
                        c15624w2.f52951W = numValueOf9;
                        c15624w2.m14991t();
                        c15624w2.f52959y = mutableLiveData;
                        float imageAspectRatio5 = mediaEntity.getImageAspectRatio();
                        c15624w2.m14991t();
                        c15624w2.f52952X = imageAspectRatio5;
                        Integer numValueOf10 = Integer.valueOf(c25359k.f87041c.mo16509b(mediaEntity.toCollectionItemView(null)));
                        c15624w2.m14991t();
                        c15624w2.f52947Q = numValueOf10;
                        EnumC12444i0 enumC12444i0M16367a4 = EnumC12444i0.m16367a(mediaEntity);
                        c15624w2.m14991t();
                        c15624w2.f52948T = enumC12444i0M16367a4;
                        String strM15592a2 = UtilsKt.m15592a(mediaEntity);
                        c15624w2.m14991t();
                        c15624w2.f52944H = strM15592a2;
                        if (mediaEntity.getUniversalCloudLibraryId() != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        c15624w2.m14991t();
                        c15624w2.f52945L = z10;
                        String title4 = mediaEntity.getTitle();
                        c15624w2.m14991t();
                        c15624w2.f52949U = title4;
                        boolean zIsExplicit5 = mediaEntity.isExplicit();
                        c15624w2.m14991t();
                        c15624w2.f52954Z = zIsExplicit5;
                        boolean zM15436g5 = C10746b.c.m15436g(mediaEntity);
                        c15624w2.m14991t();
                        c15624w2.f52953Y = zM15436g5;
                        c15624w2.m14991t();
                        c15624w2.f52950V = subtitle;
                        c15624w2.m14991t();
                        c15624w2.f52955a0 = listM10232b4;
                        C25357i c25357i2 = new C25357i(c25359k, mediaEntity, c11950t0, str, mutableLiveData);
                        c15624w2.m14991t();
                        c15624w2.f52956k = c25357i2;
                        C25358j c25358j2 = new C25358j(c25359k, mediaEntity);
                        c15624w2.m14991t();
                        c15624w2.f52958x = c25358j2;
                        accumulator.add(c15624w2);
                    }
                }
                return Boolean.valueOf(!z12);
        }
    }
}
