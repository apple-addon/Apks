package p529Zb;

import ai.C8541r;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.LinkMediaEntity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p155H4.C1894b;
import p212K.C2980U;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p389Sb.C5980W4;
import p438V0.C7017y;
import p449Vb.C7091D;
import p449Vb.C7104J0;
import p449Vb.C7107L;
import p449Vb.C7123b;
import p449Vb.C7168x0;
import p466W8.EnumC7427d;
import p539a0.C8365h;
import p592d1.InterfaceC18030a;
import p658gc.C18715d;
import p731k8.C19768Z1;
import p795oa.C21151g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p829q8.C21972G0;
import p899ue.C23512a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Zb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C8259f implements InterfaceC8260g {

    /* JADX INFO: renamed from: Zb.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.lockupfactory.BaseLockupFactory$Lockup$4", m24904f = "BaseLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f28676a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f28677b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C8259f f28678c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19964F<String> f28679d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C19964F<String> f28680e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f28681f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C3932d f28682g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, C8259f c8259f, C19964F<String> c19964f, C19964F<String> c19964f2, int i10, C3932d c3932d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28676a = str;
            this.f28677b = mediaEntity;
            this.f28678c = c8259f;
            this.f28679d = c19964f;
            this.f28680e = c19964f2;
            this.f28681f = i10;
            this.f28682g = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f28676a, this.f28677b, this.f28678c, this.f28679d, this.f28680e, this.f28681f, this.f28682g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f28677b;
            String id2 = mediaEntity.getId();
            this.f28678c.getClass();
            String strM10804c = C8259f.m10804c(mediaEntity);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String title = mediaEntity.getTitle();
            String str = this.f28679d.f64587a;
            String str2 = this.f28680e.f64587a;
            C3932d c3932d = this.f28682g;
            int i10 = this.f28681f;
            String str3 = this.f28676a;
            C5054I.m7347c(id2, i10, strM10804c, contentType, kind, title, str3, str3, false, null, c3932d, str, str2, 512);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m10804c(MediaEntity entity) {
        C19981l.m26525g(entity, "entity");
        return entity instanceof LinkMediaEntity ? OfferKt.LINK_OFFER : "ShelfItem";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:102:0x0303  */
    /* JADX WARN: Code duplicated, block: B:104:0x030a  */
    /* JADX WARN: Code duplicated, block: B:106:0x032b  */
    /* JADX WARN: Code duplicated, block: B:111:0x033c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0343  */
    /* JADX WARN: Code duplicated, block: B:115:0x034d  */
    /* JADX WARN: Code duplicated, block: B:118:0x035d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0363  */
    /* JADX WARN: Code duplicated, block: B:126:0x0370  */
    /* JADX WARN: Code duplicated, block: B:129:0x0379  */
    /* JADX WARN: Code duplicated, block: B:132:0x037f A[PHI: r8
      0x037f: PHI (r8v27 int) = (r8v24 int), (r8v28 int) binds: [B:131:0x037d, B:127:0x0376] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x0382  */
    /* JADX WARN: Code duplicated, block: B:136:0x0391 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0393  */
    /* JADX WARN: Code duplicated, block: B:139:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:141:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:145:0x0410  */
    /* JADX WARN: Code duplicated, block: B:147:0x0416  */
    /* JADX WARN: Code duplicated, block: B:153:0x0423  */
    /* JADX WARN: Code duplicated, block: B:155:0x0429  */
    /* JADX WARN: Code duplicated, block: B:161:0x043d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x043f  */
    /* JADX WARN: Code duplicated, block: B:164:0x047b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0494  */
    /* JADX WARN: Code duplicated, block: B:168:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:169:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:171:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:174:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:176:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:180:0x04be  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:185:0x050e  */
    /* JADX WARN: Code duplicated, block: B:187:0x051d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0577  */
    /* JADX WARN: Code duplicated, block: B:193:0x057f  */
    /* JADX WARN: Code duplicated, block: B:194:0x05af  */
    /* JADX WARN: Code duplicated, block: B:198:0x0601  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5 A[PHI: r17
      0x00c5: PHI (r17v17 boolean) = (r17v5 boolean), (r17v19 boolean) binds: [B:26:0x00c3, B:24:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x0100  */
    /* JADX WARN: Code duplicated, block: B:37:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:51:0x0135  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b  */
    /* JADX WARN: Code duplicated, block: B:59:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0177  */
    /* JADX WARN: Code duplicated, block: B:65:0x017f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:71:0x0207  */
    /* JADX WARN: Code duplicated, block: B:73:0x0264  */
    /* JADX WARN: Code duplicated, block: B:75:0x026a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0277  */
    /* JADX WARN: Code duplicated, block: B:84:0x0280  */
    /* JADX WARN: Code duplicated, block: B:87:0x0286 A[PHI: r8
      0x0286: PHI (r8v33 int) = (r8v30 int), (r8v34 int) binds: [B:86:0x0284, B:82:0x027d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0289  */
    /* JADX WARN: Code duplicated, block: B:91:0x0298 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x029a  */
    /* JADX WARN: Code duplicated, block: B:94:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v27, types: [T, java.lang.String] */
    @Override // p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public void mo6746a(InterfaceC4280i modifier, final int i10, final List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        boolean z12;
        boolean z13;
        boolean z14;
        int i12;
        C7017y c7017y;
        boolean z15;
        boolean z16;
        boolean zMo31797C;
        Object objMo31795A;
        boolean zMo31809O;
        Object objMo31795A2;
        InterfaceC4280i interfaceC4280iM4802d;
        C19964F c19964f;
        C19964F c19964f2;
        MediaEntity mediaEntity;
        String subtitle;
        MediaEntity mediaEntity2;
        String str2;
        MediaEntity mediaEntity3;
        RadioStation radioStation;
        String streamingRadioSubType;
        String strM6520s;
        Attributes attributes;
        boolean zMo31797C2;
        Object objMo31795A3;
        Concert concert;
        LocalDateTime startLocalDateTime;
        String displayName;
        MediaEntity venue;
        String city;
        MediaEntity venue2;
        String str3;
        String title;
        int i13;
        boolean z17;
        boolean zMo31797C3;
        Object objMo31795A4;
        Attributes attributes2;
        StructuredAddress structuredAddress;
        final int i14;
        boolean z18;
        boolean zMo31797C4;
        Object objMo31795A5;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n2.mo31810P(1935869719);
        MediaEntity mediaEntity4 = entities.get(i10);
        final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n2.mo31835y(C21471o0.f69655l);
        final String type = mediaEntity4.getType();
        String artworkBGColor = mediaEntity4.getArtworkBGColor();
        C7017y c7017y2 = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
        C19964F c19964f3 = new C19964F();
        C19964F c19964f4 = new C19964F();
        interfaceC25604n2.mo31810P(-1366480797);
        Object objMo31795A6 = interfaceC25604n2.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A6 == c26305a) {
            objMo31795A6 = C1894b.m3197b(interfaceC25604n2);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A6;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(-1366486919);
        boolean zMo31797C5 = interfaceC25604n2.mo31797C(interfaceC18030a);
        int i15 = (i11 & 29360128) ^ 12582912;
        if (i15 <= 8388608 || !interfaceC25604n2.mo31809O(onLongClicked)) {
            z12 = zMo31797C5;
            if ((i11 & 12582912) != 8388608) {
                z13 = false;
            }
            z14 = z12 | z13;
            i12 = (i11 & 112) ^ 48;
            c7017y = c7017y2;
            if (i12 > 32 || !interfaceC25604n2.mo31815e(i10)) {
                z15 = z14;
                if ((i11 & 48) != 32) {
                    z16 = false;
                }
                zMo31797C = z15 | z16 | interfaceC25604n2.mo31797C(entities);
                objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new InterfaceC21222a() { // from class: Zb.a
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC18030a.mo24018a(0);
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1366493060);
                zMo31809O = interfaceC25604n2.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(entities) | ((((i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912);
                objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    InterfaceC21222a interfaceC21222a2 = new InterfaceC21222a() { // from class: Zb.b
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
                    interfaceC25604n2.mo31830t(interfaceC21222a2);
                    objMo31795A2 = interfaceC21222a2;
                }
                interfaceC25604n2.mo31804J();
                interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) objMo31795A2, C13449BR.topBody);
                if (!C19981l.m26521c(type, Type.ARTISTS.getType())) {
                    c19964f = c19964f3;
                    c19964f2 = c19964f4;
                    if (C19981l.m26521c(type, Type.SONGS.getType())) {
                        interfaceC25604n2.mo31810P(590043657);
                        String title2 = mediaEntity4.getTitle();
                        String subtitle2 = mediaEntity4.getSubtitle();
                        String imageUrl = mediaEntity4.getImageUrl();
                        boolean zIsFavorite = mediaEntity4.isFavorite();
                        boolean zIsExplicit = mediaEntity4.isExplicit();
                        String id2 = mediaEntity4.getId();
                        C18715d c18715dM24829d = C18715d.m24829d();
                        Context context = (Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                        c18715dM24829d.getClass();
                        boolean zM28608F = C21972G0.m28608F(mediaEntity4, !C18715d.m24828c(context));
                        int iM19468c = C15582q0.m19468c(mediaEntity4);
                        C5980W4 c5980w4 = new C5980W4(C23512a.m29832l(mediaEntity4, 0, interfaceC25604n2, 0, 6), mediaEntity4.getContentType());
                        interfaceC25604n2.mo31810P(-1366416463);
                        boolean z19 = (i15 <= 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608;
                        if (i12 > 32) {
                            i14 = i10;
                            if (interfaceC25604n2.mo31815e(i14)) {
                                z18 = true;
                            }
                            zMo31797C4 = z19 | z18 | interfaceC25604n2.mo31797C(entities);
                            objMo31795A5 = interfaceC25604n2.mo31795A();
                            if (zMo31797C4 || objMo31795A5 == c26305a) {
                                objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                                    @Override // p803oi.InterfaceC21222a
                                    public final Object invoke() {
                                        onLongClicked.invoke(Integer.valueOf(i14), entities);
                                        return Unit.f64582a;
                                    }
                                };
                                interfaceC25604n2.mo31830t(objMo31795A5);
                            }
                            interfaceC25604n2.mo31804J();
                            mediaEntity = mediaEntity4;
                            C7104J0.m9621a(interfaceC4280iM4802d, null, id2, title2, subtitle2, null, null, imageUrl, c7017y, 0.0f, null, z10, zIsFavorite, zIsExplicit, zM28608F, iM19468c, (InterfaceC21222a) objMo31795A5, c5980w4, interfaceC25604n2, 0, (i11 >> 9) & 112, 263778);
                            interfaceC25604n2 = interfaceC25604n2;
                            interfaceC25604n2.mo31804J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zMo31797C4 = z19 | z18 | interfaceC25604n2.mo31797C(entities);
                        objMo31795A5 = interfaceC25604n2.mo31795A();
                        if (zMo31797C4) {
                            objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i14), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A5);
                        } else {
                            objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i14), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A5);
                        }
                        interfaceC25604n2.mo31804J();
                        mediaEntity = mediaEntity4;
                        C7104J0.m9621a(interfaceC4280iM4802d, null, id2, title2, subtitle2, null, null, imageUrl, c7017y, 0.0f, null, z10, zIsFavorite, zIsExplicit, zM28608F, iM19468c, (InterfaceC21222a) objMo31795A5, c5980w4, interfaceC25604n2, 0, (i11 >> 9) & 112, 263778);
                        interfaceC25604n2 = interfaceC25604n2;
                        interfaceC25604n2.mo31804J();
                    } else if (C19981l.m26521c(type, Type.CONCERTS.getType())) {
                        interfaceC25604n2.mo31810P(591244566);
                        if (!(mediaEntity4 instanceof Concert)) {
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31804J();
                            return;
                        }
                        concert = (Concert) mediaEntity4;
                        startLocalDateTime = concert.getStartLocalDateTime();
                        if (startLocalDateTime == null) {
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31804J();
                            return;
                        }
                        displayName = startLocalDateTime.getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
                        String strM19432o = C15564i.m19432o((Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b), startLocalDateTime, false);
                        venue = concert.getVenue();
                        if (venue != null || (attributes2 = venue.getAttributes()) == null || (structuredAddress = attributes2.getStructuredAddress()) == null) {
                            city = null;
                        } else {
                            city = structuredAddress.getCity();
                        }
                        venue2 = concert.getVenue();
                        if (venue2 != null) {
                            title = venue2.getTitle();
                            str3 = displayName;
                        } else {
                            str3 = displayName;
                            title = null;
                        }
                        boolean zMo10805b = mo10805b();
                        interfaceC25604n2.mo31810P(-1366373327);
                        boolean z20 = (i15 <= 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608;
                        if (i12 > 32) {
                            i13 = i10;
                            if (interfaceC25604n2.mo31815e(i13)) {
                                z17 = true;
                            }
                            zMo31797C3 = z20 | z17 | interfaceC25604n2.mo31797C(entities);
                            objMo31795A4 = interfaceC25604n2.mo31795A();
                            if (zMo31797C3 || objMo31795A4 == c26305a) {
                                objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                                interfaceC25604n2.mo31830t(objMo31795A4);
                            }
                            interfaceC25604n2.mo31804J();
                            C19768Z1.m26299a(interfaceC4280iM4802d, startLocalDateTime, city, title, str3, strM19432o, z10, zMo10805b, (InterfaceC21222a) objMo31795A4, interfaceC25604n2, (i11 << 6) & 3670016);
                            interfaceC25604n2.mo31804J();
                            mediaEntity = mediaEntity4;
                        } else {
                            i13 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        zMo31797C3 = z20 | z17 | interfaceC25604n2.mo31797C(entities);
                        objMo31795A4 = interfaceC25604n2.mo31795A();
                        if (zMo31797C3) {
                            objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                            interfaceC25604n2.mo31830t(objMo31795A4);
                        } else {
                            objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                            interfaceC25604n2.mo31830t(objMo31795A4);
                        }
                        interfaceC25604n2.mo31804J();
                        C19768Z1.m26299a(interfaceC4280iM4802d, startLocalDateTime, city, title, str3, strM19432o, z10, zMo10805b, (InterfaceC21222a) objMo31795A4, interfaceC25604n2, (i11 << 6) & 3670016);
                        interfaceC25604n2.mo31804J();
                        mediaEntity = mediaEntity4;
                    } else if (C19981l.m26521c(type, Type.STATIONS.getType())) {
                        interfaceC25604n2.mo31810P(592300550);
                        if (z11) {
                            interfaceC25604n2.mo31810P(592323676);
                            c19964f.f64587a = C21151g.m27857a(mediaEntity4);
                            c19964f2.f64587a = C21151g.m27858b(mediaEntity4);
                            String strM27859c = C21151g.m27859c(mediaEntity4);
                            String str4 = (String) c19964f2.f64587a;
                            String str5 = (String) c19964f.f64587a;
                            String imageUrl2 = mediaEntity4.getImageUrl();
                            int iM19468c2 = C15582q0.m19468c(mediaEntity4);
                            boolean zIsExplicit2 = mediaEntity4.isExplicit();
                            interfaceC25604n2.mo31810P(-1366340231);
                            zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(entities);
                            objMo31795A3 = interfaceC25604n2.mo31795A();
                            if (zMo31797C2 || objMo31795A3 == c26305a) {
                                objMo31795A3 = new C8258e(onLongClicked, i10, entities, 0);
                                interfaceC25604n2.mo31830t(objMo31795A3);
                            }
                            interfaceC25604n2.mo31804J();
                            c19964f2 = c19964f2;
                            c19964f = c19964f;
                            mediaEntity3 = mediaEntity4;
                            C7091D.m9617a(interfaceC4280iM4802d, strM27859c, str4, null, imageUrl2, c7017y, 0.0f, null, null, z10, iM19468c2, (InterfaceC21222a) objMo31795A3, str5, false, zIsExplicit2, interfaceC25604n, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                            interfaceC25604n2 = interfaceC25604n;
                            interfaceC25604n2.mo31804J();
                        } else {
                            interfaceC25604n2.mo31810P(593282258);
                            String title3 = mediaEntity4.getTitle();
                            interfaceC25604n2.mo31810P(-233105471);
                            subtitle = mediaEntity4.getSubtitle();
                            if (subtitle == null) {
                                interfaceC25604n2.mo31810P(1922064422);
                                mediaEntity2 = mediaEntity4;
                                if (mediaEntity2 instanceof RadioStation) {
                                    radioStation = (RadioStation) mediaEntity2;
                                } else {
                                    radioStation = null;
                                }
                                if (radioStation != null || (attributes = radioStation.getAttributes()) == null) {
                                    streamingRadioSubType = null;
                                } else {
                                    streamingRadioSubType = attributes.getStreamingRadioSubType();
                                }
                                if (streamingRadioSubType != null || streamingRadioSubType.length() == 0) {
                                    strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.radio_station);
                                } else {
                                    strM6520s = null;
                                }
                                interfaceC25604n2.mo31804J();
                                str2 = strM6520s;
                            } else {
                                mediaEntity2 = mediaEntity4;
                                str2 = subtitle;
                            }
                            interfaceC25604n2.mo31804J();
                            mediaEntity3 = mediaEntity2;
                            C7168x0.m9642a(interfaceC4280iM4802d, null, null, title3, str2, null, mediaEntity2.getImageUrl(), null, c7017y, mediaEntity2.getImageAspectRatio(), null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C15582q0.m19468c(mediaEntity2), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                            interfaceC25604n2 = interfaceC25604n;
                            interfaceC25604n2.mo31804J();
                        }
                        interfaceC25604n2.mo31804J();
                    } else if (!C19981l.m26521c(type, Type.APPLE_CURATORS.getType()) || C19981l.m26521c(type, Type.CURATORS.getType())) {
                        interfaceC25604n2.mo31810P(594042347);
                        if (z11) {
                            interfaceC25604n2.mo31810P(594066310);
                            C7107L.m9623a(interfaceC4280iM4802d, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z10, mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), true, interfaceC25604n2, (i11 << 15) & 1879048192, C13449BR.showDescription, 332);
                            interfaceC25604n2.mo31804J();
                            mediaEntity = mediaEntity4;
                        } else {
                            interfaceC25604n2.mo31810P(594645421);
                            mediaEntity = mediaEntity4;
                            C7168x0.m9642a(interfaceC4280iM4802d, null, null, mediaEntity4.getTitle(), mo7368d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c7017y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                            interfaceC25604n2 = interfaceC25604n;
                            interfaceC25604n2.mo31804J();
                        }
                        interfaceC25604n2.mo31804J();
                    } else {
                        interfaceC25604n2.mo31810P(595306589);
                        mediaEntity = mediaEntity4;
                        C7168x0.m9642a(interfaceC4280iM4802d, null, null, mediaEntity4.getTitle(), mo7368d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c7017y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31804J();
                    }
                    if (mo10806e()) {
                        C25555V.m31752e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, c19964f, c19964f2, i10, ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a(), null), interfaceC25604n2);
                    }
                    interfaceC25604n2.mo31804J();
                }
                interfaceC25604n2.mo31810P(588945110);
                if (z11) {
                    interfaceC25604n2.mo31810P(588975366);
                    c19964f2 = c19964f4;
                    c19964f = c19964f3;
                    mediaEntity3 = mediaEntity4;
                    C7107L.m9623a(interfaceC4280iM4802d, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z10, mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), true, interfaceC25604n2, (i11 << 15) & 1879048192, C13449BR.showDescription, 332);
                    interfaceC25604n2.mo31804J();
                } else {
                    c19964f = c19964f3;
                    c19964f2 = c19964f4;
                    mediaEntity3 = mediaEntity4;
                    interfaceC25604n2.mo31810P(589548184);
                    C7123b.m9630a(interfaceC4280iM4802d, null, mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), c7017y, false, null, C15582q0.m19468c(mediaEntity3), mediaEntity3.isFavorite(), null, null, null, 0, interfaceC25604n2, 0, 7778);
                    interfaceC25604n2.mo31804J();
                }
                interfaceC25604n2.mo31804J();
                mediaEntity = mediaEntity3;
                if (mo10806e()) {
                    C25555V.m31752e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, c19964f, c19964f2, i10, ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a(), null), interfaceC25604n2);
                }
                interfaceC25604n2.mo31804J();
            }
            z15 = z14;
            z16 = true;
            zMo31797C = z15 | z16 | interfaceC25604n2.mo31797C(entities);
            objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C) {
                objMo31795A = new InterfaceC21222a() { // from class: Zb.a
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            } else {
                objMo31795A = new InterfaceC21222a() { // from class: Zb.a
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1366493060);
            zMo31809O = interfaceC25604n2.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(entities) | ((((i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912);
            objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O) {
                InterfaceC21222a interfaceC21222a4 = new InterfaceC21222a() { // from class: Zb.b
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
                interfaceC25604n2.mo31830t(interfaceC21222a4);
                objMo31795A2 = interfaceC21222a4;
            } else {
                InterfaceC21222a interfaceC21222a5 = new InterfaceC21222a() { // from class: Zb.b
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
                interfaceC25604n2.mo31830t(interfaceC21222a5);
                objMo31795A2 = interfaceC21222a5;
            }
            interfaceC25604n2.mo31804J();
            interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a3, (InterfaceC21222a) objMo31795A2, C13449BR.topBody);
            if (!C19981l.m26521c(type, Type.ARTISTS.getType())) {
                c19964f = c19964f3;
                c19964f2 = c19964f4;
                if (C19981l.m26521c(type, Type.SONGS.getType())) {
                    interfaceC25604n2.mo31810P(590043657);
                    String title4 = mediaEntity4.getTitle();
                    String subtitle3 = mediaEntity4.getSubtitle();
                    String imageUrl3 = mediaEntity4.getImageUrl();
                    boolean zIsFavorite2 = mediaEntity4.isFavorite();
                    boolean zIsExplicit3 = mediaEntity4.isExplicit();
                    String id3 = mediaEntity4.getId();
                    C18715d c18715dM24829d2 = C18715d.m24829d();
                    Context context2 = (Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                    c18715dM24829d2.getClass();
                    boolean zM28608F2 = C21972G0.m28608F(mediaEntity4, !C18715d.m24828c(context2));
                    int iM19468c3 = C15582q0.m19468c(mediaEntity4);
                    C5980W4 c5980w5 = new C5980W4(C23512a.m29832l(mediaEntity4, 0, interfaceC25604n2, 0, 6), mediaEntity4.getContentType());
                    interfaceC25604n2.mo31810P(-1366416463);
                    if (i15 <= 8388608) {
                    }
                    if (i12 > 32) {
                        i14 = i10;
                        if (interfaceC25604n2.mo31815e(i14)) {
                            z18 = true;
                        }
                        zMo31797C4 = z19 | z18 | interfaceC25604n2.mo31797C(entities);
                        objMo31795A5 = interfaceC25604n2.mo31795A();
                        if (zMo31797C4) {
                            objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i14), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A5);
                        } else {
                            objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i14), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A5);
                        }
                        interfaceC25604n2.mo31804J();
                        mediaEntity = mediaEntity4;
                        C7104J0.m9621a(interfaceC4280iM4802d, null, id3, title4, subtitle3, null, null, imageUrl3, c7017y, 0.0f, null, z10, zIsFavorite2, zIsExplicit3, zM28608F2, iM19468c3, (InterfaceC21222a) objMo31795A5, c5980w5, interfaceC25604n2, 0, (i11 >> 9) & 112, 263778);
                        interfaceC25604n2 = interfaceC25604n2;
                        interfaceC25604n2.mo31804J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zMo31797C4 = z19 | z18 | interfaceC25604n2.mo31797C(entities);
                    objMo31795A5 = interfaceC25604n2.mo31795A();
                    if (zMo31797C4) {
                        objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i14), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A5);
                    } else {
                        objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i14), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A5);
                    }
                    interfaceC25604n2.mo31804J();
                    mediaEntity = mediaEntity4;
                    C7104J0.m9621a(interfaceC4280iM4802d, null, id3, title4, subtitle3, null, null, imageUrl3, c7017y, 0.0f, null, z10, zIsFavorite2, zIsExplicit3, zM28608F2, iM19468c3, (InterfaceC21222a) objMo31795A5, c5980w5, interfaceC25604n2, 0, (i11 >> 9) & 112, 263778);
                    interfaceC25604n2 = interfaceC25604n2;
                    interfaceC25604n2.mo31804J();
                } else if (C19981l.m26521c(type, Type.CONCERTS.getType())) {
                    interfaceC25604n2.mo31810P(591244566);
                    if (!(mediaEntity4 instanceof Concert)) {
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31804J();
                        return;
                    }
                    concert = (Concert) mediaEntity4;
                    startLocalDateTime = concert.getStartLocalDateTime();
                    if (startLocalDateTime == null) {
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31804J();
                        return;
                    }
                    displayName = startLocalDateTime.getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
                    String strM19432o2 = C15564i.m19432o((Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b), startLocalDateTime, false);
                    venue = concert.getVenue();
                    if (venue != null) {
                        city = null;
                    } else {
                        city = null;
                    }
                    venue2 = concert.getVenue();
                    if (venue2 != null) {
                        title = venue2.getTitle();
                        str3 = displayName;
                    } else {
                        str3 = displayName;
                        title = null;
                    }
                    boolean zMo10805b2 = mo10805b();
                    interfaceC25604n2.mo31810P(-1366373327);
                    if (i15 <= 8388608) {
                    }
                    if (i12 > 32) {
                        i13 = i10;
                        if (interfaceC25604n2.mo31815e(i13)) {
                            z17 = true;
                        }
                        zMo31797C3 = z20 | z17 | interfaceC25604n2.mo31797C(entities);
                        objMo31795A4 = interfaceC25604n2.mo31795A();
                        if (zMo31797C3) {
                            objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                            interfaceC25604n2.mo31830t(objMo31795A4);
                        } else {
                            objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                            interfaceC25604n2.mo31830t(objMo31795A4);
                        }
                        interfaceC25604n2.mo31804J();
                        C19768Z1.m26299a(interfaceC4280iM4802d, startLocalDateTime, city, title, str3, strM19432o2, z10, zMo10805b2, (InterfaceC21222a) objMo31795A4, interfaceC25604n2, (i11 << 6) & 3670016);
                        interfaceC25604n2.mo31804J();
                        mediaEntity = mediaEntity4;
                    } else {
                        i13 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    zMo31797C3 = z20 | z17 | interfaceC25604n2.mo31797C(entities);
                    objMo31795A4 = interfaceC25604n2.mo31795A();
                    if (zMo31797C3) {
                        objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                        interfaceC25604n2.mo31830t(objMo31795A4);
                    } else {
                        objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                        interfaceC25604n2.mo31830t(objMo31795A4);
                    }
                    interfaceC25604n2.mo31804J();
                    C19768Z1.m26299a(interfaceC4280iM4802d, startLocalDateTime, city, title, str3, strM19432o2, z10, zMo10805b2, (InterfaceC21222a) objMo31795A4, interfaceC25604n2, (i11 << 6) & 3670016);
                    interfaceC25604n2.mo31804J();
                    mediaEntity = mediaEntity4;
                } else if (C19981l.m26521c(type, Type.STATIONS.getType())) {
                    interfaceC25604n2.mo31810P(592300550);
                    if (z11) {
                        interfaceC25604n2.mo31810P(592323676);
                        c19964f.f64587a = C21151g.m27857a(mediaEntity4);
                        c19964f2.f64587a = C21151g.m27858b(mediaEntity4);
                        String strM27859c2 = C21151g.m27859c(mediaEntity4);
                        String str6 = (String) c19964f2.f64587a;
                        String str7 = (String) c19964f.f64587a;
                        String imageUrl4 = mediaEntity4.getImageUrl();
                        int iM19468c4 = C15582q0.m19468c(mediaEntity4);
                        boolean zIsExplicit4 = mediaEntity4.isExplicit();
                        interfaceC25604n2.mo31810P(-1366340231);
                        zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(entities);
                        objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A3 = new C8258e(onLongClicked, i10, entities, 0);
                            interfaceC25604n2.mo31830t(objMo31795A3);
                        } else {
                            objMo31795A3 = new C8258e(onLongClicked, i10, entities, 0);
                            interfaceC25604n2.mo31830t(objMo31795A3);
                        }
                        interfaceC25604n2.mo31804J();
                        c19964f2 = c19964f2;
                        c19964f = c19964f;
                        mediaEntity3 = mediaEntity4;
                        C7091D.m9617a(interfaceC4280iM4802d, strM27859c2, str6, null, imageUrl4, c7017y, 0.0f, null, null, z10, iM19468c4, (InterfaceC21222a) objMo31795A3, str7, false, zIsExplicit4, interfaceC25604n, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31804J();
                    } else {
                        interfaceC25604n2.mo31810P(593282258);
                        String title5 = mediaEntity4.getTitle();
                        interfaceC25604n2.mo31810P(-233105471);
                        subtitle = mediaEntity4.getSubtitle();
                        if (subtitle == null) {
                            interfaceC25604n2.mo31810P(1922064422);
                            mediaEntity2 = mediaEntity4;
                            if (mediaEntity2 instanceof RadioStation) {
                                radioStation = (RadioStation) mediaEntity2;
                            } else {
                                radioStation = null;
                            }
                            if (radioStation != null) {
                                streamingRadioSubType = null;
                            } else {
                                streamingRadioSubType = null;
                            }
                            if (streamingRadioSubType != null) {
                                strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.radio_station);
                            } else {
                                strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.radio_station);
                            }
                            interfaceC25604n2.mo31804J();
                            str2 = strM6520s;
                        } else {
                            mediaEntity2 = mediaEntity4;
                            str2 = subtitle;
                        }
                        interfaceC25604n2.mo31804J();
                        mediaEntity3 = mediaEntity2;
                        C7168x0.m9642a(interfaceC4280iM4802d, null, null, title5, str2, null, mediaEntity2.getImageUrl(), null, c7017y, mediaEntity2.getImageAspectRatio(), null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C15582q0.m19468c(mediaEntity2), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31804J();
                    }
                    interfaceC25604n2.mo31804J();
                } else if (C19981l.m26521c(type, Type.APPLE_CURATORS.getType())) {
                    interfaceC25604n2.mo31810P(594042347);
                    if (z11) {
                        interfaceC25604n2.mo31810P(594066310);
                        C7107L.m9623a(interfaceC4280iM4802d, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z10, mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), true, interfaceC25604n2, (i11 << 15) & 1879048192, C13449BR.showDescription, 332);
                        interfaceC25604n2.mo31804J();
                        mediaEntity = mediaEntity4;
                    } else {
                        interfaceC25604n2.mo31810P(594645421);
                        mediaEntity = mediaEntity4;
                        C7168x0.m9642a(interfaceC4280iM4802d, null, null, mediaEntity4.getTitle(), mo7368d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c7017y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31804J();
                    }
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(594042347);
                    if (z11) {
                        interfaceC25604n2.mo31810P(594066310);
                        C7107L.m9623a(interfaceC4280iM4802d, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z10, mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), true, interfaceC25604n2, (i11 << 15) & 1879048192, C13449BR.showDescription, 332);
                        interfaceC25604n2.mo31804J();
                        mediaEntity = mediaEntity4;
                    } else {
                        interfaceC25604n2.mo31810P(594645421);
                        mediaEntity = mediaEntity4;
                        C7168x0.m9642a(interfaceC4280iM4802d, null, null, mediaEntity4.getTitle(), mo7368d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c7017y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31804J();
                    }
                    interfaceC25604n2.mo31804J();
                }
                if (mo10806e()) {
                    C25555V.m31752e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, c19964f, c19964f2, i10, ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a(), null), interfaceC25604n2);
                }
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31810P(588945110);
            if (z11) {
                interfaceC25604n2.mo31810P(588975366);
                c19964f2 = c19964f4;
                c19964f = c19964f3;
                mediaEntity3 = mediaEntity4;
                C7107L.m9623a(interfaceC4280iM4802d, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z10, mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), true, interfaceC25604n2, (i11 << 15) & 1879048192, C13449BR.showDescription, 332);
                interfaceC25604n2.mo31804J();
            } else {
                c19964f = c19964f3;
                c19964f2 = c19964f4;
                mediaEntity3 = mediaEntity4;
                interfaceC25604n2.mo31810P(589548184);
                C7123b.m9630a(interfaceC4280iM4802d, null, mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), c7017y, false, null, C15582q0.m19468c(mediaEntity3), mediaEntity3.isFavorite(), null, null, null, 0, interfaceC25604n2, 0, 7778);
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31804J();
            mediaEntity = mediaEntity3;
            if (mo10806e()) {
                C25555V.m31752e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, c19964f, c19964f2, i10, ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a(), null), interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
        }
        z12 = zMo31797C5;
        z13 = true;
        z14 = z12 | z13;
        i12 = (i11 & 112) ^ 48;
        c7017y = c7017y2;
        if (i12 > 32) {
            z15 = z14;
            if ((i11 & 48) != 32) {
                z16 = true;
            } else {
                z16 = false;
            }
        } else {
            z15 = z14;
            if ((i11 & 48) != 32) {
                z16 = true;
            } else {
                z16 = false;
            }
        }
        zMo31797C = z15 | z16 | interfaceC25604n2.mo31797C(entities);
        objMo31795A = interfaceC25604n2.mo31795A();
        if (zMo31797C) {
            objMo31795A = new InterfaceC21222a() { // from class: Zb.a
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n2.mo31830t(objMo31795A);
        } else {
            objMo31795A = new InterfaceC21222a() { // from class: Zb.a
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n2.mo31830t(objMo31795A);
        }
        InterfaceC21222a interfaceC21222a6 = (InterfaceC21222a) objMo31795A;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(-1366493060);
        zMo31809O = interfaceC25604n2.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(entities) | ((((i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912);
        objMo31795A2 = interfaceC25604n2.mo31795A();
        if (zMo31809O) {
            InterfaceC21222a interfaceC21222a7 = new InterfaceC21222a() { // from class: Zb.b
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
            interfaceC25604n2.mo31830t(interfaceC21222a7);
            objMo31795A2 = interfaceC21222a7;
        } else {
            InterfaceC21222a interfaceC21222a8 = new InterfaceC21222a() { // from class: Zb.b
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
            interfaceC25604n2.mo31830t(interfaceC21222a8);
            objMo31795A2 = interfaceC21222a8;
        }
        interfaceC25604n2.mo31804J();
        interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a6, (InterfaceC21222a) objMo31795A2, C13449BR.topBody);
        if (!C19981l.m26521c(type, Type.ARTISTS.getType())) {
            c19964f = c19964f3;
            c19964f2 = c19964f4;
            if (C19981l.m26521c(type, Type.SONGS.getType())) {
                interfaceC25604n2.mo31810P(590043657);
                String title6 = mediaEntity4.getTitle();
                String subtitle4 = mediaEntity4.getSubtitle();
                String imageUrl5 = mediaEntity4.getImageUrl();
                boolean zIsFavorite3 = mediaEntity4.isFavorite();
                boolean zIsExplicit5 = mediaEntity4.isExplicit();
                String id4 = mediaEntity4.getId();
                C18715d c18715dM24829d3 = C18715d.m24829d();
                Context context3 = (Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                c18715dM24829d3.getClass();
                boolean zM28608F3 = C21972G0.m28608F(mediaEntity4, !C18715d.m24828c(context3));
                int iM19468c5 = C15582q0.m19468c(mediaEntity4);
                C5980W4 c5980w6 = new C5980W4(C23512a.m29832l(mediaEntity4, 0, interfaceC25604n2, 0, 6), mediaEntity4.getContentType());
                interfaceC25604n2.mo31810P(-1366416463);
                if (i15 <= 8388608) {
                }
                if (i12 > 32) {
                    i14 = i10;
                    if (interfaceC25604n2.mo31815e(i14)) {
                        z18 = true;
                    }
                    zMo31797C4 = z19 | z18 | interfaceC25604n2.mo31797C(entities);
                    objMo31795A5 = interfaceC25604n2.mo31795A();
                    if (zMo31797C4) {
                        objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i14), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A5);
                    } else {
                        objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i14), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A5);
                    }
                    interfaceC25604n2.mo31804J();
                    mediaEntity = mediaEntity4;
                    C7104J0.m9621a(interfaceC4280iM4802d, null, id4, title6, subtitle4, null, null, imageUrl5, c7017y, 0.0f, null, z10, zIsFavorite3, zIsExplicit5, zM28608F3, iM19468c5, (InterfaceC21222a) objMo31795A5, c5980w6, interfaceC25604n2, 0, (i11 >> 9) & 112, 263778);
                    interfaceC25604n2 = interfaceC25604n2;
                    interfaceC25604n2.mo31804J();
                } else {
                    i14 = i10;
                }
                if ((i11 & 48) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zMo31797C4 = z19 | z18 | interfaceC25604n2.mo31797C(entities);
                objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C4) {
                    objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i14), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A5);
                } else {
                    objMo31795A5 = new InterfaceC21222a() { // from class: Zb.c
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i14), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                interfaceC25604n2.mo31804J();
                mediaEntity = mediaEntity4;
                C7104J0.m9621a(interfaceC4280iM4802d, null, id4, title6, subtitle4, null, null, imageUrl5, c7017y, 0.0f, null, z10, zIsFavorite3, zIsExplicit5, zM28608F3, iM19468c5, (InterfaceC21222a) objMo31795A5, c5980w6, interfaceC25604n2, 0, (i11 >> 9) & 112, 263778);
                interfaceC25604n2 = interfaceC25604n2;
                interfaceC25604n2.mo31804J();
            } else if (C19981l.m26521c(type, Type.CONCERTS.getType())) {
                interfaceC25604n2.mo31810P(591244566);
                if (!(mediaEntity4 instanceof Concert)) {
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31804J();
                    return;
                }
                concert = (Concert) mediaEntity4;
                startLocalDateTime = concert.getStartLocalDateTime();
                if (startLocalDateTime == null) {
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31804J();
                    return;
                }
                displayName = startLocalDateTime.getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
                String strM19432o3 = C15564i.m19432o((Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b), startLocalDateTime, false);
                venue = concert.getVenue();
                if (venue != null) {
                    city = null;
                } else {
                    city = null;
                }
                venue2 = concert.getVenue();
                if (venue2 != null) {
                    title = venue2.getTitle();
                    str3 = displayName;
                } else {
                    str3 = displayName;
                    title = null;
                }
                boolean zMo10805b3 = mo10805b();
                interfaceC25604n2.mo31810P(-1366373327);
                if (i15 <= 8388608) {
                }
                if (i12 > 32) {
                    i13 = i10;
                    if (interfaceC25604n2.mo31815e(i13)) {
                        z17 = true;
                    }
                    zMo31797C3 = z20 | z17 | interfaceC25604n2.mo31797C(entities);
                    objMo31795A4 = interfaceC25604n2.mo31795A();
                    if (zMo31797C3) {
                        objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                        interfaceC25604n2.mo31830t(objMo31795A4);
                    } else {
                        objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                        interfaceC25604n2.mo31830t(objMo31795A4);
                    }
                    interfaceC25604n2.mo31804J();
                    C19768Z1.m26299a(interfaceC4280iM4802d, startLocalDateTime, city, title, str3, strM19432o3, z10, zMo10805b3, (InterfaceC21222a) objMo31795A4, interfaceC25604n2, (i11 << 6) & 3670016);
                    interfaceC25604n2.mo31804J();
                    mediaEntity = mediaEntity4;
                } else {
                    i13 = i10;
                }
                if ((i11 & 48) == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zMo31797C3 = z20 | z17 | interfaceC25604n2.mo31797C(entities);
                objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C3) {
                    objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                } else {
                    objMo31795A4 = new C8257d(onLongClicked, i13, entities, 0);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C19768Z1.m26299a(interfaceC4280iM4802d, startLocalDateTime, city, title, str3, strM19432o3, z10, zMo10805b3, (InterfaceC21222a) objMo31795A4, interfaceC25604n2, (i11 << 6) & 3670016);
                interfaceC25604n2.mo31804J();
                mediaEntity = mediaEntity4;
            } else if (C19981l.m26521c(type, Type.STATIONS.getType())) {
                interfaceC25604n2.mo31810P(592300550);
                if (z11) {
                    interfaceC25604n2.mo31810P(592323676);
                    c19964f.f64587a = C21151g.m27857a(mediaEntity4);
                    c19964f2.f64587a = C21151g.m27858b(mediaEntity4);
                    String strM27859c3 = C21151g.m27859c(mediaEntity4);
                    String str8 = (String) c19964f2.f64587a;
                    String str9 = (String) c19964f.f64587a;
                    String imageUrl6 = mediaEntity4.getImageUrl();
                    int iM19468c6 = C15582q0.m19468c(mediaEntity4);
                    boolean zIsExplicit6 = mediaEntity4.isExplicit();
                    interfaceC25604n2.mo31810P(-1366340231);
                    zMo31797C2 = ((i15 <= 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i12 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(entities);
                    objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31797C2) {
                        objMo31795A3 = new C8258e(onLongClicked, i10, entities, 0);
                        interfaceC25604n2.mo31830t(objMo31795A3);
                    } else {
                        objMo31795A3 = new C8258e(onLongClicked, i10, entities, 0);
                        interfaceC25604n2.mo31830t(objMo31795A3);
                    }
                    interfaceC25604n2.mo31804J();
                    c19964f2 = c19964f2;
                    c19964f = c19964f;
                    mediaEntity3 = mediaEntity4;
                    C7091D.m9617a(interfaceC4280iM4802d, strM27859c3, str8, null, imageUrl6, c7017y, 0.0f, null, null, z10, iM19468c6, (InterfaceC21222a) objMo31795A3, str9, false, zIsExplicit6, interfaceC25604n, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(593282258);
                    String title7 = mediaEntity4.getTitle();
                    interfaceC25604n2.mo31810P(-233105471);
                    subtitle = mediaEntity4.getSubtitle();
                    if (subtitle == null) {
                        interfaceC25604n2.mo31810P(1922064422);
                        mediaEntity2 = mediaEntity4;
                        if (mediaEntity2 instanceof RadioStation) {
                            radioStation = (RadioStation) mediaEntity2;
                        } else {
                            radioStation = null;
                        }
                        if (radioStation != null) {
                            streamingRadioSubType = null;
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (streamingRadioSubType != null) {
                            strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.radio_station);
                        } else {
                            strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.radio_station);
                        }
                        interfaceC25604n2.mo31804J();
                        str2 = strM6520s;
                    } else {
                        mediaEntity2 = mediaEntity4;
                        str2 = subtitle;
                    }
                    interfaceC25604n2.mo31804J();
                    mediaEntity3 = mediaEntity2;
                    C7168x0.m9642a(interfaceC4280iM4802d, null, null, title7, str2, null, mediaEntity2.getImageUrl(), null, c7017y, mediaEntity2.getImageAspectRatio(), null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C15582q0.m19468c(mediaEntity2), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                }
                interfaceC25604n2.mo31804J();
            } else if (C19981l.m26521c(type, Type.APPLE_CURATORS.getType())) {
                interfaceC25604n2.mo31810P(594042347);
                if (z11) {
                    interfaceC25604n2.mo31810P(594066310);
                    C7107L.m9623a(interfaceC4280iM4802d, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z10, mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), true, interfaceC25604n2, (i11 << 15) & 1879048192, C13449BR.showDescription, 332);
                    interfaceC25604n2.mo31804J();
                    mediaEntity = mediaEntity4;
                } else {
                    interfaceC25604n2.mo31810P(594645421);
                    mediaEntity = mediaEntity4;
                    C7168x0.m9642a(interfaceC4280iM4802d, null, null, mediaEntity4.getTitle(), mo7368d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c7017y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                }
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(594042347);
                if (z11) {
                    interfaceC25604n2.mo31810P(594066310);
                    C7107L.m9623a(interfaceC4280iM4802d, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z10, mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), true, interfaceC25604n2, (i11 << 15) & 1879048192, C13449BR.showDescription, 332);
                    interfaceC25604n2.mo31804J();
                    mediaEntity = mediaEntity4;
                } else {
                    interfaceC25604n2.mo31810P(594645421);
                    mediaEntity = mediaEntity4;
                    C7168x0.m9642a(interfaceC4280iM4802d, null, null, mediaEntity4.getTitle(), mo7368d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c7017y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509094);
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31804J();
                }
                interfaceC25604n2.mo31804J();
            }
            if (mo10806e()) {
                C25555V.m31752e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, c19964f, c19964f2, i10, ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a(), null), interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
        }
        interfaceC25604n2.mo31810P(588945110);
        if (z11) {
            interfaceC25604n2.mo31810P(588975366);
            c19964f2 = c19964f4;
            c19964f = c19964f3;
            mediaEntity3 = mediaEntity4;
            C7107L.m9623a(interfaceC4280iM4802d, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z10, mediaEntity4.isFavorite(), C15582q0.m19468c(mediaEntity4), true, interfaceC25604n2, (i11 << 15) & 1879048192, C13449BR.showDescription, 332);
            interfaceC25604n2.mo31804J();
        } else {
            c19964f = c19964f3;
            c19964f2 = c19964f4;
            mediaEntity3 = mediaEntity4;
            interfaceC25604n2.mo31810P(589548184);
            C7123b.m9630a(interfaceC4280iM4802d, null, mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), c7017y, false, null, C15582q0.m19468c(mediaEntity3), mediaEntity3.isFavorite(), null, null, null, 0, interfaceC25604n2, 0, 7778);
            interfaceC25604n2.mo31804J();
        }
        interfaceC25604n2.mo31804J();
        mediaEntity = mediaEntity3;
        if (mo10806e()) {
            C25555V.m31752e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, c19964f, c19964f2, i10, ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a(), null), interfaceC25604n2);
        }
        interfaceC25604n2.mo31804J();
    }

    /* JADX INFO: renamed from: b */
    public boolean mo10805b() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public String mo7368d(MediaEntity mediaEntity) {
        return mediaEntity.getSubtitle();
    }

    /* JADX INFO: renamed from: e */
    public boolean mo10806e() {
        return true;
    }
}
