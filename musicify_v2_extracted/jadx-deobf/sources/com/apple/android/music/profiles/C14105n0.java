package com.apple.android.music.profiles;

import ai.C8541r;
import bi.C10075n;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p129G.C1477b;
import p155H4.C1894b;
import p195J3.C2505j;
import p212K.C2980U;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p438V0.C7017y;
import p449Vb.C7091D;
import p449Vb.C7154q0;
import p449Vb.C7168x0;
import p466W8.EnumC7427d;
import p529Zb.C8259f;
import p539a0.C8364g;
import p539a0.C8365h;
import p592d1.InterfaceC18030a;
import p795oa.C21151g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.profiles.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14105n0 extends C8259f {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f49090a = C1477b.m2539m(BaseProfileEpoxyController.RL_LATEST_RELEASES);

    /* JADX INFO: renamed from: com.apple.android.music.profiles.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.ProfileLockupFactory$Lockup$1$1", m24904f = "ProfileLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f49091a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C14105n0 f49092b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49093c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f49094d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C3932d f49095e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, C14105n0 c14105n0, int i10, String str, C3932d c3932d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f49091a = mediaEntity;
            this.f49092b = c14105n0;
            this.f49093c = i10;
            this.f49094d = str;
            this.f49095e = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f49091a, this.f49092b, this.f49093c, this.f49094d, this.f49095e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f49091a;
            String id2 = mediaEntity.getId();
            Set<String> set = C14105n0.f49090a;
            this.f49092b.getClass();
            C5054I.m7347c(id2, this.f49093c, C8259f.m10804c(mediaEntity), mediaEntity.getContentType(), mediaEntity.getKind(), mediaEntity.getTitle(), this.f49094d, null, false, null, this.f49095e, null, null, 6784);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x029a  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c1 A[PHI: r4
      0x03c1: PHI (r4v14 java.lang.String) = (r4v12 java.lang.String), (r4v15 java.lang.String) binds: [B:203:0x03bf, B:199:0x03b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:209:0x03d4  */
    @Override // p529Zb.C8259f, p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, int i10, List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        int i12;
        boolean z12;
        boolean z13;
        C14105n0 c14105n0;
        int i13;
        MediaEntity mediaEntity;
        String str2;
        boolean z14;
        boolean zMo31797C;
        Object objMo31795A;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities2;
        Object c14091g0;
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
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n2.mo31810P(724058291);
        MediaEntity mediaEntity4 = entities.get(i14);
        boolean z16 = mediaEntity4 instanceof EditorialElement;
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        String str4 = "contents";
        if (z16) {
            interfaceC25604n2.mo31810P(1263193280);
            Attributes attributes2 = mediaEntity4.getAttributes();
            Integer numValueOf = (attributes2 == null || (editorialElementKind = attributes2.getEditorialElementKind()) == null) ? null : Integer.valueOf(Integer.parseInt(editorialElementKind));
            List<? extends MediaEntity> list = entities;
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list, 10));
            for (MediaEntity mediaEntity5 : list) {
                EditorialElement editorialElement = mediaEntity5 instanceof EditorialElement ? (EditorialElement) mediaEntity5 : null;
                if (editorialElement != null && (relationships2 = editorialElement.getRelationships()) != null && (relationship2 = relationships2.get("contents")) != null && (entities3 = relationship2.getEntities()) != null && (mediaEntity3 = (MediaEntity) C10075n.m14359S(entities3)) != null) {
                    mediaEntity5 = mediaEntity3;
                }
                arrayList2.add(mediaEntity5);
            }
            MediaEntity mediaEntity6 = (MediaEntity) arrayList2.get(i14);
            if ((numValueOf != null && numValueOf.intValue() == 317) || (numValueOf != null && numValueOf.intValue() == 320)) {
                interfaceC25604n2.mo31810P(1263686180);
                InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n2.mo31835y(C21471o0.f69655l);
                String artworkBGColor = mediaEntity6.getArtworkBGColor();
                C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                interfaceC25604n2.mo31810P(-236306267);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = C1894b.m3197b(interfaceC25604n2);
                }
                InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-236314106);
                int i15 = (i11 & 112) ^ 48;
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(interfaceC18030a) | ((((i11 & 29360128) ^ 12582912) > 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i15 > 32 && interfaceC25604n2.mo31815e(i14)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(arrayList2);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    c14091g0 = new C14091g0(interfaceC18030a, onLongClicked, i14, arrayList2, 0);
                    i14 = i14;
                    arrayList = arrayList2;
                    interfaceC25604n2.mo31830t(c14091g0);
                } else {
                    arrayList = arrayList2;
                    c14091g0 = objMo31795A3;
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) c14091g0;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-236320023);
                boolean zMo31797C3 = ((((i11 & 3670016) ^ 1572864) > 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i15 > 32 && interfaceC25604n2.mo31815e(i14)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(arrayList) | ((((i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT) > 536870912 && interfaceC25604n2.mo31809O(this)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity6);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A4 == c26305a) {
                    mediaEntity2 = mediaEntity6;
                    InterfaceC21222a interfaceC21222a2 = new InterfaceC21222a() { // from class: com.apple.android.music.profiles.h0
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            Integer numValueOf2 = Integer.valueOf(i14);
                            mediaEntity2.getType();
                            this.getClass();
                            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            onClicked.invoke(numValueOf2, arrayList, clickTargetType);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(interfaceC21222a2);
                    objMo31795A4 = interfaceC21222a2;
                } else {
                    mediaEntity2 = mediaEntity6;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) objMo31795A4, C13449BR.topBody);
                Attributes attributes3 = mediaEntity4.getAttributes();
                String designBadge = attributes3 != null ? attributes3.getDesignBadge() : null;
                Attributes attributes4 = mediaEntity4.getAttributes();
                if (attributes4 == null || (title = attributes4.getDesignTag()) == null) {
                    title = mediaEntity2.getTitle();
                }
                Attributes attributes5 = mediaEntity4.getAttributes();
                String subtitle = (attributes5 != null ? attributes5.getDesignTag() : null) == null ? mediaEntity2.getSubtitle() : null;
                if (C19981l.m26521c(mediaEntity2.getType(), Type.STATIONS.getType())) {
                    Attributes attributes6 = mediaEntity4.getAttributes();
                    if ((attributes6 != null ? attributes6.getDesignTag() : null) != null) {
                        str3 = null;
                    } else {
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        if (C19981l.m26521c(attributes7 != null ? attributes7.getKind() : null, "editorial") || (attributes = mediaEntity2.getAttributes()) == null || (editorialNotes2 = attributes.getEditorialNotes()) == null) {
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
                    C7154q0.m9640b(interfaceC4280iM4802d, designBadge, title, subtitle, str3, editorialArtworkImageUrl$default, c7017y, imageUrl, c7017y, null, C15582q0.m19468c(mediaEntity2), interfaceC25604n2, 0);
                    interfaceC25604n2 = interfaceC25604n2;
                    interfaceC25604n2.mo31804J();
                } else {
                    z15 = true;
                }
                z12 = z15;
                i12 = 536870912;
                z13 = false;
                C7154q0.m9640b(interfaceC4280iM4802d, designBadge, title, subtitle, str3, editorialArtworkImageUrl$default, c7017y, imageUrl, c7017y, null, C15582q0.m19468c(mediaEntity2), interfaceC25604n2, 0);
                interfaceC25604n2 = interfaceC25604n2;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(1265601763);
                m17631f(modifier, i14, arrayList2, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n2, i11 & 2147482750);
                interfaceC25604n2.mo31804J();
                i12 = 536870912;
                z12 = true;
                z13 = false;
            }
            interfaceC25604n2.mo31804J();
            c14105n0 = this;
            i13 = i10;
        } else {
            str4 = "contents";
            mediaEntity4 = mediaEntity4;
            i12 = 536870912;
            z12 = true;
            z13 = false;
            interfaceC25604n2.mo31810P(1266105947);
            c14105n0 = this;
            i13 = i10;
            c14105n0.m17631f(modifier, i13, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n2, i11 & 2147483646);
            interfaceC25604n2.mo31804J();
        }
        C3932d f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
        if (f27290a != null) {
            if (!z16 || (relationships = mediaEntity4.getRelationships()) == null || (relationship = relationships.get(str4)) == null || (entities2 = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities2)) == null) {
                mediaEntity = mediaEntity4;
            }
            String id2 = mediaEntity.getId();
            Integer numValueOf2 = Integer.valueOf(i13);
            interfaceC25604n2.mo31810P(-236221805);
            boolean zMo31797C4 = interfaceC25604n2.mo31797C(mediaEntity) | (((((i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT) <= i12 || !interfaceC25604n2.mo31809O(c14105n0)) && (i11 & C16311C.ENCODING_PCM_32BIT) != i12) ? z13 : z12) | (((((i11 & 112) ^ 48) <= 32 || !interfaceC25604n2.mo31815e(i13)) && (i11 & 48) != 32) ? z13 : z12);
            if (((i11 & 458752) ^ 196608) > 131072) {
                str2 = str;
                if (interfaceC25604n2.mo31809O(str2)) {
                    z14 = z12;
                }
                zMo31797C = zMo31797C4 | z14 | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    a aVar2 = new a(mediaEntity, this, i13, str2, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar2);
                    objMo31795A = aVar2;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id2, numValueOf2, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
            } else {
                str2 = str;
            }
            if ((i11 & 196608) == 131072) {
                z14 = z12;
            } else {
                z14 = z13;
            }
            zMo31797C = zMo31797C4 | z14 | interfaceC25604n2.mo31797C(f27290a);
            objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C) {
                a aVar3 = new a(mediaEntity, this, i13, str2, f27290a, null);
                interfaceC25604n2.mo31830t(aVar3);
                objMo31795A = aVar3;
            } else {
                a aVar4 = new a(mediaEntity, this, i13, str2, f27290a, null);
                interfaceC25604n2.mo31830t(aVar4);
                objMo31795A = aVar4;
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31753f(id2, numValueOf2, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
        }
        interfaceC25604n2.mo31804J();
    }

    /* JADX INFO: renamed from: f */
    public final void m17631f(final InterfaceC4280i interfaceC4280i, final int i10, final List<? extends MediaEntity> list, final EnumC7427d enumC7427d, final boolean z10, final String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p, final boolean z11, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q2;
        Object obj;
        Attributes attributes;
        boolean z12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2006311137);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(list) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(enumC7427d) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            interfaceC21238q2 = interfaceC21238q;
            i12 |= c25613qMo31819i.mo31797C(interfaceC21238q2) ? 1048576 : 524288;
        } else {
            interfaceC21238q2 = interfaceC21238q;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z11) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31809O(this) ? 536870912 : 268435456;
        }
        int i13 = i12;
        if ((i13 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            MediaEntity mediaEntity = list.get(i10);
            final String type = mediaEntity.getType();
            boolean zM14436T = C10083v.m14436T(f49090a, str);
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
            final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) c25613qMo31819i.mo31835y(C21471o0.f69655l);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(1908273373);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1908267251);
            int i14 = i13 & 29360128;
            int i15 = i13 & 112;
            boolean zMo31797C = (i14 == 8388608) | c25613qMo31819i.mo31797C(interfaceC18030a) | (i15 == 32) | c25613qMo31819i.mo31797C(list);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.android.music.profiles.i0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        interfaceC21237p.invoke(Integer.valueOf(i10), list);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1908263156);
            boolean zMo31797C2 = ((i13 & 3670016) == 1048576) | (i15 == 32) | c25613qMo31819i.mo31797C(list) | ((i13 & 1879048192) == 536870912) | c25613qMo31819i.mo31809O(type);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                obj = new InterfaceC21222a(i10, list, this, type) { // from class: com.apple.android.music.profiles.j0

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ int f49056b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ List f49057c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ C14105n0 f49058d;

                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        Integer numValueOf = Integer.valueOf(this.f49056b);
                        this.f49058d.getClass();
                        this.f49055a.invoke(numValueOf, this.f49057c, ClickEvent.ClickTargetType.shelfItem);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(obj);
            } else {
                obj = objMo31795A3;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj, C13449BR.topBody);
            if (C19981l.m26521c(type, Type.ALBUMS.getType())) {
                c25613qMo31819i.mo31810P(-972813937);
                if (zM14436T) {
                    c25613qMo31819i.mo31810P(-972726269);
                    String title = r25.getTitle();
                    String subtitle = r25.getSubtitle();
                    String imageUrl = r25.getImageUrl();
                    C8364g c8364gM10884a = C8365h.m10884a(4);
                    int iM19468c = C15582q0.m19468c(mediaEntity);
                    c25613qMo31819i.mo31810P(1908305299);
                    boolean zMo31797C3 = (i14 == 8388608) | (i15 == 32) | c25613qMo31819i.mo31797C(list);
                    Object objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (zMo31797C3 || objMo31795A4 == c26305a) {
                        objMo31795A4 = new C14099k0(i10, 0, interfaceC21237p, list);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    }
                    c25613qMo31819i.m31917Y(false);
                    z12 = false;
                    C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, "", imageUrl, c7017y, 0.0f, c8364gM10884a, null, z10, iM19468c, (InterfaceC21222a) objMo31795A4, null, false, false, c25613qMo31819i, ((i13 << 15) & 1879048192) | 3072, 0, 28992);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    z12 = false;
                    c25613qMo31819i.mo31810P(-971921602);
                    C7168x0.m9642a(interfaceC4280iM4802d, null, null, r25.getTitle(), r25.getSubtitle(), null, r25.getImageUrl(), null, c7017y, r25.getImageAspectRatio(), null, r25.isExplicit(), r25.isFavorite(), C15582q0.m19468c(r25), null, null, 0, null, 0, c25613qMo31819i, 0, 0, 509094);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(z12);
            } else if (C19981l.m26521c(type, Type.STATIONS.getType())) {
                c25613qMo31819i.mo31810P(-971163497);
                if (z11) {
                    c25613qMo31819i.mo31810P(-971140650);
                    String strM27859c = C21151g.m27859c(r25);
                    String strM27858b = C21151g.m27858b(r25);
                    String strM27857a = C21151g.m27857a(r25);
                    String imageUrl2 = r25.getImageUrl();
                    int iM19468c2 = C15582q0.m19468c(r25);
                    boolean zIsExplicit = r25.isExplicit();
                    c25613qMo31819i.mo31810P(1908358803);
                    boolean zMo31797C4 = (i14 == 8388608) | (i15 == 32) | c25613qMo31819i.mo31797C(list);
                    Object objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (zMo31797C4 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new InterfaceC21222a() { // from class: com.apple.android.music.profiles.l0
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                interfaceC21237p.invoke(Integer.valueOf(i10), list);
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C7091D.m9617a(interfaceC4280iM4802d, strM27859c, strM27858b, null, imageUrl2, c7017y, 0.0f, null, null, z10, iM19468c2, (InterfaceC21222a) objMo31795A5, strM27857a, false, zIsExplicit, c25613qMo31819i, (i13 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    C7017y c7017y2 = c7017y;
                    c25613qMo31819i.mo31810P(-970262513);
                    String title2 = r25.getTitle();
                    c25613qMo31819i.mo31810P(942479606);
                    String strM27858b2 = C21151g.m27858b(r25);
                    if (strM27858b2 == null) {
                        c25613qMo31819i.mo31810P(-233105471);
                        strM27858b2 = r25.getSubtitle();
                        if (strM27858b2 == null) {
                            c25613qMo31819i.mo31810P(1922064422);
                            RadioStation radioStation = r25 instanceof RadioStation ? r25 : null;
                            String streamingRadioSubType = (radioStation == null || (attributes = radioStation.getAttributes()) == null) ? null : attributes.getStreamingRadioSubType();
                            String strM6520s = (streamingRadioSubType == null || streamingRadioSubType.length() == 0) ? C4303q.m6520s(c25613qMo31819i, R.string.radio_station) : null;
                            c25613qMo31819i.mo31804J();
                            strM27858b2 = strM6520s;
                        }
                        c25613qMo31819i.mo31804J();
                    }
                    c25613qMo31819i.mo31804J();
                    C7168x0.m9642a(interfaceC4280iM4802d, null, null, title2, strM27858b2, null, r25.getImageUrl(), null, c7017y2, r25.getImageAspectRatio(), null, r25.isExplicit(), r25.isFavorite(), C15582q0.m19468c(r25), null, null, 0, null, 0, c25613qMo31819i, 0, 0, 509094);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-969570934);
                super.mo6746a(interfaceC4280i, i10, list, enumC7427d, z10, str, interfaceC21238q, interfaceC21237p, z11, c25613qMo31819i, 2147483646 & i13);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.profiles.m0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    this.f49074a.m17631f(interfaceC4280i, i10, list, enumC7427d, z10, str, interfaceC21238q, interfaceC21237p, z11, (InterfaceC25604n) obj2, C13017o.m16738m(i11 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }
}
