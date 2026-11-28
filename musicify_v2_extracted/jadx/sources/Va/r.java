package Va;

import C9.G;
import V0.AbstractC2555v;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.X;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.R0;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.utils.f1;
import com.apple.android.music.v1;
import com.apple.android.music.w1;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f23654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f23657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f23658f;

    public /* synthetic */ r(int i10, Serializable serializable, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f23653a = i10;
        this.f23654b = serializable;
        this.f23655c = obj;
        this.f23656d = obj2;
        this.f23657e = obj3;
        this.f23658f = obj4;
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
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Map<String, ? extends List<C4175t0<String, SocialProfile>>> map;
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
        Object obj2 = this.f23658f;
        Object obj3 = this.f23657e;
        Object obj4 = this.f23656d;
        Object obj5 = this.f23655c;
        Serializable serializable = this.f23654b;
        switch (this.f23653a) {
            case 0:
                AbstractC2555v abstractC2555v = (AbstractC2555v) obj3;
                AbstractC2555v abstractC2555v2 = (AbstractC2555v) obj2;
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                Pair pair = (Pair) serializable;
                float fFloatValue = ((Number) pair.getFirst()).floatValue() * 0.1f;
                drawWithContent.E1().f25374a.a(fFloatValue, 0.0f);
                try {
                    X0.e.M1(drawWithContent, abstractC2555v, 0.0f, 0L, null, 14, 62);
                    drawWithContent.E1().f25374a.a(-fFloatValue, -0.0f);
                    float fFloatValue2 = (-0.1f) * ((Number) pair.getFirst()).floatValue();
                    drawWithContent.E1().f25374a.a(fFloatValue2, 0.0f);
                    try {
                        X0.e.M1(drawWithContent, abstractC2555v2, 0.0f, 0L, null, 14, 62);
                        drawWithContent.E1().f25374a.a(-fFloatValue2, -0.0f);
                        X0.e.M1(drawWithContent, (AbstractC2555v) obj5, 0.0f, 0L, null, 0, 126);
                        X0.e.M1(drawWithContent, (AbstractC2555v) obj4, 0.0f, 0L, null, 14, 62);
                        return Unit.f62964a;
                    } catch (Throwable th2) {
                        drawWithContent.E1().f25374a.a(-fFloatValue2, -0.0f);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    drawWithContent.E1().f25374a.a(-fFloatValue, -0.0f);
                    throw th3;
                }
            default:
                X accumulator = (X) obj;
                kotlin.jvm.internal.l.g(accumulator, "$this$accumulator");
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                boolean z12 = false;
                boolean zR = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false;
                MediaEntity mediaEntity = (MediaEntity) serializable;
                ya.k kVar = (ya.k) obj5;
                C3492t0 c3492t0 = (C3492t0) obj4;
                if (mediaEntity.getContentType() == 6) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    if (f1.j(AppleMusicApplication.a.a())) {
                        map = (Map) obj3;
                        str = (String) obj2;
                        if (G.j(mediaEntity)) {
                            if (zR) {
                                z12 = true;
                            } else if (mediaEntity.getAttributes() != null) {
                                List<p020ai.u<String, String, String>> listB = kVar.f85147a.b(mediaEntity, map);
                                mutableLiveData = new MutableLiveData();
                                imageUrl = mediaEntity.getImageUrl();
                                if (imageUrl != null) {
                                    mutableLiveData.setValue(new String[]{imageUrl});
                                }
                                if ((mediaEntity instanceof Album) || !kVar.f85154h) {
                                    subtitle = mediaEntity.getSubtitle();
                                } else {
                                    p020ai.t tVar = p223ka.d.f62653a;
                                    Attributes attributes = mediaEntity.getAttributes();
                                    subtitle = ka.d.a.f(attributes != null ? attributes.getReleaseDate() : null);
                                }
                                w1 w1Var = new w1();
                                w1Var.p(kVar.a(mediaEntity));
                                String artworkBGColor = mediaEntity.getArtworkBGColor();
                                w1Var.t();
                                w1Var.f51559M = artworkBGColor;
                                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                                w1Var.t();
                                w1Var.f51564W = numValueOf;
                                w1Var.t();
                                w1Var.f51571y = mutableLiveData;
                                float imageAspectRatio = mediaEntity.getImageAspectRatio();
                                w1Var.t();
                                w1Var.f51565X = imageAspectRatio;
                                Integer numValueOf2 = Integer.valueOf(kVar.f85149c.b(mediaEntity.toCollectionItemView(null)));
                                w1Var.t();
                                w1Var.f51560Q = numValueOf2;
                                EnumC3607i0 enumC3607i0A = EnumC3607i0.a(mediaEntity);
                                w1Var.t();
                                w1Var.f51561T = enumC3607i0A;
                                String strA = UtilsKt.a(mediaEntity);
                                w1Var.t();
                                w1Var.f51557H = strA;
                                if (mediaEntity.getUniversalCloudLibraryId() != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                w1Var.t();
                                w1Var.f51558L = z10;
                                String title2 = mediaEntity.getTitle();
                                w1Var.t();
                                w1Var.f51562U = title2;
                                boolean zIsExplicit = mediaEntity.isExplicit();
                                w1Var.t();
                                w1Var.f51567Z = zIsExplicit;
                                boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                                w1Var.t();
                                w1Var.f51566Y = zG;
                                w1Var.t();
                                w1Var.f51563V = subtitle;
                                w1Var.t();
                                w1Var.f51568a0 = listB;
                                ya.i iVar = new ya.i(kVar, mediaEntity, c3492t0, str, mutableLiveData);
                                w1Var.t();
                                w1Var.f51569k = iVar;
                                ya.j jVar = new ya.j(kVar, mediaEntity);
                                w1Var.t();
                                w1Var.f51570x = jVar;
                                accumulator.add(w1Var);
                            }
                        } else if (mediaEntity.getAttributes() != null) {
                            List<p020ai.u<String, String, String>> listB2 = kVar.f85147a.b(mediaEntity, map);
                            if (!(mediaEntity instanceof Album) && kVar.f85154h) {
                                p020ai.t tVar2 = p223ka.d.f62653a;
                                Attributes attributes2 = mediaEntity.getAttributes();
                                subtitle2 = ka.d.a.f(attributes2 != null ? attributes2.getReleaseDate() : null);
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
                                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                                    subtitle2 = J3.r.e(R.string.radio_station, "getString(...)");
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
                            AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
                            String strB = com.apple.android.music.collection.mediaapi.controller.b.c.b(AppleMusicApplication.a.a(), concert, false);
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
                            v1 v1Var = new v1();
                            v1Var.p(kVar.a(mediaEntity));
                            String artworkBGColor2 = mediaEntity.getArtworkBGColor();
                            v1Var.t();
                            v1Var.f51508H = artworkBGColor2;
                            Integer numValueOf3 = Integer.valueOf(mediaEntity.getContentType());
                            v1Var.t();
                            v1Var.f51514V = numValueOf3;
                            v1Var.t();
                            v1Var.f51525y = imageUrl2;
                            float imageAspectRatio2 = mediaEntity.getImageAspectRatio();
                            v1Var.t();
                            v1Var.f51515W = imageAspectRatio2;
                            Integer numValueOf4 = Integer.valueOf(kVar.f85149c.b(mediaEntity.toCollectionItemView(null)));
                            v1Var.t();
                            v1Var.f51509L = numValueOf4;
                            EnumC3607i0 enumC3607i0A2 = EnumC3607i0.a(mediaEntity);
                            v1Var.t();
                            v1Var.f51510M = enumC3607i0A2;
                            v1Var.t();
                            v1Var.f51511Q = title;
                            boolean zIsExplicit2 = mediaEntity.isExplicit();
                            v1Var.t();
                            v1Var.f51517Y = zIsExplicit2;
                            boolean zG2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                            v1Var.t();
                            v1Var.f51518Z = zG2;
                            v1Var.t();
                            v1Var.f51512T = subtitle2;
                            v1Var.t();
                            v1Var.f51513U = strB;
                            v1Var.t();
                            v1Var.f51520b0 = string;
                            v1Var.t();
                            v1Var.f51519a0 = displayName;
                            v1Var.t();
                            v1Var.f51516X = listB2;
                            ya.e eVar = new ya.e(kVar, c3492t0, mediaEntity, str);
                            v1Var.t();
                            v1Var.f51523k = eVar;
                            ya.f fVar = new ya.f(kVar, mediaEntity);
                            v1Var.t();
                            v1Var.f51524x = fVar;
                            accumulator.add(v1Var);
                        }
                    } else if (mediaEntity.getAttributes() != null) {
                        R0 r10 = new R0();
                        r10.p(kVar.a(mediaEntity));
                        String artworkBGColor3 = mediaEntity.getArtworkBGColor();
                        r10.t();
                        r10.f38173L = artworkBGColor3;
                        Integer numValueOf5 = Integer.valueOf(mediaEntity.getContentType());
                        r10.t();
                        r10.f38172H = numValueOf5;
                        String imageUrl3 = mediaEntity.getImageUrl();
                        r10.t();
                        r10.l = imageUrl3;
                        boolean zG3 = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                        r10.t();
                        r10.f38176T = zG3;
                        float imageAspectRatio3 = mediaEntity.getImageAspectRatio();
                        r10.t();
                        r10.f38179y = imageAspectRatio3;
                        Integer numValueOf6 = Integer.valueOf(kVar.f85149c.b(mediaEntity.toCollectionItemView(null)));
                        r10.t();
                        r10.f38174M = numValueOf6;
                        String title3 = mediaEntity.getTitle();
                        r10.t();
                        r10.f38178x = title3;
                        boolean zIsExplicit3 = mediaEntity.isExplicit();
                        r10.t();
                        r10.f38175Q = zIsExplicit3;
                        r10.f37599h = new ya.a();
                        ya.d dVar = new ya.d(kVar, c3492t0, mediaEntity);
                        r10.t();
                        r10.f38177k = dVar;
                        accumulator.add(r10);
                    }
                } else {
                    map = (Map) obj3;
                    str = (String) obj2;
                    if (G.j(mediaEntity)) {
                        if (mediaEntity.getAttributes() != null) {
                            List<p020ai.u<String, String, String>> listB3 = kVar.f85147a.b(mediaEntity, map);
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
                                        AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f37873Q;
                                        subtitle2 = J3.r.e(R.string.radio_station, "getString(...)");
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
                                    AppleMusicApplication appleMusicApplication5 = AppleMusicApplication.f37873Q;
                                    subtitle2 = J3.r.e(R.string.radio_station, "getString(...)");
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
                            AppleMusicApplication appleMusicApplication6 = AppleMusicApplication.f37873Q;
                            String strB2 = com.apple.android.music.collection.mediaapi.controller.b.c.b(AppleMusicApplication.a.a(), concert, false);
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
                            v1 v1Var2 = new v1();
                            v1Var2.p(kVar.a(mediaEntity));
                            String artworkBGColor4 = mediaEntity.getArtworkBGColor();
                            v1Var2.t();
                            v1Var2.f51508H = artworkBGColor4;
                            Integer numValueOf7 = Integer.valueOf(mediaEntity.getContentType());
                            v1Var2.t();
                            v1Var2.f51514V = numValueOf7;
                            v1Var2.t();
                            v1Var2.f51525y = imageUrl2;
                            float imageAspectRatio4 = mediaEntity.getImageAspectRatio();
                            v1Var2.t();
                            v1Var2.f51515W = imageAspectRatio4;
                            Integer numValueOf8 = Integer.valueOf(kVar.f85149c.b(mediaEntity.toCollectionItemView(null)));
                            v1Var2.t();
                            v1Var2.f51509L = numValueOf8;
                            EnumC3607i0 enumC3607i0A3 = EnumC3607i0.a(mediaEntity);
                            v1Var2.t();
                            v1Var2.f51510M = enumC3607i0A3;
                            v1Var2.t();
                            v1Var2.f51511Q = title;
                            boolean zIsExplicit4 = mediaEntity.isExplicit();
                            v1Var2.t();
                            v1Var2.f51517Y = zIsExplicit4;
                            boolean zG4 = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                            v1Var2.t();
                            v1Var2.f51518Z = zG4;
                            v1Var2.t();
                            v1Var2.f51512T = subtitle2;
                            v1Var2.t();
                            v1Var2.f51513U = strB2;
                            v1Var2.t();
                            v1Var2.f51520b0 = string;
                            v1Var2.t();
                            v1Var2.f51519a0 = displayName;
                            v1Var2.t();
                            v1Var2.f51516X = listB3;
                            ya.e eVar2 = new ya.e(kVar, c3492t0, mediaEntity, str);
                            v1Var2.t();
                            v1Var2.f51523k = eVar2;
                            ya.f fVar2 = new ya.f(kVar, mediaEntity);
                            v1Var2.t();
                            v1Var2.f51524x = fVar2;
                            accumulator.add(v1Var2);
                        }
                    } else if (zR) {
                        z12 = true;
                    } else if (mediaEntity.getAttributes() != null) {
                        List<p020ai.u<String, String, String>> listB4 = kVar.f85147a.b(mediaEntity, map);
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
                        w1 w1Var2 = new w1();
                        w1Var2.p(kVar.a(mediaEntity));
                        String artworkBGColor5 = mediaEntity.getArtworkBGColor();
                        w1Var2.t();
                        w1Var2.f51559M = artworkBGColor5;
                        Integer numValueOf9 = Integer.valueOf(mediaEntity.getContentType());
                        w1Var2.t();
                        w1Var2.f51564W = numValueOf9;
                        w1Var2.t();
                        w1Var2.f51571y = mutableLiveData;
                        float imageAspectRatio5 = mediaEntity.getImageAspectRatio();
                        w1Var2.t();
                        w1Var2.f51565X = imageAspectRatio5;
                        Integer numValueOf10 = Integer.valueOf(kVar.f85149c.b(mediaEntity.toCollectionItemView(null)));
                        w1Var2.t();
                        w1Var2.f51560Q = numValueOf10;
                        EnumC3607i0 enumC3607i0A4 = EnumC3607i0.a(mediaEntity);
                        w1Var2.t();
                        w1Var2.f51561T = enumC3607i0A4;
                        String strA2 = UtilsKt.a(mediaEntity);
                        w1Var2.t();
                        w1Var2.f51557H = strA2;
                        if (mediaEntity.getUniversalCloudLibraryId() != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        w1Var2.t();
                        w1Var2.f51558L = z10;
                        String title4 = mediaEntity.getTitle();
                        w1Var2.t();
                        w1Var2.f51562U = title4;
                        boolean zIsExplicit5 = mediaEntity.isExplicit();
                        w1Var2.t();
                        w1Var2.f51567Z = zIsExplicit5;
                        boolean zG5 = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                        w1Var2.t();
                        w1Var2.f51566Y = zG5;
                        w1Var2.t();
                        w1Var2.f51563V = subtitle;
                        w1Var2.t();
                        w1Var2.f51568a0 = listB4;
                        ya.i iVar2 = new ya.i(kVar, mediaEntity, c3492t0, str, mutableLiveData);
                        w1Var2.t();
                        w1Var2.f51569k = iVar2;
                        ya.j jVar2 = new ya.j(kVar, mediaEntity);
                        w1Var2.t();
                        w1Var2.f51570x = jVar2;
                        accumulator.add(w1Var2);
                    }
                }
                return Boolean.valueOf(!z12);
        }
    }
}
