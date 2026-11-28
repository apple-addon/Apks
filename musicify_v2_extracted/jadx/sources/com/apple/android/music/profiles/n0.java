package com.apple.android.music.profiles;

import J3.C1344j;
import V0.C2558y;
import Vb.q0;
import Vb.x0;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<String> f47801a = G.b.m(BaseProfileEpoxyController.RL_LATEST_RELEASES);

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ProfileLockupFactory$Lockup$1$1", f = "ProfileLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f47802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n0 f47803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f47804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f47805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f47806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, n0 n0Var, int i10, String str, N8.d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47802a = mediaEntity;
            this.f47803b = n0Var;
            this.f47804c = i10;
            this.f47805d = str;
            this.f47806e = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47802a, this.f47803b, this.f47804c, this.f47805d, this.f47806e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            MediaEntity mediaEntity = this.f47802a;
            String id2 = mediaEntity.getId();
            Set<String> set = n0.f47801a;
            this.f47803b.getClass();
            Rb.I.c(id2, this.f47804c, Zb.f.c(mediaEntity), mediaEntity.getContentType(), mediaEntity.getKind(), mediaEntity.getTitle(), this.f47805d, null, false, null, this.f47806e, null, null, 6784);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x029a  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c1 A[PHI: r4
      0x03c1: PHI (r4v14 java.lang.String) = (r4v12 java.lang.String), (r4v15 java.lang.String) binds: [B:203:0x03bf, B:199:0x03b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:209:0x03d4  */
    @Override // Zb.f, Zb.g
    public final void a(O0.i modifier, int i10, List<? extends MediaEntity> entities, W8.d gridType, boolean z10, String str, final p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        int i12;
        boolean z12;
        boolean z13;
        n0 n0Var;
        int i13;
        MediaEntity mediaEntity;
        String str2;
        boolean z14;
        boolean zC;
        Object objA;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities2;
        Object g0Var;
        final ArrayList arrayList;
        final MediaEntity mediaEntity2;
        String title;
        EditorialNotes editorialNotes;
        String str3;
        boolean z15;
        Attributes attributes;
        EditorialNotes editorialNotes2;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities3;
        MediaEntity mediaEntity3;
        String editorialElementKind;
        final int i14 = i10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(gridType, "gridType");
        kotlin.jvm.internal.l.g(onClicked, "onClicked");
        kotlin.jvm.internal.l.g(onLongClicked, "onLongClicked");
        interfaceC6988n2.P(724058291);
        MediaEntity mediaEntity4 = entities.get(i14);
        boolean z16 = mediaEntity4 instanceof EditorialElement;
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        String str4 = "contents";
        if (z16) {
            interfaceC6988n2.P(1263193280);
            Attributes attributes2 = mediaEntity4.getAttributes();
            Integer numValueOf = (attributes2 == null || (editorialElementKind = attributes2.getEditorialElementKind()) == null) ? null : Integer.valueOf(Integer.parseInt(editorialElementKind));
            List<? extends MediaEntity> list = entities;
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(list, 10));
            for (MediaEntity mediaEntity5 : list) {
                EditorialElement editorialElement = mediaEntity5 instanceof EditorialElement ? (EditorialElement) mediaEntity5 : null;
                if (editorialElement != null && (relationships2 = editorialElement.getRelationships()) != null && (relationship2 = relationships2.get("contents")) != null && (entities3 = relationship2.getEntities()) != null && (mediaEntity3 = (MediaEntity) p042bi.n.S(entities3)) != null) {
                    mediaEntity5 = mediaEntity3;
                }
                arrayList2.add(mediaEntity5);
            }
            MediaEntity mediaEntity6 = (MediaEntity) arrayList2.get(i14);
            if ((numValueOf != null && numValueOf.intValue() == 317) || (numValueOf != null && numValueOf.intValue() == 320)) {
                interfaceC6988n2.P(1263686180);
                p069d1.a aVar = (p069d1.a) interfaceC6988n2.y(C5675o0.l);
                String artworkBGColor = mediaEntity6.getArtworkBGColor();
                C2558y c2558y = artworkBGColor != null ? new C2558y(F3.m.c(com.apple.android.music.utils.F.o(artworkBGColor))) : null;
                O0.i.a aVar2 = O0.i.a.f14365a;
                interfaceC6988n2.P(-236306267);
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    objA2 = H4.b.b(interfaceC6988n2);
                }
                Q.k kVar = (Q.k) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-236314106);
                int i15 = (i11 & 112) ^ 48;
                boolean zC2 = interfaceC6988n2.C(aVar) | ((((i11 & 29360128) ^ 12582912) > 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i15 > 32 && interfaceC6988n2.e(i14)) || (i11 & 48) == 32) | interfaceC6988n2.C(arrayList2);
                Object objA3 = interfaceC6988n2.A();
                if (zC2 || objA3 == c0912a) {
                    g0Var = new g0(aVar, onLongClicked, i14, arrayList2, 0);
                    i14 = i14;
                    arrayList = arrayList2;
                    interfaceC6988n2.t(g0Var);
                } else {
                    arrayList = arrayList2;
                    g0Var = objA3;
                }
                p308oi.a aVar3 = (p308oi.a) g0Var;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-236320023);
                boolean zC3 = ((((i11 & 3670016) ^ 1572864) > 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i15 > 32 && interfaceC6988n2.e(i14)) || (i11 & 48) == 32) | interfaceC6988n2.C(arrayList) | ((((i11 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) > 536870912 && interfaceC6988n2.O(this)) || (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity6);
                Object objA4 = interfaceC6988n2.A();
                if (zC3 || objA4 == c0912a) {
                    mediaEntity2 = mediaEntity6;
                    p308oi.a aVar4 = new p308oi.a() { // from class: com.apple.android.music.profiles.h0
                        @Override // p308oi.a
                        public final Object invoke() {
                            Integer numValueOf2 = Integer.valueOf(i14);
                            mediaEntity2.getType();
                            this.getClass();
                            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            onClicked.invoke(numValueOf2, arrayList, clickTargetType);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(aVar4);
                    objA4 = aVar4;
                } else {
                    mediaEntity2 = mediaEntity6;
                }
                interfaceC6988n2.J();
                O0.i iVarD = K.U.d(aVar2, kVar, null, false, aVar3, (p308oi.a) objA4, BR.topBody);
                Attributes attributes3 = mediaEntity4.getAttributes();
                String designBadge = attributes3 != null ? attributes3.getDesignBadge() : null;
                Attributes attributes4 = mediaEntity4.getAttributes();
                if (attributes4 == null || (title = attributes4.getDesignTag()) == null) {
                    title = mediaEntity2.getTitle();
                }
                Attributes attributes5 = mediaEntity4.getAttributes();
                String subtitle = (attributes5 != null ? attributes5.getDesignTag() : null) == null ? mediaEntity2.getSubtitle() : null;
                if (kotlin.jvm.internal.l.c(mediaEntity2.getType(), Type.STATIONS.getType())) {
                    Attributes attributes6 = mediaEntity4.getAttributes();
                    if ((attributes6 != null ? attributes6.getDesignTag() : null) != null) {
                        str3 = null;
                    } else {
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        if (kotlin.jvm.internal.l.c(attributes7 != null ? attributes7.getKind() : null, "editorial") || (attributes = mediaEntity2.getAttributes()) == null || (editorialNotes2 = attributes.getEditorialNotes()) == null) {
                            str3 = null;
                        } else {
                            str3 = editorialNotes2.getShort();
                        }
                    }
                } else {
                    Attributes attributes8 = mediaEntity2.getAttributes();
                    if (attributes8 == null || (editorialNotes = attributes8.getEditorialNotes()) == null) {
                        str3 = null;
                    } else {
                        str3 = editorialNotes.getShort();
                    }
                }
                String editorialArtworkImageUrl$default = MediaEntity.getEditorialArtworkImageUrl$default(mediaEntity2, Artwork.EditorialFlavor.SUBSCRIPTION_HERO, false, 2, null);
                if (editorialArtworkImageUrl$default == null) {
                    editorialArtworkImageUrl$default = MediaEntity.getEditorialArtworkImageUrl$default(mediaEntity2, Artwork.EditorialFlavor.SUBSCRIPTION_COVER, false, 2, null);
                }
                if ((numValueOf != null && numValueOf.intValue() == 317) || (numValueOf != null && numValueOf.intValue() == 320)) {
                    int contentType = mediaEntity2.getContentType();
                    z15 = true;
                    String imageUrl = (contentType == 1 || contentType == 2 || contentType == 3 || contentType == 5 || contentType == 14 || contentType == 27 || contentType == 42) ? mediaEntity2.getImageUrl() : null;
                    z12 = z15;
                    i12 = 536870912;
                    z13 = false;
                    q0.b(iVarD, designBadge, title, subtitle, str3, editorialArtworkImageUrl$default, c2558y, imageUrl, c2558y, null, C4170q0.c(mediaEntity2), interfaceC6988n2, 0);
                    interfaceC6988n2 = interfaceC6988n2;
                    interfaceC6988n2.J();
                } else {
                    z15 = true;
                }
                z12 = z15;
                i12 = 536870912;
                z13 = false;
                q0.b(iVarD, designBadge, title, subtitle, str3, editorialArtworkImageUrl$default, c2558y, imageUrl, c2558y, null, C4170q0.c(mediaEntity2), interfaceC6988n2, 0);
                interfaceC6988n2 = interfaceC6988n2;
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(1265601763);
                f(modifier, i14, arrayList2, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n2, i11 & 2147482750);
                interfaceC6988n2.J();
                i12 = 536870912;
                z12 = true;
                z13 = false;
            }
            interfaceC6988n2.J();
            n0Var = this;
            i13 = i10;
        } else {
            str4 = "contents";
            mediaEntity4 = mediaEntity4;
            i12 = 536870912;
            z12 = true;
            z13 = false;
            interfaceC6988n2.P(1266105947);
            n0Var = this;
            i13 = i10;
            n0Var.f(modifier, i13, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n2, i11 & 2147483646);
            interfaceC6988n2.J();
        }
        N8.d f26924a = ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a();
        if (f26924a != null) {
            if (!z16 || (relationships = mediaEntity4.getRelationships()) == null || (relationship = relationships.get(str4)) == null || (entities2 = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) p042bi.n.S(entities2)) == null) {
                mediaEntity = mediaEntity4;
            }
            String id2 = mediaEntity.getId();
            Integer numValueOf2 = Integer.valueOf(i13);
            interfaceC6988n2.P(-236221805);
            boolean zC4 = interfaceC6988n2.C(mediaEntity) | (((((i11 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) <= i12 || !interfaceC6988n2.O(n0Var)) && (i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) != i12) ? z13 : z12) | (((((i11 & 112) ^ 48) <= 32 || !interfaceC6988n2.e(i13)) && (i11 & 48) != 32) ? z13 : z12);
            if (((i11 & 458752) ^ 196608) > 131072) {
                str2 = str;
                if (interfaceC6988n2.O(str2)) {
                    z14 = z12;
                }
                zC = zC4 | z14 | interfaceC6988n2.C(f26924a);
                objA = interfaceC6988n2.A();
                if (zC || objA == c0912a) {
                    a aVar5 = new a(mediaEntity, this, i13, str2, f26924a, null);
                    interfaceC6988n2.t(aVar5);
                    objA = aVar5;
                }
                interfaceC6988n2.J();
                p506z0.V.f(id2, numValueOf2, (p308oi.p) objA, interfaceC6988n2);
            } else {
                str2 = str;
            }
            if ((i11 & 196608) == 131072) {
                z14 = z12;
            } else {
                z14 = z13;
            }
            zC = zC4 | z14 | interfaceC6988n2.C(f26924a);
            objA = interfaceC6988n2.A();
            if (zC) {
                a aVar6 = new a(mediaEntity, this, i13, str2, f26924a, null);
                interfaceC6988n2.t(aVar6);
                objA = aVar6;
            } else {
                a aVar7 = new a(mediaEntity, this, i13, str2, f26924a, null);
                interfaceC6988n2.t(aVar7);
                objA = aVar7;
            }
            interfaceC6988n2.J();
            p506z0.V.f(id2, numValueOf2, (p308oi.p) objA, interfaceC6988n2);
        }
        interfaceC6988n2.J();
    }

    public final void f(final O0.i iVar, final int i10, final List<? extends MediaEntity> list, final W8.d dVar, final boolean z10, final String str, final p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar, final p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar, final boolean z11, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        final p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar2;
        Object obj;
        Attributes attributes;
        boolean z12;
        C6994q c6994qI = interfaceC6988n.i(-2006311137);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(list) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(dVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c6994qI.O(str) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            qVar2 = qVar;
            i12 |= c6994qI.C(qVar2) ? 1048576 : 524288;
        } else {
            qVar2 = qVar;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c6994qI.C(pVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c6994qI.c(z11) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i12 |= c6994qI.O(this) ? 536870912 : 268435456;
        }
        int i13 = i12;
        if ((i13 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            MediaEntity mediaEntity = list.get(i10);
            final String type = mediaEntity.getType();
            boolean zT = p042bi.v.T(f47801a, str);
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C2558y c2558y = artworkBGColor != null ? new C2558y(F3.m.c(com.apple.android.music.utils.F.o(artworkBGColor))) : null;
            final p069d1.a aVar = (p069d1.a) c6994qI.y(C5675o0.l);
            O0.i.a aVar2 = O0.i.a.f14365a;
            c6994qI.P(1908273373);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            Q.k kVar = (Q.k) objA;
            c6994qI.Y(false);
            c6994qI.P(1908267251);
            int i14 = i13 & 29360128;
            int i15 = i13 & 112;
            boolean zC = (i14 == 8388608) | c6994qI.C(aVar) | (i15 == 32) | c6994qI.C(list);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new p308oi.a() { // from class: com.apple.android.music.profiles.i0
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        pVar.invoke(Integer.valueOf(i10), list);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            p308oi.a aVar3 = (p308oi.a) objA2;
            c6994qI.Y(false);
            c6994qI.P(1908263156);
            boolean zC2 = ((i13 & 3670016) == 1048576) | (i15 == 32) | c6994qI.C(list) | ((i13 & 1879048192) == 536870912) | c6994qI.O(type);
            Object objA3 = c6994qI.A();
            if (zC2 || objA3 == c0912a) {
                obj = new p308oi.a(i10, list, this, type) { // from class: com.apple.android.music.profiles.j0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ int f47768b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ List f47769c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ n0 f47770d;

                    @Override // p308oi.a
                    public final Object invoke() {
                        Integer numValueOf = Integer.valueOf(this.f47768b);
                        this.f47770d.getClass();
                        this.f47767a.invoke(numValueOf, this.f47769c, ClickEvent.ClickTargetType.shelfItem);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(obj);
            } else {
                obj = objA3;
            }
            c6994qI.Y(false);
            O0.i iVarD = K.U.d(aVar2, kVar, null, false, aVar3, (p308oi.a) obj, BR.topBody);
            if (kotlin.jvm.internal.l.c(type, Type.ALBUMS.getType())) {
                c6994qI.P(-972813937);
                if (zT) {
                    c6994qI.P(-972726269);
                    String title = r25.getTitle();
                    String subtitle = r25.getSubtitle();
                    String imageUrl = r25.getImageUrl();
                    p003a0.g gVarA = p003a0.h.a(4);
                    int iC = C4170q0.c(mediaEntity);
                    c6994qI.P(1908305299);
                    boolean zC3 = (i14 == 8388608) | (i15 == 32) | c6994qI.C(list);
                    Object objA4 = c6994qI.A();
                    if (zC3 || objA4 == c0912a) {
                        objA4 = new k0(i10, 0, pVar, list);
                        c6994qI.t(objA4);
                    }
                    c6994qI.Y(false);
                    z12 = false;
                    Vb.D.a(iVarD, title, subtitle, "", imageUrl, c2558y, 0.0f, gVarA, null, z10, iC, (p308oi.a) objA4, null, false, false, c6994qI, ((i13 << 15) & 1879048192) | 3072, 0, 28992);
                    c6994qI.Y(false);
                } else {
                    z12 = false;
                    c6994qI.P(-971921602);
                    x0.a(iVarD, null, null, r25.getTitle(), r25.getSubtitle(), null, r25.getImageUrl(), null, c2558y, r25.getImageAspectRatio(), null, r25.isExplicit(), r25.isFavorite(), C4170q0.c(r25), null, null, 0, null, 0, c6994qI, 0, 0, 509094);
                    c6994qI.Y(false);
                }
                c6994qI.Y(z12);
            } else if (kotlin.jvm.internal.l.c(type, Type.STATIONS.getType())) {
                c6994qI.P(-971163497);
                if (z11) {
                    c6994qI.P(-971140650);
                    String strC = p300oa.g.c(r25);
                    String strB = p300oa.g.b(r25);
                    String strA = p300oa.g.a(r25);
                    String imageUrl2 = r25.getImageUrl();
                    int iC2 = C4170q0.c(r25);
                    boolean zIsExplicit = r25.isExplicit();
                    c6994qI.P(1908358803);
                    boolean zC4 = (i14 == 8388608) | (i15 == 32) | c6994qI.C(list);
                    Object objA5 = c6994qI.A();
                    if (zC4 || objA5 == c0912a) {
                        objA5 = new p308oi.a() { // from class: com.apple.android.music.profiles.l0
                            @Override // p308oi.a
                            public final Object invoke() {
                                pVar.invoke(Integer.valueOf(i10), list);
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA5);
                    }
                    c6994qI.Y(false);
                    Vb.D.a(iVarD, strC, strB, null, imageUrl2, c2558y, 0.0f, null, null, z10, iC2, (p308oi.a) objA5, strA, false, zIsExplicit, c6994qI, (i13 << 15) & 1879048192, 3072, BR.useBigFont);
                    c6994qI.Y(false);
                } else {
                    C2558y c2558y2 = c2558y;
                    c6994qI.P(-970262513);
                    String title2 = r25.getTitle();
                    c6994qI.P(942479606);
                    String strB2 = p300oa.g.b(r25);
                    if (strB2 == null) {
                        c6994qI.P(-233105471);
                        strB2 = r25.getSubtitle();
                        if (strB2 == null) {
                            c6994qI.P(1922064422);
                            RadioStation radioStation = r25 instanceof RadioStation ? r25 : null;
                            String streamingRadioSubType = (radioStation == null || (attributes = radioStation.getAttributes()) == null) ? null : attributes.getStreamingRadioSubType();
                            String strS = (streamingRadioSubType == null || streamingRadioSubType.length() == 0) ? O1.q.s(c6994qI, R.string.radio_station) : null;
                            c6994qI.J();
                            strB2 = strS;
                        }
                        c6994qI.J();
                    }
                    c6994qI.J();
                    x0.a(iVarD, null, null, title2, strB2, null, r25.getImageUrl(), null, c2558y2, r25.getImageAspectRatio(), null, r25.isExplicit(), r25.isFavorite(), C4170q0.c(r25), null, null, 0, null, 0, c6994qI, 0, 0, 509094);
                    c6994qI.Y(false);
                }
                c6994qI.Y(false);
            } else {
                c6994qI.P(-969570934);
                super.a(iVar, i10, list, dVar, z10, str, qVar, pVar, z11, c6994qI, 2147483646 & i13);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.profiles.m0
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    this.f47786a.f(iVar, i10, list, dVar, z10, str, qVar, pVar, z11, (InterfaceC6988n) obj2, com.apple.android.music.library3.librarypin.o.m(i11 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }
}
