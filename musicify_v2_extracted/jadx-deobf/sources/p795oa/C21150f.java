package p795oa;

import ai.C8540q;
import ai.C8541r;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10075n;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p112F3.C1255m;
import p155H4.C1894b;
import p212K.C2980U;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p438V0.C7017y;
import p449Vb.C7146m0;
import p449Vb.C7168x0;
import p457W.C7354u;
import p466W8.EnumC7427d;
import p529Zb.C8259f;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p824q3.C21845c;
import p984z0.C25555V;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: oa.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21150f extends C8259f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21222a<Unit> f68808a;

    /* JADX INFO: renamed from: oa.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$1$1", m24904f = "RadioLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f68809a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f68810b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21150f f68811c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaEntity f68812d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f68813e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f68814f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f68815g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C3932d f68816h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, C21150f c21150f, MediaEntity mediaEntity2, int i10, String str2, boolean z10, C3932d c3932d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f68809a = str;
            this.f68810b = mediaEntity;
            this.f68811c = c21150f;
            this.f68812d = mediaEntity2;
            this.f68813e = i10;
            this.f68814f = str2;
            this.f68815g = z10;
            this.f68816h = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f68809a, this.f68810b, this.f68811c, this.f68812d, this.f68813e, this.f68814f, this.f68815g, this.f68816h, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f68810b;
            String id2 = mediaEntity.getId();
            MediaEntity mediaEntity2 = this.f68812d;
            this.f68811c.getClass();
            String strM10804c = C8259f.m10804c(mediaEntity2);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            int i10 = this.f68813e;
            String str = this.f68814f;
            String str2 = this.f68809a;
            C5054I.m7347c(id2, i10, strM10804c, contentType, kind, str, str2, str2, this.f68815g, null, this.f68816h, null, null, 6656);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: oa.f$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$3$1", m24904f = "RadioLockupFactory.kt", m24905l = {C13449BR.frequencyTxt}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f68817a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ StationEvent f68818b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity[] f68819c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C21150f f68820d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0<Instant> f68821e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StationEvent stationEvent, MediaEntity[] mediaEntityArr, C21150f c21150f, InterfaceC25623t0<Instant> interfaceC25623t0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f68818b = stationEvent;
            this.f68819c = mediaEntityArr;
            this.f68820d = c21150f;
            this.f68821e = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f68818b, this.f68819c, this.f68820d, this.f68821e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String endTime;
            Instant instant;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f68817a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                StationEvent stationEvent = this.f68818b;
                if (stationEvent == null) {
                    MediaEntity[] mediaEntityArr = this.f68819c;
                    if (mediaEntityArr != null && mediaEntityArr.length != 0) {
                        this.f68820d.f68808a.invoke();
                    }
                    return Unit.f64582a;
                }
                Attributes attributes = stationEvent.getAttributes();
                if (attributes == null || (endTime = attributes.getEndTime()) == null || (instant = Instant.parse(endTime)) == null) {
                    return Unit.f64582a;
                }
                long millis = Duration.between(Instant.now(), instant).toMillis();
                if (millis > 0) {
                    this.f68817a = 1;
                    if (C4075S.m6178b(millis, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.f68821e.setValue(Instant.now());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: oa.f$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$4$1", m24904f = "RadioLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f68822a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f68823b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21150f f68824c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaEntity f68825d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f68826e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f68827f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f68828g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C3932d f68829h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f68830j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, MediaEntity mediaEntity, C21150f c21150f, MediaEntity mediaEntity2, int i10, String str2, boolean z10, C3932d c3932d, String str3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f68822a = str;
            this.f68823b = mediaEntity;
            this.f68824c = c21150f;
            this.f68825d = mediaEntity2;
            this.f68826e = i10;
            this.f68827f = str2;
            this.f68828g = z10;
            this.f68829h = c3932d;
            this.f68830j = str3;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f68822a, this.f68823b, this.f68824c, this.f68825d, this.f68826e, this.f68827f, this.f68828g, this.f68829h, this.f68830j, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f68823b;
            String id2 = mediaEntity.getId();
            MediaEntity mediaEntity2 = this.f68825d;
            this.f68824c.getClass();
            String strM10804c = C8259f.m10804c(mediaEntity2);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String str = this.f68830j;
            int i10 = this.f68826e;
            String str2 = this.f68827f;
            String str3 = this.f68822a;
            C5054I.m7347c(id2, i10, strM10804c, contentType, kind, str2, str3, str3, this.f68828g, null, this.f68829h, null, str, 2560);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: oa.f$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$5$1", m24904f = "RadioLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f68831a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f68832b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C21150f f68833c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaEntity f68834d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f68835e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f68836f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f68837g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C3932d f68838h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, MediaEntity mediaEntity, C21150f c21150f, MediaEntity mediaEntity2, int i10, String str2, boolean z10, C3932d c3932d, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f68831a = str;
            this.f68832b = mediaEntity;
            this.f68833c = c21150f;
            this.f68834d = mediaEntity2;
            this.f68835e = i10;
            this.f68836f = str2;
            this.f68837g = z10;
            this.f68838h = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f68831a, this.f68832b, this.f68833c, this.f68834d, this.f68835e, this.f68836f, this.f68837g, this.f68838h, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f68832b;
            String id2 = mediaEntity.getId();
            MediaEntity mediaEntity2 = this.f68834d;
            this.f68833c.getClass();
            String strM10804c = C8259f.m10804c(mediaEntity2);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            int i10 = this.f68835e;
            String str = this.f68836f;
            String str2 = this.f68831a;
            C5054I.m7347c(id2, i10, strM10804c, contentType, kind, str, str2, str2, this.f68837g, null, this.f68838h, null, null, 6656);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: oa.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC25546Q {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9131C f68839a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C21149e f68840b;

        public e(InterfaceC9131C interfaceC9131C, C21149e c21149e) {
            this.f68839a = interfaceC9131C;
            this.f68840b = c21149e;
        }

        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
            this.f68839a.getLifecycle().mo12772d(this.f68840b);
        }
    }

    public C21150f(InterfaceC21222a<Unit> interfaceC21222a) {
        this.f68808a = interfaceC21222a;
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
    @Override // p529Zb.C8259f, p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, final int i10, List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        final List list;
        MediaEntity mediaEntity;
        final InterfaceC18030a interfaceC18030a;
        final String type;
        String artworkBGColor;
        C7017y c7017y;
        Attributes attributes;
        boolean z12;
        Object objMo31795A;
        C7017y c7017y2;
        Object obj;
        boolean zMo31797C;
        int i12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean zMo31797C2;
        Object objMo31795A2;
        boolean zMo31809O;
        int i13;
        boolean z16;
        boolean z17;
        boolean zMo31809O2;
        Object obj2;
        int i14;
        int i15;
        InterfaceC4280i interfaceC4280iM4802d;
        String title;
        MediaEntity mediaEntity2;
        String subtitle;
        StationEvent stationEvent;
        boolean z18;
        boolean z19;
        Object objMo31795A3;
        int i16;
        StationEvent stationEvent2;
        Date startTime;
        Date endTime;
        String title2;
        String imageUrl;
        String str2;
        boolean zMo31797C3;
        Object objMo31795A4;
        Instant instant;
        Instant instant2;
        String endTime2;
        Object objM11033a;
        String startTime2;
        Object objM11033a2;
        Relationship relationship;
        C21150f c21150f;
        boolean z20;
        int i17;
        boolean z21;
        boolean zMo31809O3;
        Object objMo31795A5;
        Attributes attributes2;
        int i18;
        boolean zMo31809O4;
        Object objMo31795A6;
        Map<String, EditorialVideo> editorialVideo;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity mediaEntity3;
        String editorialElementKind;
        final C21150f c21150f2 = this;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n2.mo31810P(-1449020475);
        MediaEntity mediaEntity4 = entities.get(i10);
        Attributes attributes3 = mediaEntity4.getAttributes();
        final Integer numValueOf = (attributes3 == null || (editorialElementKind = attributes3.getEditorialElementKind()) == null) ? null : Integer.valueOf(Integer.parseInt(editorialElementKind));
        C3932d f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
        if ((numValueOf == null || numValueOf.intValue() != 489) && ((numValueOf == null || numValueOf.intValue() != 317) && (numValueOf == null || numValueOf.intValue() != 320))) {
            if (numValueOf == null || numValueOf.intValue() != 383) {
                list = entities;
            }
            mediaEntity = (MediaEntity) list.get(i10);
            interfaceC18030a = (InterfaceC18030a) interfaceC25604n2.mo31835y(C21471o0.f69655l);
            type = mediaEntity.getType();
            artworkBGColor = mediaEntity.getArtworkBGColor();
            if (artworkBGColor != null) {
                c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
            } else {
                c7017y = null;
            }
            attributes = mediaEntity.getAttributes();
            if (attributes == null && (editorialVideo = attributes.getEditorialVideo()) != null && (!editorialVideo.isEmpty())) {
                z12 = true;
            } else {
                z12 = false;
            }
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(-393127323);
            objMo31795A = interfaceC25604n2.mo31795A();
            c7017y2 = c7017y;
            obj = InterfaceC25604n.a.f87992a;
            if (objMo31795A == obj) {
                objMo31795A = C1894b.m3197b(interfaceC25604n2);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-393133662);
            zMo31797C = interfaceC25604n2.mo31797C(interfaceC18030a) | ((((i11 & 29360128) ^ 12582912) <= 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608);
            i12 = (i11 & 112) ^ 48;
            z13 = z12;
            if (i12 > 32 || !interfaceC25604n2.mo31815e(i10)) {
                z14 = zMo31797C;
                if ((i11 & 48) != 32) {
                    z15 = false;
                }
                zMo31797C2 = z14 | z15 | interfaceC25604n2.mo31797C(list);
                objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == obj) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: oa.c
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC18030a.mo24018a(0);
                            onLongClicked.invoke(Integer.valueOf(i10), list);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-393140709);
                zMo31809O = interfaceC25604n2.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(list);
                i13 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
                if (i13 > 536870912 || !interfaceC25604n2.mo31809O(c21150f2)) {
                    z16 = zMo31809O;
                    if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                        z17 = false;
                    }
                    zMo31809O2 = z16 | z17 | interfaceC25604n2.mo31809O(numValueOf);
                    Object objMo31795A7 = interfaceC25604n2.mo31795A();
                    if (!zMo31809O2 || objMo31795A7 == obj) {
                        i14 = 317;
                        obj2 = new InterfaceC21222a() { // from class: oa.d
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                if (type != null) {
                                    Integer numValueOf2 = Integer.valueOf(i10);
                                    c21150f2.getClass();
                                    Integer num = numValueOf;
                                    onClicked.invoke(numValueOf2, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                                }
                                return Unit.f64582a;
                            }
                        };
                        i15 = i10;
                        c21150f2 = c21150f2;
                        interfaceC25604n2.mo31830t(obj2);
                    } else {
                        obj2 = objMo31795A7;
                        i14 = 317;
                        i15 = i10;
                    }
                    interfaceC25604n2.mo31804J();
                    interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj2, C13449BR.topBody);
                    title = mediaEntity.getTitle();
                    if ((numValueOf == 0 && numValueOf.intValue() == i14) || ((numValueOf != 0 && numValueOf.intValue() == 320) || (numValueOf != 0 && numValueOf.intValue() == 383))) {
                        interfaceC25604n2.mo31810P(698222035);
                        C7168x0.m9642a(modifier.mo6436d1(interfaceC4280iM4802d), null, null, null, null, null, mediaEntity.getImageUrl(), null, c7017y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC25604n, 0, 0, 523966);
                        interfaceC25604n2 = interfaceC25604n;
                        String id2 = mediaEntity4.getId();
                        Integer numValueOf2 = Integer.valueOf(i10);
                        interfaceC25604n2.mo31810P(-393109760);
                        boolean zMo31797C4 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity);
                        if (i12 > 32) {
                            i18 = i10;
                            if (!interfaceC25604n2.mo31815e(i18)) {
                            }
                            zMo31809O4 = zMo31797C4 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                            objMo31795A6 = interfaceC25604n2.mo31795A();
                            if (zMo31809O4 || objMo31795A6 == obj) {
                                a aVar2 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                                interfaceC25604n2.mo31830t(aVar2);
                                objMo31795A6 = aVar2;
                            }
                            interfaceC25604n2.mo31804J();
                            C25555V.m31753f(id2, numValueOf2, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                            interfaceC25604n2.mo31804J();
                        } else {
                            i18 = i10;
                        }
                        z21 = (i11 & 48) == 32;
                        zMo31809O4 = zMo31797C4 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A6 = interfaceC25604n2.mo31795A();
                        if (zMo31809O4) {
                            a aVar3 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar3);
                            objMo31795A6 = aVar3;
                        } else {
                            a aVar4 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar4);
                            objMo31795A6 = aVar4;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id2, numValueOf2, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                    } else if (numValueOf != 0 && numValueOf.intValue() == 489) {
                        interfaceC25604n2.mo31810P(699313235);
                        interfaceC25604n2.mo31810P(-393085656);
                        Object objMo31795A8 = interfaceC25604n2.mo31795A();
                        if (objMo31795A8 == obj) {
                            objMo31795A8 = C0558f.m1093h(Instant.now());
                            interfaceC25604n2.mo31830t(objMo31795A8);
                        }
                        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A8;
                        interfaceC25604n2.mo31804J();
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
                                            objM11033a2 = Instant.parse(startTime2);
                                        } catch (Throwable th2) {
                                            objM11033a2 = C8541r.m11033a(th2);
                                        }
                                        if (objM11033a2 instanceof C8540q.a) {
                                            objM11033a2 = null;
                                        }
                                        instant = (Instant) objM11033a2;
                                    }
                                    Attributes attributes5 = mediaEntity5.getAttributes();
                                    if (attributes5 == null || (endTime2 = attributes5.getEndTime()) == null) {
                                        instant2 = null;
                                    } else {
                                        try {
                                            objM11033a = Instant.parse(endTime2);
                                        } catch (Throwable th3) {
                                            objM11033a = C8541r.m11033a(th3);
                                        }
                                        if (objM11033a instanceof C8540q.a) {
                                            objM11033a = null;
                                        }
                                        instant2 = (Instant) objM11033a;
                                    }
                                    if (instant == null || instant2 == null || !(C19981l.m26521c((Instant) interfaceC25623t0.getValue(), instant) || (((Instant) interfaceC25623t0.getValue()).isAfter(instant) && ((Instant) interfaceC25623t0.getValue()).isBefore(instant2)))) {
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
                        InterfaceC9131C interfaceC9131C = (InterfaceC9131C) interfaceC25604n2.mo31835y(C21845c.f71070a);
                        interfaceC25604n2.mo31810P(-393060020);
                        boolean zMo31797C5 = interfaceC25604n2.mo31797C(interfaceC9131C);
                        Object objMo31795A9 = interfaceC25604n2.mo31795A();
                        if (zMo31797C5 || objMo31795A9 == obj) {
                            objMo31795A9 = new C7354u(interfaceC9131C, 4, interfaceC25623t0);
                            interfaceC25604n2.mo31830t(objMo31795A9);
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31750c(interfaceC9131C, (InterfaceC21233l) objMo31795A9, interfaceC25604n2);
                        Date endTime3 = stationEvent3 != null ? stationEvent3.getEndTime() : null;
                        interfaceC25604n2.mo31810P(-393044112);
                        boolean zMo31797C6 = interfaceC25604n2.mo31797C(stationEvent3) | interfaceC25604n2.mo31797C(entities3);
                        if (i13 <= 536870912 || !interfaceC25604n2.mo31809O(c21150f2)) {
                            stationEvent = stationEvent3;
                            if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                                z18 = false;
                            }
                            z19 = z18 | zMo31797C6;
                            objMo31795A3 = interfaceC25604n2.mo31795A();
                            if (!z19 || objMo31795A3 == obj) {
                                i16 = 131072;
                                stationEvent2 = stationEvent;
                                b bVar = new b(stationEvent2, entities3, c21150f2, interfaceC25623t0, null);
                                interfaceC25604n2.mo31830t(bVar);
                                objMo31795A3 = bVar;
                            } else {
                                stationEvent2 = stationEvent;
                                i16 = 131072;
                            }
                            interfaceC25604n2.mo31804J();
                            C25555V.m31754g(endTime3, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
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
                            C7146m0.m9634a(interfaceC4280iM4802d, title3, startTime, endTime, title2, str3, imageUrl, c7017y2, null, interfaceC25604n, 0);
                            interfaceC25604n2 = interfaceC25604n;
                            String id3 = mediaEntity4.getId();
                            Integer numValueOf3 = Integer.valueOf(i15);
                            interfaceC25604n2.mo31810P(-393001710);
                            str2 = title;
                            zMo31797C3 = ((((i11 & 458752) ^ 196608) <= i16 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == i16) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(c21150f2)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i15)) || (i11 & 48) == 32) | interfaceC25604n2.mo31809O(str2) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a) | interfaceC25604n2.mo31809O(str3);
                            objMo31795A4 = interfaceC25604n2.mo31795A();
                            if (zMo31797C3 || objMo31795A4 == obj) {
                                c cVar = new c(str, mediaEntity4, c21150f2, mediaEntity, i15, str2, z13, f27290a, str3, null);
                                interfaceC25604n2.mo31830t(cVar);
                                objMo31795A4 = cVar;
                            }
                            interfaceC25604n2.mo31804J();
                            C25555V.m31753f(id3, numValueOf3, (InterfaceC21237p) objMo31795A4, interfaceC25604n2);
                            interfaceC25604n2.mo31804J();
                        } else {
                            stationEvent = stationEvent3;
                        }
                        z18 = true;
                        z19 = z18 | zMo31797C6;
                        objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (z19) {
                            i16 = 131072;
                            stationEvent2 = stationEvent;
                            b bVar2 = new b(stationEvent2, entities3, c21150f2, interfaceC25623t0, null);
                            interfaceC25604n2.mo31830t(bVar2);
                            objMo31795A3 = bVar2;
                        } else {
                            i16 = 131072;
                            stationEvent2 = stationEvent;
                            b bVar3 = new b(stationEvent2, entities3, c21150f2, interfaceC25623t0, null);
                            interfaceC25604n2.mo31830t(bVar3);
                            objMo31795A3 = bVar3;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31754g(endTime3, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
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
                        C7146m0.m9634a(interfaceC4280iM4802d, title4, startTime, endTime, title2, str3, imageUrl, c7017y2, null, interfaceC25604n, 0);
                        interfaceC25604n2 = interfaceC25604n;
                        String id4 = mediaEntity4.getId();
                        Integer numValueOf4 = Integer.valueOf(i15);
                        interfaceC25604n2.mo31810P(-393001710);
                        str2 = title;
                        zMo31797C3 = ((((i11 & 458752) ^ 196608) <= i16 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == i16) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(c21150f2)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i15)) || (i11 & 48) == 32) | interfaceC25604n2.mo31809O(str2) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a) | interfaceC25604n2.mo31809O(str3);
                        objMo31795A4 = interfaceC25604n2.mo31795A();
                        if (zMo31797C3) {
                            c cVar2 = new c(str, mediaEntity4, c21150f2, mediaEntity, i15, str2, z13, f27290a, str3, null);
                            interfaceC25604n2.mo31830t(cVar2);
                            objMo31795A4 = cVar2;
                        } else {
                            c cVar3 = new c(str, mediaEntity4, c21150f2, mediaEntity, i15, str2, z13, f27290a, str3, null);
                            interfaceC25604n2.mo31830t(cVar3);
                            objMo31795A4 = cVar3;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id4, numValueOf4, (InterfaceC21237p) objMo31795A4, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                    } else {
                        interfaceC25604n2.mo31810P(702640279);
                        if (!C19981l.m26521c(type, Type.STATIONS.getType()) || z11) {
                            interfaceC25604n2.mo31810P(704123629);
                            super.mo6746a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n2, i11 & 2147483646);
                            interfaceC25604n2.mo31804J();
                        } else {
                            interfaceC25604n2.mo31810P(702701039);
                            String title5 = mediaEntity4.getTitle();
                            interfaceC25604n2.mo31810P(942479606);
                            String strM27858b = C21151g.m27858b(mediaEntity4);
                            if (strM27858b == null) {
                                interfaceC25604n2.mo31810P(-233105471);
                                strM27858b = mediaEntity4.getSubtitle();
                                if (strM27858b == null) {
                                    interfaceC25604n2.mo31810P(1922064422);
                                    RadioStation radioStation = mediaEntity4 instanceof RadioStation ? (RadioStation) mediaEntity4 : null;
                                    String streamingRadioSubType = (radioStation == null || (attributes2 = radioStation.getAttributes()) == null) ? null : attributes2.getStreamingRadioSubType();
                                    String strM6520s = (streamingRadioSubType == null || streamingRadioSubType.length() == 0) ? C4303q.m6520s(interfaceC25604n2, R.string.radio_station) : null;
                                    interfaceC25604n2.mo31804J();
                                    strM27858b = strM6520s;
                                }
                                interfaceC25604n2.mo31804J();
                            }
                            interfaceC25604n2.mo31804J();
                            C7168x0.m9642a(interfaceC4280iM4802d, null, null, title5, strM27858b, null, mediaEntity4.getImageUrl(), null, c7017y2, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                            interfaceC25604n2 = interfaceC25604n;
                            String id5 = mediaEntity4.getId();
                            Integer numValueOf5 = Integer.valueOf(i10);
                            interfaceC25604n2.mo31810P(-392952136);
                            boolean zMo31797C7 = ((((i11 & 458752) ^ 196608) > 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(mediaEntity4);
                            if (i13 > 536870912) {
                                c21150f = this;
                                if (interfaceC25604n2.mo31809O(c21150f)) {
                                    z20 = true;
                                }
                                boolean zMo31797C8 = zMo31797C7 | z20 | interfaceC25604n2.mo31797C(mediaEntity);
                                if (i12 > 32) {
                                    i17 = i10;
                                    if (!interfaceC25604n2.mo31815e(i17)) {
                                    }
                                    zMo31809O3 = zMo31797C8 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                                    objMo31795A5 = interfaceC25604n2.mo31795A();
                                    if (zMo31809O3 || objMo31795A5 == obj) {
                                        d dVar = new d(str, mediaEntity4, c21150f, mediaEntity, i17, title, z13, f27290a, null);
                                        interfaceC25604n2.mo31830t(dVar);
                                        objMo31795A5 = dVar;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C25555V.m31753f(id5, numValueOf5, (InterfaceC21237p) objMo31795A5, interfaceC25604n2);
                                    interfaceC25604n2.mo31804J();
                                } else {
                                    i17 = i10;
                                }
                                z21 = (i11 & 48) == 32;
                                zMo31809O3 = zMo31797C8 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                                objMo31795A5 = interfaceC25604n2.mo31795A();
                                if (zMo31809O3) {
                                    d dVar2 = new d(str, mediaEntity4, c21150f, mediaEntity, i17, title, z13, f27290a, null);
                                    interfaceC25604n2.mo31830t(dVar2);
                                    objMo31795A5 = dVar2;
                                } else {
                                    d dVar3 = new d(str, mediaEntity4, c21150f, mediaEntity, i17, title, z13, f27290a, null);
                                    interfaceC25604n2.mo31830t(dVar3);
                                    objMo31795A5 = dVar3;
                                }
                                interfaceC25604n2.mo31804J();
                                C25555V.m31753f(id5, numValueOf5, (InterfaceC21237p) objMo31795A5, interfaceC25604n2);
                                interfaceC25604n2.mo31804J();
                            } else {
                                c21150f = this;
                            }
                            if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            boolean zMo31797C9 = zMo31797C7 | z20 | interfaceC25604n2.mo31797C(mediaEntity);
                            if (i12 > 32) {
                                i17 = i10;
                                if (!interfaceC25604n2.mo31815e(i17)) {
                                }
                                zMo31809O3 = zMo31797C9 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                                objMo31795A5 = interfaceC25604n2.mo31795A();
                                if (zMo31809O3) {
                                    d dVar4 = new d(str, mediaEntity4, c21150f, mediaEntity, i17, title, z13, f27290a, null);
                                    interfaceC25604n2.mo31830t(dVar4);
                                    objMo31795A5 = dVar4;
                                } else {
                                    d dVar5 = new d(str, mediaEntity4, c21150f, mediaEntity, i17, title, z13, f27290a, null);
                                    interfaceC25604n2.mo31830t(dVar5);
                                    objMo31795A5 = dVar5;
                                }
                                interfaceC25604n2.mo31804J();
                                C25555V.m31753f(id5, numValueOf5, (InterfaceC21237p) objMo31795A5, interfaceC25604n2);
                                interfaceC25604n2.mo31804J();
                            } else {
                                i17 = i10;
                            }
                            if ((i11 & 48) == 32) {
                            }
                            zMo31809O3 = zMo31797C9 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                            objMo31795A5 = interfaceC25604n2.mo31795A();
                            if (zMo31809O3) {
                                d dVar6 = new d(str, mediaEntity4, c21150f, mediaEntity, i17, title, z13, f27290a, null);
                                interfaceC25604n2.mo31830t(dVar6);
                                objMo31795A5 = dVar6;
                            } else {
                                d dVar7 = new d(str, mediaEntity4, c21150f, mediaEntity, i17, title, z13, f27290a, null);
                                interfaceC25604n2.mo31830t(dVar7);
                                objMo31795A5 = dVar7;
                            }
                            interfaceC25604n2.mo31804J();
                            C25555V.m31753f(id5, numValueOf5, (InterfaceC21237p) objMo31795A5, interfaceC25604n2);
                            interfaceC25604n2.mo31804J();
                        }
                        interfaceC25604n2.mo31804J();
                    }
                    interfaceC25604n2.mo31804J();
                }
                z16 = zMo31809O;
                z17 = true;
                zMo31809O2 = z16 | z17 | interfaceC25604n2.mo31809O(numValueOf);
                Object objMo31795A10 = interfaceC25604n2.mo31795A();
                if (zMo31809O2) {
                    i14 = 317;
                    obj2 = new InterfaceC21222a() { // from class: oa.d
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            if (type != null) {
                                Integer numValueOf6 = Integer.valueOf(i10);
                                c21150f2.getClass();
                                Integer num = numValueOf;
                                onClicked.invoke(numValueOf6, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f64582a;
                        }
                    };
                    i15 = i10;
                    c21150f2 = c21150f2;
                    interfaceC25604n2.mo31830t(obj2);
                } else {
                    i14 = 317;
                    obj2 = new InterfaceC21222a() { // from class: oa.d
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            if (type != null) {
                                Integer numValueOf6 = Integer.valueOf(i10);
                                c21150f2.getClass();
                                Integer num = numValueOf;
                                onClicked.invoke(numValueOf6, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f64582a;
                        }
                    };
                    i15 = i10;
                    c21150f2 = c21150f2;
                    interfaceC25604n2.mo31830t(obj2);
                }
                interfaceC25604n2.mo31804J();
                interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj2, C13449BR.topBody);
                title = mediaEntity.getTitle();
                if (numValueOf == 0) {
                    interfaceC25604n2.mo31810P(698222035);
                    C7168x0.m9642a(modifier.mo6436d1(interfaceC4280iM4802d), null, null, null, null, null, mediaEntity.getImageUrl(), null, c7017y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC25604n, 0, 0, 523966);
                    interfaceC25604n2 = interfaceC25604n;
                    String id6 = mediaEntity4.getId();
                    Integer numValueOf6 = Integer.valueOf(i10);
                    interfaceC25604n2.mo31810P(-393109760);
                    boolean zMo31797C10 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity);
                    if (i12 > 32) {
                        i18 = i10;
                        if (!interfaceC25604n2.mo31815e(i18)) {
                        }
                        zMo31809O4 = zMo31797C10 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A6 = interfaceC25604n2.mo31795A();
                        if (zMo31809O4) {
                            a aVar5 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar5);
                            objMo31795A6 = aVar5;
                        } else {
                            a aVar6 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar6);
                            objMo31795A6 = aVar6;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id6, numValueOf6, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                    } else {
                        i18 = i10;
                    }
                    if ((i11 & 48) == 32) {
                    }
                    zMo31809O4 = zMo31797C10 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A6 = interfaceC25604n2.mo31795A();
                    if (zMo31809O4) {
                        a aVar7 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar7);
                        objMo31795A6 = aVar7;
                    } else {
                        a aVar8 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar8);
                        objMo31795A6 = aVar8;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id6, numValueOf6, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(698222035);
                    C7168x0.m9642a(modifier.mo6436d1(interfaceC4280iM4802d), null, null, null, null, null, mediaEntity.getImageUrl(), null, c7017y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC25604n, 0, 0, 523966);
                    interfaceC25604n2 = interfaceC25604n;
                    String id7 = mediaEntity4.getId();
                    Integer numValueOf7 = Integer.valueOf(i10);
                    interfaceC25604n2.mo31810P(-393109760);
                    boolean zMo31797C11 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity);
                    if (i12 > 32) {
                        i18 = i10;
                        if (!interfaceC25604n2.mo31815e(i18)) {
                        }
                        zMo31809O4 = zMo31797C11 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A6 = interfaceC25604n2.mo31795A();
                        if (zMo31809O4) {
                            a aVar9 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar9);
                            objMo31795A6 = aVar9;
                        } else {
                            a aVar10 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar10);
                            objMo31795A6 = aVar10;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id7, numValueOf7, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                    } else {
                        i18 = i10;
                    }
                    if ((i11 & 48) == 32) {
                    }
                    zMo31809O4 = zMo31797C11 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A6 = interfaceC25604n2.mo31795A();
                    if (zMo31809O4) {
                        a aVar11 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar11);
                        objMo31795A6 = aVar11;
                    } else {
                        a aVar12 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar12);
                        objMo31795A6 = aVar12;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id7, numValueOf7, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                }
                interfaceC25604n2.mo31804J();
            }
            z14 = zMo31797C;
            z15 = true;
            zMo31797C2 = z14 | z15 | interfaceC25604n2.mo31797C(list);
            objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C2) {
                objMo31795A2 = new InterfaceC21222a() { // from class: oa.c
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), list);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new InterfaceC21222a() { // from class: oa.c
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), list);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-393140709);
            zMo31809O = interfaceC25604n2.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(list);
            i13 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
            if (i13 > 536870912) {
                z16 = zMo31809O;
                if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                    z17 = true;
                } else {
                    z17 = false;
                }
            } else {
                z16 = zMo31809O;
                if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                    z17 = true;
                } else {
                    z17 = false;
                }
            }
            zMo31809O2 = z16 | z17 | interfaceC25604n2.mo31809O(numValueOf);
            Object objMo31795A11 = interfaceC25604n2.mo31795A();
            if (zMo31809O2) {
                i14 = 317;
                obj2 = new InterfaceC21222a() { // from class: oa.d
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf8 = Integer.valueOf(i10);
                            c21150f2.getClass();
                            Integer num = numValueOf;
                            onClicked.invoke(numValueOf8, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f64582a;
                    }
                };
                i15 = i10;
                c21150f2 = c21150f2;
                interfaceC25604n2.mo31830t(obj2);
            } else {
                i14 = 317;
                obj2 = new InterfaceC21222a() { // from class: oa.d
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (type != null) {
                            Integer numValueOf8 = Integer.valueOf(i10);
                            c21150f2.getClass();
                            Integer num = numValueOf;
                            onClicked.invoke(numValueOf8, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f64582a;
                    }
                };
                i15 = i10;
                c21150f2 = c21150f2;
                interfaceC25604n2.mo31830t(obj2);
            }
            interfaceC25604n2.mo31804J();
            interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a2, (InterfaceC21222a) obj2, C13449BR.topBody);
            title = mediaEntity.getTitle();
            if (numValueOf == 0) {
                interfaceC25604n2.mo31810P(698222035);
                C7168x0.m9642a(modifier.mo6436d1(interfaceC4280iM4802d), null, null, null, null, null, mediaEntity.getImageUrl(), null, c7017y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC25604n, 0, 0, 523966);
                interfaceC25604n2 = interfaceC25604n;
                String id8 = mediaEntity4.getId();
                Integer numValueOf8 = Integer.valueOf(i10);
                interfaceC25604n2.mo31810P(-393109760);
                boolean zMo31797C12 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity);
                if (i12 > 32) {
                    i18 = i10;
                    if (!interfaceC25604n2.mo31815e(i18)) {
                    }
                    zMo31809O4 = zMo31797C12 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A6 = interfaceC25604n2.mo31795A();
                    if (zMo31809O4) {
                        a aVar13 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar13);
                        objMo31795A6 = aVar13;
                    } else {
                        a aVar14 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar14);
                        objMo31795A6 = aVar14;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id8, numValueOf8, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                } else {
                    i18 = i10;
                }
                if ((i11 & 48) == 32) {
                }
                zMo31809O4 = zMo31797C12 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31809O4) {
                    a aVar15 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar15);
                    objMo31795A6 = aVar15;
                } else {
                    a aVar16 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar16);
                    objMo31795A6 = aVar16;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id8, numValueOf8, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(698222035);
                C7168x0.m9642a(modifier.mo6436d1(interfaceC4280iM4802d), null, null, null, null, null, mediaEntity.getImageUrl(), null, c7017y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC25604n, 0, 0, 523966);
                interfaceC25604n2 = interfaceC25604n;
                String id9 = mediaEntity4.getId();
                Integer numValueOf9 = Integer.valueOf(i10);
                interfaceC25604n2.mo31810P(-393109760);
                boolean zMo31797C13 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity);
                if (i12 > 32) {
                    i18 = i10;
                    if (!interfaceC25604n2.mo31815e(i18)) {
                    }
                    zMo31809O4 = zMo31797C13 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A6 = interfaceC25604n2.mo31795A();
                    if (zMo31809O4) {
                        a aVar17 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar17);
                        objMo31795A6 = aVar17;
                    } else {
                        a aVar18 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar18);
                        objMo31795A6 = aVar18;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id9, numValueOf9, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                } else {
                    i18 = i10;
                }
                if ((i11 & 48) == 32) {
                }
                zMo31809O4 = zMo31797C13 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31809O4) {
                    a aVar19 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar19);
                    objMo31795A6 = aVar19;
                } else {
                    a aVar110 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar110);
                    objMo31795A6 = aVar110;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id9, numValueOf9, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31804J();
        }
        List<? extends MediaEntity> list2 = entities;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity6 = (MediaEntity) it.next();
            Map<String, Relationship> relationships2 = mediaEntity6.getRelationships();
            Iterator it2 = it;
            if (relationships2 != null && (relationship2 = relationships2.get("contents")) != null && (entities2 = relationship2.getEntities()) != null && (mediaEntity3 = (MediaEntity) C10075n.m14359S(entities2)) != null) {
                mediaEntity6 = mediaEntity3;
            }
            arrayList.add(mediaEntity6);
            it = it2;
        }
        list = arrayList;
        mediaEntity = (MediaEntity) list.get(i10);
        interfaceC18030a = (InterfaceC18030a) interfaceC25604n2.mo31835y(C21471o0.f69655l);
        type = mediaEntity.getType();
        artworkBGColor = mediaEntity.getArtworkBGColor();
        if (artworkBGColor != null) {
            c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
        } else {
            c7017y = null;
        }
        attributes = mediaEntity.getAttributes();
        if (attributes == null) {
            z12 = false;
        } else {
            z12 = false;
        }
        InterfaceC4280i.a aVar20 = InterfaceC4280i.a.f14547a;
        interfaceC25604n2.mo31810P(-393127323);
        objMo31795A = interfaceC25604n2.mo31795A();
        c7017y2 = c7017y;
        obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = C1894b.m3197b(interfaceC25604n2);
        }
        InterfaceC4709k interfaceC4709k2 = (InterfaceC4709k) objMo31795A;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(-393133662);
        zMo31797C = interfaceC25604n2.mo31797C(interfaceC18030a) | ((((i11 & 29360128) ^ 12582912) <= 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608);
        i12 = (i11 & 112) ^ 48;
        z13 = z12;
        if (i12 > 32) {
            z14 = zMo31797C;
            if ((i11 & 48) != 32) {
                z15 = true;
            } else {
                z15 = false;
            }
        } else {
            z14 = zMo31797C;
            if ((i11 & 48) != 32) {
                z15 = true;
            } else {
                z15 = false;
            }
        }
        zMo31797C2 = z14 | z15 | interfaceC25604n2.mo31797C(list);
        objMo31795A2 = interfaceC25604n2.mo31795A();
        if (zMo31797C2) {
            objMo31795A2 = new InterfaceC21222a() { // from class: oa.c
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), list);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n2.mo31830t(objMo31795A2);
        } else {
            objMo31795A2 = new InterfaceC21222a() { // from class: oa.c
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), list);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n2.mo31830t(objMo31795A2);
        }
        InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A2;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(-393140709);
        zMo31809O = interfaceC25604n2.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(list);
        i13 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
        if (i13 > 536870912) {
            z16 = zMo31809O;
            if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
        } else {
            z16 = zMo31809O;
            if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
        }
        zMo31809O2 = z16 | z17 | interfaceC25604n2.mo31809O(numValueOf);
        Object objMo31795A12 = interfaceC25604n2.mo31795A();
        if (zMo31809O2) {
            i14 = 317;
            obj2 = new InterfaceC21222a() { // from class: oa.d
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf10 = Integer.valueOf(i10);
                        c21150f2.getClass();
                        Integer num = numValueOf;
                        onClicked.invoke(numValueOf10, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            i15 = i10;
            c21150f2 = c21150f2;
            interfaceC25604n2.mo31830t(obj2);
        } else {
            i14 = 317;
            obj2 = new InterfaceC21222a() { // from class: oa.d
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (type != null) {
                        Integer numValueOf10 = Integer.valueOf(i10);
                        c21150f2.getClass();
                        Integer num = numValueOf;
                        onClicked.invoke(numValueOf10, list, (num != null && num.intValue() == 489) ? ClickEvent.ClickTargetType.card : ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            i15 = i10;
            c21150f2 = c21150f2;
            interfaceC25604n2.mo31830t(obj2);
        }
        interfaceC25604n2.mo31804J();
        interfaceC4280iM4802d = C2980U.m4802d(aVar20, interfaceC4709k2, null, false, interfaceC21222a3, (InterfaceC21222a) obj2, C13449BR.topBody);
        title = mediaEntity.getTitle();
        if (numValueOf == 0) {
            interfaceC25604n2.mo31810P(698222035);
            C7168x0.m9642a(modifier.mo6436d1(interfaceC4280iM4802d), null, null, null, null, null, mediaEntity.getImageUrl(), null, c7017y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC25604n, 0, 0, 523966);
            interfaceC25604n2 = interfaceC25604n;
            String id10 = mediaEntity4.getId();
            Integer numValueOf10 = Integer.valueOf(i10);
            interfaceC25604n2.mo31810P(-393109760);
            boolean zMo31797C14 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity);
            if (i12 > 32) {
                i18 = i10;
                if (!interfaceC25604n2.mo31815e(i18)) {
                }
                zMo31809O4 = zMo31797C14 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31809O4) {
                    a aVar111 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar111);
                    objMo31795A6 = aVar111;
                } else {
                    a aVar112 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar112);
                    objMo31795A6 = aVar112;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id10, numValueOf10, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else {
                i18 = i10;
            }
            if ((i11 & 48) == 32) {
            }
            zMo31809O4 = zMo31797C14 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
            objMo31795A6 = interfaceC25604n2.mo31795A();
            if (zMo31809O4) {
                a aVar113 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                interfaceC25604n2.mo31830t(aVar113);
                objMo31795A6 = aVar113;
            } else {
                a aVar114 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                interfaceC25604n2.mo31830t(aVar114);
                objMo31795A6 = aVar114;
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31753f(id10, numValueOf10, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(698222035);
            C7168x0.m9642a(modifier.mo6436d1(interfaceC4280iM4802d), null, null, null, null, null, mediaEntity.getImageUrl(), null, c7017y2, 0.0f, null, false, false, 0, null, null, 0, null, 0, interfaceC25604n, 0, 0, 523966);
            interfaceC25604n2 = interfaceC25604n;
            String id11 = mediaEntity4.getId();
            Integer numValueOf11 = Integer.valueOf(i10);
            interfaceC25604n2.mo31810P(-393109760);
            boolean zMo31797C15 = ((((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i13 <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity);
            if (i12 > 32) {
                i18 = i10;
                if (!interfaceC25604n2.mo31815e(i18)) {
                }
                zMo31809O4 = zMo31797C15 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31809O4) {
                    a aVar115 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar115);
                    objMo31795A6 = aVar115;
                } else {
                    a aVar116 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar116);
                    objMo31795A6 = aVar116;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id11, numValueOf11, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else {
                i18 = i10;
            }
            if ((i11 & 48) == 32) {
            }
            zMo31809O4 = zMo31797C15 | z21 | interfaceC25604n2.mo31809O(title) | interfaceC25604n2.mo31813c(z13) | interfaceC25604n2.mo31797C(f27290a);
            objMo31795A6 = interfaceC25604n2.mo31795A();
            if (zMo31809O4) {
                a aVar117 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                interfaceC25604n2.mo31830t(aVar117);
                objMo31795A6 = aVar117;
            } else {
                a aVar118 = new a(str, mediaEntity4, this, mediaEntity, i18, title, z13, f27290a, null);
                interfaceC25604n2.mo31830t(aVar118);
                objMo31795A6 = aVar118;
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31753f(id11, numValueOf11, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
            interfaceC25604n2.mo31804J();
        }
        interfaceC25604n2.mo31804J();
    }
}
