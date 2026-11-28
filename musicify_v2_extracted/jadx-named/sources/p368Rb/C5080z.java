package p368Rb;

import ai.C8541r;
import ai.C8543t;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.AirTime;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioShow;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p155H4.C1894b;
import p212K.C2980U;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5550O0;
import p438V0.C7017y;
import p449Vb.C7091D;
import p466W8.EnumC7427d;
import p529Zb.C8259f;
import p568bc.C9927l;
import p592d1.InterfaceC18030a;
import p733ka.C19876d;
import p795oa.C21151g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Rb.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5080z extends C8259f {

    /* JADX INFO: renamed from: a */
    public final boolean f17290a;

    /* JADX INFO: renamed from: Rb.z$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.PathRoomLockupFactory$Lockup$2$1", m24904f = "PathRoomLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f17291a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f17292b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C5080z f17293c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f17294d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C3932d f17295e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f17296f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f17297g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, C5080z c5080z, int i10, C3932d c3932d, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17291a = str;
            this.f17292b = mediaEntity;
            this.f17293c = c5080z;
            this.f17294d = i10;
            this.f17295e = c3932d;
            this.f17296f = str2;
            this.f17297g = str3;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f17291a, this.f17292b, this.f17293c, this.f17294d, this.f17295e, this.f17296f, this.f17297g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f17292b;
            String id2 = mediaEntity.getId();
            this.f17293c.getClass();
            String strM10804c = C8259f.m10804c(mediaEntity);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String title = mediaEntity.getTitle();
            String str = this.f17296f;
            String str2 = this.f17297g;
            int i10 = this.f17294d;
            String str3 = this.f17291a;
            C5054I.m7347c(id2, i10, strM10804c, contentType, kind, title, str3, str3, false, null, this.f17295e, str, str2, 512);
            return Unit.f64582a;
        }
    }

    public C5080z(boolean z10) {
        this.f17290a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0270  */
    /* JADX WARN: Code duplicated, block: B:106:0x0276  */
    /* JADX WARN: Code duplicated, block: B:107:0x027c  */
    /* JADX WARN: Code duplicated, block: B:110:0x02be  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:130:0x0359  */
    /* JADX WARN: Code duplicated, block: B:133:0x0362 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x0368  */
    /* JADX WARN: Code duplicated, block: B:138:0x036d  */
    /* JADX WARN: Code duplicated, block: B:141:0x037b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0384  */
    /* JADX WARN: Code duplicated, block: B:147:0x038a A[PHI: r3
      0x038a: PHI (r3v14 Rb.z) = (r3v12 Rb.z), (r3v15 Rb.z) binds: [B:146:0x0388, B:142:0x0381] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:148:0x038d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0396  */
    /* JADX WARN: Code duplicated, block: B:154:0x039f  */
    /* JADX WARN: Code duplicated, block: B:157:0x03a5 A[PHI: r4
      0x03a5: PHI (r4v20 int) = (r4v18 int), (r4v21 int) binds: [B:156:0x03a3, B:152:0x039c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:163:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:165:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:168:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:51:0x012a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0134 A[PHI: r28
      0x0134: PHI (r28v2 int) = (r28v0 int), (r28v3 int) binds: [B:54:0x0132, B:52:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:59:0x013e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x0144  */
    /* JADX WARN: Code duplicated, block: B:65:0x0173  */
    /* JADX WARN: Code duplicated, block: B:67:0x0184  */
    /* JADX WARN: Code duplicated, block: B:70:0x018c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0192  */
    /* JADX WARN: Code duplicated, block: B:73:0x0197  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0209  */
    /* JADX WARN: Code duplicated, block: B:96:0x0232 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0234  */
    /* JADX WARN: Code duplicated, block: B:98:0x024a  */
    @Override // p529Zb.C8259f, p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, final int i10, final List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        boolean z12;
        boolean z13;
        boolean zMo31797C;
        Object objMo31795A;
        int i12;
        int i13;
        boolean z14;
        boolean z15;
        Object obj;
        InterfaceC4280i interfaceC4280iM4802d;
        String strM27858b;
        Attributes attributes;
        String streamingRadioSubType;
        String secondarySubTitle;
        CollectionItemView collectionItemView$default;
        CollectionItemView collectionItemView;
        RadioStation radioStation;
        Date dateFrom;
        String description;
        String upperCase;
        AirTime airTime;
        String start;
        String strM19369d;
        String str2;
        boolean zMo31797C2;
        Object objMo31795A2;
        C3932d f27290a;
        boolean z16;
        C5080z c5080z;
        boolean z17;
        int i14;
        boolean z18;
        boolean zMo31797C3;
        Object objMo31795A3;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n.mo31810P(1645523423);
        MediaEntity mediaEntity = entities.get(i10);
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n.mo31835y(C21471o0.f69655l);
        final String type = mediaEntity.getType();
        String artworkBGColor = mediaEntity.getArtworkBGColor();
        C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        interfaceC25604n.mo31810P(-144642520);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        Object obj2 = InterfaceC25604n.a.f87992a;
        if (objMo31795A4 == obj2) {
            objMo31795A4 = C1894b.m3197b(interfaceC25604n);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A4;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-144648642);
        int i15 = (i11 & 29360128) ^ 12582912;
        C7017y c7017y2 = c7017y;
        boolean zMo31797C4 = interfaceC25604n.mo31797C(interfaceC18030a) | ((i15 > 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608);
        int i16 = (i11 & 112) ^ 48;
        if (i16 <= 32 || !interfaceC25604n.mo31815e(i10)) {
            z12 = zMo31797C4;
            if ((i11 & 48) != 32) {
                z13 = false;
            }
            zMo31797C = z12 | z13 | interfaceC25604n.mo31797C(entities);
            objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == obj2) {
                objMo31795A = new InterfaceC21222a() { // from class: Rb.w
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(-144654783);
            boolean zMo31809O = interfaceC25604n.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
            i12 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
            if (i12 > 536870912 || !interfaceC25604n.mo31809O(this)) {
                i13 = 1879048192;
                if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                    z14 = false;
                }
                z15 = zMo31809O | z14;
                Object objMo31795A5 = interfaceC25604n.mo31795A();
                if (!z15 || objMo31795A5 == obj2) {
                    obj = new InterfaceC21222a() { // from class: Rb.x
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            if (type != null) {
                                Integer numValueOf = Integer.valueOf(i10);
                                this.getClass();
                                onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n.mo31830t(obj);
                } else {
                    obj = objMo31795A5;
                }
                interfaceC25604n.mo31804J();
                interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj, C13449BR.topBody);
                if (C19981l.m26521c(mediaEntity.getType(), Type.STATIONS.getType())) {
                    interfaceC25604n.mo31810P(-188739340);
                    strM27858b = C21151g.m27858b(mediaEntity);
                    C19981l.m26525g(context, "context");
                    if (z11) {
                        strM19369d = C21151g.m27857a(mediaEntity);
                    } else {
                        attributes = mediaEntity.getAttributes();
                        if (attributes != null) {
                            streamingRadioSubType = attributes.getStreamingRadioSubType();
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                            collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                            if (collectionItemView$default instanceof RadioShow) {
                                RadioShow radioShow = (RadioShow) collectionItemView$default;
                                strM19369d = C15506L0.m19369d(radioShow.getStartTime(), radioShow.getEndTime(), C19981l.m26521c(Locale.US, Locale.getDefault()), C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                            } else {
                                if (collectionItemView$default instanceof RadioStation) {
                                    radioStation = (RadioStation) collectionItemView$default;
                                    if (radioStation.getAirTime() != null) {
                                        airTime = radioStation.getAirTime();
                                        int i17 = C15501J.f52517b;
                                        if (airTime != null) {
                                            try {
                                                start = airTime.getStart();
                                            } catch (Exception unused) {
                                                if (airTime != null) {
                                                    airTime.getStart();
                                                }
                                                dateFrom = null;
                                            }
                                        } else {
                                            start = null;
                                        }
                                        dateFrom = Date.from(Instant.parse(start));
                                        C19981l.m26522d(dateFrom);
                                    } else {
                                        dateFrom = null;
                                    }
                                    description = radioStation.getDescription();
                                    collectionItemView = collectionItemView$default;
                                    if (radioStation.getEpisodeNumber() != -1) {
                                        String string = context.getString(R.string.episode, Integer.valueOf(radioStation.getEpisodeNumber()));
                                        C19981l.m26524f(string, "getString(...)");
                                        Locale locale = Locale.getDefault();
                                        C19981l.m26524f(locale, "getDefault(...)");
                                        upperCase = string.toUpperCase(locale);
                                        C19981l.m26524f(upperCase, "toUpperCase(...)");
                                    } else if (dateFrom != null) {
                                        String strM19355s = C15501J.m19355s(context, dateFrom, C15501J.a.MONTH_DAY_YEAR, null);
                                        Locale locale2 = Locale.getDefault();
                                        C19981l.m26524f(locale2, "getDefault(...)");
                                        upperCase = strM19355s.toUpperCase(locale2);
                                        C19981l.m26524f(upperCase, "toUpperCase(...)");
                                    } else {
                                        secondarySubTitle = null;
                                        if (description == null && !TextUtils.isEmpty(description)) {
                                            C15564i c15564i = C15564i.f52666a;
                                            String string2 = Html.fromHtml(description, 0).toString();
                                            Locale locale3 = Locale.getDefault();
                                            C19981l.m26524f(locale3, "getDefault(...)");
                                            String upperCase2 = string2.toUpperCase(locale3);
                                            C19981l.m26524f(upperCase2, "toUpperCase(...)");
                                            secondarySubTitle = upperCase2;
                                        }
                                    }
                                    secondarySubTitle = upperCase;
                                } else {
                                    collectionItemView = collectionItemView$default;
                                    secondarySubTitle = null;
                                }
                                if (collectionItemView != null) {
                                    secondarySubTitle = collectionItemView.getSecondarySubTitle();
                                }
                            }
                            str2 = secondarySubTitle;
                            InterfaceC4280i interfaceC4280iMo6436d1 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
                            String strM27859c = C21151g.m27859c(mediaEntity);
                            String imageUrl = mediaEntity.getImageUrl();
                            int iM19468c = C15582q0.m19468c(mediaEntity);
                            boolean zIsExplicit = mediaEntity.isExplicit();
                            interfaceC25604n.mo31810P(-144608586);
                            zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
                            objMo31795A2 = interfaceC25604n.mo31795A();
                            if (zMo31797C2 || objMo31795A2 == obj2) {
                                objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                                    @Override // p803oi.InterfaceC21222a
                                    public final Object invoke() {
                                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                                        return Unit.f64582a;
                                    }
                                };
                                interfaceC25604n.mo31830t(objMo31795A2);
                            }
                            interfaceC25604n.mo31804J();
                            C7091D.m9617a(interfaceC4280iMo6436d1, strM27859c, strM27858b, null, imageUrl, c7017y2, 0.0f, null, null, z10, iM19468c, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
                            f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                            String id2 = mediaEntity.getId();
                            Integer numValueOf = Integer.valueOf(i10);
                            Boolean boolValueOf = Boolean.valueOf(z11);
                            interfaceC25604n.mo31810P(-144598822);
                            if (((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n.mo31809O(str)) {
                                z16 = true;
                            } else if ((i11 & 196608) == 131072) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            boolean zMo31797C5 = interfaceC25604n.mo31797C(mediaEntity) | z16;
                            if (i12 > 536870912) {
                                c5080z = this;
                                if (interfaceC25604n.mo31809O(c5080z)) {
                                    z17 = true;
                                }
                                boolean z19 = zMo31797C5 | z17;
                                if (i16 > 32) {
                                    i14 = i10;
                                    if (!interfaceC25604n.mo31815e(i14)) {
                                        z18 = true;
                                    }
                                    zMo31797C3 = z19 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                                    objMo31795A3 = interfaceC25604n.mo31795A();
                                    if (zMo31797C3 || objMo31795A3 == obj2) {
                                        Object aVar2 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                        interfaceC25604n.mo31830t(aVar2);
                                        objMo31795A3 = aVar2;
                                    }
                                    interfaceC25604n.mo31804J();
                                    C25555V.m31752e(id2, numValueOf, boolValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                                    interfaceC25604n.mo31804J();
                                } else {
                                    i14 = i10;
                                }
                                if ((i11 & 48) == 32) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                zMo31797C3 = z19 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                                objMo31795A3 = interfaceC25604n.mo31795A();
                                if (zMo31797C3) {
                                    Object aVar3 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                    interfaceC25604n.mo31830t(aVar3);
                                    objMo31795A3 = aVar3;
                                } else {
                                    Object aVar4 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                    interfaceC25604n.mo31830t(aVar4);
                                    objMo31795A3 = aVar4;
                                }
                                interfaceC25604n.mo31804J();
                                C25555V.m31752e(id2, numValueOf, boolValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                                interfaceC25604n.mo31804J();
                            } else {
                                c5080z = this;
                            }
                            if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            boolean z110 = zMo31797C5 | z17;
                            if (i16 > 32) {
                                i14 = i10;
                                if (!interfaceC25604n.mo31815e(i14)) {
                                    z18 = true;
                                }
                                zMo31797C3 = z110 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                                objMo31795A3 = interfaceC25604n.mo31795A();
                                if (zMo31797C3) {
                                    Object aVar5 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                    interfaceC25604n.mo31830t(aVar5);
                                    objMo31795A3 = aVar5;
                                } else {
                                    Object aVar6 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                    interfaceC25604n.mo31830t(aVar6);
                                    objMo31795A3 = aVar6;
                                }
                                interfaceC25604n.mo31804J();
                                C25555V.m31752e(id2, numValueOf, boolValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                                interfaceC25604n.mo31804J();
                            } else {
                                i14 = i10;
                            }
                            if ((i11 & 48) == 32) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zMo31797C3 = z110 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                            objMo31795A3 = interfaceC25604n.mo31795A();
                            if (zMo31797C3) {
                                Object aVar7 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar7);
                                objMo31795A3 = aVar7;
                            } else {
                                Object aVar8 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar8);
                                objMo31795A3 = aVar8;
                            }
                            interfaceC25604n.mo31804J();
                            C25555V.m31752e(id2, numValueOf, boolValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                            interfaceC25604n.mo31804J();
                        } else {
                            secondarySubTitle = null;
                        }
                        str2 = secondarySubTitle;
                        InterfaceC4280i interfaceC4280iMo6436d2 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
                        String strM27859c2 = C21151g.m27859c(mediaEntity);
                        String imageUrl2 = mediaEntity.getImageUrl();
                        int iM19468c2 = C15582q0.m19468c(mediaEntity);
                        boolean zIsExplicit2 = mediaEntity.isExplicit();
                        interfaceC25604n.mo31810P(-144608586);
                        zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
                        objMo31795A2 = interfaceC25604n.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n.mo31830t(objMo31795A2);
                        }
                        interfaceC25604n.mo31804J();
                        C7091D.m9617a(interfaceC4280iMo6436d2, strM27859c2, strM27858b, null, imageUrl2, c7017y2, 0.0f, null, null, z10, iM19468c2, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit2, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
                        f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                        String id3 = mediaEntity.getId();
                        Integer numValueOf2 = Integer.valueOf(i10);
                        Boolean boolValueOf2 = Boolean.valueOf(z11);
                        interfaceC25604n.mo31810P(-144598822);
                        if (((i11 & 458752) ^ 196608) <= 131072) {
                        }
                        if ((i11 & 196608) == 131072) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        boolean zMo31797C6 = interfaceC25604n.mo31797C(mediaEntity) | z16;
                        if (i12 > 536870912) {
                            c5080z = this;
                            if (interfaceC25604n.mo31809O(c5080z)) {
                                z17 = true;
                            }
                            boolean z111 = zMo31797C6 | z17;
                            if (i16 > 32) {
                                i14 = i10;
                                if (!interfaceC25604n.mo31815e(i14)) {
                                    z18 = true;
                                }
                                zMo31797C3 = z111 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                                objMo31795A3 = interfaceC25604n.mo31795A();
                                if (zMo31797C3) {
                                    Object aVar9 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                    interfaceC25604n.mo31830t(aVar9);
                                    objMo31795A3 = aVar9;
                                } else {
                                    Object aVar10 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                    interfaceC25604n.mo31830t(aVar10);
                                    objMo31795A3 = aVar10;
                                }
                                interfaceC25604n.mo31804J();
                                C25555V.m31752e(id3, numValueOf2, boolValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                                interfaceC25604n.mo31804J();
                            } else {
                                i14 = i10;
                            }
                            if ((i11 & 48) == 32) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zMo31797C3 = z111 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                            objMo31795A3 = interfaceC25604n.mo31795A();
                            if (zMo31797C3) {
                                Object aVar11 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar11);
                                objMo31795A3 = aVar11;
                            } else {
                                Object aVar12 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar12);
                                objMo31795A3 = aVar12;
                            }
                            interfaceC25604n.mo31804J();
                            C25555V.m31752e(id3, numValueOf2, boolValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                            interfaceC25604n.mo31804J();
                        } else {
                            c5080z = this;
                        }
                        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean z112 = zMo31797C6 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC25604n.mo31815e(i14)) {
                                z18 = true;
                            }
                            zMo31797C3 = z112 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                            objMo31795A3 = interfaceC25604n.mo31795A();
                            if (zMo31797C3) {
                                Object aVar13 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar13);
                                objMo31795A3 = aVar13;
                            } else {
                                Object aVar14 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar14);
                                objMo31795A3 = aVar14;
                            }
                            interfaceC25604n.mo31804J();
                            C25555V.m31752e(id3, numValueOf2, boolValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                            interfaceC25604n.mo31804J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zMo31797C3 = z112 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar15 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar15);
                            objMo31795A3 = aVar15;
                        } else {
                            Object aVar16 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar16);
                            objMo31795A3 = aVar16;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id3, numValueOf2, boolValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    }
                    secondarySubTitle = strM19369d;
                    str2 = secondarySubTitle;
                    InterfaceC4280i interfaceC4280iMo6436d3 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
                    String strM27859c3 = C21151g.m27859c(mediaEntity);
                    String imageUrl3 = mediaEntity.getImageUrl();
                    int iM19468c3 = C15582q0.m19468c(mediaEntity);
                    boolean zIsExplicit3 = mediaEntity.isExplicit();
                    interfaceC25604n.mo31810P(-144608586);
                    zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
                    objMo31795A2 = interfaceC25604n.mo31795A();
                    if (zMo31797C2) {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n.mo31804J();
                    C7091D.m9617a(interfaceC4280iMo6436d3, strM27859c3, strM27858b, null, imageUrl3, c7017y2, 0.0f, null, null, z10, iM19468c3, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit3, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
                    f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                    String id4 = mediaEntity.getId();
                    Integer numValueOf3 = Integer.valueOf(i10);
                    Boolean boolValueOf3 = Boolean.valueOf(z11);
                    interfaceC25604n.mo31810P(-144598822);
                    if (((i11 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i11 & 196608) == 131072) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zMo31797C7 = interfaceC25604n.mo31797C(mediaEntity) | z16;
                    if (i12 > 536870912) {
                        c5080z = this;
                        if (interfaceC25604n.mo31809O(c5080z)) {
                            z17 = true;
                        }
                        boolean z113 = zMo31797C7 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC25604n.mo31815e(i14)) {
                                z18 = true;
                            }
                            zMo31797C3 = z113 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                            objMo31795A3 = interfaceC25604n.mo31795A();
                            if (zMo31797C3) {
                                Object aVar17 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar17);
                                objMo31795A3 = aVar17;
                            } else {
                                Object aVar18 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar18);
                                objMo31795A3 = aVar18;
                            }
                            interfaceC25604n.mo31804J();
                            C25555V.m31752e(id4, numValueOf3, boolValueOf3, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                            interfaceC25604n.mo31804J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zMo31797C3 = z113 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar19 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar19);
                            objMo31795A3 = aVar19;
                        } else {
                            Object aVar110 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar110);
                            objMo31795A3 = aVar110;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id4, numValueOf3, boolValueOf3, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        c5080z = this;
                    }
                    if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z114 = zMo31797C7 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC25604n.mo31815e(i14)) {
                            z18 = true;
                        }
                        zMo31797C3 = z114 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar111 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar111);
                            objMo31795A3 = aVar111;
                        } else {
                            Object aVar112 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar112);
                            objMo31795A3 = aVar112;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id4, numValueOf3, boolValueOf3, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zMo31797C3 = z114 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3) {
                        Object aVar113 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar113);
                        objMo31795A3 = aVar113;
                    } else {
                        Object aVar114 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar114);
                        objMo31795A3 = aVar114;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31752e(id4, numValueOf3, boolValueOf3, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                } else {
                    interfaceC25604n.mo31810P(-186819014);
                    super.mo6746a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n, i11 & 2147483646);
                    interfaceC25604n.mo31804J();
                }
                interfaceC25604n.mo31804J();
            }
            i13 = 1879048192;
            z14 = true;
            z15 = zMo31809O | z14;
            Object objMo31795A6 = interfaceC25604n.mo31795A();
            if (z15) {
                obj = new InterfaceC21222a() { // from class: Rb.x
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf4 = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf4, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(obj);
            } else {
                obj = new InterfaceC21222a() { // from class: Rb.x
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf4 = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf4, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(obj);
            }
            interfaceC25604n.mo31804J();
            interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj, C13449BR.topBody);
            if (C19981l.m26521c(mediaEntity.getType(), Type.STATIONS.getType())) {
                interfaceC25604n.mo31810P(-188739340);
                strM27858b = C21151g.m27858b(mediaEntity);
                C19981l.m26525g(context, "context");
                if (z11) {
                    strM19369d = C21151g.m27857a(mediaEntity);
                } else {
                    attributes = mediaEntity.getAttributes();
                    if (attributes != null) {
                        streamingRadioSubType = attributes.getStreamingRadioSubType();
                    } else {
                        streamingRadioSubType = null;
                    }
                    if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                        collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                        if (collectionItemView$default instanceof RadioShow) {
                            RadioShow radioShow2 = (RadioShow) collectionItemView$default;
                            strM19369d = C15506L0.m19369d(radioShow2.getStartTime(), radioShow2.getEndTime(), C19981l.m26521c(Locale.US, Locale.getDefault()), C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                        } else {
                            if (collectionItemView$default instanceof RadioStation) {
                                radioStation = (RadioStation) collectionItemView$default;
                                if (radioStation.getAirTime() != null) {
                                    airTime = radioStation.getAirTime();
                                    int i18 = C15501J.f52517b;
                                    if (airTime != null) {
                                        start = airTime.getStart();
                                    } else {
                                        start = null;
                                    }
                                    dateFrom = Date.from(Instant.parse(start));
                                    C19981l.m26522d(dateFrom);
                                } else {
                                    dateFrom = null;
                                }
                                description = radioStation.getDescription();
                                collectionItemView = collectionItemView$default;
                                if (radioStation.getEpisodeNumber() != -1) {
                                    String string3 = context.getString(R.string.episode, Integer.valueOf(radioStation.getEpisodeNumber()));
                                    C19981l.m26524f(string3, "getString(...)");
                                    Locale locale4 = Locale.getDefault();
                                    C19981l.m26524f(locale4, "getDefault(...)");
                                    upperCase = string3.toUpperCase(locale4);
                                    C19981l.m26524f(upperCase, "toUpperCase(...)");
                                } else if (dateFrom != null) {
                                    String strM19355s2 = C15501J.m19355s(context, dateFrom, C15501J.a.MONTH_DAY_YEAR, null);
                                    Locale locale5 = Locale.getDefault();
                                    C19981l.m26524f(locale5, "getDefault(...)");
                                    upperCase = strM19355s2.toUpperCase(locale5);
                                    C19981l.m26524f(upperCase, "toUpperCase(...)");
                                } else {
                                    secondarySubTitle = null;
                                    if (description == null) {
                                    }
                                }
                                secondarySubTitle = upperCase;
                            } else {
                                collectionItemView = collectionItemView$default;
                                secondarySubTitle = null;
                            }
                            if (collectionItemView != null) {
                                secondarySubTitle = collectionItemView.getSecondarySubTitle();
                            }
                        }
                        str2 = secondarySubTitle;
                        InterfaceC4280i interfaceC4280iMo6436d4 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
                        String strM27859c4 = C21151g.m27859c(mediaEntity);
                        String imageUrl4 = mediaEntity.getImageUrl();
                        int iM19468c4 = C15582q0.m19468c(mediaEntity);
                        boolean zIsExplicit4 = mediaEntity.isExplicit();
                        interfaceC25604n.mo31810P(-144608586);
                        zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
                        objMo31795A2 = interfaceC25604n.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n.mo31830t(objMo31795A2);
                        }
                        interfaceC25604n.mo31804J();
                        C7091D.m9617a(interfaceC4280iMo6436d4, strM27859c4, strM27858b, null, imageUrl4, c7017y2, 0.0f, null, null, z10, iM19468c4, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit4, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
                        f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                        String id5 = mediaEntity.getId();
                        Integer numValueOf4 = Integer.valueOf(i10);
                        Boolean boolValueOf4 = Boolean.valueOf(z11);
                        interfaceC25604n.mo31810P(-144598822);
                        if (((i11 & 458752) ^ 196608) <= 131072) {
                        }
                        if ((i11 & 196608) == 131072) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        boolean zMo31797C8 = interfaceC25604n.mo31797C(mediaEntity) | z16;
                        if (i12 > 536870912) {
                            c5080z = this;
                            if (interfaceC25604n.mo31809O(c5080z)) {
                                z17 = true;
                            }
                            boolean z115 = zMo31797C8 | z17;
                            if (i16 > 32) {
                                i14 = i10;
                                if (!interfaceC25604n.mo31815e(i14)) {
                                    z18 = true;
                                }
                                zMo31797C3 = z115 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                                objMo31795A3 = interfaceC25604n.mo31795A();
                                if (zMo31797C3) {
                                    Object aVar115 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                    interfaceC25604n.mo31830t(aVar115);
                                    objMo31795A3 = aVar115;
                                } else {
                                    Object aVar116 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                    interfaceC25604n.mo31830t(aVar116);
                                    objMo31795A3 = aVar116;
                                }
                                interfaceC25604n.mo31804J();
                                C25555V.m31752e(id5, numValueOf4, boolValueOf4, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                                interfaceC25604n.mo31804J();
                            } else {
                                i14 = i10;
                            }
                            if ((i11 & 48) == 32) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zMo31797C3 = z115 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                            objMo31795A3 = interfaceC25604n.mo31795A();
                            if (zMo31797C3) {
                                Object aVar117 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar117);
                                objMo31795A3 = aVar117;
                            } else {
                                Object aVar118 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar118);
                                objMo31795A3 = aVar118;
                            }
                            interfaceC25604n.mo31804J();
                            C25555V.m31752e(id5, numValueOf4, boolValueOf4, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                            interfaceC25604n.mo31804J();
                        } else {
                            c5080z = this;
                        }
                        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean z116 = zMo31797C8 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC25604n.mo31815e(i14)) {
                                z18 = true;
                            }
                            zMo31797C3 = z116 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                            objMo31795A3 = interfaceC25604n.mo31795A();
                            if (zMo31797C3) {
                                Object aVar119 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar119);
                                objMo31795A3 = aVar119;
                            } else {
                                Object aVar1110 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar1110);
                                objMo31795A3 = aVar1110;
                            }
                            interfaceC25604n.mo31804J();
                            C25555V.m31752e(id5, numValueOf4, boolValueOf4, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                            interfaceC25604n.mo31804J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zMo31797C3 = z116 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar1111 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar1111);
                            objMo31795A3 = aVar1111;
                        } else {
                            Object aVar1112 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar1112);
                            objMo31795A3 = aVar1112;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id5, numValueOf4, boolValueOf4, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        secondarySubTitle = null;
                    }
                    str2 = secondarySubTitle;
                    InterfaceC4280i interfaceC4280iMo6436d5 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
                    String strM27859c5 = C21151g.m27859c(mediaEntity);
                    String imageUrl5 = mediaEntity.getImageUrl();
                    int iM19468c5 = C15582q0.m19468c(mediaEntity);
                    boolean zIsExplicit5 = mediaEntity.isExplicit();
                    interfaceC25604n.mo31810P(-144608586);
                    zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
                    objMo31795A2 = interfaceC25604n.mo31795A();
                    if (zMo31797C2) {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n.mo31804J();
                    C7091D.m9617a(interfaceC4280iMo6436d5, strM27859c5, strM27858b, null, imageUrl5, c7017y2, 0.0f, null, null, z10, iM19468c5, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit5, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
                    f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                    String id6 = mediaEntity.getId();
                    Integer numValueOf5 = Integer.valueOf(i10);
                    Boolean boolValueOf5 = Boolean.valueOf(z11);
                    interfaceC25604n.mo31810P(-144598822);
                    if (((i11 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i11 & 196608) == 131072) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zMo31797C9 = interfaceC25604n.mo31797C(mediaEntity) | z16;
                    if (i12 > 536870912) {
                        c5080z = this;
                        if (interfaceC25604n.mo31809O(c5080z)) {
                            z17 = true;
                        }
                        boolean z117 = zMo31797C9 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC25604n.mo31815e(i14)) {
                                z18 = true;
                            }
                            zMo31797C3 = z117 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                            objMo31795A3 = interfaceC25604n.mo31795A();
                            if (zMo31797C3) {
                                Object aVar1113 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar1113);
                                objMo31795A3 = aVar1113;
                            } else {
                                Object aVar1114 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar1114);
                                objMo31795A3 = aVar1114;
                            }
                            interfaceC25604n.mo31804J();
                            C25555V.m31752e(id6, numValueOf5, boolValueOf5, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                            interfaceC25604n.mo31804J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zMo31797C3 = z117 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar1115 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar1115);
                            objMo31795A3 = aVar1115;
                        } else {
                            Object aVar1116 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar1116);
                            objMo31795A3 = aVar1116;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id6, numValueOf5, boolValueOf5, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        c5080z = this;
                    }
                    if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z118 = zMo31797C9 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC25604n.mo31815e(i14)) {
                            z18 = true;
                        }
                        zMo31797C3 = z118 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar1117 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar1117);
                            objMo31795A3 = aVar1117;
                        } else {
                            Object aVar1118 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar1118);
                            objMo31795A3 = aVar1118;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id6, numValueOf5, boolValueOf5, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zMo31797C3 = z118 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3) {
                        Object aVar1119 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar1119);
                        objMo31795A3 = aVar1119;
                    } else {
                        Object aVar11110 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar11110);
                        objMo31795A3 = aVar11110;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31752e(id6, numValueOf5, boolValueOf5, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                }
                secondarySubTitle = strM19369d;
                str2 = secondarySubTitle;
                InterfaceC4280i interfaceC4280iMo6436d6 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
                String strM27859c6 = C21151g.m27859c(mediaEntity);
                String imageUrl6 = mediaEntity.getImageUrl();
                int iM19468c6 = C15582q0.m19468c(mediaEntity);
                boolean zIsExplicit6 = mediaEntity.isExplicit();
                interfaceC25604n.mo31810P(-144608586);
                zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
                objMo31795A2 = interfaceC25604n.mo31795A();
                if (zMo31797C2) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A2);
                }
                interfaceC25604n.mo31804J();
                C7091D.m9617a(interfaceC4280iMo6436d6, strM27859c6, strM27858b, null, imageUrl6, c7017y2, 0.0f, null, null, z10, iM19468c6, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit6, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
                f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                String id7 = mediaEntity.getId();
                Integer numValueOf6 = Integer.valueOf(i10);
                Boolean boolValueOf6 = Boolean.valueOf(z11);
                interfaceC25604n.mo31810P(-144598822);
                if (((i11 & 458752) ^ 196608) <= 131072) {
                }
                if ((i11 & 196608) == 131072) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zMo31797C10 = interfaceC25604n.mo31797C(mediaEntity) | z16;
                if (i12 > 536870912) {
                    c5080z = this;
                    if (interfaceC25604n.mo31809O(c5080z)) {
                        z17 = true;
                    }
                    boolean z119 = zMo31797C10 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC25604n.mo31815e(i14)) {
                            z18 = true;
                        }
                        zMo31797C3 = z119 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar11111 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar11111);
                            objMo31795A3 = aVar11111;
                        } else {
                            Object aVar11112 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar11112);
                            objMo31795A3 = aVar11112;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id7, numValueOf6, boolValueOf6, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zMo31797C3 = z119 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3) {
                        Object aVar11113 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar11113);
                        objMo31795A3 = aVar11113;
                    } else {
                        Object aVar11114 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar11114);
                        objMo31795A3 = aVar11114;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31752e(id7, numValueOf6, boolValueOf6, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                } else {
                    c5080z = this;
                }
                if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z1110 = zMo31797C10 | z17;
                if (i16 > 32) {
                    i14 = i10;
                    if (!interfaceC25604n.mo31815e(i14)) {
                        z18 = true;
                    }
                    zMo31797C3 = z1110 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3) {
                        Object aVar11115 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar11115);
                        objMo31795A3 = aVar11115;
                    } else {
                        Object aVar11116 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar11116);
                        objMo31795A3 = aVar11116;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31752e(id7, numValueOf6, boolValueOf6, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                } else {
                    i14 = i10;
                }
                if ((i11 & 48) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zMo31797C3 = z1110 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C3) {
                    Object aVar11117 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                    interfaceC25604n.mo31830t(aVar11117);
                    objMo31795A3 = aVar11117;
                } else {
                    Object aVar11118 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                    interfaceC25604n.mo31830t(aVar11118);
                    objMo31795A3 = aVar11118;
                }
                interfaceC25604n.mo31804J();
                C25555V.m31752e(id7, numValueOf6, boolValueOf6, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                interfaceC25604n.mo31804J();
            } else {
                interfaceC25604n.mo31810P(-186819014);
                super.mo6746a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n, i11 & 2147483646);
                interfaceC25604n.mo31804J();
            }
            interfaceC25604n.mo31804J();
        }
        z12 = zMo31797C4;
        z13 = true;
        zMo31797C = z12 | z13 | interfaceC25604n.mo31797C(entities);
        objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C) {
            objMo31795A = new InterfaceC21222a() { // from class: Rb.w
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        } else {
            objMo31795A = new InterfaceC21222a() { // from class: Rb.w
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-144654783);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
        i12 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
        if (i12 > 536870912) {
            i13 = 1879048192;
            if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            i13 = 1879048192;
            if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                z14 = true;
            } else {
                z14 = false;
            }
        }
        z15 = zMo31809O2 | z14;
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (z15) {
            obj = new InterfaceC21222a() { // from class: Rb.x
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf7 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf7, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(obj);
        } else {
            obj = new InterfaceC21222a() { // from class: Rb.x
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf7 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf7, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(obj);
        }
        interfaceC25604n.mo31804J();
        interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a2, (InterfaceC21222a) obj, C13449BR.topBody);
        if (C19981l.m26521c(mediaEntity.getType(), Type.STATIONS.getType())) {
            interfaceC25604n.mo31810P(-188739340);
            strM27858b = C21151g.m27858b(mediaEntity);
            C19981l.m26525g(context, "context");
            if (z11) {
                strM19369d = C21151g.m27857a(mediaEntity);
            } else {
                attributes = mediaEntity.getAttributes();
                if (attributes != null) {
                    streamingRadioSubType = attributes.getStreamingRadioSubType();
                } else {
                    streamingRadioSubType = null;
                }
                if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                    collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                    if (collectionItemView$default instanceof RadioShow) {
                        RadioShow radioShow3 = (RadioShow) collectionItemView$default;
                        strM19369d = C15506L0.m19369d(radioShow3.getStartTime(), radioShow3.getEndTime(), C19981l.m26521c(Locale.US, Locale.getDefault()), C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                    } else {
                        if (collectionItemView$default instanceof RadioStation) {
                            radioStation = (RadioStation) collectionItemView$default;
                            if (radioStation.getAirTime() != null) {
                                airTime = radioStation.getAirTime();
                                int i19 = C15501J.f52517b;
                                if (airTime != null) {
                                    start = airTime.getStart();
                                } else {
                                    start = null;
                                }
                                dateFrom = Date.from(Instant.parse(start));
                                C19981l.m26522d(dateFrom);
                            } else {
                                dateFrom = null;
                            }
                            description = radioStation.getDescription();
                            collectionItemView = collectionItemView$default;
                            if (radioStation.getEpisodeNumber() != -1) {
                                String string4 = context.getString(R.string.episode, Integer.valueOf(radioStation.getEpisodeNumber()));
                                C19981l.m26524f(string4, "getString(...)");
                                Locale locale6 = Locale.getDefault();
                                C19981l.m26524f(locale6, "getDefault(...)");
                                upperCase = string4.toUpperCase(locale6);
                                C19981l.m26524f(upperCase, "toUpperCase(...)");
                            } else if (dateFrom != null) {
                                String strM19355s3 = C15501J.m19355s(context, dateFrom, C15501J.a.MONTH_DAY_YEAR, null);
                                Locale locale7 = Locale.getDefault();
                                C19981l.m26524f(locale7, "getDefault(...)");
                                upperCase = strM19355s3.toUpperCase(locale7);
                                C19981l.m26524f(upperCase, "toUpperCase(...)");
                            } else {
                                secondarySubTitle = null;
                                if (description == null) {
                                }
                            }
                            secondarySubTitle = upperCase;
                        } else {
                            collectionItemView = collectionItemView$default;
                            secondarySubTitle = null;
                        }
                        if (collectionItemView != null) {
                            secondarySubTitle = collectionItemView.getSecondarySubTitle();
                        }
                    }
                    str2 = secondarySubTitle;
                    InterfaceC4280i interfaceC4280iMo6436d7 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
                    String strM27859c7 = C21151g.m27859c(mediaEntity);
                    String imageUrl7 = mediaEntity.getImageUrl();
                    int iM19468c7 = C15582q0.m19468c(mediaEntity);
                    boolean zIsExplicit7 = mediaEntity.isExplicit();
                    interfaceC25604n.mo31810P(-144608586);
                    zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
                    objMo31795A2 = interfaceC25604n.mo31795A();
                    if (zMo31797C2) {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n.mo31804J();
                    C7091D.m9617a(interfaceC4280iMo6436d7, strM27859c7, strM27858b, null, imageUrl7, c7017y2, 0.0f, null, null, z10, iM19468c7, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit7, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
                    f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                    String id8 = mediaEntity.getId();
                    Integer numValueOf7 = Integer.valueOf(i10);
                    Boolean boolValueOf7 = Boolean.valueOf(z11);
                    interfaceC25604n.mo31810P(-144598822);
                    if (((i11 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i11 & 196608) == 131072) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zMo31797C11 = interfaceC25604n.mo31797C(mediaEntity) | z16;
                    if (i12 > 536870912) {
                        c5080z = this;
                        if (interfaceC25604n.mo31809O(c5080z)) {
                            z17 = true;
                        }
                        boolean z1111 = zMo31797C11 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC25604n.mo31815e(i14)) {
                                z18 = true;
                            }
                            zMo31797C3 = z1111 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                            objMo31795A3 = interfaceC25604n.mo31795A();
                            if (zMo31797C3) {
                                Object aVar11119 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar11119);
                                objMo31795A3 = aVar11119;
                            } else {
                                Object aVar111110 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                                interfaceC25604n.mo31830t(aVar111110);
                                objMo31795A3 = aVar111110;
                            }
                            interfaceC25604n.mo31804J();
                            C25555V.m31752e(id8, numValueOf7, boolValueOf7, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                            interfaceC25604n.mo31804J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zMo31797C3 = z1111 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar111111 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar111111);
                            objMo31795A3 = aVar111111;
                        } else {
                            Object aVar111112 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar111112);
                            objMo31795A3 = aVar111112;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id8, numValueOf7, boolValueOf7, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        c5080z = this;
                    }
                    if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z1112 = zMo31797C11 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC25604n.mo31815e(i14)) {
                            z18 = true;
                        }
                        zMo31797C3 = z1112 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar111113 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar111113);
                            objMo31795A3 = aVar111113;
                        } else {
                            Object aVar111114 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar111114);
                            objMo31795A3 = aVar111114;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id8, numValueOf7, boolValueOf7, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zMo31797C3 = z1112 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3) {
                        Object aVar111115 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar111115);
                        objMo31795A3 = aVar111115;
                    } else {
                        Object aVar111116 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar111116);
                        objMo31795A3 = aVar111116;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31752e(id8, numValueOf7, boolValueOf7, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                } else {
                    secondarySubTitle = null;
                }
                str2 = secondarySubTitle;
                InterfaceC4280i interfaceC4280iMo6436d8 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
                String strM27859c8 = C21151g.m27859c(mediaEntity);
                String imageUrl8 = mediaEntity.getImageUrl();
                int iM19468c8 = C15582q0.m19468c(mediaEntity);
                boolean zIsExplicit8 = mediaEntity.isExplicit();
                interfaceC25604n.mo31810P(-144608586);
                zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
                objMo31795A2 = interfaceC25604n.mo31795A();
                if (zMo31797C2) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A2);
                }
                interfaceC25604n.mo31804J();
                C7091D.m9617a(interfaceC4280iMo6436d8, strM27859c8, strM27858b, null, imageUrl8, c7017y2, 0.0f, null, null, z10, iM19468c8, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit8, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
                f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                String id9 = mediaEntity.getId();
                Integer numValueOf8 = Integer.valueOf(i10);
                Boolean boolValueOf8 = Boolean.valueOf(z11);
                interfaceC25604n.mo31810P(-144598822);
                if (((i11 & 458752) ^ 196608) <= 131072) {
                }
                if ((i11 & 196608) == 131072) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zMo31797C12 = interfaceC25604n.mo31797C(mediaEntity) | z16;
                if (i12 > 536870912) {
                    c5080z = this;
                    if (interfaceC25604n.mo31809O(c5080z)) {
                        z17 = true;
                    }
                    boolean z1113 = zMo31797C12 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC25604n.mo31815e(i14)) {
                            z18 = true;
                        }
                        zMo31797C3 = z1113 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                        objMo31795A3 = interfaceC25604n.mo31795A();
                        if (zMo31797C3) {
                            Object aVar111117 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar111117);
                            objMo31795A3 = aVar111117;
                        } else {
                            Object aVar111118 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                            interfaceC25604n.mo31830t(aVar111118);
                            objMo31795A3 = aVar111118;
                        }
                        interfaceC25604n.mo31804J();
                        C25555V.m31752e(id9, numValueOf8, boolValueOf8, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                        interfaceC25604n.mo31804J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zMo31797C3 = z1113 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3) {
                        Object aVar111119 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar111119);
                        objMo31795A3 = aVar111119;
                    } else {
                        Object aVar1111110 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar1111110);
                        objMo31795A3 = aVar1111110;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31752e(id9, numValueOf8, boolValueOf8, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                } else {
                    c5080z = this;
                }
                if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z1114 = zMo31797C12 | z17;
                if (i16 > 32) {
                    i14 = i10;
                    if (!interfaceC25604n.mo31815e(i14)) {
                        z18 = true;
                    }
                    zMo31797C3 = z1114 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3) {
                        Object aVar1111111 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar1111111);
                        objMo31795A3 = aVar1111111;
                    } else {
                        Object aVar1111112 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar1111112);
                        objMo31795A3 = aVar1111112;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31752e(id9, numValueOf8, boolValueOf8, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                } else {
                    i14 = i10;
                }
                if ((i11 & 48) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zMo31797C3 = z1114 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C3) {
                    Object aVar1111113 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                    interfaceC25604n.mo31830t(aVar1111113);
                    objMo31795A3 = aVar1111113;
                } else {
                    Object aVar1111114 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                    interfaceC25604n.mo31830t(aVar1111114);
                    objMo31795A3 = aVar1111114;
                }
                interfaceC25604n.mo31804J();
                C25555V.m31752e(id9, numValueOf8, boolValueOf8, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                interfaceC25604n.mo31804J();
            }
            secondarySubTitle = strM19369d;
            str2 = secondarySubTitle;
            InterfaceC4280i interfaceC4280iMo6436d9 = C5550O0.m8152j(modifier, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14).mo6436d1(interfaceC4280iM4802d);
            String strM27859c9 = C21151g.m27859c(mediaEntity);
            String imageUrl9 = mediaEntity.getImageUrl();
            int iM19468c9 = C15582q0.m19468c(mediaEntity);
            boolean zIsExplicit9 = mediaEntity.isExplicit();
            interfaceC25604n.mo31810P(-144608586);
            zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
            objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C2) {
                objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new InterfaceC21222a() { // from class: Rb.y
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            C7091D.m9617a(interfaceC4280iMo6436d9, strM27859c9, strM27858b, null, imageUrl9, c7017y2, 0.0f, null, null, z10, iM19468c9, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit9, interfaceC25604n, (i11 << 15) & i13, 0, 8648);
            f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
            String id10 = mediaEntity.getId();
            Integer numValueOf9 = Integer.valueOf(i10);
            Boolean boolValueOf9 = Boolean.valueOf(z11);
            interfaceC25604n.mo31810P(-144598822);
            if (((i11 & 458752) ^ 196608) <= 131072) {
            }
            if ((i11 & 196608) == 131072) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zMo31797C13 = interfaceC25604n.mo31797C(mediaEntity) | z16;
            if (i12 > 536870912) {
                c5080z = this;
                if (interfaceC25604n.mo31809O(c5080z)) {
                    z17 = true;
                }
                boolean z1115 = zMo31797C13 | z17;
                if (i16 > 32) {
                    i14 = i10;
                    if (!interfaceC25604n.mo31815e(i14)) {
                        z18 = true;
                    }
                    zMo31797C3 = z1115 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C3) {
                        Object aVar1111115 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar1111115);
                        objMo31795A3 = aVar1111115;
                    } else {
                        Object aVar1111116 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                        interfaceC25604n.mo31830t(aVar1111116);
                        objMo31795A3 = aVar1111116;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31752e(id10, numValueOf9, boolValueOf9, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                } else {
                    i14 = i10;
                }
                if ((i11 & 48) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zMo31797C3 = z1115 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C3) {
                    Object aVar1111117 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                    interfaceC25604n.mo31830t(aVar1111117);
                    objMo31795A3 = aVar1111117;
                } else {
                    Object aVar1111118 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                    interfaceC25604n.mo31830t(aVar1111118);
                    objMo31795A3 = aVar1111118;
                }
                interfaceC25604n.mo31804J();
                C25555V.m31752e(id10, numValueOf9, boolValueOf9, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                interfaceC25604n.mo31804J();
            } else {
                c5080z = this;
            }
            if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z1116 = zMo31797C13 | z17;
            if (i16 > 32) {
                i14 = i10;
                if (!interfaceC25604n.mo31815e(i14)) {
                    z18 = true;
                }
                zMo31797C3 = z1116 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
                objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C3) {
                    Object aVar1111119 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                    interfaceC25604n.mo31830t(aVar1111119);
                    objMo31795A3 = aVar1111119;
                } else {
                    Object aVar11111110 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                    interfaceC25604n.mo31830t(aVar11111110);
                    objMo31795A3 = aVar11111110;
                }
                interfaceC25604n.mo31804J();
                C25555V.m31752e(id10, numValueOf9, boolValueOf9, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                interfaceC25604n.mo31804J();
            } else {
                i14 = i10;
            }
            if ((i11 & 48) == 32) {
                z18 = true;
            } else {
                z18 = false;
            }
            zMo31797C3 = z1116 | z18 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(strM27858b);
            objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C3) {
                Object aVar11111111 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                interfaceC25604n.mo31830t(aVar11111111);
                objMo31795A3 = aVar11111111;
            } else {
                Object aVar11111112 = new a(str, mediaEntity, c5080z, i14, f27290a, str2, strM27858b, null);
                interfaceC25604n.mo31830t(aVar11111112);
                objMo31795A3 = aVar11111112;
            }
            interfaceC25604n.mo31804J();
            C25555V.m31752e(id10, numValueOf9, boolValueOf9, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(-186819014);
            super.mo6746a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n, i11 & 2147483646);
            interfaceC25604n.mo31804J();
        }
        interfaceC25604n.mo31804J();
    }

    @Override // p529Zb.C8259f
    /* JADX INFO: renamed from: d */
    public final String mo7368d(MediaEntity mediaEntity) {
        if (!this.f17290a || !C19981l.m26521c(mediaEntity.getType(), Type.ALBUMS.getType())) {
            return mediaEntity.getSubtitle();
        }
        C8543t c8543t = C19876d.f64268a;
        Attributes attributes = mediaEntity.getAttributes();
        return C19876d.a.m26338f(attributes != null ? attributes.getReleaseDate() : null);
    }
}
