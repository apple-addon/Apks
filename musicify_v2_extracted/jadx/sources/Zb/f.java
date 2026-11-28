package Zb;

import K.U;
import Nj.G;
import Rb.I;
import Sb.W4;
import V0.C2558y;
import Vb.C2564b;
import Vb.D;
import Vb.J0;
import Vb.L;
import Vb.x0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4170q0;
import com.google.android.exoplayer2.C;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p020ai.r;
import p221k8.Z1;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p338q8.G0;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class f implements g {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.lockupfactory.BaseLockupFactory$Lockup$4", f = "BaseLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f28274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f28275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f28276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F<String> f28277d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ F<String> f28278e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f28279f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ N8.d f28280g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, f fVar, F<String> f10, F<String> f11, int i10, N8.d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28274a = str;
            this.f28275b = mediaEntity;
            this.f28276c = fVar;
            this.f28277d = f10;
            this.f28278e = f11;
            this.f28279f = i10;
            this.f28280g = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f28274a, this.f28275b, this.f28276c, this.f28277d, this.f28278e, this.f28279f, this.f28280g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaEntity mediaEntity = this.f28275b;
            String id2 = mediaEntity.getId();
            this.f28276c.getClass();
            String strC = f.c(mediaEntity);
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String title = mediaEntity.getTitle();
            String str = this.f28277d.f62969a;
            String str2 = this.f28278e.f62969a;
            N8.d dVar = this.f28280g;
            int i10 = this.f28279f;
            String str3 = this.f28274a;
            I.c(id2, i10, strC, contentType, kind, title, str3, str3, false, null, dVar, str, str2, 512);
            return Unit.f62964a;
        }
    }

    public static String c(MediaEntity entity) {
        kotlin.jvm.internal.l.g(entity, "entity");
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
    @Override // Zb.g
    public void a(O0.i modifier, final int i10, final List<? extends MediaEntity> entities, W8.d gridType, boolean z10, String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        boolean z12;
        boolean z13;
        boolean z14;
        int i12;
        C2558y c2558y;
        boolean z15;
        boolean z16;
        boolean zC;
        Object objA;
        boolean zO;
        Object objA2;
        O0.i iVarD;
        F f10;
        F f11;
        MediaEntity mediaEntity;
        String subtitle;
        MediaEntity mediaEntity2;
        String str2;
        MediaEntity mediaEntity3;
        RadioStation radioStation;
        String streamingRadioSubType;
        String strS;
        Attributes attributes;
        boolean zC2;
        Object objA3;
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
        boolean zC3;
        Object objA4;
        Attributes attributes2;
        StructuredAddress structuredAddress;
        final int i14;
        boolean z18;
        boolean zC4;
        Object objA5;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(gridType, "gridType");
        kotlin.jvm.internal.l.g(onClicked, "onClicked");
        kotlin.jvm.internal.l.g(onLongClicked, "onLongClicked");
        interfaceC6988n2.P(1935869719);
        MediaEntity mediaEntity4 = entities.get(i10);
        final p069d1.a aVar = (p069d1.a) interfaceC6988n2.y(C5675o0.l);
        final String type = mediaEntity4.getType();
        String artworkBGColor = mediaEntity4.getArtworkBGColor();
        C2558y c2558y2 = artworkBGColor != null ? new C2558y(F3.m.c(com.apple.android.music.utils.F.o(artworkBGColor))) : null;
        F f12 = new F();
        F f13 = new F();
        interfaceC6988n2.P(-1366480797);
        Object objA6 = interfaceC6988n2.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA6 == c0912a) {
            objA6 = H4.b.b(interfaceC6988n2);
        }
        Q.k kVar = (Q.k) objA6;
        interfaceC6988n2.J();
        interfaceC6988n2.P(-1366486919);
        boolean zC5 = interfaceC6988n2.C(aVar);
        int i15 = (i11 & 29360128) ^ 12582912;
        if (i15 <= 8388608 || !interfaceC6988n2.O(onLongClicked)) {
            z12 = zC5;
            if ((i11 & 12582912) != 8388608) {
                z13 = false;
            }
            z14 = z12 | z13;
            i12 = (i11 & 112) ^ 48;
            c2558y = c2558y2;
            if (i12 > 32 || !interfaceC6988n2.e(i10)) {
                z15 = z14;
                if ((i11 & 48) != 32) {
                    z16 = false;
                }
                zC = z15 | z16 | interfaceC6988n2.C(entities);
                objA = interfaceC6988n2.A();
                if (zC || objA == c0912a) {
                    objA = new p308oi.a() { // from class: Zb.a
                        @Override // p308oi.a
                        public final Object invoke() {
                            aVar.a(0);
                            onLongClicked.invoke(Integer.valueOf(i10), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar2 = (p308oi.a) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1366493060);
                zO = interfaceC6988n2.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(entities) | ((((i11 & 1879048192) ^ C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC6988n2.O(this)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912);
                objA2 = interfaceC6988n2.A();
                if (zO || objA2 == c0912a) {
                    p308oi.a aVar3 = new p308oi.a() { // from class: Zb.b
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
                    interfaceC6988n2.t(aVar3);
                    objA2 = aVar3;
                }
                interfaceC6988n2.J();
                iVarD = U.d(modifier, kVar, null, false, aVar2, (p308oi.a) objA2, BR.topBody);
                if (!kotlin.jvm.internal.l.c(type, Type.ARTISTS.getType())) {
                    f10 = f12;
                    f11 = f13;
                    if (kotlin.jvm.internal.l.c(type, Type.SONGS.getType())) {
                        interfaceC6988n2.P(590043657);
                        String title2 = mediaEntity4.getTitle();
                        String subtitle2 = mediaEntity4.getSubtitle();
                        String imageUrl = mediaEntity4.getImageUrl();
                        boolean zIsFavorite = mediaEntity4.isFavorite();
                        boolean zIsExplicit = mediaEntity4.isExplicit();
                        String id2 = mediaEntity4.getId();
                        p144gc.d dVarD = p144gc.d.d();
                        Context context = (Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b);
                        dVarD.getClass();
                        boolean zF = G0.F(mediaEntity4, !p144gc.d.c(context));
                        int iC = C4170q0.c(mediaEntity4);
                        W4 w10 = new W4(p423ue.a.l(mediaEntity4, 0, interfaceC6988n2, 0, 6), mediaEntity4.getContentType());
                        interfaceC6988n2.P(-1366416463);
                        boolean z19 = (i15 <= 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608;
                        if (i12 > 32) {
                            i14 = i10;
                            if (interfaceC6988n2.e(i14)) {
                                z18 = true;
                            }
                            zC4 = z19 | z18 | interfaceC6988n2.C(entities);
                            objA5 = interfaceC6988n2.A();
                            if (zC4 || objA5 == c0912a) {
                                objA5 = new p308oi.a() { // from class: Zb.c
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        onLongClicked.invoke(Integer.valueOf(i14), entities);
                                        return Unit.f62964a;
                                    }
                                };
                                interfaceC6988n2.t(objA5);
                            }
                            interfaceC6988n2.J();
                            mediaEntity = mediaEntity4;
                            J0.a(iVarD, null, id2, title2, subtitle2, null, null, imageUrl, c2558y, 0.0f, null, z10, zIsFavorite, zIsExplicit, zF, iC, (p308oi.a) objA5, w10, interfaceC6988n2, 0, (i11 >> 9) & 112, 263778);
                            interfaceC6988n2 = interfaceC6988n2;
                            interfaceC6988n2.J();
                        } else {
                            i14 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zC4 = z19 | z18 | interfaceC6988n2.C(entities);
                        objA5 = interfaceC6988n2.A();
                        if (zC4) {
                            objA5 = new p308oi.a() { // from class: Zb.c
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i14), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n2.t(objA5);
                        } else {
                            objA5 = new p308oi.a() { // from class: Zb.c
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i14), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n2.t(objA5);
                        }
                        interfaceC6988n2.J();
                        mediaEntity = mediaEntity4;
                        J0.a(iVarD, null, id2, title2, subtitle2, null, null, imageUrl, c2558y, 0.0f, null, z10, zIsFavorite, zIsExplicit, zF, iC, (p308oi.a) objA5, w10, interfaceC6988n2, 0, (i11 >> 9) & 112, 263778);
                        interfaceC6988n2 = interfaceC6988n2;
                        interfaceC6988n2.J();
                    } else if (kotlin.jvm.internal.l.c(type, Type.CONCERTS.getType())) {
                        interfaceC6988n2.P(591244566);
                        if (!(mediaEntity4 instanceof Concert)) {
                            interfaceC6988n2.J();
                            interfaceC6988n2.J();
                            return;
                        }
                        concert = (Concert) mediaEntity4;
                        startLocalDateTime = concert.getStartLocalDateTime();
                        if (startLocalDateTime == null) {
                            interfaceC6988n2.J();
                            interfaceC6988n2.J();
                            return;
                        }
                        displayName = startLocalDateTime.getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
                        String strO = C4153i.o((Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b), startLocalDateTime, false);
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
                        boolean zB = b();
                        interfaceC6988n2.P(-1366373327);
                        boolean z20 = (i15 <= 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608;
                        if (i12 > 32) {
                            i13 = i10;
                            if (interfaceC6988n2.e(i13)) {
                                z17 = true;
                            }
                            zC3 = z20 | z17 | interfaceC6988n2.C(entities);
                            objA4 = interfaceC6988n2.A();
                            if (zC3 || objA4 == c0912a) {
                                objA4 = new d(onLongClicked, i13, entities, 0);
                                interfaceC6988n2.t(objA4);
                            }
                            interfaceC6988n2.J();
                            Z1.a(iVarD, startLocalDateTime, city, title, str3, strO, z10, zB, (p308oi.a) objA4, interfaceC6988n2, (i11 << 6) & 3670016);
                            interfaceC6988n2.J();
                            mediaEntity = mediaEntity4;
                        } else {
                            i13 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        zC3 = z20 | z17 | interfaceC6988n2.C(entities);
                        objA4 = interfaceC6988n2.A();
                        if (zC3) {
                            objA4 = new d(onLongClicked, i13, entities, 0);
                            interfaceC6988n2.t(objA4);
                        } else {
                            objA4 = new d(onLongClicked, i13, entities, 0);
                            interfaceC6988n2.t(objA4);
                        }
                        interfaceC6988n2.J();
                        Z1.a(iVarD, startLocalDateTime, city, title, str3, strO, z10, zB, (p308oi.a) objA4, interfaceC6988n2, (i11 << 6) & 3670016);
                        interfaceC6988n2.J();
                        mediaEntity = mediaEntity4;
                    } else if (kotlin.jvm.internal.l.c(type, Type.STATIONS.getType())) {
                        interfaceC6988n2.P(592300550);
                        if (z11) {
                            interfaceC6988n2.P(592323676);
                            f10.f62969a = p300oa.g.a(mediaEntity4);
                            f11.f62969a = p300oa.g.b(mediaEntity4);
                            String strC = p300oa.g.c(mediaEntity4);
                            String str4 = (String) f11.f62969a;
                            String str5 = (String) f10.f62969a;
                            String imageUrl2 = mediaEntity4.getImageUrl();
                            int iC2 = C4170q0.c(mediaEntity4);
                            boolean zIsExplicit2 = mediaEntity4.isExplicit();
                            interfaceC6988n2.P(-1366340231);
                            zC2 = ((i15 <= 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(entities);
                            objA3 = interfaceC6988n2.A();
                            if (zC2 || objA3 == c0912a) {
                                objA3 = new e(onLongClicked, i10, entities, 0);
                                interfaceC6988n2.t(objA3);
                            }
                            interfaceC6988n2.J();
                            f11 = f11;
                            f10 = f10;
                            mediaEntity3 = mediaEntity4;
                            D.a(iVarD, strC, str4, null, imageUrl2, c2558y, 0.0f, null, null, z10, iC2, (p308oi.a) objA3, str5, false, zIsExplicit2, interfaceC6988n, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                            interfaceC6988n2 = interfaceC6988n;
                            interfaceC6988n2.J();
                        } else {
                            interfaceC6988n2.P(593282258);
                            String title3 = mediaEntity4.getTitle();
                            interfaceC6988n2.P(-233105471);
                            subtitle = mediaEntity4.getSubtitle();
                            if (subtitle == null) {
                                interfaceC6988n2.P(1922064422);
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
                                    strS = O1.q.s(interfaceC6988n2, R.string.radio_station);
                                } else {
                                    strS = null;
                                }
                                interfaceC6988n2.J();
                                str2 = strS;
                            } else {
                                mediaEntity2 = mediaEntity4;
                                str2 = subtitle;
                            }
                            interfaceC6988n2.J();
                            mediaEntity3 = mediaEntity2;
                            x0.a(iVarD, null, null, title3, str2, null, mediaEntity2.getImageUrl(), null, c2558y, mediaEntity2.getImageAspectRatio(), null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C4170q0.c(mediaEntity2), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                            interfaceC6988n2 = interfaceC6988n;
                            interfaceC6988n2.J();
                        }
                        interfaceC6988n2.J();
                    } else if (!kotlin.jvm.internal.l.c(type, Type.APPLE_CURATORS.getType()) || kotlin.jvm.internal.l.c(type, Type.CURATORS.getType())) {
                        interfaceC6988n2.P(594042347);
                        if (z11) {
                            interfaceC6988n2.P(594066310);
                            L.a(iVarD, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z10, mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), true, interfaceC6988n2, (i11 << 15) & 1879048192, BR.showDescription, 332);
                            interfaceC6988n2.J();
                            mediaEntity = mediaEntity4;
                        } else {
                            interfaceC6988n2.P(594645421);
                            mediaEntity = mediaEntity4;
                            x0.a(iVarD, null, null, mediaEntity4.getTitle(), d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c2558y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                            interfaceC6988n2 = interfaceC6988n;
                            interfaceC6988n2.J();
                        }
                        interfaceC6988n2.J();
                    } else {
                        interfaceC6988n2.P(595306589);
                        mediaEntity = mediaEntity4;
                        x0.a(iVarD, null, null, mediaEntity4.getTitle(), d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c2558y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.J();
                    }
                    if (e()) {
                        V.e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, f10, f11, i10, ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a(), null), interfaceC6988n2);
                    }
                    interfaceC6988n2.J();
                }
                interfaceC6988n2.P(588945110);
                if (z11) {
                    interfaceC6988n2.P(588975366);
                    f11 = f13;
                    f10 = f12;
                    mediaEntity3 = mediaEntity4;
                    L.a(iVarD, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z10, mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), true, interfaceC6988n2, (i11 << 15) & 1879048192, BR.showDescription, 332);
                    interfaceC6988n2.J();
                } else {
                    f10 = f12;
                    f11 = f13;
                    mediaEntity3 = mediaEntity4;
                    interfaceC6988n2.P(589548184);
                    C2564b.a(iVarD, null, mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), c2558y, false, null, C4170q0.c(mediaEntity3), mediaEntity3.isFavorite(), null, null, null, 0, interfaceC6988n2, 0, 7778);
                    interfaceC6988n2.J();
                }
                interfaceC6988n2.J();
                mediaEntity = mediaEntity3;
                if (e()) {
                    V.e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, f10, f11, i10, ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a(), null), interfaceC6988n2);
                }
                interfaceC6988n2.J();
            }
            z15 = z14;
            z16 = true;
            zC = z15 | z16 | interfaceC6988n2.C(entities);
            objA = interfaceC6988n2.A();
            if (zC) {
                objA = new p308oi.a() { // from class: Zb.a
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            } else {
                objA = new p308oi.a() { // from class: Zb.a
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            p308oi.a aVar4 = (p308oi.a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1366493060);
            zO = interfaceC6988n2.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(entities) | ((((i11 & 1879048192) ^ C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC6988n2.O(this)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912);
            objA2 = interfaceC6988n2.A();
            if (zO) {
                p308oi.a aVar5 = new p308oi.a() { // from class: Zb.b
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
                interfaceC6988n2.t(aVar5);
                objA2 = aVar5;
            } else {
                p308oi.a aVar6 = new p308oi.a() { // from class: Zb.b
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
                interfaceC6988n2.t(aVar6);
                objA2 = aVar6;
            }
            interfaceC6988n2.J();
            iVarD = U.d(modifier, kVar, null, false, aVar4, (p308oi.a) objA2, BR.topBody);
            if (!kotlin.jvm.internal.l.c(type, Type.ARTISTS.getType())) {
                f10 = f12;
                f11 = f13;
                if (kotlin.jvm.internal.l.c(type, Type.SONGS.getType())) {
                    interfaceC6988n2.P(590043657);
                    String title4 = mediaEntity4.getTitle();
                    String subtitle3 = mediaEntity4.getSubtitle();
                    String imageUrl3 = mediaEntity4.getImageUrl();
                    boolean zIsFavorite2 = mediaEntity4.isFavorite();
                    boolean zIsExplicit3 = mediaEntity4.isExplicit();
                    String id3 = mediaEntity4.getId();
                    p144gc.d dVarD2 = p144gc.d.d();
                    Context context2 = (Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b);
                    dVarD2.getClass();
                    boolean zF2 = G0.F(mediaEntity4, !p144gc.d.c(context2));
                    int iC3 = C4170q0.c(mediaEntity4);
                    W4 w11 = new W4(p423ue.a.l(mediaEntity4, 0, interfaceC6988n2, 0, 6), mediaEntity4.getContentType());
                    interfaceC6988n2.P(-1366416463);
                    if (i15 <= 8388608) {
                    }
                    if (i12 > 32) {
                        i14 = i10;
                        if (interfaceC6988n2.e(i14)) {
                            z18 = true;
                        }
                        zC4 = z19 | z18 | interfaceC6988n2.C(entities);
                        objA5 = interfaceC6988n2.A();
                        if (zC4) {
                            objA5 = new p308oi.a() { // from class: Zb.c
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i14), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n2.t(objA5);
                        } else {
                            objA5 = new p308oi.a() { // from class: Zb.c
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i14), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n2.t(objA5);
                        }
                        interfaceC6988n2.J();
                        mediaEntity = mediaEntity4;
                        J0.a(iVarD, null, id3, title4, subtitle3, null, null, imageUrl3, c2558y, 0.0f, null, z10, zIsFavorite2, zIsExplicit3, zF2, iC3, (p308oi.a) objA5, w11, interfaceC6988n2, 0, (i11 >> 9) & 112, 263778);
                        interfaceC6988n2 = interfaceC6988n2;
                        interfaceC6988n2.J();
                    } else {
                        i14 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zC4 = z19 | z18 | interfaceC6988n2.C(entities);
                    objA5 = interfaceC6988n2.A();
                    if (zC4) {
                        objA5 = new p308oi.a() { // from class: Zb.c
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i14), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA5);
                    } else {
                        objA5 = new p308oi.a() { // from class: Zb.c
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i14), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA5);
                    }
                    interfaceC6988n2.J();
                    mediaEntity = mediaEntity4;
                    J0.a(iVarD, null, id3, title4, subtitle3, null, null, imageUrl3, c2558y, 0.0f, null, z10, zIsFavorite2, zIsExplicit3, zF2, iC3, (p308oi.a) objA5, w11, interfaceC6988n2, 0, (i11 >> 9) & 112, 263778);
                    interfaceC6988n2 = interfaceC6988n2;
                    interfaceC6988n2.J();
                } else if (kotlin.jvm.internal.l.c(type, Type.CONCERTS.getType())) {
                    interfaceC6988n2.P(591244566);
                    if (!(mediaEntity4 instanceof Concert)) {
                        interfaceC6988n2.J();
                        interfaceC6988n2.J();
                        return;
                    }
                    concert = (Concert) mediaEntity4;
                    startLocalDateTime = concert.getStartLocalDateTime();
                    if (startLocalDateTime == null) {
                        interfaceC6988n2.J();
                        interfaceC6988n2.J();
                        return;
                    }
                    displayName = startLocalDateTime.getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
                    String strO2 = C4153i.o((Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b), startLocalDateTime, false);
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
                    boolean zB2 = b();
                    interfaceC6988n2.P(-1366373327);
                    if (i15 <= 8388608) {
                    }
                    if (i12 > 32) {
                        i13 = i10;
                        if (interfaceC6988n2.e(i13)) {
                            z17 = true;
                        }
                        zC3 = z20 | z17 | interfaceC6988n2.C(entities);
                        objA4 = interfaceC6988n2.A();
                        if (zC3) {
                            objA4 = new d(onLongClicked, i13, entities, 0);
                            interfaceC6988n2.t(objA4);
                        } else {
                            objA4 = new d(onLongClicked, i13, entities, 0);
                            interfaceC6988n2.t(objA4);
                        }
                        interfaceC6988n2.J();
                        Z1.a(iVarD, startLocalDateTime, city, title, str3, strO2, z10, zB2, (p308oi.a) objA4, interfaceC6988n2, (i11 << 6) & 3670016);
                        interfaceC6988n2.J();
                        mediaEntity = mediaEntity4;
                    } else {
                        i13 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    zC3 = z20 | z17 | interfaceC6988n2.C(entities);
                    objA4 = interfaceC6988n2.A();
                    if (zC3) {
                        objA4 = new d(onLongClicked, i13, entities, 0);
                        interfaceC6988n2.t(objA4);
                    } else {
                        objA4 = new d(onLongClicked, i13, entities, 0);
                        interfaceC6988n2.t(objA4);
                    }
                    interfaceC6988n2.J();
                    Z1.a(iVarD, startLocalDateTime, city, title, str3, strO2, z10, zB2, (p308oi.a) objA4, interfaceC6988n2, (i11 << 6) & 3670016);
                    interfaceC6988n2.J();
                    mediaEntity = mediaEntity4;
                } else if (kotlin.jvm.internal.l.c(type, Type.STATIONS.getType())) {
                    interfaceC6988n2.P(592300550);
                    if (z11) {
                        interfaceC6988n2.P(592323676);
                        f10.f62969a = p300oa.g.a(mediaEntity4);
                        f11.f62969a = p300oa.g.b(mediaEntity4);
                        String strC2 = p300oa.g.c(mediaEntity4);
                        String str6 = (String) f11.f62969a;
                        String str7 = (String) f10.f62969a;
                        String imageUrl4 = mediaEntity4.getImageUrl();
                        int iC4 = C4170q0.c(mediaEntity4);
                        boolean zIsExplicit4 = mediaEntity4.isExplicit();
                        interfaceC6988n2.P(-1366340231);
                        zC2 = ((i15 <= 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(entities);
                        objA3 = interfaceC6988n2.A();
                        if (zC2) {
                            objA3 = new e(onLongClicked, i10, entities, 0);
                            interfaceC6988n2.t(objA3);
                        } else {
                            objA3 = new e(onLongClicked, i10, entities, 0);
                            interfaceC6988n2.t(objA3);
                        }
                        interfaceC6988n2.J();
                        f11 = f11;
                        f10 = f10;
                        mediaEntity3 = mediaEntity4;
                        D.a(iVarD, strC2, str6, null, imageUrl4, c2558y, 0.0f, null, null, z10, iC4, (p308oi.a) objA3, str7, false, zIsExplicit4, interfaceC6988n, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.J();
                    } else {
                        interfaceC6988n2.P(593282258);
                        String title5 = mediaEntity4.getTitle();
                        interfaceC6988n2.P(-233105471);
                        subtitle = mediaEntity4.getSubtitle();
                        if (subtitle == null) {
                            interfaceC6988n2.P(1922064422);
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
                                strS = O1.q.s(interfaceC6988n2, R.string.radio_station);
                            } else {
                                strS = O1.q.s(interfaceC6988n2, R.string.radio_station);
                            }
                            interfaceC6988n2.J();
                            str2 = strS;
                        } else {
                            mediaEntity2 = mediaEntity4;
                            str2 = subtitle;
                        }
                        interfaceC6988n2.J();
                        mediaEntity3 = mediaEntity2;
                        x0.a(iVarD, null, null, title5, str2, null, mediaEntity2.getImageUrl(), null, c2558y, mediaEntity2.getImageAspectRatio(), null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C4170q0.c(mediaEntity2), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.J();
                    }
                    interfaceC6988n2.J();
                } else if (kotlin.jvm.internal.l.c(type, Type.APPLE_CURATORS.getType())) {
                    interfaceC6988n2.P(594042347);
                    if (z11) {
                        interfaceC6988n2.P(594066310);
                        L.a(iVarD, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z10, mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), true, interfaceC6988n2, (i11 << 15) & 1879048192, BR.showDescription, 332);
                        interfaceC6988n2.J();
                        mediaEntity = mediaEntity4;
                    } else {
                        interfaceC6988n2.P(594645421);
                        mediaEntity = mediaEntity4;
                        x0.a(iVarD, null, null, mediaEntity4.getTitle(), d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c2558y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.J();
                    }
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(594042347);
                    if (z11) {
                        interfaceC6988n2.P(594066310);
                        L.a(iVarD, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z10, mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), true, interfaceC6988n2, (i11 << 15) & 1879048192, BR.showDescription, 332);
                        interfaceC6988n2.J();
                        mediaEntity = mediaEntity4;
                    } else {
                        interfaceC6988n2.P(594645421);
                        mediaEntity = mediaEntity4;
                        x0.a(iVarD, null, null, mediaEntity4.getTitle(), d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c2558y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.J();
                    }
                    interfaceC6988n2.J();
                }
                if (e()) {
                    V.e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, f10, f11, i10, ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a(), null), interfaceC6988n2);
                }
                interfaceC6988n2.J();
            }
            interfaceC6988n2.P(588945110);
            if (z11) {
                interfaceC6988n2.P(588975366);
                f11 = f13;
                f10 = f12;
                mediaEntity3 = mediaEntity4;
                L.a(iVarD, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z10, mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), true, interfaceC6988n2, (i11 << 15) & 1879048192, BR.showDescription, 332);
                interfaceC6988n2.J();
            } else {
                f10 = f12;
                f11 = f13;
                mediaEntity3 = mediaEntity4;
                interfaceC6988n2.P(589548184);
                C2564b.a(iVarD, null, mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), c2558y, false, null, C4170q0.c(mediaEntity3), mediaEntity3.isFavorite(), null, null, null, 0, interfaceC6988n2, 0, 7778);
                interfaceC6988n2.J();
            }
            interfaceC6988n2.J();
            mediaEntity = mediaEntity3;
            if (e()) {
                V.e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, f10, f11, i10, ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a(), null), interfaceC6988n2);
            }
            interfaceC6988n2.J();
        }
        z12 = zC5;
        z13 = true;
        z14 = z12 | z13;
        i12 = (i11 & 112) ^ 48;
        c2558y = c2558y2;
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
        zC = z15 | z16 | interfaceC6988n2.C(entities);
        objA = interfaceC6988n2.A();
        if (zC) {
            objA = new p308oi.a() { // from class: Zb.a
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n2.t(objA);
        } else {
            objA = new p308oi.a() { // from class: Zb.a
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n2.t(objA);
        }
        p308oi.a aVar7 = (p308oi.a) objA;
        interfaceC6988n2.J();
        interfaceC6988n2.P(-1366493060);
        zO = interfaceC6988n2.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(entities) | ((((i11 & 1879048192) ^ C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC6988n2.O(this)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912);
        objA2 = interfaceC6988n2.A();
        if (zO) {
            p308oi.a aVar8 = new p308oi.a() { // from class: Zb.b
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
            interfaceC6988n2.t(aVar8);
            objA2 = aVar8;
        } else {
            p308oi.a aVar9 = new p308oi.a() { // from class: Zb.b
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
            interfaceC6988n2.t(aVar9);
            objA2 = aVar9;
        }
        interfaceC6988n2.J();
        iVarD = U.d(modifier, kVar, null, false, aVar7, (p308oi.a) objA2, BR.topBody);
        if (!kotlin.jvm.internal.l.c(type, Type.ARTISTS.getType())) {
            f10 = f12;
            f11 = f13;
            if (kotlin.jvm.internal.l.c(type, Type.SONGS.getType())) {
                interfaceC6988n2.P(590043657);
                String title6 = mediaEntity4.getTitle();
                String subtitle4 = mediaEntity4.getSubtitle();
                String imageUrl5 = mediaEntity4.getImageUrl();
                boolean zIsFavorite3 = mediaEntity4.isFavorite();
                boolean zIsExplicit5 = mediaEntity4.isExplicit();
                String id4 = mediaEntity4.getId();
                p144gc.d dVarD3 = p144gc.d.d();
                Context context3 = (Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b);
                dVarD3.getClass();
                boolean zF3 = G0.F(mediaEntity4, !p144gc.d.c(context3));
                int iC5 = C4170q0.c(mediaEntity4);
                W4 w12 = new W4(p423ue.a.l(mediaEntity4, 0, interfaceC6988n2, 0, 6), mediaEntity4.getContentType());
                interfaceC6988n2.P(-1366416463);
                if (i15 <= 8388608) {
                }
                if (i12 > 32) {
                    i14 = i10;
                    if (interfaceC6988n2.e(i14)) {
                        z18 = true;
                    }
                    zC4 = z19 | z18 | interfaceC6988n2.C(entities);
                    objA5 = interfaceC6988n2.A();
                    if (zC4) {
                        objA5 = new p308oi.a() { // from class: Zb.c
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i14), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA5);
                    } else {
                        objA5 = new p308oi.a() { // from class: Zb.c
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i14), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA5);
                    }
                    interfaceC6988n2.J();
                    mediaEntity = mediaEntity4;
                    J0.a(iVarD, null, id4, title6, subtitle4, null, null, imageUrl5, c2558y, 0.0f, null, z10, zIsFavorite3, zIsExplicit5, zF3, iC5, (p308oi.a) objA5, w12, interfaceC6988n2, 0, (i11 >> 9) & 112, 263778);
                    interfaceC6988n2 = interfaceC6988n2;
                    interfaceC6988n2.J();
                } else {
                    i14 = i10;
                }
                if ((i11 & 48) == 32) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zC4 = z19 | z18 | interfaceC6988n2.C(entities);
                objA5 = interfaceC6988n2.A();
                if (zC4) {
                    objA5 = new p308oi.a() { // from class: Zb.c
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i14), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA5);
                } else {
                    objA5 = new p308oi.a() { // from class: Zb.c
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i14), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA5);
                }
                interfaceC6988n2.J();
                mediaEntity = mediaEntity4;
                J0.a(iVarD, null, id4, title6, subtitle4, null, null, imageUrl5, c2558y, 0.0f, null, z10, zIsFavorite3, zIsExplicit5, zF3, iC5, (p308oi.a) objA5, w12, interfaceC6988n2, 0, (i11 >> 9) & 112, 263778);
                interfaceC6988n2 = interfaceC6988n2;
                interfaceC6988n2.J();
            } else if (kotlin.jvm.internal.l.c(type, Type.CONCERTS.getType())) {
                interfaceC6988n2.P(591244566);
                if (!(mediaEntity4 instanceof Concert)) {
                    interfaceC6988n2.J();
                    interfaceC6988n2.J();
                    return;
                }
                concert = (Concert) mediaEntity4;
                startLocalDateTime = concert.getStartLocalDateTime();
                if (startLocalDateTime == null) {
                    interfaceC6988n2.J();
                    interfaceC6988n2.J();
                    return;
                }
                displayName = startLocalDateTime.getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
                String strO3 = C4153i.o((Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b), startLocalDateTime, false);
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
                boolean zB3 = b();
                interfaceC6988n2.P(-1366373327);
                if (i15 <= 8388608) {
                }
                if (i12 > 32) {
                    i13 = i10;
                    if (interfaceC6988n2.e(i13)) {
                        z17 = true;
                    }
                    zC3 = z20 | z17 | interfaceC6988n2.C(entities);
                    objA4 = interfaceC6988n2.A();
                    if (zC3) {
                        objA4 = new d(onLongClicked, i13, entities, 0);
                        interfaceC6988n2.t(objA4);
                    } else {
                        objA4 = new d(onLongClicked, i13, entities, 0);
                        interfaceC6988n2.t(objA4);
                    }
                    interfaceC6988n2.J();
                    Z1.a(iVarD, startLocalDateTime, city, title, str3, strO3, z10, zB3, (p308oi.a) objA4, interfaceC6988n2, (i11 << 6) & 3670016);
                    interfaceC6988n2.J();
                    mediaEntity = mediaEntity4;
                } else {
                    i13 = i10;
                }
                if ((i11 & 48) == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zC3 = z20 | z17 | interfaceC6988n2.C(entities);
                objA4 = interfaceC6988n2.A();
                if (zC3) {
                    objA4 = new d(onLongClicked, i13, entities, 0);
                    interfaceC6988n2.t(objA4);
                } else {
                    objA4 = new d(onLongClicked, i13, entities, 0);
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                Z1.a(iVarD, startLocalDateTime, city, title, str3, strO3, z10, zB3, (p308oi.a) objA4, interfaceC6988n2, (i11 << 6) & 3670016);
                interfaceC6988n2.J();
                mediaEntity = mediaEntity4;
            } else if (kotlin.jvm.internal.l.c(type, Type.STATIONS.getType())) {
                interfaceC6988n2.P(592300550);
                if (z11) {
                    interfaceC6988n2.P(592323676);
                    f10.f62969a = p300oa.g.a(mediaEntity4);
                    f11.f62969a = p300oa.g.b(mediaEntity4);
                    String strC3 = p300oa.g.c(mediaEntity4);
                    String str8 = (String) f11.f62969a;
                    String str9 = (String) f10.f62969a;
                    String imageUrl6 = mediaEntity4.getImageUrl();
                    int iC6 = C4170q0.c(mediaEntity4);
                    boolean zIsExplicit6 = mediaEntity4.isExplicit();
                    interfaceC6988n2.P(-1366340231);
                    zC2 = ((i15 <= 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i12 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(entities);
                    objA3 = interfaceC6988n2.A();
                    if (zC2) {
                        objA3 = new e(onLongClicked, i10, entities, 0);
                        interfaceC6988n2.t(objA3);
                    } else {
                        objA3 = new e(onLongClicked, i10, entities, 0);
                        interfaceC6988n2.t(objA3);
                    }
                    interfaceC6988n2.J();
                    f11 = f11;
                    f10 = f10;
                    mediaEntity3 = mediaEntity4;
                    D.a(iVarD, strC3, str8, null, imageUrl6, c2558y, 0.0f, null, null, z10, iC6, (p308oi.a) objA3, str9, false, zIsExplicit6, interfaceC6988n, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(593282258);
                    String title7 = mediaEntity4.getTitle();
                    interfaceC6988n2.P(-233105471);
                    subtitle = mediaEntity4.getSubtitle();
                    if (subtitle == null) {
                        interfaceC6988n2.P(1922064422);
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
                            strS = O1.q.s(interfaceC6988n2, R.string.radio_station);
                        } else {
                            strS = O1.q.s(interfaceC6988n2, R.string.radio_station);
                        }
                        interfaceC6988n2.J();
                        str2 = strS;
                    } else {
                        mediaEntity2 = mediaEntity4;
                        str2 = subtitle;
                    }
                    interfaceC6988n2.J();
                    mediaEntity3 = mediaEntity2;
                    x0.a(iVarD, null, null, title7, str2, null, mediaEntity2.getImageUrl(), null, c2558y, mediaEntity2.getImageAspectRatio(), null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C4170q0.c(mediaEntity2), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                }
                interfaceC6988n2.J();
            } else if (kotlin.jvm.internal.l.c(type, Type.APPLE_CURATORS.getType())) {
                interfaceC6988n2.P(594042347);
                if (z11) {
                    interfaceC6988n2.P(594066310);
                    L.a(iVarD, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z10, mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), true, interfaceC6988n2, (i11 << 15) & 1879048192, BR.showDescription, 332);
                    interfaceC6988n2.J();
                    mediaEntity = mediaEntity4;
                } else {
                    interfaceC6988n2.P(594645421);
                    mediaEntity = mediaEntity4;
                    x0.a(iVarD, null, null, mediaEntity4.getTitle(), d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c2558y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                }
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(594042347);
                if (z11) {
                    interfaceC6988n2.P(594066310);
                    L.a(iVarD, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z10, mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), true, interfaceC6988n2, (i11 << 15) & 1879048192, BR.showDescription, 332);
                    interfaceC6988n2.J();
                    mediaEntity = mediaEntity4;
                } else {
                    interfaceC6988n2.P(594645421);
                    mediaEntity = mediaEntity4;
                    x0.a(iVarD, null, null, mediaEntity4.getTitle(), d(mediaEntity4), null, mediaEntity4.getImageUrl(), null, c2558y, mediaEntity4.getImageAspectRatio(), null, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509094);
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.J();
                }
                interfaceC6988n2.J();
            }
            if (e()) {
                V.e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, f10, f11, i10, ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a(), null), interfaceC6988n2);
            }
            interfaceC6988n2.J();
        }
        interfaceC6988n2.P(588945110);
        if (z11) {
            interfaceC6988n2.P(588975366);
            f11 = f13;
            f10 = f12;
            mediaEntity3 = mediaEntity4;
            L.a(iVarD, mediaEntity4.getTitle(), null, null, mediaEntity4.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z10, mediaEntity4.isFavorite(), C4170q0.c(mediaEntity4), true, interfaceC6988n2, (i11 << 15) & 1879048192, BR.showDescription, 332);
            interfaceC6988n2.J();
        } else {
            f10 = f12;
            f11 = f13;
            mediaEntity3 = mediaEntity4;
            interfaceC6988n2.P(589548184);
            C2564b.a(iVarD, null, mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), c2558y, false, null, C4170q0.c(mediaEntity3), mediaEntity3.isFavorite(), null, null, null, 0, interfaceC6988n2, 0, 7778);
            interfaceC6988n2.J();
        }
        interfaceC6988n2.J();
        mediaEntity = mediaEntity3;
        if (e()) {
            V.e(mediaEntity.getId(), Integer.valueOf(i10), Boolean.valueOf(z11), new a(str, mediaEntity, this, f10, f11, i10, ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a(), null), interfaceC6988n2);
        }
        interfaceC6988n2.J();
    }

    public boolean b() {
        return false;
    }

    public String d(MediaEntity mediaEntity) {
        return mediaEntity.getSubtitle();
    }

    public boolean e() {
        return true;
    }
}
