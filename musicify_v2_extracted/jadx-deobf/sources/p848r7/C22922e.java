package p848r7;

import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p129G.C1477b;
import p155H4.C1894b;
import p195J3.C2495e;
import p212K.C2980U;
import p212K.C3061x;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5046A;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p438V0.C7017y;
import p449Vb.C7101I;
import p449Vb.C7103J;
import p449Vb.C7123b;
import p449Vb.C7162u0;
import p449Vb.C7168x0;
import p466W8.EnumC7427d;
import p529Zb.C8259f;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: r7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22922e extends C8259f {
    @Override // p529Zb.C8259f, p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, final int i10, final List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, final String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        String subtitle;
        MediaEntity mediaEntity;
        InterfaceC25604n.a.C26305a c26305a;
        int i12;
        int i13;
        InterfaceC25604n interfaceC25604n2;
        Integer trackCount;
        InterfaceC25604n.a.C26305a c26305a2;
        final C3932d c3932d;
        final String str2;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n.mo31810P(-2045703789);
        MediaEntity mediaEntity2 = entities.get(i10);
        final String type = mediaEntity2.getType();
        if (type == null) {
            interfaceC25604n.mo31804J();
            return;
        }
        final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n.mo31835y(C21471o0.f69655l);
        Type type2 = Type.ARTISTS;
        if (!type.equals(type2.getType())) {
            mediaEntity2.getContentType();
        }
        C7101I c7101iM9620a = C7103J.m9620a(interfaceC25604n);
        String artworkBGColor = mediaEntity2.getArtworkBGColor();
        C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
        interfaceC25604n.mo31810P(1654335687);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a3) {
            objMo31795A = C1894b.m3197b(interfaceC25604n);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1654330065);
        boolean z12 = true;
        int i14 = (i11 & 112) ^ 48;
        boolean zMo31797C = ((i14 > 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | ((((i11 & 29360128) ^ 12582912) > 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | interfaceC25604n.mo31797C(interfaceC18030a) | interfaceC25604n.mo31797C(entities);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == c26305a3) {
            objMo31795A2 = new InterfaceC21222a() { // from class: r7.a
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1654326358);
        boolean zMo31797C2 = ((((i11 & 3670016) ^ 1572864) > 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i14 > 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
        int i15 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
        boolean zMo31809O = zMo31797C2 | ((i15 > 536870912 && interfaceC25604n.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n.mo31809O(type);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A3 == c26305a3) {
            InterfaceC21222a interfaceC21222a2 = new InterfaceC21222a(i10, entities, this, type) { // from class: r7.b

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f76554b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ List f76555c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C22922e f76556d;

                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    Integer numValueOf = Integer.valueOf(this.f76554b);
                    this.f76556d.getClass();
                    this.f76553a.invoke(numValueOf, this.f76555c, ClickEvent.ClickTargetType.shelfItem);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(interfaceC21222a2);
            objMo31795A3 = interfaceC21222a2;
        }
        interfaceC25604n.mo31804J();
        int i16 = 32;
        InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) objMo31795A3, C13449BR.topBody);
        if (type.equals(type2.getType())) {
            interfaceC25604n.mo31810P(-255051182);
            mediaEntity = mediaEntity2;
            C7123b.m9630a(interfaceC4280iM4802d, null, mediaEntity2.getTitle(), mediaEntity2.getImageUrl(), c7017y, false, null, C15582q0.m19468c(mediaEntity2), mediaEntity.isFavorite(), null, c7101iM9620a, null, 0, interfaceC25604n, 0, 6754);
            interfaceC25604n2 = interfaceC25604n;
            interfaceC25604n2.mo31804J();
            c26305a = c26305a3;
            i13 = i14;
            i12 = i15;
        } else if (mediaEntity2.getContentType() == 37) {
            interfaceC25604n.mo31810P(-254559522);
            String title = mediaEntity2.getTitle();
            if (title == null) {
                title = "";
            }
            C7162u0.m9641a(interfaceC4280iM4802d, title, mediaEntity2.getImageUrl(), null, interfaceC25604n, 0);
            interfaceC25604n.mo31804J();
            c26305a = c26305a3;
            i16 = 32;
            i13 = i14;
            mediaEntity = mediaEntity2;
            i12 = i15;
            interfaceC25604n2 = interfaceC25604n;
        } else {
            interfaceC25604n.mo31810P(-254288551);
            interfaceC25604n.mo31810P(1654365661);
            if (C19981l.m26521c(((C5046A) interfaceC25604n.mo31835y(C5068n.f17236o)).f17179a, "other-versions")) {
                Attributes attributes = mediaEntity2.getAttributes();
                int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
                subtitle = C4303q.m6518q(R.plurals.song_number, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, interfaceC25604n);
            } else {
                subtitle = mediaEntity2.getSubtitle();
            }
            interfaceC25604n.mo31804J();
            mediaEntity = mediaEntity2;
            i16 = 32;
            c26305a = c26305a3;
            i12 = i15;
            String str3 = subtitle;
            i13 = i14;
            C7168x0.m9642a(interfaceC4280iM4802d, null, null, mediaEntity.getTitle(), str3, null, mediaEntity.getImageUrl(), null, c7017y, mediaEntity.getImageAspectRatio(), null, mediaEntity.isExplicit(), mediaEntity.isFavorite(), C15582q0.m19468c(mediaEntity), null, c7101iM9620a, 2, null, 0, interfaceC25604n, 0, 1572864, 410790);
            interfaceC25604n2 = interfaceC25604n;
            interfaceC25604n2.mo31804J();
        }
        C3932d f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
        String id2 = mediaEntity.getId();
        if (id2 != null) {
            String strM3980a = str != null ? C2495e.m3980a(id2, "#", str) : id2;
            Pair pair = new Pair(Integer.valueOf(i10), str);
            interfaceC25604n2.mo31810P(1654417118);
            boolean z13 = (i13 > i16 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == i16;
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (z13 || objMo31795A4 == c26305a) {
                objMo31795A4 = new InterfaceC21222a() { // from class: r7.c
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return "item index=" + i10;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A4;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1654420308);
            boolean zMo31797C3 = ((i13 > i16 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == i16) | interfaceC25604n2.mo31797C(mediaEntity) | interfaceC25604n2.mo31809O(id2) | ((((i11 & 458752) ^ 196608) > 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31797C(f27290a);
            if ((i12 <= 536870912 || !interfaceC25604n2.mo31809O(this)) && (i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                z12 = false;
            }
            boolean z14 = zMo31797C3 | z12;
            Object objMo31795A5 = interfaceC25604n2.mo31795A();
            if (z14 || objMo31795A5 == c26305a) {
                c26305a2 = c26305a;
                final MediaEntity mediaEntity3 = mediaEntity;
                c3932d = f27290a;
                str2 = id2;
                InterfaceC21222a interfaceC21222a4 = new InterfaceC21222a() { // from class: r7.d
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        MediaEntity mediaEntity4 = mediaEntity3;
                        this.getClass();
                        C5054I.m7347c(str2, i10, C8259f.m10804c(mediaEntity4), mediaEntity4.getContentType(), mediaEntity4.getKind(), mediaEntity4.getTitle(), str, null, false, null, c3932d, null, null, 7040);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(interfaceC21222a4);
                objMo31795A5 = interfaceC21222a4;
            } else {
                c3932d = f27290a;
                str2 = id2;
                c26305a2 = c26305a;
            }
            InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A5;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1654454186);
            boolean zMo31797C4 = interfaceC25604n2.mo31797C(c3932d) | interfaceC25604n2.mo31809O(strM3980a);
            Object objMo31795A6 = interfaceC25604n2.mo31795A();
            if (zMo31797C4 || objMo31795A6 == c26305a2) {
                objMo31795A6 = new C3061x(c3932d, 4, strM3980a);
                interfaceC25604n2.mo31830t(objMo31795A6);
            }
            interfaceC25604n2.mo31804J();
            C1477b.m2528b(c3932d, str2, pair, interfaceC21222a3, interfaceC21222a5, (InterfaceC21222a) objMo31795A6, interfaceC25604n2, 0, 0);
        }
        interfaceC25604n.mo31804J();
    }
}
