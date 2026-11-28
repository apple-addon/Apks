package com.apple.android.music.profiles;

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
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.apple.android.music.profiles.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4009a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4009a f47695a = new C4009a();

    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    public static ArrayList a(ArrayList arrayList) {
        o0 o0Var;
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
            Integer numQ = kind != null ? Gj.v.q(kind) : null;
            int i10 = 2;
            if ((numQ != null && numQ.intValue() == 317) || (numQ != null && numQ.intValue() == 316)) {
                Map<String, Relationship> relationships = editorialElement.getRelationships();
                MediaEntity[] entities4 = (relationships == null || (relationship3 = relationships.get("children")) == null) ? null : relationship3.getEntities();
                ArrayList arrayList3 = new ArrayList();
                if (entities4 != null) {
                    for (MediaEntity mediaEntity2 : entities4) {
                        if (mediaEntity2 instanceof EditorialElement) {
                            MediaEntity mediaEntity3 = (EditorialElement) mediaEntity2;
                            Map<String, Relationship> relationships2 = mediaEntity3.getRelationships();
                            if (relationships2 != null && (relationship2 = relationships2.get("contents")) != null && (entities3 = relationship2.getEntities()) != null && (mediaEntity = (MediaEntity) p042bi.n.S(entities3)) != null) {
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
                    o0Var = null;
                } else {
                    String id2 = editorialElement.getId();
                    if (id2 == null) {
                        id2 = F9.c.a(arrayList.indexOf(editorialElement), "shelf-");
                    }
                    String str = id2;
                    Attributes attributes2 = editorialElement.getAttributes();
                    if (attributes2 == null || (title2 = attributes2.getName()) == null) {
                        title2 = editorialElement.getTitle();
                    }
                    o0Var = new o0(str, title2, arrayList3, c(editorialElement, (MediaEntity) p042bi.v.b0(arrayList3)), 1, null, null, false, 16352);
                }
            } else {
                Map<String, Relationship> relationships3 = editorialElement.getRelationships();
                Relationship relationship4 = relationships3 != null ? relationships3.get("contents") : null;
                Map<String, Relationship> relationships4 = editorialElement.getRelationships();
                MediaEntity mediaEntity4 = (relationships4 == null || (relationship = relationships4.get(EditorialElement.Relationship.ROOM)) == null || (entities2 = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities2);
                String recoId = (relationship4 == null || (meta = relationship4.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId();
                List listM0 = (relationship4 == null || (entities = relationship4.getEntities()) == null) ? p042bi.x.f36258a : p042bi.n.m0(entities);
                Integer numB = mediaEntity4 != null ? C4170q0.b(mediaEntity4.getNext()) : null;
                if (listM0.isEmpty()) {
                    o0Var = null;
                } else {
                    Attributes attributes3 = editorialElement.getAttributes();
                    if (attributes3 == null || (title = attributes3.getName()) == null) {
                        title = editorialElement.getTitle();
                    }
                    String str2 = title;
                    Attributes attributes4 = editorialElement.getAttributes();
                    boolean z11 = ((attributes4 == null || (resourceTypes = attributes4.getResourceTypes()) == null) ? 0 : resourceTypes.length) > 1;
                    boolean zE = e(editorialElement, (MediaEntity) p042bi.v.b0(listM0));
                    boolean zC = kotlin.jvm.internal.l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED);
                    if (zC) {
                        MediaEntity mediaEntity5 = (MediaEntity) p042bi.v.d0(listM0);
                        if (kotlin.jvm.internal.l.c((mediaEntity5 == null || (attributes = mediaEntity5.getAttributes()) == null) ? null : attributes.getStreamingRadioSubType(), RadioStation.EPISODE)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    boolean zD = d(editorialElement, (MediaEntity) p042bi.v.b0(listM0));
                    boolean zF = p300oa.g.f(editorialElement, (MediaEntity) p042bi.v.b0(listM0));
                    String id3 = editorialElement.getId();
                    if (id3 == null) {
                        id3 = F9.c.a(arrayList.indexOf(editorialElement), "shelf-");
                    }
                    W8.c cVarC = c(editorialElement, (MediaEntity) p042bi.v.b0(listM0));
                    MediaEntity mediaEntity6 = (MediaEntity) p042bi.v.b0(listM0);
                    if (e(editorialElement, mediaEntity6)) {
                        i10 = 4;
                    } else if (p300oa.g.d(editorialElement, mediaEntity6) || p300oa.g.f(editorialElement, mediaEntity6) || d(editorialElement, mediaEntity6)) {
                        i10 = 3;
                    } else if (p300oa.g.e(editorialElement, mediaEntity6) || !kotlin.jvm.internal.l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED)) {
                        i10 = 1;
                    }
                    o0Var = new o0(id3, str2, listM0, cVarC, i10, mediaEntity4 != null ? mediaEntity4.getHref() : null, mediaEntity4 != null ? mediaEntity4.getNext() : null, recoId, numB, true, zE || z10 || zD || zF, zC, zE || zD, z11);
                }
            }
            if (o0Var != null) {
                arrayList2.add(o0Var);
            }
        }
        return arrayList2;
    }

    public static d0 b(MediaEntity mediaEntity, p308oi.l lVar) {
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
        boolean zBooleanValue = z10 ? ((Boolean) lVar.invoke(editorialArtwork$default)).booleanValue() : false;
        String editorialArtworkImageUrl$default = z11 ? MediaEntity.getEditorialArtworkImageUrl$default(mediaEntity, Artwork.EditorialFlavor.BRAND_LOGO, false, 2, null) : null;
        String id2 = mediaEntity.getId();
        String shortName = mediaEntity.getShortName();
        if (shortName == null) {
            shortName = mediaEntity.getTitle();
        }
        String str = shortName;
        Attributes attributes = mediaEntity.getAttributes();
        return new d0(id2, str, (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null || (standard = editorialNotes.getStandard()) == null) ? null : ExtensionsKt.c(standard), editorialArtwork$default != null ? editorialArtwork$default.getUrl() : null, editorialArtwork$default != null ? editorialArtwork$default.getBgColor() : null, z10, editorialArtworkImageUrl$default, zBooleanValue);
    }

    public static W8.c c(EditorialElement editorialElement, MediaEntity mediaEntity) {
        String[] resourceTypes;
        String kind = editorialElement.getKind();
        Integer numQ = kind != null ? Gj.v.q(kind) : null;
        if ((numQ != null && numQ.intValue() == 316) || (numQ != null && numQ.intValue() == 327)) {
            return W8.c.f24804a;
        }
        if (p300oa.g.e(editorialElement, mediaEntity)) {
            return W8.c.edgeToEdge;
        }
        if (p300oa.g.d(editorialElement, mediaEntity) || p300oa.g.f(editorialElement, mediaEntity) || e(editorialElement, mediaEntity) || d(editorialElement, mediaEntity)) {
            return W8.c.f24804a;
        }
        Attributes attributes = editorialElement.getAttributes();
        return (attributes == null || (resourceTypes = attributes.getResourceTypes()) == null || resourceTypes.length != 1 || !kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.ARTISTS.getType())) ? W8.c.f24807b : W8.c.f24809c;
    }

    public static boolean d(EditorialElement editorialElement, MediaEntity mediaEntity) {
        return kotlin.jvm.internal.l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED) && ((kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.APPLE_CURATORS.getType()) || kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.CURATORS.getType())) || kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.ARTISTS.getType()));
    }

    public static boolean e(EditorialElement editorialElement, MediaEntity mediaEntity) {
        Integer numQ;
        Integer numQ2;
        String kind = editorialElement.getKind();
        if (kind != null && (numQ2 = Gj.v.q(kind)) != null && numQ2.intValue() == 327) {
            return true;
        }
        String kind2 = editorialElement.getKind();
        return kind2 != null && (numQ = Gj.v.q(kind2)) != null && numQ.intValue() == 326 && kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.SONGS.getType());
    }

    public final ArrayList f(MediaEntity mediaEntity) {
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        Map<String, Relationship> relationships;
        Relationship relationship2;
        ArrayList arrayList = new ArrayList();
        Map<String, Relationship> relationships2 = mediaEntity.getRelationships();
        MediaEntity[] entities2 = (relationships2 == null || (relationship = relationships2.get(Grouping.Relationship.TABS)) == null || (entities = relationship.getEntities()) == null || (mediaEntity2 = (MediaEntity) p042bi.n.S(entities)) == null || (relationships = mediaEntity2.getRelationships()) == null || (relationship2 = relationships.get("children")) == null) ? null : relationship2.getEntities();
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
