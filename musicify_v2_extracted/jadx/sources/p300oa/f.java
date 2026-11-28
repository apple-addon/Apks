package p300oa;

import F3.m;
import K.U;
import Nj.G;
import Nj.S;
import Q.k;
import Rb.I;
import Rb.n;
import V0.C2558y;
import Vb.m0;
import Vb.x0;
import W.C2661u;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.Q;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<Unit> f67134a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$1$1", f = "RadioLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f67135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f67136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f67137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f67138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f67139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f67140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f67141g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ N8.d f67142h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, f fVar, MediaEntity mediaEntity2, int i10, String str2, boolean z10, N8.d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f67135a = str;
            this.f67136b = mediaEntity;
            this.f67137c = fVar;
            this.f67138d = mediaEntity2;
            this.f67139e = i10;
            this.f67140f = str2;
            this.f67141g = z10;
            this.f67142h = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f67135a, this.f67136b, this.f67137c, this.f67138d, this.f67139e, this.f67140f, this.f67141g, this.f67142h, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaEntity mediaEntity = this.f67136b;
            String id2 = mediaEntity.getId();
            MediaEntity mediaEntity2 = this.f67138d;
            this.f67137c.getClass();
            String strC = Zb.f.c(mediaEntity2);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            int i10 = this.f67139e;
            String str = this.f67140f;
            String str2 = this.f67135a;
            I.c(id2, i10, strC, contentType, kind, str, str2, str2, this.f67141g, null, this.f67142h, null, null, 6656);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$3$1", f = "RadioLockupFactory.kt", l = {BR.frequencyTxt}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ StationEvent f67144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity[] f67145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f f67146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Instant> f67147e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StationEvent stationEvent, MediaEntity[] mediaEntityArr, f fVar, InterfaceC7000t0<Instant> interfaceC7000t0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f67144b = stationEvent;
            this.f67145c = mediaEntityArr;
            this.f67146d = fVar;
            this.f67147e = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f67144b, this.f67145c, this.f67146d, this.f67147e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String endTime;
            Instant instant;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f67143a;
            if (i10 == 0) {
                r.b(obj);
                StationEvent stationEvent = this.f67144b;
                if (stationEvent == null) {
                    MediaEntity[] mediaEntityArr = this.f67145c;
                    if (mediaEntityArr != null && mediaEntityArr.length != 0) {
                        this.f67146d.f67134a.invoke();
                    }
                    return Unit.f62964a;
                }
                Attributes attributes = stationEvent.getAttributes();
                if (attributes == null || (endTime = attributes.getEndTime()) == null || (instant = Instant.parse(endTime)) == null) {
                    return Unit.f62964a;
                }
                long millis = Duration.between(Instant.now(), instant).toMillis();
                if (millis > 0) {
                    this.f67143a = 1;
                    if (S.b(millis, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.f67147e.setValue(Instant.now());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$4$1", f = "RadioLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f67148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f67149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f67150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f67151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f67152e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f67153f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f67154g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ N8.d f67155h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f67156j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, MediaEntity mediaEntity, f fVar, MediaEntity mediaEntity2, int i10, String str2, boolean z10, N8.d dVar, String str3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f67148a = str;
            this.f67149b = mediaEntity;
            this.f67150c = fVar;
            this.f67151d = mediaEntity2;
            this.f67152e = i10;
            this.f67153f = str2;
            this.f67154g = z10;
            this.f67155h = dVar;
            this.f67156j = str3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f67148a, this.f67149b, this.f67150c, this.f67151d, this.f67152e, this.f67153f, this.f67154g, this.f67155h, this.f67156j, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaEntity mediaEntity = this.f67149b;
            String id2 = mediaEntity.getId();
            MediaEntity mediaEntity2 = this.f67151d;
            this.f67150c.getClass();
            String strC = Zb.f.c(mediaEntity2);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String str = this.f67156j;
            int i10 = this.f67152e;
            String str2 = this.f67153f;
            String str3 = this.f67148a;
            I.c(id2, i10, strC, contentType, kind, str2, str3, str3, this.f67154g, null, this.f67155h, null, str, 2560);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$5$1", f = "RadioLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f67157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f67158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f67159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f67160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f67161e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f67162f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f67163g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ N8.d f67164h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, MediaEntity mediaEntity, f fVar, MediaEntity mediaEntity2, int i10, String str2, boolean z10, N8.d dVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f67157a = str;
            this.f67158b = mediaEntity;
            this.f67159c = fVar;
            this.f67160d = mediaEntity2;
            this.f67161e = i10;
            this.f67162f = str2;
            this.f67163g = z10;
            this.f67164h = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f67157a, this.f67158b, this.f67159c, this.f67160d, this.f67161e, this.f67162f, this.f67163g, this.f67164h, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaEntity mediaEntity = this.f67158b;
            String id2 = mediaEntity.getId();
            MediaEntity mediaEntity2 = this.f67160d;
            this.f67159c.getClass();
            String strC = Zb.f.c(mediaEntity2);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            int i10 = this.f67161e;
            String str = this.f67162f;
            String str2 = this.f67157a;
            I.c(id2, i10, strC, contentType, kind, str, str2, str2, this.f67163g, null, this.f67164h, null, null, 6656);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C f67165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p300oa.e f67166b;

        public e(C c10, p300oa.e eVar) {
            this.f67165a = c10;
            this.f67166b = eVar;
        }

        @Override // p506z0.Q
        public final void dispose() {
            this.f67165a.getLifecycle().d(this.f67166b);
        }
    }

    public f(p308oi.a<Unit> aVar) {
        this.f67134a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f8 A[PHI: r27
      0x01f8: PHI (r27v14 boolean) = (r27v5 boolean), (r27v16 boolean) binds: [B:103:0x01f6, B:101:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:105:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:108:0x020a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x0214  */
    /* JADX WARN: Code duplicated, block: B:115:0x0241  */
    /* JADX WARN: Code duplicated, block: B:117:0x0247 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:215:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:216:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:218:0x0402  */
    /* JADX WARN: Code duplicated, block: B:219:0x0409  */
    /* JADX WARN: Code duplicated, block: B:223:0x0413  */
    /* JADX WARN: Code duplicated, block: B:229:0x0423  */
    /* JADX WARN: Code duplicated, block: B:257:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:300:0x05e2 A[PHI: r3
      0x05e2: PHI (r3v11 oa.f) = (r3v9 oa.f), (r3v12 oa.f) binds: [B:299:0x05e0, B:295:0x05d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:304:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:307:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:310:0x0604 A[PHI: r5
      0x0604: PHI (r5v24 int) = (r5v22 int), (r5v25 int) binds: [B:309:0x0602, B:305:0x05fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:313:0x0623  */
    /* JADX WARN: Code duplicated, block: B:315:0x0627  */
    /* JADX WARN: Code duplicated, block: B:321:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:323:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:330:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:332:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:338:0x0712  */
    /* JADX WARN: Code duplicated, block: B:341:0x071b  */
    /* JADX WARN: Code duplicated, block: B:344:0x0721 A[PHI: r5
      0x0721: PHI (r5v34 int) = (r5v32 int), (r5v35 int) binds: [B:343:0x071f, B:339:0x0718] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:347:0x0740  */
    /* JADX WARN: Code duplicated, block: B:349:0x0744  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:54:0x0118  */
    /* JADX WARN: Code duplicated, block: B:57:0x012c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0175  */
    /* JADX WARN: Code duplicated, block: B:74:0x017b A[PHI: r27
      0x017b: PHI (r27v17 boolean) = (r27v1 boolean), (r27v19 boolean) binds: [B:73:0x0179, B:71:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:78:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x018f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Zb.f, Zb.g
    public final void a(O0.i modifier, final int i10, List<? extends MediaEntity> entities, W8.d gridType, boolean z10, String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        final List list;
        MediaEntity mediaEntity;
        final p069d1.a aVar;
        final String type;
        String artworkBGColor;
        C2558y c2558y;
        Attributes attributes;
        boolean z12;
        Object objA;
        C2558y c2558y2;
        Object obj;
        boolean zC;
        int i12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean zC2;
        Object objA2;
        boolean zO;
        int i13;
        boolean z16;
        boolean z17;
        boolean zO2;
        Object obj2;
        int i14;
        int i15;
        O0.i iVarD;
        String title;
        MediaEntity mediaEntity2;
        String subtitle;
        StationEvent stationEvent;
        boolean z18;
        boolean z19;
        Object objA3;
        int i16;
        StationEvent stationEvent2;
        Date startTime;
        Date endTime;
        String title2;
        String imageUrl;
        String str2;
        boolean zC3;
        Object objA4;
        Instant instant;
        Instant instant2;
        String endTime2;
        Object objA5;
        String startTime2;
        Object objA6;
        Relationship relationship;
        f fVar;
        boolean z20;
        int i17;
        boolean z21;
        boolean zO3;
        Object objA7;
        Attributes attributes2;
        int i18;
        boolean zO4;
        Object objA8;
        Map<String, EditorialVideo> editorialVideo;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity mediaEntity3;
        String editorialElementKind;
        final f fVar2 = this;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        l.g(modifier, "modifier");
        l.g(entities, "entities");
        l.g(gridType, "gridType");
        l.g(onClicked, "onClicked");
        l.g(onLongClicked, "onLongClicked");
        interfaceC6988n2.P(-1449020475);
        MediaEntity mediaEntity4 = entities.get(i10);
        Attributes attributes3 = mediaEntity4.getAttributes();
        final Integer numValueOf = (attributes3 == null || (editorialElementKind = attributes3.getEditorialElementKind()) == null) ? null : Integer.valueOf(Integer.parseInt(editorialElementKind));
        N8.d f26924a = ((N8.q) interfaceC6988n2.y(n.f17014i)).getF26924a();
        if ((numValueOf == null || numValueOf.intValue() != 489) && ((numValueOf == null || numValueOf.intValue() != 317) && (numValueOf == null || numValueOf.intValue() != 320))) {
            if (numValueOf == null || numValueOf.intValue() != 383) {
                list = entities;
            }
            mediaEntity = (MediaEntity) list.get(i10);
            aVar = (p069d1.a) interfaceC6988n2.y(C5675o0.l);
            type = mediaEntity.getType();
            artworkBGColor = mediaEntity.getArtworkBGColor();
            if (artworkBGColor != null) {
                c2558y = new C2558y(m.c(F.o(artworkBGColor)));
            } else {
                c2558y = null;
            }
            attributes = mediaEntity.getAttributes();
            if (attributes == null && (editorialVideo = attributes.getEditorialVideo()) != null && (!editorialVideo.isEmpty())) {
                z12 = true;
            } else {
                z12 = false;
            }
            O0.i.a aVar2 = O0.i.a.f14365a;
            interfaceC6988n2.P(-393127323);
            objA = interfaceC6988n2.A();
            c2558y2 = c2558y;
            obj = InterfaceC6988n.a.f86081a;
            if (objA == obj) {
                objA = H4.b.b(interfaceC6988n2);
            }
            k kVar = (k) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-393133662);
            zC = interfaceC6988n2.C(aVar) | ((((i11 & 29360128) ^ 12582912) <= 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608);
            i12 = (i11 & 112) ^ 48;
            z13 = z12;
            if (i12 > 32 || !interfaceC6988n2.e(i10)) {
                z14 = zC;
                if ((i11 & 48) != 32) {
                    z15 = false;
                }
                zC2 = z14 | z15 | interfaceC6988n2.C(list);
                objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == obj) {
                    objA2 = new p308oi.a() { // from class: oa.c
                        @Override // p308oi.a
                        public final Object invoke() {
                            aVar.a(0);
                            onLongClicked.invoke(Integer.valueOf(i10), list);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA2);
                }
                p308oi.a aVar3 = (p308oi.a) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-393140709);
                zO = interfaceC6988n2.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(list);
                i13 = (i11 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
                if (i13 > 536870912 || !interfaceC6988n2.O(fVar2)) {
                    z16 = zO;
                    if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                        z17 = false;
                    }
                    zO2 = z16 | z17 | interfaceC6988n2.O(numValueOf);
                    Object objA9 = interfaceC6988n2.A();
                    if (!zO2 || objA9 == obj) {
                        i14 = 317;
                        obj2 = new p308oi.a() { // from class: oa.d
                            @Override // p308oi.a
                            public final Object invoke() {
                                if (type != null) {
                                    Integer numValueOf2 = Integer.valueOf(i10);
                                    fVar2.getClass();
                                    Integer num = numValueOf;
                                    onClicked.invoke(numValueOf2, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                                }
                                return Unit.f62964a;
                            }
                        };
                        i15 = i10;
                        fVar2 = fVar2;
                        interfaceC6988n2.t(obj2);
                    } else {
                        obj2 = objA9;
                        i14 = 317;
                        i15 = i10;
                    }
                    interfaceC6988n2.J();
                    iVarD = U.d(aVar2, kVar, null, false, aVar3, (p308oi.a) obj2, BR.topBody);
                    title = mediaEntity.getTitle();
                    if ((numValueOf == 0 && numValueOf.intValue() == i14) || ((numValueOf != 0 && numValueOf.intValue() == 320) || (numValueOf != 0 && numValueOf.intValue() == 383))) {
                        interfaceC6988n2.P(698222035);
                        x0.a(modifier.d1(iVarD), null, null, null, null, null, mediaEntity.getImageUrl(), null, c2558y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC6988n, 0, 0, 523966);
                        interfaceC6988n2 = interfaceC6988n;
                        String id2 = mediaEntity4.getId();
                        Integer numValueOf2 = Integer.valueOf(i10);
                        interfaceC6988n2.P(-393109760);
                        boolean zC4 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(this)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity);
                        if (i12 > 32) {
                            i18 = i10;
                            if (!interfaceC6988n2.e(i18)) {
                            }
                            zO4 = zC4 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                            objA8 = interfaceC6988n2.A();
                            if (zO4 || objA8 == obj) {
                                a aVar4 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                                interfaceC6988n2.t(aVar4);
                                objA8 = aVar4;
                            }
                            interfaceC6988n2.J();
                            V.f(id2, numValueOf2, (p) objA8, interfaceC6988n2);
                            interfaceC6988n2.J();
                        } else {
                            i18 = i10;
                        }
                        z21 = (i11 & 48) == 32;
                        zO4 = zC4 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                        objA8 = interfaceC6988n2.A();
                        if (zO4) {
                            a aVar5 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                            interfaceC6988n2.t(aVar5);
                            objA8 = aVar5;
                        } else {
                            a aVar6 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                            interfaceC6988n2.t(aVar6);
                            objA8 = aVar6;
                        }
                        interfaceC6988n2.J();
                        V.f(id2, numValueOf2, (p) objA8, interfaceC6988n2);
                        interfaceC6988n2.J();
                    } else if (numValueOf != 0 && numValueOf.intValue() == 489) {
                        interfaceC6988n2.P(699313235);
                        interfaceC6988n2.P(-393085656);
                        Object objA10 = interfaceC6988n2.A();
                        if (objA10 == obj) {
                            objA10 = C4.f.h(Instant.now());
                            interfaceC6988n2.t(objA10);
                        }
                        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA10;
                        interfaceC6988n2.J();
                        Map<String, Relationship> relationships = mediaEntity.getRelationships();
                        MediaEntity[] entities3 = (relationships == null || (relationship = relationships.get(RadioStation.Relationship.EVENTS)) == null) ? null : relationship.getEntities();
                        if (entities3 != null) {
                            int length = entities3.length;
                            int i19 = 0;
                            while (true) {
                                if (i19 >= length) {
                                    title = title;
                                    mediaEntity2 = null;
                                } else {
                                    MediaEntity mediaEntity5 = entities3[i19];
                                    Attributes attributes4 = mediaEntity5.getAttributes();
                                    if (attributes4 == null || (startTime2 = attributes4.getStartTime()) == null) {
                                        instant = null;
                                    } else {
                                        try {
                                            objA6 = Instant.parse(startTime2);
                                        } catch (Throwable th2) {
                                            objA6 = r.a(th2);
                                        }
                                        if (objA6 instanceof ai.q.a) {
                                            objA6 = null;
                                        }
                                        instant = (Instant) objA6;
                                    }
                                    Attributes attributes5 = mediaEntity5.getAttributes();
                                    if (attributes5 == null || (endTime2 = attributes5.getEndTime()) == null) {
                                        instant2 = null;
                                    } else {
                                        try {
                                            objA5 = Instant.parse(endTime2);
                                        } catch (Throwable th3) {
                                            objA5 = r.a(th3);
                                        }
                                        if (objA5 instanceof ai.q.a) {
                                            objA5 = null;
                                        }
                                        instant2 = (Instant) objA5;
                                    }
                                    if (instant == null || instant2 == null || !(l.c((Instant) interfaceC7000t0.getValue(), instant) || (((Instant) interfaceC7000t0.getValue()).isAfter(instant) && ((Instant) interfaceC7000t0.getValue()).isBefore(instant2)))) {
                                        i19++;
                                        title = title;
                                    } else {
                                        mediaEntity2 = mediaEntity5;
                                    }
                                }
                            }
                        } else {
                            title = title;
                            mediaEntity2 = null;
                        }
                        StationEvent stationEvent3 = mediaEntity2 instanceof StationEvent ? (StationEvent) mediaEntity2 : null;
                        if (stationEvent3 == null || (subtitle = stationEvent3.getSubtitle()) == null) {
                            subtitle = mediaEntity4.getSubtitle();
                        }
                        String str3 = subtitle;
                        C c10 = (C) interfaceC6988n2.y(p333q3.c.f69365a);
                        interfaceC6988n2.P(-393060020);
                        boolean zC5 = interfaceC6988n2.C(c10);
                        Object objA11 = interfaceC6988n2.A();
                        if (zC5 || objA11 == obj) {
                            objA11 = new C2661u(c10, 4, interfaceC7000t0);
                            interfaceC6988n2.t(objA11);
                        }
                        interfaceC6988n2.J();
                        V.c(c10, (p308oi.l) objA11, interfaceC6988n2);
                        Date endTime3 = stationEvent3 != null ? stationEvent3.getEndTime() : null;
                        interfaceC6988n2.P(-393044112);
                        boolean zC6 = interfaceC6988n2.C(stationEvent3) | interfaceC6988n2.C(entities3);
                        if (i13 <= 536870912 || !interfaceC6988n2.O(fVar2)) {
                            stationEvent = stationEvent3;
                            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                                z18 = false;
                            }
                            z19 = z18 | zC6;
                            objA3 = interfaceC6988n2.A();
                            if (!z19 || objA3 == obj) {
                                i16 = 131072;
                                stationEvent2 = stationEvent;
                                b bVar = new b(stationEvent2, entities3, fVar2, interfaceC7000t0, null);
                                interfaceC6988n2.t(bVar);
                                objA3 = bVar;
                            } else {
                                stationEvent2 = stationEvent;
                                i16 = 131072;
                            }
                            interfaceC6988n2.J();
                            V.g(endTime3, (p) objA3, interfaceC6988n2);
                            String title3 = mediaEntity.getTitle();
                            if (stationEvent2 != null) {
                                startTime = stationEvent2.getStartTime();
                            } else {
                                startTime = null;
                            }
                            if (stationEvent2 != null) {
                                endTime = stationEvent2.getEndTime();
                            } else {
                                endTime = null;
                            }
                            if (stationEvent2 != null || (title2 = stationEvent2.getTitle()) == null) {
                                title2 = mediaEntity4.getTitle();
                            }
                            if (stationEvent2 != null || (imageUrl = stationEvent2.getHeroImageUrl()) == null) {
                                imageUrl = mediaEntity4.getImageUrl();
                            }
                            m0.a(iVarD, title3, startTime, endTime, title2, str3, imageUrl, c2558y2, null, interfaceC6988n, 0);
                            interfaceC6988n2 = interfaceC6988n;
                            String id3 = mediaEntity4.getId();
                            Integer numValueOf3 = Integer.valueOf(i15);
                            interfaceC6988n2.P(-393001710);
                            str2 = title;
                            zC3 = ((((i11 & 458752) ^ 196608) <= i16 && interfaceC6988n2.O(str)) || (i11 & 196608) == i16) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(fVar2)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity) | ((i12 <= 32 && interfaceC6988n2.e(i15)) || (i11 & 48) == 32) | interfaceC6988n2.O(str2) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a) | interfaceC6988n2.O(str3);
                            objA4 = interfaceC6988n2.A();
                            if (zC3 || objA4 == obj) {
                                c cVar = new c(str, mediaEntity4, fVar2, mediaEntity, i15, str2, z13, f26924a, str3, null);
                                interfaceC6988n2.t(cVar);
                                objA4 = cVar;
                            }
                            interfaceC6988n2.J();
                            V.f(id3, numValueOf3, (p) objA4, interfaceC6988n2);
                            interfaceC6988n2.J();
                        } else {
                            stationEvent = stationEvent3;
                        }
                        z18 = true;
                        z19 = z18 | zC6;
                        objA3 = interfaceC6988n2.A();
                        if (z19) {
                            i16 = 131072;
                            stationEvent2 = stationEvent;
                            b bVar2 = new b(stationEvent2, entities3, fVar2, interfaceC7000t0, null);
                            interfaceC6988n2.t(bVar2);
                            objA3 = bVar2;
                        } else {
                            i16 = 131072;
                            stationEvent2 = stationEvent;
                            b bVar3 = new b(stationEvent2, entities3, fVar2, interfaceC7000t0, null);
                            interfaceC6988n2.t(bVar3);
                            objA3 = bVar3;
                        }
                        interfaceC6988n2.J();
                        V.g(endTime3, (p) objA3, interfaceC6988n2);
                        String title4 = mediaEntity.getTitle();
                        if (stationEvent2 != null) {
                            startTime = stationEvent2.getStartTime();
                        } else {
                            startTime = null;
                        }
                        if (stationEvent2 != null) {
                            endTime = stationEvent2.getEndTime();
                        } else {
                            endTime = null;
                        }
                        if (stationEvent2 != null) {
                            title2 = mediaEntity4.getTitle();
                        } else {
                            title2 = mediaEntity4.getTitle();
                        }
                        if (stationEvent2 != null) {
                            imageUrl = mediaEntity4.getImageUrl();
                        } else {
                            imageUrl = mediaEntity4.getImageUrl();
                        }
                        m0.a(iVarD, title4, startTime, endTime, title2, str3, imageUrl, c2558y2, null, interfaceC6988n, 0);
                        interfaceC6988n2 = interfaceC6988n;
                        String id4 = mediaEntity4.getId();
                        Integer numValueOf4 = Integer.valueOf(i15);
                        interfaceC6988n2.P(-393001710);
                        str2 = title;
                        zC3 = ((((i11 & 458752) ^ 196608) <= i16 && interfaceC6988n2.O(str)) || (i11 & 196608) == i16) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(fVar2)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity) | ((i12 <= 32 && interfaceC6988n2.e(i15)) || (i11 & 48) == 32) | interfaceC6988n2.O(str2) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a) | interfaceC6988n2.O(str3);
                        objA4 = interfaceC6988n2.A();
                        if (zC3) {
                            c cVar2 = new c(str, mediaEntity4, fVar2, mediaEntity, i15, str2, z13, f26924a, str3, null);
                            interfaceC6988n2.t(cVar2);
                            objA4 = cVar2;
                        } else {
                            c cVar3 = new c(str, mediaEntity4, fVar2, mediaEntity, i15, str2, z13, f26924a, str3, null);
                            interfaceC6988n2.t(cVar3);
                            objA4 = cVar3;
                        }
                        interfaceC6988n2.J();
                        V.f(id4, numValueOf4, (p) objA4, interfaceC6988n2);
                        interfaceC6988n2.J();
                    } else {
                        interfaceC6988n2.P(702640279);
                        if (!l.c(type, Type.STATIONS.getType()) || z11) {
                            interfaceC6988n2.P(704123629);
                            super.a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n2, i11 & 2147483646);
                            interfaceC6988n2.J();
                        } else {
                            interfaceC6988n2.P(702701039);
                            String title5 = mediaEntity4.getTitle();
                            interfaceC6988n2.P(942479606);
                            String strB = g.b(mediaEntity4);
                            if (strB == null) {
                                interfaceC6988n2.P(-233105471);
                                strB = mediaEntity4.getSubtitle();
                                if (strB == null) {
                                    interfaceC6988n2.P(1922064422);
                                    RadioStation radioStation = mediaEntity4 instanceof RadioStation ? (RadioStation) mediaEntity4 : null;
                                    String streamingRadioSubType = (radioStation == null || (attributes2 = radioStation.getAttributes()) == null) ? null : attributes2.getStreamingRadioSubType();
                                    String strS = (streamingRadioSubType == null || streamingRadioSubType.length() == 0) ? O1.q.s(interfaceC6988n2, R.string.radio_station) : null;
                                    interfaceC6988n2.J();
                                    strB = strS;
                                }
                                interfaceC6988n2.J();
                            }
                            interfaceC6988n2.J();
                            x0.a(iVarD, null, null, title5, strB, null, mediaEntity4.getImageUrl(), null, c2558y2, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                            interfaceC6988n2 = interfaceC6988n;
                            String id5 = mediaEntity4.getId();
                            Integer numValueOf5 = Integer.valueOf(i10);
                            interfaceC6988n2.P(-392952136);
                            boolean zC7 = ((((i11 & 458752) ^ 196608) > 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(mediaEntity4);
                            if (i13 > 536870912) {
                                fVar = this;
                                if (interfaceC6988n2.O(fVar)) {
                                    z20 = true;
                                }
                                boolean zC8 = zC7 | z20 | interfaceC6988n2.C(mediaEntity);
                                if (i12 > 32) {
                                    i17 = i10;
                                    if (!interfaceC6988n2.e(i17)) {
                                    }
                                    zO3 = zC8 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                                    objA7 = interfaceC6988n2.A();
                                    if (zO3 || objA7 == obj) {
                                        d dVar = new d(str, mediaEntity4, fVar, mediaEntity, i17, title, z13, f26924a, null);
                                        interfaceC6988n2.t(dVar);
                                        objA7 = dVar;
                                    }
                                    interfaceC6988n2.J();
                                    V.f(id5, numValueOf5, (p) objA7, interfaceC6988n2);
                                    interfaceC6988n2.J();
                                } else {
                                    i17 = i10;
                                }
                                z21 = (i11 & 48) == 32;
                                zO3 = zC8 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                                objA7 = interfaceC6988n2.A();
                                if (zO3) {
                                    d dVar2 = new d(str, mediaEntity4, fVar, mediaEntity, i17, title, z13, f26924a, null);
                                    interfaceC6988n2.t(dVar2);
                                    objA7 = dVar2;
                                } else {
                                    d dVar3 = new d(str, mediaEntity4, fVar, mediaEntity, i17, title, z13, f26924a, null);
                                    interfaceC6988n2.t(dVar3);
                                    objA7 = dVar3;
                                }
                                interfaceC6988n2.J();
                                V.f(id5, numValueOf5, (p) objA7, interfaceC6988n2);
                                interfaceC6988n2.J();
                            } else {
                                fVar = this;
                            }
                            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            boolean zC9 = zC7 | z20 | interfaceC6988n2.C(mediaEntity);
                            if (i12 > 32) {
                                i17 = i10;
                                if (!interfaceC6988n2.e(i17)) {
                                }
                                zO3 = zC9 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                                objA7 = interfaceC6988n2.A();
                                if (zO3) {
                                    d dVar4 = new d(str, mediaEntity4, fVar, mediaEntity, i17, title, z13, f26924a, null);
                                    interfaceC6988n2.t(dVar4);
                                    objA7 = dVar4;
                                } else {
                                    d dVar5 = new d(str, mediaEntity4, fVar, mediaEntity, i17, title, z13, f26924a, null);
                                    interfaceC6988n2.t(dVar5);
                                    objA7 = dVar5;
                                }
                                interfaceC6988n2.J();
                                V.f(id5, numValueOf5, (p) objA7, interfaceC6988n2);
                                interfaceC6988n2.J();
                            } else {
                                i17 = i10;
                            }
                            if ((i11 & 48) == 32) {
                            }
                            zO3 = zC9 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                            objA7 = interfaceC6988n2.A();
                            if (zO3) {
                                d dVar6 = new d(str, mediaEntity4, fVar, mediaEntity, i17, title, z13, f26924a, null);
                                interfaceC6988n2.t(dVar6);
                                objA7 = dVar6;
                            } else {
                                d dVar7 = new d(str, mediaEntity4, fVar, mediaEntity, i17, title, z13, f26924a, null);
                                interfaceC6988n2.t(dVar7);
                                objA7 = dVar7;
                            }
                            interfaceC6988n2.J();
                            V.f(id5, numValueOf5, (p) objA7, interfaceC6988n2);
                            interfaceC6988n2.J();
                        }
                        interfaceC6988n2.J();
                    }
                    interfaceC6988n2.J();
                }
                z16 = zO;
                z17 = true;
                zO2 = z16 | z17 | interfaceC6988n2.O(numValueOf);
                Object objA12 = interfaceC6988n2.A();
                if (zO2) {
                    i14 = 317;
                    obj2 = new p308oi.a() { // from class: oa.d
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (type != null) {
                                Integer numValueOf6 = Integer.valueOf(i10);
                                fVar2.getClass();
                                Integer num = numValueOf;
                                onClicked.invoke(numValueOf6, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f62964a;
                        }
                    };
                    i15 = i10;
                    fVar2 = fVar2;
                    interfaceC6988n2.t(obj2);
                } else {
                    i14 = 317;
                    obj2 = new p308oi.a() { // from class: oa.d
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (type != null) {
                                Integer numValueOf6 = Integer.valueOf(i10);
                                fVar2.getClass();
                                Integer num = numValueOf;
                                onClicked.invoke(numValueOf6, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f62964a;
                        }
                    };
                    i15 = i10;
                    fVar2 = fVar2;
                    interfaceC6988n2.t(obj2);
                }
                interfaceC6988n2.J();
                iVarD = U.d(aVar2, kVar, null, false, aVar3, (p308oi.a) obj2, BR.topBody);
                title = mediaEntity.getTitle();
                if (numValueOf == 0) {
                    interfaceC6988n2.P(698222035);
                    x0.a(modifier.d1(iVarD), null, null, null, null, null, mediaEntity.getImageUrl(), null, c2558y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC6988n, 0, 0, 523966);
                    interfaceC6988n2 = interfaceC6988n;
                    String id6 = mediaEntity4.getId();
                    Integer numValueOf6 = Integer.valueOf(i10);
                    interfaceC6988n2.P(-393109760);
                    boolean zC10 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(this)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity);
                    if (i12 > 32) {
                        i18 = i10;
                        if (!interfaceC6988n2.e(i18)) {
                        }
                        zO4 = zC10 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                        objA8 = interfaceC6988n2.A();
                        if (zO4) {
                            a aVar7 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                            interfaceC6988n2.t(aVar7);
                            objA8 = aVar7;
                        } else {
                            a aVar8 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                            interfaceC6988n2.t(aVar8);
                            objA8 = aVar8;
                        }
                        interfaceC6988n2.J();
                        V.f(id6, numValueOf6, (p) objA8, interfaceC6988n2);
                        interfaceC6988n2.J();
                    } else {
                        i18 = i10;
                    }
                    if ((i11 & 48) == 32) {
                    }
                    zO4 = zC10 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                    objA8 = interfaceC6988n2.A();
                    if (zO4) {
                        a aVar9 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                        interfaceC6988n2.t(aVar9);
                        objA8 = aVar9;
                    } else {
                        a aVar10 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                        interfaceC6988n2.t(aVar10);
                        objA8 = aVar10;
                    }
                    interfaceC6988n2.J();
                    V.f(id6, numValueOf6, (p) objA8, interfaceC6988n2);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(698222035);
                    x0.a(modifier.d1(iVarD), null, null, null, null, null, mediaEntity.getImageUrl(), null, c2558y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC6988n, 0, 0, 523966);
                    interfaceC6988n2 = interfaceC6988n;
                    String id7 = mediaEntity4.getId();
                    Integer numValueOf7 = Integer.valueOf(i10);
                    interfaceC6988n2.P(-393109760);
                    boolean zC11 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(this)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity);
                    if (i12 > 32) {
                        i18 = i10;
                        if (!interfaceC6988n2.e(i18)) {
                        }
                        zO4 = zC11 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                        objA8 = interfaceC6988n2.A();
                        if (zO4) {
                            a aVar11 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                            interfaceC6988n2.t(aVar11);
                            objA8 = aVar11;
                        } else {
                            a aVar12 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                            interfaceC6988n2.t(aVar12);
                            objA8 = aVar12;
                        }
                        interfaceC6988n2.J();
                        V.f(id7, numValueOf7, (p) objA8, interfaceC6988n2);
                        interfaceC6988n2.J();
                    } else {
                        i18 = i10;
                    }
                    if ((i11 & 48) == 32) {
                    }
                    zO4 = zC11 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                    objA8 = interfaceC6988n2.A();
                    if (zO4) {
                        a aVar13 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                        interfaceC6988n2.t(aVar13);
                        objA8 = aVar13;
                    } else {
                        a aVar14 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                        interfaceC6988n2.t(aVar14);
                        objA8 = aVar14;
                    }
                    interfaceC6988n2.J();
                    V.f(id7, numValueOf7, (p) objA8, interfaceC6988n2);
                    interfaceC6988n2.J();
                }
                interfaceC6988n2.J();
            }
            z14 = zC;
            z15 = true;
            zC2 = z14 | z15 | interfaceC6988n2.C(list);
            objA2 = interfaceC6988n2.A();
            if (zC2) {
                objA2 = new p308oi.a() { // from class: oa.c
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), list);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            } else {
                objA2 = new p308oi.a() { // from class: oa.c
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), list);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            p308oi.a aVar15 = (p308oi.a) objA2;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-393140709);
            zO = interfaceC6988n2.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(list);
            i13 = (i11 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
            if (i13 > 536870912) {
                z16 = zO;
                if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                    z17 = true;
                } else {
                    z17 = false;
                }
            } else {
                z16 = zO;
                if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                    z17 = true;
                } else {
                    z17 = false;
                }
            }
            zO2 = z16 | z17 | interfaceC6988n2.O(numValueOf);
            Object objA13 = interfaceC6988n2.A();
            if (zO2) {
                i14 = 317;
                obj2 = new p308oi.a() { // from class: oa.d
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf8 = Integer.valueOf(i10);
                            fVar2.getClass();
                            Integer num = numValueOf;
                            onClicked.invoke(numValueOf8, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f62964a;
                    }
                };
                i15 = i10;
                fVar2 = fVar2;
                interfaceC6988n2.t(obj2);
            } else {
                i14 = 317;
                obj2 = new p308oi.a() { // from class: oa.d
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf8 = Integer.valueOf(i10);
                            fVar2.getClass();
                            Integer num = numValueOf;
                            onClicked.invoke(numValueOf8, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f62964a;
                    }
                };
                i15 = i10;
                fVar2 = fVar2;
                interfaceC6988n2.t(obj2);
            }
            interfaceC6988n2.J();
            iVarD = U.d(aVar2, kVar, null, false, aVar15, (p308oi.a) obj2, BR.topBody);
            title = mediaEntity.getTitle();
            if (numValueOf == 0) {
                interfaceC6988n2.P(698222035);
                x0.a(modifier.d1(iVarD), null, null, null, null, null, mediaEntity.getImageUrl(), null, c2558y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC6988n, 0, 0, 523966);
                interfaceC6988n2 = interfaceC6988n;
                String id8 = mediaEntity4.getId();
                Integer numValueOf8 = Integer.valueOf(i10);
                interfaceC6988n2.P(-393109760);
                boolean zC12 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(this)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity);
                if (i12 > 32) {
                    i18 = i10;
                    if (!interfaceC6988n2.e(i18)) {
                    }
                    zO4 = zC12 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                    objA8 = interfaceC6988n2.A();
                    if (zO4) {
                        a aVar16 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                        interfaceC6988n2.t(aVar16);
                        objA8 = aVar16;
                    } else {
                        a aVar17 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                        interfaceC6988n2.t(aVar17);
                        objA8 = aVar17;
                    }
                    interfaceC6988n2.J();
                    V.f(id8, numValueOf8, (p) objA8, interfaceC6988n2);
                    interfaceC6988n2.J();
                } else {
                    i18 = i10;
                }
                if ((i11 & 48) == 32) {
                }
                zO4 = zC12 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                objA8 = interfaceC6988n2.A();
                if (zO4) {
                    a aVar18 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                    interfaceC6988n2.t(aVar18);
                    objA8 = aVar18;
                } else {
                    a aVar19 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                    interfaceC6988n2.t(aVar19);
                    objA8 = aVar19;
                }
                interfaceC6988n2.J();
                V.f(id8, numValueOf8, (p) objA8, interfaceC6988n2);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(698222035);
                x0.a(modifier.d1(iVarD), null, null, null, null, null, mediaEntity.getImageUrl(), null, c2558y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC6988n, 0, 0, 523966);
                interfaceC6988n2 = interfaceC6988n;
                String id9 = mediaEntity4.getId();
                Integer numValueOf9 = Integer.valueOf(i10);
                interfaceC6988n2.P(-393109760);
                boolean zC13 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(this)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity);
                if (i12 > 32) {
                    i18 = i10;
                    if (!interfaceC6988n2.e(i18)) {
                    }
                    zO4 = zC13 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                    objA8 = interfaceC6988n2.A();
                    if (zO4) {
                        a aVar110 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                        interfaceC6988n2.t(aVar110);
                        objA8 = aVar110;
                    } else {
                        a aVar111 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                        interfaceC6988n2.t(aVar111);
                        objA8 = aVar111;
                    }
                    interfaceC6988n2.J();
                    V.f(id9, numValueOf9, (p) objA8, interfaceC6988n2);
                    interfaceC6988n2.J();
                } else {
                    i18 = i10;
                }
                if ((i11 & 48) == 32) {
                }
                zO4 = zC13 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                objA8 = interfaceC6988n2.A();
                if (zO4) {
                    a aVar112 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                    interfaceC6988n2.t(aVar112);
                    objA8 = aVar112;
                } else {
                    a aVar113 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                    interfaceC6988n2.t(aVar113);
                    objA8 = aVar113;
                }
                interfaceC6988n2.J();
                V.f(id9, numValueOf9, (p) objA8, interfaceC6988n2);
                interfaceC6988n2.J();
            }
            interfaceC6988n2.J();
        }
        List<? extends MediaEntity> list2 = entities;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity6 = (MediaEntity) it.next();
            Map<String, Relationship> relationships2 = mediaEntity6.getRelationships();
            Iterator it2 = it;
            if (relationships2 != null && (relationship2 = relationships2.get("contents")) != null && (entities2 = relationship2.getEntities()) != null && (mediaEntity3 = (MediaEntity) p042bi.n.S(entities2)) != null) {
                mediaEntity6 = mediaEntity3;
            }
            arrayList.add(mediaEntity6);
            it = it2;
        }
        list = arrayList;
        mediaEntity = (MediaEntity) list.get(i10);
        aVar = (p069d1.a) interfaceC6988n2.y(C5675o0.l);
        type = mediaEntity.getType();
        artworkBGColor = mediaEntity.getArtworkBGColor();
        if (artworkBGColor != null) {
            c2558y = new C2558y(m.c(F.o(artworkBGColor)));
        } else {
            c2558y = null;
        }
        attributes = mediaEntity.getAttributes();
        if (attributes == null) {
            z12 = false;
        } else {
            z12 = false;
        }
        O0.i.a aVar20 = O0.i.a.f14365a;
        interfaceC6988n2.P(-393127323);
        objA = interfaceC6988n2.A();
        c2558y2 = c2558y;
        obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = H4.b.b(interfaceC6988n2);
        }
        k kVar2 = (k) objA;
        interfaceC6988n2.J();
        interfaceC6988n2.P(-393133662);
        zC = interfaceC6988n2.C(aVar) | ((((i11 & 29360128) ^ 12582912) <= 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608);
        i12 = (i11 & 112) ^ 48;
        z13 = z12;
        if (i12 > 32) {
            z14 = zC;
            if ((i11 & 48) != 32) {
                z15 = true;
            } else {
                z15 = false;
            }
        } else {
            z14 = zC;
            if ((i11 & 48) != 32) {
                z15 = true;
            } else {
                z15 = false;
            }
        }
        zC2 = z14 | z15 | interfaceC6988n2.C(list);
        objA2 = interfaceC6988n2.A();
        if (zC2) {
            objA2 = new p308oi.a() { // from class: oa.c
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), list);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n2.t(objA2);
        } else {
            objA2 = new p308oi.a() { // from class: oa.c
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), list);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n2.t(objA2);
        }
        p308oi.a aVar114 = (p308oi.a) objA2;
        interfaceC6988n2.J();
        interfaceC6988n2.P(-393140709);
        zO = interfaceC6988n2.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(list);
        i13 = (i11 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
        if (i13 > 536870912) {
            z16 = zO;
            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
        } else {
            z16 = zO;
            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
        }
        zO2 = z16 | z17 | interfaceC6988n2.O(numValueOf);
        Object objA14 = interfaceC6988n2.A();
        if (zO2) {
            i14 = 317;
            obj2 = new p308oi.a() { // from class: oa.d
                @Override // p308oi.a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf10 = Integer.valueOf(i10);
                        fVar2.getClass();
                        Integer num = numValueOf;
                        onClicked.invoke(numValueOf10, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            i15 = i10;
            fVar2 = fVar2;
            interfaceC6988n2.t(obj2);
        } else {
            i14 = 317;
            obj2 = new p308oi.a() { // from class: oa.d
                @Override // p308oi.a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf10 = Integer.valueOf(i10);
                        fVar2.getClass();
                        Integer num = numValueOf;
                        onClicked.invoke(numValueOf10, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            i15 = i10;
            fVar2 = fVar2;
            interfaceC6988n2.t(obj2);
        }
        interfaceC6988n2.J();
        iVarD = U.d(aVar20, kVar2, null, false, aVar114, (p308oi.a) obj2, BR.topBody);
        title = mediaEntity.getTitle();
        if (numValueOf == 0) {
            interfaceC6988n2.P(698222035);
            x0.a(modifier.d1(iVarD), null, null, null, null, null, mediaEntity.getImageUrl(), null, c2558y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC6988n, 0, 0, 523966);
            interfaceC6988n2 = interfaceC6988n;
            String id10 = mediaEntity4.getId();
            Integer numValueOf10 = Integer.valueOf(i10);
            interfaceC6988n2.P(-393109760);
            boolean zC14 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(this)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity);
            if (i12 > 32) {
                i18 = i10;
                if (!interfaceC6988n2.e(i18)) {
                }
                zO4 = zC14 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                objA8 = interfaceC6988n2.A();
                if (zO4) {
                    a aVar115 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                    interfaceC6988n2.t(aVar115);
                    objA8 = aVar115;
                } else {
                    a aVar116 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                    interfaceC6988n2.t(aVar116);
                    objA8 = aVar116;
                }
                interfaceC6988n2.J();
                V.f(id10, numValueOf10, (p) objA8, interfaceC6988n2);
                interfaceC6988n2.J();
            } else {
                i18 = i10;
            }
            if ((i11 & 48) == 32) {
            }
            zO4 = zC14 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
            objA8 = interfaceC6988n2.A();
            if (zO4) {
                a aVar117 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                interfaceC6988n2.t(aVar117);
                objA8 = aVar117;
            } else {
                a aVar118 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                interfaceC6988n2.t(aVar118);
                objA8 = aVar118;
            }
            interfaceC6988n2.J();
            V.f(id10, numValueOf10, (p) objA8, interfaceC6988n2);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(698222035);
            x0.a(modifier.d1(iVarD), null, null, null, null, null, mediaEntity.getImageUrl(), null, c2558y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC6988n, 0, 0, 523966);
            interfaceC6988n2 = interfaceC6988n;
            String id11 = mediaEntity4.getId();
            Integer numValueOf11 = Integer.valueOf(i10);
            interfaceC6988n2.P(-393109760);
            boolean zC15 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(mediaEntity4) | ((i13 <= 536870912 && interfaceC6988n2.O(this)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity);
            if (i12 > 32) {
                i18 = i10;
                if (!interfaceC6988n2.e(i18)) {
                }
                zO4 = zC15 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
                objA8 = interfaceC6988n2.A();
                if (zO4) {
                    a aVar119 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                    interfaceC6988n2.t(aVar119);
                    objA8 = aVar119;
                } else {
                    a aVar1110 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                    interfaceC6988n2.t(aVar1110);
                    objA8 = aVar1110;
                }
                interfaceC6988n2.J();
                V.f(id11, numValueOf11, (p) objA8, interfaceC6988n2);
                interfaceC6988n2.J();
            } else {
                i18 = i10;
            }
            if ((i11 & 48) == 32) {
            }
            zO4 = zC15 | z21 | interfaceC6988n2.O(title) | interfaceC6988n2.c(z13) | interfaceC6988n2.C(f26924a);
            objA8 = interfaceC6988n2.A();
            if (zO4) {
                a aVar1111 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                interfaceC6988n2.t(aVar1111);
                objA8 = aVar1111;
            } else {
                a aVar1112 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f26924a, null);
                interfaceC6988n2.t(aVar1112);
                objA8 = aVar1112;
            }
            interfaceC6988n2.J();
            V.f(id11, numValueOf11, (p) objA8, interfaceC6988n2);
            interfaceC6988n2.J();
        }
        interfaceC6988n2.J();
    }
}
