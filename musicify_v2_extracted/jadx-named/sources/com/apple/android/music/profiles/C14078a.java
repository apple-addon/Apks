package com.apple.android.music.profiles;

import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.utils.C15582q0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p149Gj.C1731v;
import p466W8.EnumC7426c;
import p795oa.C21151g;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.profiles.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14078a {

    /* JADX INFO: renamed from: a */
    public static final C14078a f48983a = new C14078a();

    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX INFO: renamed from: a */
    public static ArrayList m17623a(ArrayList arrayList) {
        C14107o0 c14107o0;
        String title;
        boolean z10;
        Attributes attributes;
        String[] resourceTypes;
        MediaEntity[] entities;
        Meta meta;
        Metrics metrics;
        Relationship relationship;
        MediaEntity[] entities2;
        String title2;
        Relationship relationship2;
        MediaEntity[] entities3;
        MediaEntity mediaEntity;
        Relationship relationship3;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EditorialElement editorialElement = (EditorialElement) it.next();
            String kind = editorialElement.getKind();
            Integer numM2967q = kind != null ? C1731v.m2967q(kind) : null;
            int i10 = 2;
            if ((numM2967q != null && numM2967q.intValue() == 317) || (numM2967q != null && numM2967q.intValue() == 316)) {
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                MediaEntity[] entities4 = (relationships == null || (relationship3 = relationships.get("children")) == null) ? null : relationship3.getEntities();
                ArrayList arrayList3 = new ArrayList();
                if (entities4 != null) {
                    for (MediaEntity mediaEntity2 : entities4) {
                        if (mediaEntity2 instanceof EditorialElement) {
                            MediaEntity mediaEntity3 = (EditorialElement) mediaEntity2;
                            Map<String, Relationship> relationships2 = mediaEntity3.getRelationships();
                            if (relationships2 != null && (relationship2 = relationships2.get("contents")) != null && (entities3 = relationship2.getEntities()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities3)) != null) {
                                mediaEntity3 = mediaEntity;
                            }
                            String editorialArtworkImageUrl$default = MediaEntity.getEditorialArtworkImageUrl$default(mediaEntity3, Artwork.EditorialFlavor.SUBSCRIPTION_HERO, false, 2, null);
                            if (editorialArtworkImageUrl$default == null) {
                                editorialArtworkImageUrl$default = MediaEntity.getEditorialArtworkImageUrl$default(mediaEntity3, Artwork.EditorialFlavor.SUBSCRIPTION_COVER, false, 2, null);
                            }
                            if (editorialArtworkImageUrl$default != null) {
                                arrayList3.add(mediaEntity2);
                            }
                        }
                    }
                }
                if (arrayList3.isEmpty()) {
                    c14107o0 = null;
                } else {
                    String id2 = editorialElement.getId();
                    if (id2 == null) {
                        id2 = C1357c.m2282a(arrayList.indexOf(editorialElement), "shelf-");
                    }
                    String str = id2;
                    Attributes attributes2 = editorialElement.getAttributes();
                    if (attributes2 == null || (title2 = attributes2.getName()) == null) {
                        title2 = editorialElement.getTitle();
                    }
                    c14107o0 = new C14107o0(str, title2, arrayList3, m17625c(editorialElement, (MediaEntity) C10083v.m14446b0(arrayList3)), 1, null, null, false, 16352);
                }
            } else {
                Map<String, Relationship> relationships3 = editorialElement.getRelationships();
                Relationship relationship4 = relationships3 != null ? relationships3.get("contents") : null;
                Map<String, Relationship> relationships4 = editorialElement.getRelationships();
                MediaEntity mediaEntity4 = (relationships4 == null || (relationship = relationships4.get(EditorialElement.Relationship.ROOM)) == null || (entities2 = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities2);
                String recoId = (relationship4 == null || (meta = relationship4.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                List listM14379m0 = (relationship4 == null || (entities = relationship4.getEntities()) == null) ? C10085x.f36819a : C10075n.m14379m0(entities);
                Integer numM19467b = mediaEntity4 != null ? C15582q0.m19467b(mediaEntity4.getNext()) : null;
                if (listM14379m0.isEmpty()) {
                    c14107o0 = null;
                } else {
                    Attributes attributes3 = editorialElement.getAttributes();
                    if (attributes3 == null || (title = attributes3.getName()) == null) {
                        title = editorialElement.getTitle();
                    }
                    String str2 = title;
                    Attributes attributes4 = editorialElement.getAttributes();
                    boolean z11 = ((attributes4 == null || (resourceTypes = attributes4.getResourceTypes()) == null) ? 0 : resourceTypes.length) > 1;
                    boolean zM17627e = m17627e(editorialElement, (MediaEntity) C10083v.m14446b0(listM14379m0));
                    boolean zM26521c = C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED);
                    if (zM26521c) {
                        MediaEntity mediaEntity5 = (MediaEntity) C10083v.m14448d0(listM14379m0);
                        if (C19981l.m26521c((mediaEntity5 == null || (attributes = mediaEntity5.getAttributes()) == null) ? null : attributes.getStreamingRadioSubType(), RadioStation.EPISODE)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    boolean zM17626d = m17626d(editorialElement, (MediaEntity) C10083v.m14446b0(listM14379m0));
                    boolean zM27862f = C21151g.m27862f(editorialElement, (MediaEntity) C10083v.m14446b0(listM14379m0));
                    String id3 = editorialElement.getId();
                    if (id3 == null) {
                        id3 = C1357c.m2282a(arrayList.indexOf(editorialElement), "shelf-");
                    }
                    EnumC7426c enumC7426cM17625c = m17625c(editorialElement, (MediaEntity) C10083v.m14446b0(listM14379m0));
                    MediaEntity mediaEntity6 = (MediaEntity) C10083v.m14446b0(listM14379m0);
                    if (m17627e(editorialElement, mediaEntity6)) {
                        i10 = 4;
                    } else if (C21151g.m27860d(editorialElement, mediaEntity6) || C21151g.m27862f(editorialElement, mediaEntity6) || m17626d(editorialElement, mediaEntity6)) {
                        i10 = 3;
                    } else if (C21151g.m27861e(editorialElement, mediaEntity6) || !C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED)) {
                        i10 = 1;
                    }
                    c14107o0 = new C14107o0(id3, str2, listM14379m0, enumC7426cM17625c, i10, mediaEntity4 != null ? mediaEntity4.getHref() : null, mediaEntity4 != null ? mediaEntity4.getNext() : null, recoId, numM19467b, true, zM17627e || z10 || zM17626d || zM27862f, zM26521c, zM17627e || zM17626d, z11);
                }
            }
            if (c14107o0 != null) {
                arrayList2.add(c14107o0);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static C14085d0 m17624b(MediaEntity mediaEntity, InterfaceC21233l interfaceC21233l) {
        EditorialNotes editorialNotes;
        String standard;
        Artwork editorialArtwork$default = MediaEntity.getEditorialArtwork$default(mediaEntity, Artwork.EditorialFlavor.BANNER_UBER, false, 2, null);
        if (editorialArtwork$default == null) {
            editorialArtwork$default = MediaEntity.getEditorialArtwork$default(mediaEntity, Artwork.EditorialFlavor.SUBSCRIPTION_COVER, false, 2, null);
        }
        AppleCurator appleCurator = mediaEntity instanceof AppleCurator ? (AppleCurator) mediaEntity : null;
        Editor.BrandType appleCuratorKind = appleCurator != null ? appleCurator.getAppleCuratorKind() : null;
        boolean z10 = (appleCuratorKind == null || appleCuratorKind == Editor.BrandType.GENRE) ? false : true;
        boolean z11 = (appleCuratorKind == null || appleCuratorKind == Editor.BrandType.SHOW) ? false : true;
        boolean zBooleanValue = z10 ? ((Boolean) interfaceC21233l.invoke(editorialArtwork$default)).booleanValue() : false;
        String editorialArtworkImageUrl$default = z11 ? MediaEntity.getEditorialArtworkImageUrl$default(mediaEntity, Artwork.EditorialFlavor.BRAND_LOGO, false, 2, null) : null;
        String id2 = mediaEntity.getId();
        String shortName = mediaEntity.getShortName();
        if (shortName == null) {
            shortName = mediaEntity.getTitle();
        }
        String str = shortName;
        Attributes attributes = mediaEntity.getAttributes();
        return new C14085d0(id2, str, (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null || (standard = editorialNotes.getStandard()) == null) ? null : ExtensionsKt.m19297c(standard), editorialArtwork$default != null ? editorialArtwork$default.getUrl() : null, editorialArtwork$default != null ? editorialArtwork$default.getBgColor() : null, z10, editorialArtworkImageUrl$default, zBooleanValue);
    }

    /* JADX INFO: renamed from: c */
    public static EnumC7426c m17625c(EditorialElement editorialElement, MediaEntity mediaEntity) {
        String[] resourceTypes;
        String kind = editorialElement.getKind();
        Integer numM2967q = kind != null ? C1731v.m2967q(kind) : null;
        if ((numM2967q != null && numM2967q.intValue() == 316) || (numM2967q != null && numM2967q.intValue() == 327)) {
            return EnumC7426c.f25134a;
        }
        if (C21151g.m27861e(editorialElement, mediaEntity)) {
            return EnumC7426c.edgeToEdge;
        }
        if (C21151g.m27860d(editorialElement, mediaEntity) || C21151g.m27862f(editorialElement, mediaEntity) || m17627e(editorialElement, mediaEntity) || m17626d(editorialElement, mediaEntity)) {
            return EnumC7426c.f25134a;
        }
        Attributes attributes = editorialElement.getAttributes();
        return (attributes == null || (resourceTypes = attributes.getResourceTypes()) == null || resourceTypes.length != 1 || !C19981l.m26521c(mediaEntity.getType(), Type.ARTISTS.getType())) ? EnumC7426c.f25137b : EnumC7426c.f25139c;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m17626d(EditorialElement editorialElement, MediaEntity mediaEntity) {
        return C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED) && ((C19981l.m26521c(mediaEntity.getType(), Type.APPLE_CURATORS.getType()) || C19981l.m26521c(mediaEntity.getType(), Type.CURATORS.getType())) || C19981l.m26521c(mediaEntity.getType(), Type.ARTISTS.getType()));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m17627e(EditorialElement editorialElement, MediaEntity mediaEntity) {
        Integer numM2967q;
        Integer numM2967q2;
        String kind = editorialElement.getKind();
        if (kind != null && (numM2967q2 = C1731v.m2967q(kind)) != null && numM2967q2.intValue() == 327) {
            return true;
        }
        String kind2 = editorialElement.getKind();
        return kind2 != null && (numM2967q = C1731v.m2967q(kind2)) != null && numM2967q.intValue() == 326 && C19981l.m26521c(mediaEntity.getType(), Type.SONGS.getType());
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m17628f(MediaEntity mediaEntity) {
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        Map<String, Relationship> relationships;
        Relationship relationship2;
        ArrayList arrayList = new ArrayList();
        Map<String, Relationship> relationships2 = mediaEntity.getRelationships();
        MediaEntity[] entities2 = (relationships2 == null || (relationship = relationships2.get(Grouping.Relationship.TABS)) == null || (entities = relationship.getEntities()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities)) == null || (relationships = mediaEntity2.getRelationships()) == null || (relationship2 = relationships.get("children")) == null) ? null : relationship2.getEntities();
        if (entities2 != null) {
            for (MediaEntity mediaEntity3 : entities2) {
                if (mediaEntity3 instanceof EditorialElement) {
                    EditorialElement editorialElement = (EditorialElement) mediaEntity3;
                    if (!editorialElement.shouldExclude() && !editorialElement.hasUnresolvedContents()) {
                        arrayList.add(mediaEntity3);
                    }
                }
            }
        }
        return arrayList;
    }
}
