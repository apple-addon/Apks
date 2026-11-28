package p357r7;

import F3.m;
import H4.b;
import J3.C1334e;
import K.C1567x;
import K.U;
import O0.i;
import Q.k;
import Rb.A;
import Rb.n;
import V0.C2558y;
import Vb.C2564b;
import Vb.I;
import Vb.J;
import Vb.u0;
import Vb.x0;
import W8.d;
import Zb.f;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p069d1.a;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends f {
    @Override // Zb.f, Zb.g
    public final void a(i modifier, final int i10, final List<? extends MediaEntity> entities, d gridType, boolean z10, final String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        String subtitle;
        MediaEntity mediaEntity;
        InterfaceC6988n.a.C0912a c0912a;
        int i12;
        int i13;
        InterfaceC6988n interfaceC6988n2;
        Integer trackCount;
        InterfaceC6988n.a.C0912a c0912a2;
        final N8.d dVar;
        final String str2;
        l.g(modifier, "modifier");
        l.g(entities, "entities");
        l.g(gridType, "gridType");
        l.g(onClicked, "onClicked");
        l.g(onLongClicked, "onLongClicked");
        interfaceC6988n.P(-2045703789);
        MediaEntity mediaEntity2 = entities.get(i10);
        final String type = mediaEntity2.getType();
        if (type == null) {
            interfaceC6988n.J();
            return;
        }
        final a aVar = (a) interfaceC6988n.y(C5675o0.l);
        Type type2 = Type.ARTISTS;
        if (!type.equals(type2.getType())) {
            mediaEntity2.getContentType();
        }
        I iA = J.a(interfaceC6988n);
        String artworkBGColor = mediaEntity2.getArtworkBGColor();
        C2558y c2558y = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
        interfaceC6988n.P(1654335687);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
        if (objA == c0912a3) {
            objA = b.b(interfaceC6988n);
        }
        k kVar = (k) objA;
        interfaceC6988n.J();
        interfaceC6988n.P(1654330065);
        boolean z12 = true;
        int i14 = (i11 & 112) ^ 48;
        boolean zC = ((i14 > 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | ((((i11 & 29360128) ^ 12582912) > 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | interfaceC6988n.C(aVar) | interfaceC6988n.C(entities);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == c0912a3) {
            objA2 = new p308oi.a() { // from class: r7.a
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA2);
        }
        p308oi.a aVar2 = (p308oi.a) objA2;
        interfaceC6988n.J();
        interfaceC6988n.P(1654326358);
        boolean zC2 = ((((i11 & 3670016) ^ 1572864) > 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i14 > 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
        int i15 = (i11 & 1879048192) ^ C.ENCODING_PCM_32BIT;
        boolean zO = zC2 | ((i15 > 536870912 && interfaceC6988n.O(this)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n.O(type);
        Object objA3 = interfaceC6988n.A();
        if (zO || objA3 == c0912a3) {
            p308oi.a aVar3 = new p308oi.a(i10, entities, this, type) { // from class: r7.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f74832b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ List f74833c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ e f74834d;

                @Override // p308oi.a
                public final Object invoke() {
                    Integer numValueOf = Integer.valueOf(this.f74832b);
                    this.f74834d.getClass();
                    this.f74831a.invoke(numValueOf, this.f74833c, ClickEvent.ClickTargetType.shelfItem);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(aVar3);
            objA3 = aVar3;
        }
        interfaceC6988n.J();
        int i16 = 32;
        i iVarD = U.d(modifier, kVar, null, false, aVar2, (p308oi.a) objA3, BR.topBody);
        if (type.equals(type2.getType())) {
            interfaceC6988n.P(-255051182);
            mediaEntity = mediaEntity2;
            C2564b.a(iVarD, null, mediaEntity2.getTitle(), mediaEntity2.getImageUrl(), c2558y, false, null, C4170q0.c(mediaEntity2), mediaEntity.isFavorite(), null, iA, null, 0, interfaceC6988n, 0, 6754);
            interfaceC6988n2 = interfaceC6988n;
            interfaceC6988n2.J();
            c0912a = c0912a3;
            i13 = i14;
            i12 = i15;
        } else if (mediaEntity2.getContentType() == 37) {
            interfaceC6988n.P(-254559522);
            String title = mediaEntity2.getTitle();
            if (title == null) {
                title = "";
            }
            u0.a(iVarD, title, mediaEntity2.getImageUrl(), null, interfaceC6988n, 0);
            interfaceC6988n.J();
            c0912a = c0912a3;
            i16 = 32;
            i13 = i14;
            mediaEntity = mediaEntity2;
            i12 = i15;
            interfaceC6988n2 = interfaceC6988n;
        } else {
            interfaceC6988n.P(-254288551);
            interfaceC6988n.P(1654365661);
            if (l.c(((A) interfaceC6988n.y(n.f17019o)).f16963a, "other-versions")) {
                Attributes attributes = mediaEntity2.getAttributes();
                int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
                subtitle = O1.q.q(R.plurals.song_number, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, interfaceC6988n);
            } else {
                subtitle = mediaEntity2.getSubtitle();
            }
            interfaceC6988n.J();
            mediaEntity = mediaEntity2;
            i16 = 32;
            c0912a = c0912a3;
            i12 = i15;
            String str3 = subtitle;
            i13 = i14;
            x0.a(iVarD, null, null, mediaEntity.getTitle(), str3, null, mediaEntity.getImageUrl(), null, c2558y, mediaEntity.getImageAspectRatio(), null, mediaEntity.isExplicit(), mediaEntity.isFavorite(), C4170q0.c(mediaEntity), null, iA, 2, null, 0, interfaceC6988n, 0, 1572864, 410790);
            interfaceC6988n2 = interfaceC6988n;
            interfaceC6988n2.J();
        }
        N8.d f26924a = ((N8.q) interfaceC6988n2.y(n.f17014i)).getF26924a();
        String id2 = mediaEntity.getId();
        if (id2 != null) {
            String strA = str != null ? C1334e.a(id2, "#", str) : id2;
            Pair pair = new Pair(Integer.valueOf(i10), str);
            interfaceC6988n2.P(1654417118);
            boolean z13 = (i13 > i16 && interfaceC6988n2.e(i10)) || (i11 & 48) == i16;
            Object objA4 = interfaceC6988n2.A();
            if (z13 || objA4 == c0912a) {
                objA4 = new p308oi.a() { // from class: r7.c
                    @Override // p308oi.a
                    public final Object invoke() {
                        return "item index=" + i10;
                    }
                };
                interfaceC6988n2.t(objA4);
            }
            p308oi.a aVar4 = (p308oi.a) objA4;
            interfaceC6988n2.J();
            interfaceC6988n2.P(1654420308);
            boolean zC3 = ((i13 > i16 && interfaceC6988n2.e(i10)) || (i11 & 48) == i16) | interfaceC6988n2.C(mediaEntity) | interfaceC6988n2.O(id2) | ((((i11 & 458752) ^ 196608) > 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.C(f26924a);
            if ((i12 <= 536870912 || !interfaceC6988n2.O(this)) && (i11 & C.ENCODING_PCM_32BIT) != 536870912) {
                z12 = false;
            }
            boolean z14 = zC3 | z12;
            Object objA5 = interfaceC6988n2.A();
            if (z14 || objA5 == c0912a) {
                c0912a2 = c0912a;
                final MediaEntity mediaEntity3 = mediaEntity;
                dVar = f26924a;
                str2 = id2;
                p308oi.a aVar5 = new p308oi.a() { // from class: r7.d
                    @Override // p308oi.a
                    public final Object invoke() {
                        MediaEntity mediaEntity4 = mediaEntity3;
                        this.getClass();
                        Rb.I.c(str2, i10, f.c(mediaEntity4), mediaEntity4.getContentType(), mediaEntity4.getKind(), mediaEntity4.getTitle(), str, null, false, null, dVar, null, null, 7040);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(aVar5);
                objA5 = aVar5;
            } else {
                dVar = f26924a;
                str2 = id2;
                c0912a2 = c0912a;
            }
            p308oi.a aVar6 = (p308oi.a) objA5;
            interfaceC6988n2.J();
            interfaceC6988n2.P(1654454186);
            boolean zC4 = interfaceC6988n2.C(dVar) | interfaceC6988n2.O(strA);
            Object objA6 = interfaceC6988n2.A();
            if (zC4 || objA6 == c0912a2) {
                objA6 = new C1567x(dVar, 4, strA);
                interfaceC6988n2.t(objA6);
            }
            interfaceC6988n2.J();
            G.b.b(dVar, str2, pair, aVar4, aVar6, (p308oi.a) objA6, interfaceC6988n2, 0, 0);
        }
        interfaceC6988n.J();
    }
}
