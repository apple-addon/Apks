package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/apple/android/music/typeadapter/FcStructureSerializer;", "Lbk/c;", "Lcom/apple/android/music/model/PageModule;", "<init>", "()V", "Lgk/k;", "jsonDecoder", "Lgk/l;", "element", "readModelObject", "(Lgk/k;Lgk/l;)Lcom/apple/android/music/model/PageModule;", "Lgk/d;", "parent", "", "readChildrenArray", "(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V", "module", "readContentArray", "", "readContentId", "(Lgk/l;)Ljava/lang/String;", "readLinksArray", "", "readLink", "(Lgk/k;Lgk/l;)Ljava/lang/Object;", "Lek/d;", "encoder", "value", "serialize", "(Lek/d;Lcom/apple/android/music/model/PageModule;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/PageModule;", "", "fcKind", "", "isValidFcKind", "(I)Z", "Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "artworkSerializer", "Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class FcStructureSerializer implements p044bk.c<com.apple.android.music.model.PageModule> {
    private final com.apple.android.music.typeadapter.ArtworkUrlSerializer artworkSerializer;
    private final p088dk.e descriptor;

    public FcStructureSerializer() {
            r2 = this;
            r2.<init>()
            com.apple.android.music.typeadapter.ArtworkUrlSerializer r0 = com.apple.android.music.typeadapter.ArtworkUrlSerializer.INSTANCE
            r2.artworkSerializer = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r1 = "FcStructure"
            dk.f r0 = p088dk.h.b(r1, r0)
            r2.descriptor = r0
            return
    }

    private final void readChildrenArray(gk.k r3, gk.C5006d r4, com.apple.android.music.model.PageModule r5) {
            r2 = this;
            java.util.List<gk.l> r0 = r4.f58903a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9
            return
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<gk.l> r4 = r4.f58903a
            java.util.Iterator r4 = r4.iterator()
        L14:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r4.next()
            gk.l r1 = (gk.l) r1
            com.apple.android.music.model.PageModule r1 = r2.readModelObject(r3, r1)
            if (r1 == 0) goto L14
            r0.add(r1)
            goto L14
        L2a:
            r0.trimToSize()
            r5.setChildren(r0)
            return
    }

    private final void readContentArray(gk.k r2, gk.C5006d r3, com.apple.android.music.model.PageModule r4) {
            r1 = this;
            java.util.List<gk.l> r2 = r3.f58903a
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L9
            goto L36
        L9:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List<gk.l> r3 = r3.f58903a
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r3.next()
            gk.l r0 = (gk.l) r0
            java.lang.String r0 = r1.readContentId(r0)
            if (r0 == 0) goto L14
            r2.add(r0)
            goto L14
        L2a:
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L36
            r2.trimToSize()
            r4.setContentIds(r2)
        L36:
            return
    }

    private final java.lang.String readContentId(gk.l r3) {
            r2 = this;
            boolean r2 = r3 instanceof gk.y
            if (r2 != 0) goto L5
            goto L42
        L5:
            gk.y r3 = (gk.y) r3
            java.util.Map<java.lang.String, gk.l> r2 = r3.f58943a
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r0 = r3.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r3.getValue()
            gk.l r3 = (gk.l) r3
            java.lang.String r1 = "contentId"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            boolean r0 = r3 instanceof gk.B
            if (r0 == 0) goto L11
            gk.B r3 = (gk.B) r3
            boolean r0 = r3.f()
            if (r0 == 0) goto L11
            java.lang.String r2 = r3.d()
            return r2
        L42:
            r2 = 0
            return r2
    }

    private final java.lang.Object readLink(gk.k r8, gk.l r9) {
            r7 = this;
            boolean r7 = r9 instanceof gk.y
            r8 = 0
            if (r7 != 0) goto L7
            goto Lad
        L7:
            gk.y r9 = (gk.y) r9
            java.util.Map<java.lang.String, gk.l> r7 = r9.f58943a
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
            r9 = r8
            r0 = r9
            r1 = r0
            r2 = r1
            r3 = r2
        L18:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L8b
            java.lang.Object r4 = r7.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            gk.l r4 = (gk.l) r4
            boolean r6 = r4 instanceof gk.B
            if (r6 == 0) goto L18
            gk.B r4 = (gk.B) r4
            boolean r6 = r4.f()
            if (r6 != 0) goto L3d
            goto L18
        L3d:
            int r6 = r5.hashCode()
            switch(r6) {
                case -880905839: goto L7d;
                case -407108748: goto L6f;
                case 116079: goto L61;
                case 3575610: goto L53;
                case 102727412: goto L45;
                default: goto L44;
            }
        L44:
            goto L18
        L45:
            java.lang.String r6 = "label"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L4e
            goto L18
        L4e:
            java.lang.String r2 = r4.d()
            goto L18
        L53:
            java.lang.String r6 = "type"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L5c
            goto L18
        L5c:
            java.lang.String r9 = r4.d()
            goto L18
        L61:
            java.lang.String r6 = "url"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L6a
            goto L18
        L6a:
            java.lang.String r0 = r4.d()
            goto L18
        L6f:
            java.lang.String r6 = "contentId"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L78
            goto L18
        L78:
            java.lang.String r1 = r4.d()
            goto L18
        L7d:
            java.lang.String r6 = "target"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L86
            goto L18
        L86:
            java.lang.String r3 = r4.d()
            goto L18
        L8b:
            java.lang.String r7 = "content"
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto L94
            return r1
        L94:
            if (r0 == 0) goto Lad
            com.apple.android.music.model.Link r7 = new com.apple.android.music.model.Link
            r7.<init>()
            r7.setLabel(r2)
            r7.setUrl(r0)
            if (r3 == 0) goto Lac
            java.lang.String r8 = "external"
            boolean r8 = r8.equals(r3)
            r7.setExternal(r8)
        Lac:
            return r7
        Lad:
            return r8
    }

    private final void readLinksArray(gk.k r5, gk.C5006d r6, com.apple.android.music.model.PageModule r7) {
            r4 = this;
            java.util.List<gk.l> r0 = r6.f58903a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9
            goto L51
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List<gk.l> r6 = r6.f58903a
            java.util.Iterator r6 = r6.iterator()
        L19:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r6.next()
            gk.l r2 = (gk.l) r2
            java.lang.Object r2 = r4.readLink(r5, r2)
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L31
            r1.add(r2)
            goto L19
        L31:
            boolean r3 = r2 instanceof com.apple.android.music.model.Link
            if (r3 == 0) goto L19
            r0.add(r2)
            goto L19
        L39:
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L45
            r0.trimToSize()
            r7.setLinks(r0)
        L45:
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L51
            r1.trimToSize()
            r7.setContentIds(r1)
        L51:
            return
    }

    private final com.apple.android.music.model.PageModule readModelObject(gk.k r6, gk.l r7) {
            r5 = this;
            boolean r0 = r7 instanceof gk.y
            if (r0 != 0) goto L6
            goto L1ec
        L6:
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            gk.y r7 = (gk.y) r7
            java.util.Map<java.lang.String, gk.l> r7 = r7.f58943a
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
            r1 = 1
        L18:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L1e9
            java.lang.Object r2 = r7.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            gk.l r2 = (gk.l) r2
            if (r1 == 0) goto L18
            int r4 = r3.hashCode()
            switch(r4) {
                case -1422590710: goto L1ca;
                case -1281026575: goto L1a6;
                case -930131835: goto L187;
                case -839930415: goto L168;
                case -731949068: goto L14d;
                case -361151935: goto L12e;
                case -56677412: goto L10f;
                case 3321850: goto Ld9;
                case 3373707: goto Lba;
                case 102977465: goto La5;
                case 110371416: goto L9b;
                case 951530617: goto L87;
                case 1604206095: goto L6a;
                case 1659526655: goto L57;
                case 1661617404: goto L3a;
                default: goto L39;
            }
        L39:
            goto L18
        L3a:
            java.lang.String r4 = "designTag"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L43
            goto L18
        L43:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            boolean r3 = r2.f()
            if (r3 == 0) goto L18
            java.lang.String r2 = r2.d()
            r0.setTag(r2)
            goto L18
        L57:
            java.lang.String r4 = "children"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L60
            goto L18
        L60:
            boolean r3 = r2 instanceof gk.C5006d
            if (r3 == 0) goto L18
            gk.d r2 = (gk.C5006d) r2
            r5.readChildrenArray(r6, r2, r0)
            goto L18
        L6a:
            java.lang.String r4 = "displayStyle"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L73
            goto L18
        L73:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            boolean r3 = r2.f()
            if (r3 == 0) goto L18
            java.lang.String r2 = r2.d()
            r0.setViewDisplayType(r2)
            goto L18
        L87:
            java.lang.String r4 = "content"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L90
            goto L18
        L90:
            boolean r3 = r2 instanceof gk.C5006d
            if (r3 == 0) goto L18
            gk.d r2 = (gk.C5006d) r2
            r5.readContentArray(r6, r2, r0)
            goto L18
        L9b:
            java.lang.String r4 = "title"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto Lc4
            goto L18
        La5:
            java.lang.String r4 = "links"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto Laf
            goto L18
        Laf:
            boolean r3 = r2 instanceof gk.C5006d
            if (r3 == 0) goto L18
            gk.d r2 = (gk.C5006d) r2
            r5.readLinksArray(r6, r2, r0)
            goto L18
        Lba:
            java.lang.String r4 = "name"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto Lc4
            goto L18
        Lc4:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            boolean r3 = r2.f()
            if (r3 == 0) goto L18
            java.lang.String r2 = r2.d()
            r0.setTitle(r2)
            goto L18
        Ld9:
            java.lang.String r4 = "link"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto Le3
            goto L18
        Le3:
            java.lang.Object r2 = r5.readLink(r6, r2)
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto Lfb
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.List r2 = Bd.c.l(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            r3.<init>(r2)
            r0.setContentIds(r3)
            goto L18
        Lfb:
            boolean r3 = r2 instanceof com.apple.android.music.model.Link
            if (r3 == 0) goto L18
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.List r2 = Bd.c.l(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            r3.<init>(r2)
            r0.setLinks(r3)
            goto L18
        L10f:
            java.lang.String r4 = "Description"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L119
            goto L18
        L119:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            boolean r3 = r2.f()
            if (r3 == 0) goto L18
            java.lang.String r2 = r2.d()
            r0.setDescription(r2)
            goto L18
        L12e:
            java.lang.String r4 = "seeAllUrl"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L138
            goto L18
        L138:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            boolean r3 = r2.f()
            if (r3 == 0) goto L18
            java.lang.String r2 = r2.d()
            r0.setRoomUrl(r2)
            goto L18
        L14d:
            java.lang.String r4 = "artwork"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L157
            goto L18
        L157:
            gk.c r3 = r6.g()
            com.apple.android.music.typeadapter.ArtworkUrlSerializer r4 = r5.artworkSerializer
            java.lang.Object r2 = r3.a(r4, r2)
            java.lang.String r2 = (java.lang.String) r2
            r0.setImageUrl(r2)
            goto L18
        L168:
            java.lang.String r4 = "separatorOverride"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L172
            goto L18
        L172:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            boolean r3 = r2.f()
            if (r3 == 0) goto L18
            java.lang.String r2 = r2.d()
            r0.setSeparatorOverride(r2)
            goto L18
        L187:
            java.lang.String r4 = "designBadge"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L191
            goto L18
        L191:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            boolean r3 = r2.f()
            if (r3 == 0) goto L18
            java.lang.String r2 = r2.d()
            r0.setBadge(r2)
            goto L18
        L1a6:
            java.lang.String r4 = "fcKind"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b0
            goto L18
        L1b0:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            java.lang.Integer r3 = gk.m.i(r2)
            if (r3 == 0) goto L18
            int r1 = gk.m.h(r2)
            boolean r2 = r5.isValidFcKind(r1)
            r0.setKind(r1)
            r1 = r2
            goto L18
        L1ca:
            java.lang.String r4 = "adamId"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1d4
            goto L18
        L1d4:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L18
            gk.B r2 = (gk.B) r2
            boolean r3 = r2.f()
            if (r3 == 0) goto L18
            java.lang.String r2 = r2.d()
            r0.setId(r2)
            goto L18
        L1e9:
            if (r1 == 0) goto L1ec
            return r0
        L1ec:
            r5 = 0
            return r5
    }

    @Override // p044bk.b
    public com.apple.android.music.model.PageModule deserialize(ek.c r6) {
            r5 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r6 instanceof gk.k
            r1 = 0
            if (r0 == 0) goto Ld
            gk.k r6 = (gk.k) r6
            goto Le
        Ld:
            r6 = r1
        Le:
            if (r6 == 0) goto L4b
            gk.l r0 = r6.A()
            boolean r2 = r0 instanceof gk.y
            if (r2 != 0) goto L19
            return r1
        L19:
            gk.y r0 = (gk.y) r0
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L25:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4a
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            gk.l r2 = (gk.l) r2
            java.lang.String r4 = "model"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L25
            com.apple.android.music.model.PageModule r1 = r5.readModelObject(r6, r2)
            goto L25
        L4a:
            return r1
        L4b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This serializer can only be used with JSON"
            r5.<init>(r6)
            throw r5
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = r0.descriptor
            return r0
    }

    public boolean isValidFcKind(int r1) {
            r0 = this;
            r0 = 83
            if (r1 == r0) goto L50
            r0 = 330(0x14a, float:4.62E-43)
            if (r1 == r0) goto L50
            r0 = 332(0x14c, float:4.65E-43)
            if (r1 == r0) goto L50
            r0 = 345(0x159, float:4.83E-43)
            if (r1 == r0) goto L50
            r0 = 367(0x16f, float:5.14E-43)
            if (r1 == r0) goto L50
            r0 = 391(0x187, float:5.48E-43)
            if (r1 == r0) goto L50
            r0 = 394(0x18a, float:5.52E-43)
            if (r1 == r0) goto L50
            r0 = 407(0x197, float:5.7E-43)
            if (r1 == r0) goto L50
            r0 = 410(0x19a, float:5.75E-43)
            if (r1 == r0) goto L50
            r0 = 382(0x17e, float:5.35E-43)
            if (r1 == r0) goto L50
            r0 = 383(0x17f, float:5.37E-43)
            if (r1 == r0) goto L50
            r0 = 401(0x191, float:5.62E-43)
            if (r1 == r0) goto L50
            r0 = 402(0x192, float:5.63E-43)
            if (r1 == r0) goto L50
            r0 = 404(0x194, float:5.66E-43)
            if (r1 == r0) goto L50
            r0 = 405(0x195, float:5.68E-43)
            if (r1 == r0) goto L50
            switch(r1) {
                case 315: goto L50;
                case 316: goto L50;
                case 317: goto L50;
                default: goto L3f;
            }
        L3f:
            switch(r1) {
                case 320: goto L50;
                case 321: goto L50;
                case 322: goto L50;
                case 323: goto L50;
                default: goto L42;
            }
        L42:
            switch(r1) {
                case 326: goto L50;
                case 327: goto L50;
                case 328: goto L50;
                default: goto L45;
            }
        L45:
            switch(r1) {
                case 336: goto L50;
                case 337: goto L50;
                case 338: goto L50;
                case 339: goto L50;
                default: goto L48;
            }
        L48:
            switch(r1) {
                case 353: goto L50;
                case 354: goto L50;
                case 355: goto L50;
                case 356: goto L50;
                default: goto L4b;
            }
        L4b:
            switch(r1) {
                case 385: goto L50;
                case 386: goto L50;
                case 387: goto L50;
                case 388: goto L50;
                case 389: goto L50;
                default: goto L4e;
            }
        L4e:
            r0 = 0
            return r0
        L50:
            r0 = 1
            return r0
    }

    public void serialize(ek.d r1, com.apple.android.music.model.PageModule r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof gk.p
            if (r0 == 0) goto Lc
            gk.p r1 = (gk.p) r1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L1a
            gk.y r0 = new gk.y
            bi.y r2 = p042bi.y.f36259a
            r0.<init>(r2)
            r1.E(r0)
            return
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This serializer can only be used with JSON"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            r0.serialize(r1, r2)
            return
    }
}
