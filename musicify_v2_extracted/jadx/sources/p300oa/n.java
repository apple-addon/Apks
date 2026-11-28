package p300oa;

import F3.m;
import H4.b;
import K.U;
import N8.d;
import Nj.G;
import Q.k;
import Rb.I;
import S.O0;
import V0.C2558y;
import Vb.D;
import Zb.f;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.apple.android.music.utils.L0;
import com.google.android.exoplayer2.C;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends f {

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.radio3.RadioScheduleLockupFactory$Lockup$2$1", f = "RadioScheduleLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f67185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f67186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ n f67187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f67188d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ d f67189e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f67190f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f67191g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, n nVar, int i10, d dVar, String str2, String str3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f67185a = str;
            this.f67186b = mediaEntity;
            this.f67187c = nVar;
            this.f67188d = i10;
            this.f67189e = dVar;
            this.f67190f = str2;
            this.f67191g = str3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f67185a, this.f67186b, this.f67187c, this.f67188d, this.f67189e, this.f67190f, this.f67191g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaEntity mediaEntity = this.f67186b;
            String id2 = mediaEntity.getId();
            this.f67187c.getClass();
            String strC = f.c(mediaEntity);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String title = mediaEntity.getTitle();
            String str = this.f67190f;
            String str2 = this.f67191g;
            int i10 = this.f67188d;
            String str3 = this.f67185a;
            I.c(id2, i10, strC, contentType, kind, title, str3, str3, false, null, this.f67189e, str, str2, 512);
            return Unit.f62964a;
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
    @Override // Zb.f, Zb.g
    public final void a(O0.i modifier, final int i10, final List<? extends MediaEntity> entities, W8.d gridType, boolean z10, String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        boolean z12;
        boolean z13;
        int i12;
        boolean z14;
        Object objA;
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
        boolean zC;
        Object objA2;
        d f26924a;
        boolean z16;
        n nVar;
        boolean z17;
        int i14;
        boolean zC2;
        Object objA3;
        String endTime2;
        String startTime2;
        l.g(modifier, "modifier");
        l.g(entities, "entities");
        l.g(gridType, "gridType");
        l.g(onClicked, "onClicked");
        l.g(onLongClicked, "onLongClicked");
        interfaceC6988n.P(480871525);
        MediaEntity mediaEntity = entities.get(i10);
        final p069d1.a aVar = (p069d1.a) interfaceC6988n.y(C5675o0.l);
        final String type = mediaEntity.getType();
        String artworkBGColor = mediaEntity.getArtworkBGColor();
        String strD = null;
        C2558y c2558y = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
        interfaceC6988n.P(-148006340);
        Object objA4 = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA4 == obj) {
            objA4 = b.b(interfaceC6988n);
        }
        k kVar = (k) objA4;
        interfaceC6988n.J();
        interfaceC6988n.P(-148012462);
        int i15 = (i11 & 29360128) ^ 12582912;
        int i16 = (i11 & 112) ^ 48;
        boolean zC3 = interfaceC6988n.C(aVar) | ((i15 > 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 > 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
        Object objA5 = interfaceC6988n.A();
        if (zC3 || objA5 == obj) {
            objA5 = new p308oi.a() { // from class: oa.k
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA5);
        }
        p308oi.a aVar2 = (p308oi.a) objA5;
        interfaceC6988n.J();
        interfaceC6988n.P(-148018603);
        boolean zO = interfaceC6988n.O(type) | ((((i11 & 3670016) ^ 1572864) > 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576);
        if (i16 <= 32 || !interfaceC6988n.e(i10)) {
            z12 = zO;
            if ((i11 & 48) != 32) {
                z13 = false;
            }
            boolean zC4 = z12 | z13 | interfaceC6988n.C(entities);
            i12 = (i11 & 1879048192) ^ C.ENCODING_PCM_32BIT;
            z14 = zC4 | ((i12 <= 536870912 && interfaceC6988n.O(this)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912);
            objA = interfaceC6988n.A();
            if (!z14 || objA == obj) {
                list = entities;
                Object obj2 = new p308oi.a() { // from class: oa.l
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf, list, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f62964a;
                    }
                };
                i13 = i10;
                interfaceC6988n.t(obj2);
                objA = obj2;
            } else {
                i13 = i10;
                list = entities;
            }
            interfaceC6988n.J();
            O0.i iVarD = U.d(modifier, kVar, null, false, aVar2, (p308oi.a) objA, BR.topBody);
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
                strD = L0.d(startTime, endTime, l.c(Locale.US, Locale.getDefault()), C.ROLE_FLAG_HAS_CHAPTER_TRACK);
            }
            str2 = strD;
            subtitle = mediaEntity.getSubtitle();
            O0.i iVarJ = O0.j(iVarD, ((p036bc.l) interfaceC6988n.y(Rb.n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14);
            String title = mediaEntity.getTitle();
            String imageUrl = mediaEntity.getImageUrl();
            int iC = C4170q0.c(mediaEntity);
            boolean zIsExplicit = mediaEntity.isExplicit();
            interfaceC6988n.P(-147957510);
            zC = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i13)) || (i11 & 48) == 32) | interfaceC6988n.C(list);
            objA2 = interfaceC6988n.A();
            if (zC || objA2 == obj) {
                objA2 = new p308oi.a() { // from class: oa.m
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i13), list);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            D.a(iVarJ, title, subtitle, null, imageUrl, c2558y, 0.0f, null, null, z10, iC, (p308oi.a) objA2, str2, z15, zIsExplicit, interfaceC6988n, (i11 << 15) & 1879048192, 0, BR.useBigFont);
            f26924a = ((N8.q) interfaceC6988n.y(Rb.n.f17014i)).getF26924a();
            String id2 = mediaEntity.getId();
            Integer numValueOf = Integer.valueOf(i10);
            interfaceC6988n.P(-147949907);
            if (((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n.O(str)) {
                z16 = true;
            } else if ((i11 & 196608) == 131072) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zC5 = z16 | interfaceC6988n.C(mediaEntity);
            if (i12 > 536870912) {
                nVar = this;
                if (!interfaceC6988n.O(nVar)) {
                    z17 = true;
                }
                boolean z18 = zC5 | z17;
                if (i16 > 32) {
                    i14 = i10;
                    if (!interfaceC6988n.e(i14)) {
                    }
                    zC2 = z18 | z | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(subtitle);
                    objA3 = interfaceC6988n.A();
                    if (zC2 || objA3 == obj) {
                        Object aVar3 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                        interfaceC6988n.t(aVar3);
                        objA3 = aVar3;
                    }
                    interfaceC6988n.J();
                    V.f(id2, numValueOf, (p) objA3, interfaceC6988n);
                    interfaceC6988n.J();
                }
                i14 = i10;
                boolean z19 = (i11 & 48) == 32;
                zC2 = z18 | z19 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(subtitle);
                objA3 = interfaceC6988n.A();
                if (zC2) {
                    Object aVar4 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                    interfaceC6988n.t(aVar4);
                    objA3 = aVar4;
                } else {
                    Object aVar5 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                    interfaceC6988n.t(aVar5);
                    objA3 = aVar5;
                }
                interfaceC6988n.J();
                V.f(id2, numValueOf, (p) objA3, interfaceC6988n);
                interfaceC6988n.J();
            }
            nVar = this;
            if ((i11 & C.ENCODING_PCM_32BIT) == 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z110 = zC5 | z17;
            if (i16 > 32) {
                i14 = i10;
                if (!interfaceC6988n.e(i14)) {
                }
                zC2 = z110 | z19 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(subtitle);
                objA3 = interfaceC6988n.A();
                if (zC2) {
                    Object aVar6 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                    interfaceC6988n.t(aVar6);
                    objA3 = aVar6;
                } else {
                    Object aVar7 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                    interfaceC6988n.t(aVar7);
                    objA3 = aVar7;
                }
                interfaceC6988n.J();
                V.f(id2, numValueOf, (p) objA3, interfaceC6988n);
                interfaceC6988n.J();
            }
            i14 = i10;
            if ((i11 & 48) == 32) {
            }
            zC2 = z110 | z19 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(subtitle);
            objA3 = interfaceC6988n.A();
            if (zC2) {
                Object aVar8 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                interfaceC6988n.t(aVar8);
                objA3 = aVar8;
            } else {
                Object aVar9 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                interfaceC6988n.t(aVar9);
                objA3 = aVar9;
            }
            interfaceC6988n.J();
            V.f(id2, numValueOf, (p) objA3, interfaceC6988n);
            interfaceC6988n.J();
        }
        z12 = zO;
        z13 = true;
        boolean zC6 = z12 | z13 | interfaceC6988n.C(entities);
        i12 = (i11 & 1879048192) ^ C.ENCODING_PCM_32BIT;
        z14 = zC6 | ((i12 <= 536870912 && interfaceC6988n.O(this)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912);
        objA = interfaceC6988n.A();
        if (z14) {
            list = entities;
            Object obj3 = new p308oi.a() { // from class: oa.l
                @Override // p308oi.a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf2 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf2, list, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            i13 = i10;
            interfaceC6988n.t(obj3);
            objA = obj3;
        } else {
            list = entities;
            Object obj4 = new p308oi.a() { // from class: oa.l
                @Override // p308oi.a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf2 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf2, list, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            i13 = i10;
            interfaceC6988n.t(obj4);
            objA = obj4;
        }
        interfaceC6988n.J();
        O0.i iVarD2 = U.d(modifier, kVar, null, false, aVar2, (p308oi.a) objA, BR.topBody);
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
            strD = L0.d(startTime, endTime, l.c(Locale.US, Locale.getDefault()), C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        }
        str2 = strD;
        subtitle = mediaEntity.getSubtitle();
        O0.i iVarJ2 = O0.j(iVarD2, ((p036bc.l) interfaceC6988n.y(Rb.n.f17008c)).f35817b, 0.0f, 0.0f, 0.0f, 14);
        String title2 = mediaEntity.getTitle();
        String imageUrl2 = mediaEntity.getImageUrl();
        int iC2 = C4170q0.c(mediaEntity);
        boolean zIsExplicit2 = mediaEntity.isExplicit();
        interfaceC6988n.P(-147957510);
        zC = ((i15 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i16 <= 32 && interfaceC6988n.e(i13)) || (i11 & 48) == 32) | interfaceC6988n.C(list);
        objA2 = interfaceC6988n.A();
        if (zC) {
            objA2 = new p308oi.a() { // from class: oa.m
                @Override // p308oi.a
                public final Object invoke() {
                    onLongClicked.invoke(Integer.valueOf(i13), list);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA2);
        } else {
            objA2 = new p308oi.a() { // from class: oa.m
                @Override // p308oi.a
                public final Object invoke() {
                    onLongClicked.invoke(Integer.valueOf(i13), list);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        D.a(iVarJ2, title2, subtitle, null, imageUrl2, c2558y, 0.0f, null, null, z10, iC2, (p308oi.a) objA2, str2, z15, zIsExplicit2, interfaceC6988n, (i11 << 15) & 1879048192, 0, BR.useBigFont);
        f26924a = ((N8.q) interfaceC6988n.y(Rb.n.f17014i)).getF26924a();
        String id3 = mediaEntity.getId();
        Integer numValueOf2 = Integer.valueOf(i10);
        interfaceC6988n.P(-147949907);
        if (((i11 & 458752) ^ 196608) <= 131072) {
        }
        if ((i11 & 196608) == 131072) {
            z16 = true;
        } else {
            z16 = false;
        }
        boolean zC7 = z16 | interfaceC6988n.C(mediaEntity);
        if (i12 > 536870912) {
            nVar = this;
            if (!interfaceC6988n.O(nVar)) {
                z17 = true;
            }
            boolean z111 = zC7 | z17;
            if (i16 > 32) {
                i14 = i10;
                if (!interfaceC6988n.e(i14)) {
                }
                zC2 = z111 | z19 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(subtitle);
                objA3 = interfaceC6988n.A();
                if (zC2) {
                    Object aVar10 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                    interfaceC6988n.t(aVar10);
                    objA3 = aVar10;
                } else {
                    Object aVar11 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                    interfaceC6988n.t(aVar11);
                    objA3 = aVar11;
                }
                interfaceC6988n.J();
                V.f(id3, numValueOf2, (p) objA3, interfaceC6988n);
                interfaceC6988n.J();
            }
            i14 = i10;
            if ((i11 & 48) == 32) {
            }
            zC2 = z111 | z19 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(subtitle);
            objA3 = interfaceC6988n.A();
            if (zC2) {
                Object aVar12 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                interfaceC6988n.t(aVar12);
                objA3 = aVar12;
            } else {
                Object aVar13 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                interfaceC6988n.t(aVar13);
                objA3 = aVar13;
            }
            interfaceC6988n.J();
            V.f(id3, numValueOf2, (p) objA3, interfaceC6988n);
            interfaceC6988n.J();
        }
        nVar = this;
        if ((i11 & C.ENCODING_PCM_32BIT) == 536870912) {
            z17 = true;
        } else {
            z17 = false;
        }
        boolean z112 = zC7 | z17;
        if (i16 > 32) {
            i14 = i10;
            if (!interfaceC6988n.e(i14)) {
            }
            zC2 = z112 | z19 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(subtitle);
            objA3 = interfaceC6988n.A();
            if (zC2) {
                Object aVar14 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                interfaceC6988n.t(aVar14);
                objA3 = aVar14;
            } else {
                Object aVar15 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
                interfaceC6988n.t(aVar15);
                objA3 = aVar15;
            }
            interfaceC6988n.J();
            V.f(id3, numValueOf2, (p) objA3, interfaceC6988n);
            interfaceC6988n.J();
        }
        i14 = i10;
        if ((i11 & 48) == 32) {
        }
        zC2 = z112 | z19 | interfaceC6988n.C(f26924a) | interfaceC6988n.O(str2) | interfaceC6988n.O(subtitle);
        objA3 = interfaceC6988n.A();
        if (zC2) {
            Object aVar16 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
            interfaceC6988n.t(aVar16);
            objA3 = aVar16;
        } else {
            Object aVar17 = new a(str, mediaEntity, nVar, i14, f26924a, str2, subtitle, null);
            interfaceC6988n.t(aVar17);
            objA3 = aVar17;
        }
        interfaceC6988n.J();
        V.f(id3, numValueOf2, (p) objA3, interfaceC6988n);
        interfaceC6988n.J();
    }
}
