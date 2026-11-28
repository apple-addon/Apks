package p795oa;

import ai.C8541r;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15506L0;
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
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5550O0;
import p438V0.C7017y;
import p449Vb.C7091D;
import p466W8.EnumC7427d;
import p529Zb.C8259f;
import p568bc.C9927l;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: oa.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21158n extends C8259f {

    /* JADX INFO: renamed from: oa.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioScheduleLockupFactory$Lockup$2$1", m24904f = "RadioScheduleLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f68859a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f68860b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21158n f68861c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f68862d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C3932d f68863e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f68864f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f68865g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, C21158n c21158n, int i10, C3932d c3932d, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f68859a = str;
            this.f68860b = mediaEntity;
            this.f68861c = c21158n;
            this.f68862d = i10;
            this.f68863e = c3932d;
            this.f68864f = str2;
            this.f68865g = str3;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f68859a, this.f68860b, this.f68861c, this.f68862d, this.f68863e, this.f68864f, this.f68865g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f68860b;
            String id2 = mediaEntity.getId();
            this.f68861c.getClass();
            String strM10804c = C8259f.m10804c(mediaEntity);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String title = mediaEntity.getTitle();
            String str = this.f68864f;
            String str2 = this.f68865g;
            int i10 = this.f68862d;
            String str3 = this.f68859a;
            C5054I.m7347c(id2, i10, strM10804c, contentType, kind, title, str3, str3, false, null, this.f68863e, str, str2, 512);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0253  */
    /* JADX WARN: Code duplicated, block: B:127:0x02be  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02da  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e0 A[PHI: r3
      0x02e0: PHI (r3v17 oa.n) = (r3v15 oa.n), (r3v18 oa.n) binds: [B:137:0x02de, B:133:0x02d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:148:0x02fb A[PHI: r4
      0x02fb: PHI (r4v11 int) = (r4v9 int), (r4v12 int) binds: [B:147:0x02f9, B:143:0x02f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:151:0x0314  */
    /* JADX WARN: Code duplicated, block: B:153:0x0318  */
    /* JADX WARN: Code duplicated, block: B:60:0x0149  */
    /* JADX WARN: Code duplicated, block: B:63:0x0174  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX WARN: Code duplicated, block: B:71:0x018b  */
    /* JADX WARN: Code duplicated, block: B:78:0x019e  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:84:0x01af  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01cd  */
    @Override // p529Zb.C8259f, p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, final int i10, final List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        boolean z12;
        boolean z13;
        int i12;
        boolean z14;
        Object objMo31795A;
        final List<? extends MediaEntity> list;
        final int i13;
        StationEvent stationEvent;
        Attributes attributes;
        Instant instant;
        Attributes attributes2;
        Instant instant2;
        Date startTime;
        Date endTime;
        boolean z15;
        String str2;
        String subtitle;
        boolean zMo31797C;
        Object objMo31795A2;
        C3932d f27290a;
        boolean z16;
        C21158n c21158n;
        boolean z17;
        int i14;
        boolean zMo31797C2;
        Object objMo31795A3;
        String endTime2;
        String startTime2;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n.mo31810P(480871525);
        MediaEntity mediaEntity = entities.get(i10);
        final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n.mo31835y(C21471o0.f69655l);
        final String type = mediaEntity.getType();
        String artworkBGColor = mediaEntity.getArtworkBGColor();
        String strM19369d = null;
        C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
        interfaceC25604n.mo31810P(-148006340);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A4 == obj) {
            objMo31795A4 = C1894b.m3197b(interfaceC25604n);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A4;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-148012462);
        int i15 = (i11 & 29360128) ^ 12582912;
        int i16 = (i11 & 112) ^ 48;
        boolean zMo31797C3 = interfaceC25604n.mo31797C(interfaceC18030a) | ((i15 > 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 > 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A5 == obj) {
            objMo31795A5 = new InterfaceC21222a() { // from class: oa.k
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A5;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-148018603);
        boolean zMo31809O = interfaceC25604n.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) > 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576);
        if (i16 <= 32 || !interfaceC25604n.mo31815e(i10)) {
            z12 = zMo31809O;
            if ((i11 & 48) != 32) {
                z13 = false;
            }
            boolean zMo31797C4 = z12 | z13 | interfaceC25604n.mo31797C(entities);
            i12 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
            z14 = zMo31797C4 | ((i12 <= 536870912 && interfaceC25604n.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912);
            objMo31795A = interfaceC25604n.mo31795A();
            if (!z14 || objMo31795A == obj) {
                list = entities;
                Object obj2 = new InterfaceC21222a() { // from class: oa.l
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf, list, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f64582a;
                    }
                };
                i13 = i10;
                interfaceC25604n.mo31830t(obj2);
                objMo31795A = obj2;
            } else {
                i13 = i10;
                list = entities;
            }
            interfaceC25604n.mo31804J();
            InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) objMo31795A, C13449BR.topBody);
            if (mediaEntity instanceof StationEvent) {
                stationEvent = (StationEvent) mediaEntity;
            } else {
                stationEvent = null;
            }
            attributes = mediaEntity.getAttributes();
            if (attributes != null || (startTime2 = attributes.getStartTime()) == null) {
                instant = null;
            } else {
                try {
                    instant = Instant.parse(startTime2);
                } catch (Exception unused) {
                    instant = null;
                }
            }
            attributes2 = mediaEntity.getAttributes();
            if (attributes2 != null || (endTime2 = attributes2.getEndTime()) == null) {
                instant2 = null;
            } else {
                try {
                    instant2 = Instant.parse(endTime2);
                } catch (Exception unused2) {
                    instant2 = null;
                }
            }
            Instant instantNow = Instant.now();
            if (stationEvent != null) {
                startTime = stationEvent.getStartTime();
            } else {
                startTime = null;
            }
            if (stationEvent != null) {
                endTime = stationEvent.getEndTime();
            } else {
                endTime = null;
            }
            if (instant != null || instant2 == null || startTime == null || endTime == null || instantNow.isBefore(instant) || !instantNow.isBefore(instant2)) {
                z15 = false;
            } else {
                z15 = true;
            }
            if (startTime != null && endTime != null) {
                strM19369d = C15506L0.m19369d(startTime, endTime, C19981l.m26521c(Locale.US, Locale.getDefault()), C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
            }
            str2 = strM19369d;
            subtitle = mediaEntity.getSubtitle();
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM4802d, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14);
            String title = mediaEntity.getTitle();
            String imageUrl = mediaEntity.getImageUrl();
            int iM19468c = C15582q0.m19468c(mediaEntity);
            boolean zIsExplicit = mediaEntity.isExplicit();
            interfaceC25604n.mo31810P(-147957510);
            zMo31797C = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i13)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(list);
            objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A2 == obj) {
                objMo31795A2 = new InterfaceC21222a() { // from class: oa.m
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i13), list);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            C7091D.m9617a(interfaceC4280iM8152j, title, subtitle, null, imageUrl, c7017y, 0.0f, null, null, z10, iM19468c, (InterfaceC21222a) objMo31795A2, str2, z15, zIsExplicit, interfaceC25604n, (i11 << 15) & 1879048192, 0, C13449BR.useBigFont);
            f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
            String id2 = mediaEntity.getId();
            Integer numValueOf = Integer.valueOf(i10);
            interfaceC25604n.mo31810P(-147949907);
            if (((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n.mo31809O(str)) {
                z16 = true;
            } else if ((i11 & 196608) == 131072) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zMo31797C5 = z16 | interfaceC25604n.mo31797C(mediaEntity);
            if (i12 > 536870912) {
                c21158n = this;
                if (!interfaceC25604n.mo31809O(c21158n)) {
                    z17 = true;
                }
                boolean z18 = zMo31797C5 | z17;
                if (i16 > 32) {
                    i14 = i10;
                    if (!interfaceC25604n.mo31815e(i14)) {
                    }
                    zMo31797C2 = z18 | z | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(subtitle);
                    objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C2 || objMo31795A3 == obj) {
                        Object aVar = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                        interfaceC25604n.mo31830t(aVar);
                        objMo31795A3 = aVar;
                    }
                    interfaceC25604n.mo31804J();
                    C25555V.m31753f(id2, numValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                    interfaceC25604n.mo31804J();
                }
                i14 = i10;
                boolean z19 = (i11 & 48) == 32;
                zMo31797C2 = z18 | z19 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(subtitle);
                objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C2) {
                    Object aVar2 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                    interfaceC25604n.mo31830t(aVar2);
                    objMo31795A3 = aVar2;
                } else {
                    Object aVar3 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                    interfaceC25604n.mo31830t(aVar3);
                    objMo31795A3 = aVar3;
                }
                interfaceC25604n.mo31804J();
                C25555V.m31753f(id2, numValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                interfaceC25604n.mo31804J();
            }
            c21158n = this;
            if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z110 = zMo31797C5 | z17;
            if (i16 > 32) {
                i14 = i10;
                if (!interfaceC25604n.mo31815e(i14)) {
                }
                zMo31797C2 = z110 | z19 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(subtitle);
                objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C2) {
                    Object aVar4 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                    interfaceC25604n.mo31830t(aVar4);
                    objMo31795A3 = aVar4;
                } else {
                    Object aVar5 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                    interfaceC25604n.mo31830t(aVar5);
                    objMo31795A3 = aVar5;
                }
                interfaceC25604n.mo31804J();
                C25555V.m31753f(id2, numValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                interfaceC25604n.mo31804J();
            }
            i14 = i10;
            if ((i11 & 48) == 32) {
            }
            zMo31797C2 = z110 | z19 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(subtitle);
            objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C2) {
                Object aVar6 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                interfaceC25604n.mo31830t(aVar6);
                objMo31795A3 = aVar6;
            } else {
                Object aVar7 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                interfaceC25604n.mo31830t(aVar7);
                objMo31795A3 = aVar7;
            }
            interfaceC25604n.mo31804J();
            C25555V.m31753f(id2, numValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
            interfaceC25604n.mo31804J();
        }
        z12 = zMo31809O;
        z13 = true;
        boolean zMo31797C6 = z12 | z13 | interfaceC25604n.mo31797C(entities);
        i12 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
        z14 = zMo31797C6 | ((i12 <= 536870912 && interfaceC25604n.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912);
        objMo31795A = interfaceC25604n.mo31795A();
        if (z14) {
            list = entities;
            Object obj3 = new InterfaceC21222a() { // from class: oa.l
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf2 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf2, list, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            i13 = i10;
            interfaceC25604n.mo31830t(obj3);
            objMo31795A = obj3;
        } else {
            list = entities;
            Object obj4 = new InterfaceC21222a() { // from class: oa.l
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf2 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf2, list, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            i13 = i10;
            interfaceC25604n.mo31830t(obj4);
            objMo31795A = obj4;
        }
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM4802d2 = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) objMo31795A, C13449BR.topBody);
        if (mediaEntity instanceof StationEvent) {
            stationEvent = (StationEvent) mediaEntity;
        } else {
            stationEvent = null;
        }
        attributes = mediaEntity.getAttributes();
        if (attributes != null) {
            instant = null;
        } else {
            instant = null;
        }
        attributes2 = mediaEntity.getAttributes();
        if (attributes2 != null) {
            instant2 = null;
        } else {
            instant2 = null;
        }
        Instant instantNow2 = Instant.now();
        if (stationEvent != null) {
            startTime = stationEvent.getStartTime();
        } else {
            startTime = null;
        }
        if (stationEvent != null) {
            endTime = stationEvent.getEndTime();
        } else {
            endTime = null;
        }
        if (instant != null) {
            z15 = false;
        } else {
            z15 = false;
        }
        if (startTime != null) {
            strM19369d = C15506L0.m19369d(startTime, endTime, C19981l.m26521c(Locale.US, Locale.getDefault()), C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        }
        str2 = strM19369d;
        subtitle = mediaEntity.getSubtitle();
        InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(interfaceC4280iM4802d2, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 0.0f, 0.0f, 14);
        String title2 = mediaEntity.getTitle();
        String imageUrl2 = mediaEntity.getImageUrl();
        int iM19468c2 = C15582q0.m19468c(mediaEntity);
        boolean zIsExplicit2 = mediaEntity.isExplicit();
        interfaceC25604n.mo31810P(-147957510);
        zMo31797C = ((i15 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC25604n.mo31815e(i13)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(list);
        objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C) {
            objMo31795A2 = new InterfaceC21222a() { // from class: oa.m
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    onLongClicked.invoke(Integer.valueOf(i13), list);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        } else {
            objMo31795A2 = new InterfaceC21222a() { // from class: oa.m
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    onLongClicked.invoke(Integer.valueOf(i13), list);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C7091D.m9617a(interfaceC4280iM8152j2, title2, subtitle, null, imageUrl2, c7017y, 0.0f, null, null, z10, iM19468c2, (InterfaceC21222a) objMo31795A2, str2, z15, zIsExplicit2, interfaceC25604n, (i11 << 15) & 1879048192, 0, C13449BR.useBigFont);
        f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
        String id3 = mediaEntity.getId();
        Integer numValueOf2 = Integer.valueOf(i10);
        interfaceC25604n.mo31810P(-147949907);
        if (((i11 & 458752) ^ 196608) <= 131072) {
        }
        if ((i11 & 196608) == 131072) {
            z16 = true;
        } else {
            z16 = false;
        }
        boolean zMo31797C7 = z16 | interfaceC25604n.mo31797C(mediaEntity);
        if (i12 > 536870912) {
            c21158n = this;
            if (!interfaceC25604n.mo31809O(c21158n)) {
                z17 = true;
            }
            boolean z111 = zMo31797C7 | z17;
            if (i16 > 32) {
                i14 = i10;
                if (!interfaceC25604n.mo31815e(i14)) {
                }
                zMo31797C2 = z111 | z19 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(subtitle);
                objMo31795A3 = interfaceC25604n.mo31795A();
                if (zMo31797C2) {
                    Object aVar8 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                    interfaceC25604n.mo31830t(aVar8);
                    objMo31795A3 = aVar8;
                } else {
                    Object aVar9 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                    interfaceC25604n.mo31830t(aVar9);
                    objMo31795A3 = aVar9;
                }
                interfaceC25604n.mo31804J();
                C25555V.m31753f(id3, numValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
                interfaceC25604n.mo31804J();
            }
            i14 = i10;
            if ((i11 & 48) == 32) {
            }
            zMo31797C2 = z111 | z19 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(subtitle);
            objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C2) {
                Object aVar10 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                interfaceC25604n.mo31830t(aVar10);
                objMo31795A3 = aVar10;
            } else {
                Object aVar11 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                interfaceC25604n.mo31830t(aVar11);
                objMo31795A3 = aVar11;
            }
            interfaceC25604n.mo31804J();
            C25555V.m31753f(id3, numValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
            interfaceC25604n.mo31804J();
        }
        c21158n = this;
        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
            z17 = true;
        } else {
            z17 = false;
        }
        boolean z112 = zMo31797C7 | z17;
        if (i16 > 32) {
            i14 = i10;
            if (!interfaceC25604n.mo31815e(i14)) {
            }
            zMo31797C2 = z112 | z19 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(subtitle);
            objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C2) {
                Object aVar12 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                interfaceC25604n.mo31830t(aVar12);
                objMo31795A3 = aVar12;
            } else {
                Object aVar13 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
                interfaceC25604n.mo31830t(aVar13);
                objMo31795A3 = aVar13;
            }
            interfaceC25604n.mo31804J();
            C25555V.m31753f(id3, numValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
            interfaceC25604n.mo31804J();
        }
        i14 = i10;
        if ((i11 & 48) == 32) {
        }
        zMo31797C2 = z112 | z19 | interfaceC25604n.mo31797C(f27290a) | interfaceC25604n.mo31809O(str2) | interfaceC25604n.mo31809O(subtitle);
        objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C2) {
            Object aVar14 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
            interfaceC25604n.mo31830t(aVar14);
            objMo31795A3 = aVar14;
        } else {
            Object aVar15 = new a(str, mediaEntity, c21158n, i14, f27290a, str2, subtitle, null);
            interfaceC25604n.mo31830t(aVar15);
            objMo31795A3 = aVar15;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31753f(id3, numValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        interfaceC25604n.mo31804J();
    }
}
