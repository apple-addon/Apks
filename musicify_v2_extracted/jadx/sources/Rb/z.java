package Rb;

import K.U;
import S.O0;
import V0.C2558y;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.AirTime;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioShow;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.J;
import com.apple.android.music.utils.L0;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17072a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.PathRoomLockupFactory$Lockup$2$1", f = "PathRoomLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f17073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f17074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ z f17075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f17076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f17077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f17078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f17079g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, z zVar, int i10, N8.d dVar, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17073a = str;
            this.f17074b = mediaEntity;
            this.f17075c = zVar;
            this.f17076d = i10;
            this.f17077e = dVar;
            this.f17078f = str2;
            this.f17079g = str3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f17073a, this.f17074b, this.f17075c, this.f17076d, this.f17077e, this.f17078f, this.f17079g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            MediaEntity mediaEntity = this.f17074b;
            String id2 = mediaEntity.getId();
            this.f17075c.getClass();
            String strC = Zb.f.c(mediaEntity);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String title = mediaEntity.getTitle();
            String str = this.f17078f;
            String str2 = this.f17079g;
            int i10 = this.f17076d;
            String str3 = this.f17073a;
            I.c(id2, i10, strC, contentType, kind, title, str3, str3, false, null, this.f17077e, str, str2, 512);
            return Unit.f62964a;
        }
    }

    public z(boolean z10) {
        this.f17072a = z10;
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
    @Override // Zb.f, Zb.g
    public final void a(O0.i modifier, final int i10, final List<? extends MediaEntity> entities, W8.d gridType, boolean z10, String str, final p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        boolean z12;
        boolean z13;
        boolean zC;
        Object objA;
        int i12;
        int i13;
        boolean z14;
        boolean z15;
        Object obj;
        O0.i iVarD;
        String strB;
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
        String strD;
        String str2;
        boolean zC2;
        Object objA2;
        N8.d f26924a;
        boolean z16;
        z zVar;
        boolean z17;
        int i14;
        boolean z18;
        boolean zC3;
        Object objA3;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(gridType, "gridType");
        kotlin.jvm.internal.l.g(onClicked, "onClicked");
        kotlin.jvm.internal.l.g(onLongClicked, "onLongClicked");
        interfaceC6988n.P(1645523423);
        MediaEntity mediaEntity = entities.get(i10);
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        final p069d1.a aVar = (p069d1.a) interfaceC6988n.y(C5675o0.l);
        final String type = mediaEntity.getType();
        String artworkBGColor = mediaEntity.getArtworkBGColor();
        C2558y c2558y = artworkBGColor != null ? new C2558y(F3.m.c(com.apple.android.music.utils.F.o(artworkBGColor))) : null;
        O0.i.a aVar2 = O0.i.a.f14365a;
        interfaceC6988n.P(-144642520);
        Object objA4 = interfaceC6988n.A();
        Object obj2 = InterfaceC6988n.a.f86081a;
        if (objA4 == obj2) {
            objA4 = H4.b.b(interfaceC6988n);
        }
        Q.k kVar = (Q.k) objA4;
        interfaceC6988n.J();
        interfaceC6988n.P(-144648642);
        int i15 = (i11 & 29360128) ^ 12582912;
        C2558y c2558y2 = c2558y;
        boolean zC4 = interfaceC6988n.C(aVar) | ((i15 > 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608);
        int i16 = (i11 & 112) ^ 48;
        if (i16 <= 32 || !interfaceC6988n.e(i10)) {
            z12 = zC4;
            if ((i11 & 48) != 32) {
                z13 = false;
            }
            zC = z12 | z13 | interfaceC6988n.C(entities);
            objA = interfaceC6988n.A();
            if (zC || objA == obj2) {
                objA = new p308oi.a() { // from class: Rb.w
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA);
            }
            p308oi.a aVar3 = (p308oi.a) objA;
            interfaceC6988n.J();
            interfaceC6988n.P(-144654783);
            boolean zO = interfaceC6988n.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
            i12 = (i11 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
            if (i12 > 536870912 || !interfaceC6988n.O(this)) {
                i13 = 1879048192;
                if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                    z14 = false;
                }
                z15 = zO | z14;
                Object objA5 = interfaceC6988n.A();
                if (!z15 || objA5 == obj2) {
                    obj = new p308oi.a() { // from class: Rb.x
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (type != null) {
                                Integer numValueOf = Integer.valueOf(i10);
                                this.getClass();
                                onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n.t(obj);
                } else {
                    obj = objA5;
                }
                interfaceC6988n.J();
                iVarD = U.d(aVar2, kVar, null, false, aVar3, (p308oi.a) obj, BR.topBody);
                if (kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.STATIONS.getType())) {
                    interfaceC6988n.P(-188739340);
                    strB = p300oa.g.b(mediaEntity);
                    kotlin.jvm.internal.l.g(context, "context");
                    if (z11) {
                        strD = p300oa.g.a(mediaEntity);
                    } else {
                        attributes = mediaEntity.getAttributes();
                        if (attributes != null) {
                            streamingRadioSubType = attributes.getStreamingRadioSubType();
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                            collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                            if (collectionItemView$default instanceof RadioShow) {
                                RadioShow radioShow = (RadioShow) collectionItemView$default;
                                strD = L0.d(radioShow.getStartTime(), radioShow.getEndTime(), kotlin.jvm.internal.l.c(Locale.US, Locale.getDefault()), com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                            } else {
                                if (collectionItemView$default instanceof RadioStation) {
                                    radioStation = (RadioStation) collectionItemView$default;
                                    if (radioStation.getAirTime() != null) {
                                        airTime = radioStation.getAirTime();
                                        int i17 = J.f51137b;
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
                                        kotlin.jvm.internal.l.d(dateFrom);
                                    } else {
                                        dateFrom = null;
                                    }
                                    description = radioStation.getDescription();
                                    collectionItemView = collectionItemView$default;
                                    if (radioStation.getEpisodeNumber() != -1) {
                                        String string = context.getString(R.string.episode, Integer.valueOf(radioStation.getEpisodeNumber()));
                                        kotlin.jvm.internal.l.f(string, "getString(...)");
                                        Locale locale = Locale.getDefault();
                                        kotlin.jvm.internal.l.f(locale, "getDefault(...)");
                                        upperCase = string.toUpperCase(locale);
                                        kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                                    } else if (dateFrom != null) {
                                        String strS = J.s(context, dateFrom, J.a.MONTH_DAY_YEAR, null);
                                        Locale locale2 = Locale.getDefault();
                                        kotlin.jvm.internal.l.f(locale2, "getDefault(...)");
                                        upperCase = strS.toUpperCase(locale2);
                                        kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                                    } else {
                                        secondarySubTitle = null;
                                        if (description == null && !TextUtils.isEmpty(description)) {
                                            C4153i c4153i = C4153i.f51285a;
                                            String string2 = Html.fromHtml(description, 0).toString();
                                            Locale locale3 = Locale.getDefault();
                                            kotlin.jvm.internal.l.f(locale3, "getDefault(...)");
                                            String upperCase2 = string2.toUpperCase(locale3);
                                            kotlin.jvm.internal.l.f(upperCase2, "toUpperCase(...)");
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
                            O0.i iVarD1 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
                            String strC = p300oa.g.c(mediaEntity);
                            String imageUrl = mediaEntity.getImageUrl();
                            int iC = C4170q0.c(mediaEntity);
                            boolean zIsExplicit = mediaEntity.isExplicit();
                            interfaceC6988n.P(-144608586);
                            zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
                            objA2 = interfaceC6988n.A();
                            if (zC2 || objA2 == obj2) {
                                objA2 = new p308oi.a() { // from class: Rb.y
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                                        return Unit.f62964a;
                                    }
                                };
                                interfaceC6988n.t(objA2);
                            }
                            interfaceC6988n.J();
                            Vb.D.a(iVarD1, strC, strB, null, imageUrl, c2558y2, 0.0f, null, null, z10, iC, (p308oi.a) objA2, str2, false, zIsExplicit, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
                            f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
                            String id2 = mediaEntity.getId();
                            Integer numValueOf = Integer.valueOf(i10);
                            Boolean boolValueOf = Boolean.valueOf(z11);
                            interfaceC6988n.P(-144598822);
                            if (((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n.O(str)) {
                                z16 = true;
                            } else if ((i11 & 196608) == 131072) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            boolean zC5 = interfaceC6988n.C(mediaEntity) | z16;
                            if (i12 > 536870912) {
                                zVar = this;
                                if (interfaceC6988n.O(zVar)) {
                                    z17 = true;
                                }
                                boolean z19 = zC5 | z17;
                                if (i16 > 32) {
                                    i14 = i10;
                                    if (!interfaceC6988n.e(i14)) {
                                        z18 = true;
                                    }
                                    zC3 = z19 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                                    objA3 = interfaceC6988n.A();
                                    if (zC3 || objA3 == obj2) {
                                        Object aVar4 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                        interfaceC6988n.t(aVar4);
                                        objA3 = aVar4;
                                    }
                                    interfaceC6988n.J();
                                    V.e(id2, numValueOf, boolValueOf, (p308oi.p) objA3, interfaceC6988n);
                                    interfaceC6988n.J();
                                } else {
                                    i14 = i10;
                                }
                                if ((i11 & 48) == 32) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                zC3 = z19 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                                objA3 = interfaceC6988n.A();
                                if (zC3) {
                                    Object aVar5 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                    interfaceC6988n.t(aVar5);
                                    objA3 = aVar5;
                                } else {
                                    Object aVar6 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                    interfaceC6988n.t(aVar6);
                                    objA3 = aVar6;
                                }
                                interfaceC6988n.J();
                                V.e(id2, numValueOf, boolValueOf, (p308oi.p) objA3, interfaceC6988n);
                                interfaceC6988n.J();
                            } else {
                                zVar = this;
                            }
                            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            boolean z110 = zC5 | z17;
                            if (i16 > 32) {
                                i14 = i10;
                                if (!interfaceC6988n.e(i14)) {
                                    z18 = true;
                                }
                                zC3 = z110 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                                objA3 = interfaceC6988n.A();
                                if (zC3) {
                                    Object aVar7 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                    interfaceC6988n.t(aVar7);
                                    objA3 = aVar7;
                                } else {
                                    Object aVar8 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                    interfaceC6988n.t(aVar8);
                                    objA3 = aVar8;
                                }
                                interfaceC6988n.J();
                                V.e(id2, numValueOf, boolValueOf, (p308oi.p) objA3, interfaceC6988n);
                                interfaceC6988n.J();
                            } else {
                                i14 = i10;
                            }
                            if ((i11 & 48) == 32) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zC3 = z110 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                            objA3 = interfaceC6988n.A();
                            if (zC3) {
                                Object aVar9 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar9);
                                objA3 = aVar9;
                            } else {
                                Object aVar10 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar10);
                                objA3 = aVar10;
                            }
                            interfaceC6988n.J();
                            V.e(id2, numValueOf, boolValueOf, (p308oi.p) objA3, interfaceC6988n);
                            interfaceC6988n.J();
                        } else {
                            secondarySubTitle = null;
                        }
                        str2 = secondarySubTitle;
                        O0.i iVarD2 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
                        String strC2 = p300oa.g.c(mediaEntity);
                        String imageUrl2 = mediaEntity.getImageUrl();
                        int iC2 = C4170q0.c(mediaEntity);
                        boolean zIsExplicit2 = mediaEntity.isExplicit();
                        interfaceC6988n.P(-144608586);
                        zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
                        objA2 = interfaceC6988n.A();
                        if (zC2) {
                            objA2 = new p308oi.a() { // from class: Rb.y
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n.t(objA2);
                        } else {
                            objA2 = new p308oi.a() { // from class: Rb.y
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n.t(objA2);
                        }
                        interfaceC6988n.J();
                        Vb.D.a(iVarD2, strC2, strB, null, imageUrl2, c2558y2, 0.0f, null, null, z10, iC2, (p308oi.a) objA2, str2, false, zIsExplicit2, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
                        f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
                        String id3 = mediaEntity.getId();
                        Integer numValueOf2 = Integer.valueOf(i10);
                        Boolean boolValueOf2 = Boolean.valueOf(z11);
                        interfaceC6988n.P(-144598822);
                        if (((i11 & 458752) ^ 196608) <= 131072) {
                        }
                        if ((i11 & 196608) == 131072) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        boolean zC6 = interfaceC6988n.C(mediaEntity) | z16;
                        if (i12 > 536870912) {
                            zVar = this;
                            if (interfaceC6988n.O(zVar)) {
                                z17 = true;
                            }
                            boolean z111 = zC6 | z17;
                            if (i16 > 32) {
                                i14 = i10;
                                if (!interfaceC6988n.e(i14)) {
                                    z18 = true;
                                }
                                zC3 = z111 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                                objA3 = interfaceC6988n.A();
                                if (zC3) {
                                    Object aVar11 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                    interfaceC6988n.t(aVar11);
                                    objA3 = aVar11;
                                } else {
                                    Object aVar12 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                    interfaceC6988n.t(aVar12);
                                    objA3 = aVar12;
                                }
                                interfaceC6988n.J();
                                V.e(id3, numValueOf2, boolValueOf2, (p308oi.p) objA3, interfaceC6988n);
                                interfaceC6988n.J();
                            } else {
                                i14 = i10;
                            }
                            if ((i11 & 48) == 32) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zC3 = z111 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                            objA3 = interfaceC6988n.A();
                            if (zC3) {
                                Object aVar13 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar13);
                                objA3 = aVar13;
                            } else {
                                Object aVar14 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar14);
                                objA3 = aVar14;
                            }
                            interfaceC6988n.J();
                            V.e(id3, numValueOf2, boolValueOf2, (p308oi.p) objA3, interfaceC6988n);
                            interfaceC6988n.J();
                        } else {
                            zVar = this;
                        }
                        if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean z112 = zC6 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC6988n.e(i14)) {
                                z18 = true;
                            }
                            zC3 = z112 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                            objA3 = interfaceC6988n.A();
                            if (zC3) {
                                Object aVar15 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar15);
                                objA3 = aVar15;
                            } else {
                                Object aVar16 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar16);
                                objA3 = aVar16;
                            }
                            interfaceC6988n.J();
                            V.e(id3, numValueOf2, boolValueOf2, (p308oi.p) objA3, interfaceC6988n);
                            interfaceC6988n.J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zC3 = z112 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar17 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar17);
                            objA3 = aVar17;
                        } else {
                            Object aVar18 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar18);
                            objA3 = aVar18;
                        }
                        interfaceC6988n.J();
                        V.e(id3, numValueOf2, boolValueOf2, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    }
                    secondarySubTitle = strD;
                    str2 = secondarySubTitle;
                    O0.i iVarD3 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
                    String strC3 = p300oa.g.c(mediaEntity);
                    String imageUrl3 = mediaEntity.getImageUrl();
                    int iC3 = C4170q0.c(mediaEntity);
                    boolean zIsExplicit3 = mediaEntity.isExplicit();
                    interfaceC6988n.P(-144608586);
                    zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
                    objA2 = interfaceC6988n.A();
                    if (zC2) {
                        objA2 = new p308oi.a() { // from class: Rb.y
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n.t(objA2);
                    } else {
                        objA2 = new p308oi.a() { // from class: Rb.y
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n.t(objA2);
                    }
                    interfaceC6988n.J();
                    Vb.D.a(iVarD3, strC3, strB, null, imageUrl3, c2558y2, 0.0f, null, null, z10, iC3, (p308oi.a) objA2, str2, false, zIsExplicit3, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
                    f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
                    String id4 = mediaEntity.getId();
                    Integer numValueOf3 = Integer.valueOf(i10);
                    Boolean boolValueOf3 = Boolean.valueOf(z11);
                    interfaceC6988n.P(-144598822);
                    if (((i11 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i11 & 196608) == 131072) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zC7 = interfaceC6988n.C(mediaEntity) | z16;
                    if (i12 > 536870912) {
                        zVar = this;
                        if (interfaceC6988n.O(zVar)) {
                            z17 = true;
                        }
                        boolean z113 = zC7 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC6988n.e(i14)) {
                                z18 = true;
                            }
                            zC3 = z113 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                            objA3 = interfaceC6988n.A();
                            if (zC3) {
                                Object aVar19 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar19);
                                objA3 = aVar19;
                            } else {
                                Object aVar110 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar110);
                                objA3 = aVar110;
                            }
                            interfaceC6988n.J();
                            V.e(id4, numValueOf3, boolValueOf3, (p308oi.p) objA3, interfaceC6988n);
                            interfaceC6988n.J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zC3 = z113 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar111 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar111);
                            objA3 = aVar111;
                        } else {
                            Object aVar112 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar112);
                            objA3 = aVar112;
                        }
                        interfaceC6988n.J();
                        V.e(id4, numValueOf3, boolValueOf3, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        zVar = this;
                    }
                    if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z114 = zC7 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC6988n.e(i14)) {
                            z18 = true;
                        }
                        zC3 = z114 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar113 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar113);
                            objA3 = aVar113;
                        } else {
                            Object aVar114 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar114);
                            objA3 = aVar114;
                        }
                        interfaceC6988n.J();
                        V.e(id4, numValueOf3, boolValueOf3, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zC3 = z114 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                    objA3 = interfaceC6988n.A();
                    if (zC3) {
                        Object aVar115 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar115);
                        objA3 = aVar115;
                    } else {
                        Object aVar116 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar116);
                        objA3 = aVar116;
                    }
                    interfaceC6988n.J();
                    V.e(id4, numValueOf3, boolValueOf3, (p308oi.p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                } else {
                    interfaceC6988n.P(-186819014);
                    super.a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n, i11 & 2147483646);
                    interfaceC6988n.J();
                }
                interfaceC6988n.J();
            }
            i13 = 1879048192;
            z14 = true;
            z15 = zO | z14;
            Object objA6 = interfaceC6988n.A();
            if (z15) {
                obj = new p308oi.a() { // from class: Rb.x
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf4 = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf4, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(obj);
            } else {
                obj = new p308oi.a() { // from class: Rb.x
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf4 = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf4, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(obj);
            }
            interfaceC6988n.J();
            iVarD = U.d(aVar2, kVar, null, false, aVar3, (p308oi.a) obj, BR.topBody);
            if (kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.STATIONS.getType())) {
                interfaceC6988n.P(-188739340);
                strB = p300oa.g.b(mediaEntity);
                kotlin.jvm.internal.l.g(context, "context");
                if (z11) {
                    strD = p300oa.g.a(mediaEntity);
                } else {
                    attributes = mediaEntity.getAttributes();
                    if (attributes != null) {
                        streamingRadioSubType = attributes.getStreamingRadioSubType();
                    } else {
                        streamingRadioSubType = null;
                    }
                    if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                        collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                        if (collectionItemView$default instanceof RadioShow) {
                            RadioShow radioShow2 = (RadioShow) collectionItemView$default;
                            strD = L0.d(radioShow2.getStartTime(), radioShow2.getEndTime(), kotlin.jvm.internal.l.c(Locale.US, Locale.getDefault()), com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                        } else {
                            if (collectionItemView$default instanceof RadioStation) {
                                radioStation = (RadioStation) collectionItemView$default;
                                if (radioStation.getAirTime() != null) {
                                    airTime = radioStation.getAirTime();
                                    int i18 = J.f51137b;
                                    if (airTime != null) {
                                        start = airTime.getStart();
                                    } else {
                                        start = null;
                                    }
                                    dateFrom = Date.from(Instant.parse(start));
                                    kotlin.jvm.internal.l.d(dateFrom);
                                } else {
                                    dateFrom = null;
                                }
                                description = radioStation.getDescription();
                                collectionItemView = collectionItemView$default;
                                if (radioStation.getEpisodeNumber() != -1) {
                                    String string3 = context.getString(R.string.episode, Integer.valueOf(radioStation.getEpisodeNumber()));
                                    kotlin.jvm.internal.l.f(string3, "getString(...)");
                                    Locale locale4 = Locale.getDefault();
                                    kotlin.jvm.internal.l.f(locale4, "getDefault(...)");
                                    upperCase = string3.toUpperCase(locale4);
                                    kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                                } else if (dateFrom != null) {
                                    String strS2 = J.s(context, dateFrom, J.a.MONTH_DAY_YEAR, null);
                                    Locale locale5 = Locale.getDefault();
                                    kotlin.jvm.internal.l.f(locale5, "getDefault(...)");
                                    upperCase = strS2.toUpperCase(locale5);
                                    kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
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
                        O0.i iVarD4 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
                        String strC4 = p300oa.g.c(mediaEntity);
                        String imageUrl4 = mediaEntity.getImageUrl();
                        int iC4 = C4170q0.c(mediaEntity);
                        boolean zIsExplicit4 = mediaEntity.isExplicit();
                        interfaceC6988n.P(-144608586);
                        zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
                        objA2 = interfaceC6988n.A();
                        if (zC2) {
                            objA2 = new p308oi.a() { // from class: Rb.y
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n.t(objA2);
                        } else {
                            objA2 = new p308oi.a() { // from class: Rb.y
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n.t(objA2);
                        }
                        interfaceC6988n.J();
                        Vb.D.a(iVarD4, strC4, strB, null, imageUrl4, c2558y2, 0.0f, null, null, z10, iC4, (p308oi.a) objA2, str2, false, zIsExplicit4, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
                        f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
                        String id5 = mediaEntity.getId();
                        Integer numValueOf4 = Integer.valueOf(i10);
                        Boolean boolValueOf4 = Boolean.valueOf(z11);
                        interfaceC6988n.P(-144598822);
                        if (((i11 & 458752) ^ 196608) <= 131072) {
                        }
                        if ((i11 & 196608) == 131072) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        boolean zC8 = interfaceC6988n.C(mediaEntity) | z16;
                        if (i12 > 536870912) {
                            zVar = this;
                            if (interfaceC6988n.O(zVar)) {
                                z17 = true;
                            }
                            boolean z115 = zC8 | z17;
                            if (i16 > 32) {
                                i14 = i10;
                                if (!interfaceC6988n.e(i14)) {
                                    z18 = true;
                                }
                                zC3 = z115 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                                objA3 = interfaceC6988n.A();
                                if (zC3) {
                                    Object aVar117 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                    interfaceC6988n.t(aVar117);
                                    objA3 = aVar117;
                                } else {
                                    Object aVar118 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                    interfaceC6988n.t(aVar118);
                                    objA3 = aVar118;
                                }
                                interfaceC6988n.J();
                                V.e(id5, numValueOf4, boolValueOf4, (p308oi.p) objA3, interfaceC6988n);
                                interfaceC6988n.J();
                            } else {
                                i14 = i10;
                            }
                            if ((i11 & 48) == 32) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zC3 = z115 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                            objA3 = interfaceC6988n.A();
                            if (zC3) {
                                Object aVar119 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar119);
                                objA3 = aVar119;
                            } else {
                                Object aVar1110 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar1110);
                                objA3 = aVar1110;
                            }
                            interfaceC6988n.J();
                            V.e(id5, numValueOf4, boolValueOf4, (p308oi.p) objA3, interfaceC6988n);
                            interfaceC6988n.J();
                        } else {
                            zVar = this;
                        }
                        if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean z116 = zC8 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC6988n.e(i14)) {
                                z18 = true;
                            }
                            zC3 = z116 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                            objA3 = interfaceC6988n.A();
                            if (zC3) {
                                Object aVar1111 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar1111);
                                objA3 = aVar1111;
                            } else {
                                Object aVar1112 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar1112);
                                objA3 = aVar1112;
                            }
                            interfaceC6988n.J();
                            V.e(id5, numValueOf4, boolValueOf4, (p308oi.p) objA3, interfaceC6988n);
                            interfaceC6988n.J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zC3 = z116 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar1113 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar1113);
                            objA3 = aVar1113;
                        } else {
                            Object aVar1114 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar1114);
                            objA3 = aVar1114;
                        }
                        interfaceC6988n.J();
                        V.e(id5, numValueOf4, boolValueOf4, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        secondarySubTitle = null;
                    }
                    str2 = secondarySubTitle;
                    O0.i iVarD5 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
                    String strC5 = p300oa.g.c(mediaEntity);
                    String imageUrl5 = mediaEntity.getImageUrl();
                    int iC5 = C4170q0.c(mediaEntity);
                    boolean zIsExplicit5 = mediaEntity.isExplicit();
                    interfaceC6988n.P(-144608586);
                    zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
                    objA2 = interfaceC6988n.A();
                    if (zC2) {
                        objA2 = new p308oi.a() { // from class: Rb.y
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n.t(objA2);
                    } else {
                        objA2 = new p308oi.a() { // from class: Rb.y
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n.t(objA2);
                    }
                    interfaceC6988n.J();
                    Vb.D.a(iVarD5, strC5, strB, null, imageUrl5, c2558y2, 0.0f, null, null, z10, iC5, (p308oi.a) objA2, str2, false, zIsExplicit5, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
                    f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
                    String id6 = mediaEntity.getId();
                    Integer numValueOf5 = Integer.valueOf(i10);
                    Boolean boolValueOf5 = Boolean.valueOf(z11);
                    interfaceC6988n.P(-144598822);
                    if (((i11 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i11 & 196608) == 131072) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zC9 = interfaceC6988n.C(mediaEntity) | z16;
                    if (i12 > 536870912) {
                        zVar = this;
                        if (interfaceC6988n.O(zVar)) {
                            z17 = true;
                        }
                        boolean z117 = zC9 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC6988n.e(i14)) {
                                z18 = true;
                            }
                            zC3 = z117 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                            objA3 = interfaceC6988n.A();
                            if (zC3) {
                                Object aVar1115 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar1115);
                                objA3 = aVar1115;
                            } else {
                                Object aVar1116 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar1116);
                                objA3 = aVar1116;
                            }
                            interfaceC6988n.J();
                            V.e(id6, numValueOf5, boolValueOf5, (p308oi.p) objA3, interfaceC6988n);
                            interfaceC6988n.J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zC3 = z117 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar1117 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar1117);
                            objA3 = aVar1117;
                        } else {
                            Object aVar1118 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar1118);
                            objA3 = aVar1118;
                        }
                        interfaceC6988n.J();
                        V.e(id6, numValueOf5, boolValueOf5, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        zVar = this;
                    }
                    if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z118 = zC9 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC6988n.e(i14)) {
                            z18 = true;
                        }
                        zC3 = z118 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar1119 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar1119);
                            objA3 = aVar1119;
                        } else {
                            Object aVar11110 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar11110);
                            objA3 = aVar11110;
                        }
                        interfaceC6988n.J();
                        V.e(id6, numValueOf5, boolValueOf5, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zC3 = z118 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                    objA3 = interfaceC6988n.A();
                    if (zC3) {
                        Object aVar11111 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar11111);
                        objA3 = aVar11111;
                    } else {
                        Object aVar11112 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar11112);
                        objA3 = aVar11112;
                    }
                    interfaceC6988n.J();
                    V.e(id6, numValueOf5, boolValueOf5, (p308oi.p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                }
                secondarySubTitle = strD;
                str2 = secondarySubTitle;
                O0.i iVarD6 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
                String strC6 = p300oa.g.c(mediaEntity);
                String imageUrl6 = mediaEntity.getImageUrl();
                int iC6 = C4170q0.c(mediaEntity);
                boolean zIsExplicit6 = mediaEntity.isExplicit();
                interfaceC6988n.P(-144608586);
                zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
                objA2 = interfaceC6988n.A();
                if (zC2) {
                    objA2 = new p308oi.a() { // from class: Rb.y
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n.t(objA2);
                } else {
                    objA2 = new p308oi.a() { // from class: Rb.y
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n.t(objA2);
                }
                interfaceC6988n.J();
                Vb.D.a(iVarD6, strC6, strB, null, imageUrl6, c2558y2, 0.0f, null, null, z10, iC6, (p308oi.a) objA2, str2, false, zIsExplicit6, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
                f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
                String id7 = mediaEntity.getId();
                Integer numValueOf6 = Integer.valueOf(i10);
                Boolean boolValueOf6 = Boolean.valueOf(z11);
                interfaceC6988n.P(-144598822);
                if (((i11 & 458752) ^ 196608) <= 131072) {
                }
                if ((i11 & 196608) == 131072) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zC10 = interfaceC6988n.C(mediaEntity) | z16;
                if (i12 > 536870912) {
                    zVar = this;
                    if (interfaceC6988n.O(zVar)) {
                        z17 = true;
                    }
                    boolean z119 = zC10 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC6988n.e(i14)) {
                            z18 = true;
                        }
                        zC3 = z119 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar11113 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar11113);
                            objA3 = aVar11113;
                        } else {
                            Object aVar11114 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar11114);
                            objA3 = aVar11114;
                        }
                        interfaceC6988n.J();
                        V.e(id7, numValueOf6, boolValueOf6, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zC3 = z119 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                    objA3 = interfaceC6988n.A();
                    if (zC3) {
                        Object aVar11115 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar11115);
                        objA3 = aVar11115;
                    } else {
                        Object aVar11116 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar11116);
                        objA3 = aVar11116;
                    }
                    interfaceC6988n.J();
                    V.e(id7, numValueOf6, boolValueOf6, (p308oi.p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                } else {
                    zVar = this;
                }
                if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z1110 = zC10 | z17;
                if (i16 > 32) {
                    i14 = i10;
                    if (!interfaceC6988n.e(i14)) {
                        z18 = true;
                    }
                    zC3 = z1110 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                    objA3 = interfaceC6988n.A();
                    if (zC3) {
                        Object aVar11117 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar11117);
                        objA3 = aVar11117;
                    } else {
                        Object aVar11118 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar11118);
                        objA3 = aVar11118;
                    }
                    interfaceC6988n.J();
                    V.e(id7, numValueOf6, boolValueOf6, (p308oi.p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                } else {
                    i14 = i10;
                }
                if ((i11 & 48) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zC3 = z1110 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                objA3 = interfaceC6988n.A();
                if (zC3) {
                    Object aVar11119 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                    interfaceC6988n.t(aVar11119);
                    objA3 = aVar11119;
                } else {
                    Object aVar111110 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                    interfaceC6988n.t(aVar111110);
                    objA3 = aVar111110;
                }
                interfaceC6988n.J();
                V.e(id7, numValueOf6, boolValueOf6, (p308oi.p) objA3, interfaceC6988n);
                interfaceC6988n.J();
            } else {
                interfaceC6988n.P(-186819014);
                super.a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n, i11 & 2147483646);
                interfaceC6988n.J();
            }
            interfaceC6988n.J();
        }
        z12 = zC4;
        z13 = true;
        zC = z12 | z13 | interfaceC6988n.C(entities);
        objA = interfaceC6988n.A();
        if (zC) {
            objA = new p308oi.a() { // from class: Rb.w
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA);
        } else {
            objA = new p308oi.a() { // from class: Rb.w
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA);
        }
        p308oi.a aVar20 = (p308oi.a) objA;
        interfaceC6988n.J();
        interfaceC6988n.P(-144654783);
        boolean zO2 = interfaceC6988n.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
        i12 = (i11 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
        if (i12 > 536870912) {
            i13 = 1879048192;
            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            i13 = 1879048192;
            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                z14 = true;
            } else {
                z14 = false;
            }
        }
        z15 = zO2 | z14;
        Object objA7 = interfaceC6988n.A();
        if (z15) {
            obj = new p308oi.a() { // from class: Rb.x
                @Override // p308oi.a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf7 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf7, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(obj);
        } else {
            obj = new p308oi.a() { // from class: Rb.x
                @Override // p308oi.a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf7 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf7, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(obj);
        }
        interfaceC6988n.J();
        iVarD = U.d(aVar2, kVar, null, false, aVar20, (p308oi.a) obj, BR.topBody);
        if (kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.STATIONS.getType())) {
            interfaceC6988n.P(-188739340);
            strB = p300oa.g.b(mediaEntity);
            kotlin.jvm.internal.l.g(context, "context");
            if (z11) {
                strD = p300oa.g.a(mediaEntity);
            } else {
                attributes = mediaEntity.getAttributes();
                if (attributes != null) {
                    streamingRadioSubType = attributes.getStreamingRadioSubType();
                } else {
                    streamingRadioSubType = null;
                }
                if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                    collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                    if (collectionItemView$default instanceof RadioShow) {
                        RadioShow radioShow3 = (RadioShow) collectionItemView$default;
                        strD = L0.d(radioShow3.getStartTime(), radioShow3.getEndTime(), kotlin.jvm.internal.l.c(Locale.US, Locale.getDefault()), com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                    } else {
                        if (collectionItemView$default instanceof RadioStation) {
                            radioStation = (RadioStation) collectionItemView$default;
                            if (radioStation.getAirTime() != null) {
                                airTime = radioStation.getAirTime();
                                int i19 = J.f51137b;
                                if (airTime != null) {
                                    start = airTime.getStart();
                                } else {
                                    start = null;
                                }
                                dateFrom = Date.from(Instant.parse(start));
                                kotlin.jvm.internal.l.d(dateFrom);
                            } else {
                                dateFrom = null;
                            }
                            description = radioStation.getDescription();
                            collectionItemView = collectionItemView$default;
                            if (radioStation.getEpisodeNumber() != -1) {
                                String string4 = context.getString(R.string.episode, Integer.valueOf(radioStation.getEpisodeNumber()));
                                kotlin.jvm.internal.l.f(string4, "getString(...)");
                                Locale locale6 = Locale.getDefault();
                                kotlin.jvm.internal.l.f(locale6, "getDefault(...)");
                                upperCase = string4.toUpperCase(locale6);
                                kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                            } else if (dateFrom != null) {
                                String strS3 = J.s(context, dateFrom, J.a.MONTH_DAY_YEAR, null);
                                Locale locale7 = Locale.getDefault();
                                kotlin.jvm.internal.l.f(locale7, "getDefault(...)");
                                upperCase = strS3.toUpperCase(locale7);
                                kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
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
                    O0.i iVarD7 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
                    String strC7 = p300oa.g.c(mediaEntity);
                    String imageUrl7 = mediaEntity.getImageUrl();
                    int iC7 = C4170q0.c(mediaEntity);
                    boolean zIsExplicit7 = mediaEntity.isExplicit();
                    interfaceC6988n.P(-144608586);
                    zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
                    objA2 = interfaceC6988n.A();
                    if (zC2) {
                        objA2 = new p308oi.a() { // from class: Rb.y
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n.t(objA2);
                    } else {
                        objA2 = new p308oi.a() { // from class: Rb.y
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i10), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n.t(objA2);
                    }
                    interfaceC6988n.J();
                    Vb.D.a(iVarD7, strC7, strB, null, imageUrl7, c2558y2, 0.0f, null, null, z10, iC7, (p308oi.a) objA2, str2, false, zIsExplicit7, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
                    f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
                    String id8 = mediaEntity.getId();
                    Integer numValueOf7 = Integer.valueOf(i10);
                    Boolean boolValueOf7 = Boolean.valueOf(z11);
                    interfaceC6988n.P(-144598822);
                    if (((i11 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i11 & 196608) == 131072) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zC11 = interfaceC6988n.C(mediaEntity) | z16;
                    if (i12 > 536870912) {
                        zVar = this;
                        if (interfaceC6988n.O(zVar)) {
                            z17 = true;
                        }
                        boolean z1111 = zC11 | z17;
                        if (i16 > 32) {
                            i14 = i10;
                            if (!interfaceC6988n.e(i14)) {
                                z18 = true;
                            }
                            zC3 = z1111 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                            objA3 = interfaceC6988n.A();
                            if (zC3) {
                                Object aVar111111 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar111111);
                                objA3 = aVar111111;
                            } else {
                                Object aVar111112 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                                interfaceC6988n.t(aVar111112);
                                objA3 = aVar111112;
                            }
                            interfaceC6988n.J();
                            V.e(id8, numValueOf7, boolValueOf7, (p308oi.p) objA3, interfaceC6988n);
                            interfaceC6988n.J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zC3 = z1111 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar111113 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar111113);
                            objA3 = aVar111113;
                        } else {
                            Object aVar111114 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar111114);
                            objA3 = aVar111114;
                        }
                        interfaceC6988n.J();
                        V.e(id8, numValueOf7, boolValueOf7, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        zVar = this;
                    }
                    if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z1112 = zC11 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC6988n.e(i14)) {
                            z18 = true;
                        }
                        zC3 = z1112 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar111115 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar111115);
                            objA3 = aVar111115;
                        } else {
                            Object aVar111116 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar111116);
                            objA3 = aVar111116;
                        }
                        interfaceC6988n.J();
                        V.e(id8, numValueOf7, boolValueOf7, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zC3 = z1112 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                    objA3 = interfaceC6988n.A();
                    if (zC3) {
                        Object aVar111117 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar111117);
                        objA3 = aVar111117;
                    } else {
                        Object aVar111118 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar111118);
                        objA3 = aVar111118;
                    }
                    interfaceC6988n.J();
                    V.e(id8, numValueOf7, boolValueOf7, (p308oi.p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                } else {
                    secondarySubTitle = null;
                }
                str2 = secondarySubTitle;
                O0.i iVarD8 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
                String strC8 = p300oa.g.c(mediaEntity);
                String imageUrl8 = mediaEntity.getImageUrl();
                int iC8 = C4170q0.c(mediaEntity);
                boolean zIsExplicit8 = mediaEntity.isExplicit();
                interfaceC6988n.P(-144608586);
                zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
                objA2 = interfaceC6988n.A();
                if (zC2) {
                    objA2 = new p308oi.a() { // from class: Rb.y
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n.t(objA2);
                } else {
                    objA2 = new p308oi.a() { // from class: Rb.y
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n.t(objA2);
                }
                interfaceC6988n.J();
                Vb.D.a(iVarD8, strC8, strB, null, imageUrl8, c2558y2, 0.0f, null, null, z10, iC8, (p308oi.a) objA2, str2, false, zIsExplicit8, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
                f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
                String id9 = mediaEntity.getId();
                Integer numValueOf8 = Integer.valueOf(i10);
                Boolean boolValueOf8 = Boolean.valueOf(z11);
                interfaceC6988n.P(-144598822);
                if (((i11 & 458752) ^ 196608) <= 131072) {
                }
                if ((i11 & 196608) == 131072) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zC12 = interfaceC6988n.C(mediaEntity) | z16;
                if (i12 > 536870912) {
                    zVar = this;
                    if (interfaceC6988n.O(zVar)) {
                        z17 = true;
                    }
                    boolean z1113 = zC12 | z17;
                    if (i16 > 32) {
                        i14 = i10;
                        if (!interfaceC6988n.e(i14)) {
                            z18 = true;
                        }
                        zC3 = z1113 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                        objA3 = interfaceC6988n.A();
                        if (zC3) {
                            Object aVar111119 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar111119);
                            objA3 = aVar111119;
                        } else {
                            Object aVar1111110 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                            interfaceC6988n.t(aVar1111110);
                            objA3 = aVar1111110;
                        }
                        interfaceC6988n.J();
                        V.e(id9, numValueOf8, boolValueOf8, (p308oi.p) objA3, interfaceC6988n);
                        interfaceC6988n.J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zC3 = z1113 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                    objA3 = interfaceC6988n.A();
                    if (zC3) {
                        Object aVar1111111 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar1111111);
                        objA3 = aVar1111111;
                    } else {
                        Object aVar1111112 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar1111112);
                        objA3 = aVar1111112;
                    }
                    interfaceC6988n.J();
                    V.e(id9, numValueOf8, boolValueOf8, (p308oi.p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                } else {
                    zVar = this;
                }
                if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z1114 = zC12 | z17;
                if (i16 > 32) {
                    i14 = i10;
                    if (!interfaceC6988n.e(i14)) {
                        z18 = true;
                    }
                    zC3 = z1114 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                    objA3 = interfaceC6988n.A();
                    if (zC3) {
                        Object aVar1111113 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar1111113);
                        objA3 = aVar1111113;
                    } else {
                        Object aVar1111114 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar1111114);
                        objA3 = aVar1111114;
                    }
                    interfaceC6988n.J();
                    V.e(id9, numValueOf8, boolValueOf8, (p308oi.p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                } else {
                    i14 = i10;
                }
                if ((i11 & 48) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zC3 = z1114 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                objA3 = interfaceC6988n.A();
                if (zC3) {
                    Object aVar1111115 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                    interfaceC6988n.t(aVar1111115);
                    objA3 = aVar1111115;
                } else {
                    Object aVar1111116 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                    interfaceC6988n.t(aVar1111116);
                    objA3 = aVar1111116;
                }
                interfaceC6988n.J();
                V.e(id9, numValueOf8, boolValueOf8, (p308oi.p) objA3, interfaceC6988n);
                interfaceC6988n.J();
            }
            secondarySubTitle = strD;
            str2 = secondarySubTitle;
            O0.i iVarD9 = O0.j(modifier, ((p036bc.l) interfaceC6988n.y(n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14).d1(iVarD);
            String strC9 = p300oa.g.c(mediaEntity);
            String imageUrl9 = mediaEntity.getImageUrl();
            int iC9 = C4170q0.c(mediaEntity);
            boolean zIsExplicit9 = mediaEntity.isExplicit();
            interfaceC6988n.P(-144608586);
            zC2 = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
            objA2 = interfaceC6988n.A();
            if (zC2) {
                objA2 = new p308oi.a() { // from class: Rb.y
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA2);
            } else {
                objA2 = new p308oi.a() { // from class: Rb.y
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            Vb.D.a(iVarD9, strC9, strB, null, imageUrl9, c2558y2, 0.0f, null, null, z10, iC9, (p308oi.a) objA2, str2, false, zIsExplicit9, interfaceC6988n, (i11 << 15) & i13, 0, 8648);
            f26924a = ((N8.q) interfaceC6988n.y(n.f17014i)).getF26924a();
            String id10 = mediaEntity.getId();
            Integer numValueOf9 = Integer.valueOf(i10);
            Boolean boolValueOf9 = Boolean.valueOf(z11);
            interfaceC6988n.P(-144598822);
            if (((i11 & 458752) ^ 196608) <= 131072) {
            }
            if ((i11 & 196608) == 131072) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zC13 = interfaceC6988n.C(mediaEntity) | z16;
            if (i12 > 536870912) {
                zVar = this;
                if (interfaceC6988n.O(zVar)) {
                    z17 = true;
                }
                boolean z1115 = zC13 | z17;
                if (i16 > 32) {
                    i14 = i10;
                    if (!interfaceC6988n.e(i14)) {
                        z18 = true;
                    }
                    zC3 = z1115 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                    objA3 = interfaceC6988n.A();
                    if (zC3) {
                        Object aVar1111117 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar1111117);
                        objA3 = aVar1111117;
                    } else {
                        Object aVar1111118 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                        interfaceC6988n.t(aVar1111118);
                        objA3 = aVar1111118;
                    }
                    interfaceC6988n.J();
                    V.e(id10, numValueOf9, boolValueOf9, (p308oi.p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                } else {
                    i14 = i10;
                }
                if ((i11 & 48) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zC3 = z1115 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                objA3 = interfaceC6988n.A();
                if (zC3) {
                    Object aVar1111119 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                    interfaceC6988n.t(aVar1111119);
                    objA3 = aVar1111119;
                } else {
                    Object aVar11111110 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                    interfaceC6988n.t(aVar11111110);
                    objA3 = aVar11111110;
                }
                interfaceC6988n.J();
                V.e(id10, numValueOf9, boolValueOf9, (p308oi.p) objA3, interfaceC6988n);
                interfaceC6988n.J();
            } else {
                zVar = this;
            }
            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z1116 = zC13 | z17;
            if (i16 > 32) {
                i14 = i10;
                if (!interfaceC6988n.e(i14)) {
                    z18 = true;
                }
                zC3 = z1116 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
                objA3 = interfaceC6988n.A();
                if (zC3) {
                    Object aVar11111111 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                    interfaceC6988n.t(aVar11111111);
                    objA3 = aVar11111111;
                } else {
                    Object aVar11111112 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                    interfaceC6988n.t(aVar11111112);
                    objA3 = aVar11111112;
                }
                interfaceC6988n.J();
                V.e(id10, numValueOf9, boolValueOf9, (p308oi.p) objA3, interfaceC6988n);
                interfaceC6988n.J();
            } else {
                i14 = i10;
            }
            if ((i11 & 48) == 32) {
                z18 = true;
            } else {
                z18 = false;
            }
            zC3 = z1116 | z18 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(strB);
            objA3 = interfaceC6988n.A();
            if (zC3) {
                Object aVar11111113 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                interfaceC6988n.t(aVar11111113);
                objA3 = aVar11111113;
            } else {
                Object aVar11111114 = new a(str, mediaEntity, zVar, i14, f26924a, str2, strB, null);
                interfaceC6988n.t(aVar11111114);
                objA3 = aVar11111114;
            }
            interfaceC6988n.J();
            V.e(id10, numValueOf9, boolValueOf9, (p308oi.p) objA3, interfaceC6988n);
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(-186819014);
            super.a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n, i11 & 2147483646);
            interfaceC6988n.J();
        }
        interfaceC6988n.J();
    }

    @Override // Zb.f
    public final String d(MediaEntity mediaEntity) {
        if (!this.f17072a || !kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.ALBUMS.getType())) {
            return mediaEntity.getSubtitle();
        }
        p020ai.t tVar = p223ka.d.f62653a;
        Attributes attributes = mediaEntity.getAttributes();
        return ka.d.a.f(attributes != null ? attributes.getReleaseDate() : null);
    }
}
