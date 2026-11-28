package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/room/MultiRoomEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Le/i;", "context", "", "recommendationId", "Lkotlin/Function0;", "", "onHeaderVisible", "onHeaderInvisible", "<init>", "(Le/i;Ljava/lang/String;Loi/a;Loi/a;)V", "data", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Le/i;", "Ljava/lang/String;", "Loi/a;", "LX8/m0;", "editorialModel", "LX8/m0;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiRoomEpoxyController extends com.airbnb.epoxy.TypedEpoxyController<com.apple.android.music.mediaapi.models.MediaEntity> {
    public static final int $stable = 8;
    public static final com.apple.android.music.room.MultiRoomEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "MultiRoomEpoxyController";
    private final p089e.i context;
    private final X8.m0 editorialModel;
    private final p308oi.a<kotlin.Unit> onHeaderInvisible;
    private final p308oi.a<kotlin.Unit> onHeaderVisible;
    private final java.lang.String recommendationId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.room.MultiRoomEpoxyController$a r0 = new com.apple.android.music.room.MultiRoomEpoxyController$a
            r0.<init>()
            com.apple.android.music.room.MultiRoomEpoxyController.Companion = r0
            return
    }

    public MultiRoomEpoxyController(p089e.i r2, java.lang.String r3, p308oi.a<kotlin.Unit> r4, p308oi.a<kotlin.Unit> r5) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.context = r2
            r1.recommendationId = r3
            r1.onHeaderVisible = r4
            r1.onHeaderInvisible = r5
            X8.m0 r3 = new X8.m0
            r3.<init>(r2)
            r1.editorialModel = r3
            return
    }

    public /* synthetic */ MultiRoomEpoxyController(p089e.i r2, java.lang.String r3, p308oi.a r4, p308oi.a r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r7 = r6 & 4
            if (r7 == 0) goto Lb
            r4 = r0
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L10
            r5 = r0
        L10:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.room.MultiRoomEpoxyController r0, com.apple.android.music.C3256c0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$1$lambda$0(r0, r1, r2, r3)
            return
    }

    private static final kotlin.Unit buildModels$lambda$1(com.apple.android.music.room.MultiRoomEpoxyController r2, com.apple.android.music.InterfaceC3253b0 r3) {
            java.lang.String r0 = "$this$addHeaderBArtwork"
            kotlin.jvm.internal.l.g(r3, r0)
            J4.G0 r0 = new J4.G0
            r1 = 4
            r0.<init>(r2, r1)
            r3.a(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final void buildModels$lambda$1$lambda$0(com.apple.android.music.room.MultiRoomEpoxyController r0, com.apple.android.music.C3256c0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            if (r3 == 0) goto Le
            r1 = 1
            if (r3 == r1) goto L6
            goto L15
        L6:
            oi.a<kotlin.Unit> r0 = r0.onHeaderInvisible
            if (r0 == 0) goto L15
            r0.invoke()
            return
        Le:
            oi.a<kotlin.Unit> r0 = r0.onHeaderVisible
            if (r0 == 0) goto L15
            r0.invoke()
        L15:
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.mediaapi.models.MediaEntity r34) {
            r33 = this;
            r2 = r33
            r6 = r34
            r9 = 1
            if (r6 == 0) goto L5e
            X8.m0 r0 = r2.editorialModel
            r0.getClass()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            if (r0 == 0) goto L17
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.getUber()
            goto L18
        L17:
            r0 = 0
        L18:
            java.util.Objects.toString(r0)
            com.apple.android.music.c0 r0 = new com.apple.android.music.c0
            r0.<init>()
            java.lang.String r1 = "header_artwork"
            r0.p(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r6.getAttributes()
            if (r1 == 0) goto L36
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getUber()
            if (r1 == 0) goto L36
            java.lang.String r1 = r1.getUrl()
            goto L37
        L36:
            r1 = 0
        L37:
            r0.t()
            r0.l = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r6.getAttributes()
            if (r1 == 0) goto L4d
            com.apple.android.music.mediaapi.models.internals.Title r1 = r1.getTitle()
            if (r1 == 0) goto L4d
            java.lang.String r1 = r1.getStringForDisplay()
            goto L4e
        L4d:
            r1 = 0
        L4e:
            r0.t()
            r0.f38402y = r1
            r0.t()
            r0.f38401x = r9
            buildModels$lambda$1(r2, r0)
            r2.add(r0)
        L5e:
            if (r6 == 0) goto L97f
            java.util.Map r0 = r6.getRelationships()
            if (r0 == 0) goto L97f
            java.lang.String r1 = "children"
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L97f
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r0.getEntities()
            if (r11 == 0) goto L97f
            int r12 = r11.length
            r13 = 0
            r3 = r13
            r14 = r3
        L7a:
            if (r14 >= r12) goto L97f
            r1 = r11[r14]
            int r15 = r3 + 1
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L89
            r0.getEditorialElementKind()
        L89:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L98
            com.apple.android.music.mediaapi.models.internals.Title r0 = r0.getTitle()
            if (r0 == 0) goto L98
            r0.getStringForDisplay()
        L98:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto La1
            r0.getLockupStyle()
        La1:
            e.i r0 = r2.context
            android.content.res.Resources r0 = r0.getResources()
            r4 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r0 = r0.getBoolean(r4)
            java.lang.String r4 = r1.getKind()
            java.lang.String r5 = "404"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            r5 = 4
            if (r4 == 0) goto Ld7
            if (r3 != 0) goto Lc2
            X8.m0 r0 = r2.editorialModel
            X8.m0.h(r0, r6, r2, r5)
        Lc2:
            X8.m0 r0 = r2.editorialModel
            r3 = 12
            X8.m0.h(r0, r1, r2, r3)
        Lc9:
            r17 = r9
            r24 = r11
            r25 = r12
            r22 = r14
            r6 = 2
            r7 = 0
            r9 = 3
            r14 = r13
            goto L96e
        Ld7:
            java.lang.String r4 = r1.getKind()
            java.lang.String r8 = "405"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r8)
            if (r4 == 0) goto L141
            X8.m0 r0 = r2.editorialModel
            r0.getClass()
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r1.getAttributes()
            if (r4 == 0) goto Lc9
            com.apple.android.music.mediaapi.models.Link[] r4 = r4.getLinks()
            if (r4 == 0) goto Lc9
            int r5 = r4.length
            r8 = r13
        Lf6:
            if (r8 >= r5) goto Lc9
            r10 = r4[r8]
            java.lang.String r16 = r10.getLabel()
            if (r16 == 0) goto L106
            int r16 = r16.length()
            if (r16 != 0) goto L109
        L106:
            r17 = r9
            goto L13c
        L109:
            com.apple.android.music.Y r7 = new com.apple.android.music.Y
            r7.<init>()
            r17 = r9
            java.lang.String r9 = r1.getId()
            r7.p(r9)
            java.lang.String r9 = r10.getLabel()
            r7.t()
            r7.f38257y = r9
            r7.t()
            r7.f38256x = r3
            J4.W2 r9 = new J4.W2
            r9.<init>(r10, r0)
            r7.t()
            r7.f38255k = r9
            Cg.a r9 = new Cg.a
            r9.<init>(r0, r1)
            r7.t()
            r7.l = r9
            r2.add(r7)
        L13c:
            int r8 = r8 + 1
            r9 = r17
            goto Lf6
        L141:
            r17 = r9
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r1.getAttributes()
            if (r4 == 0) goto L14e
            java.lang.String r4 = r4.getEditorialElementKind()
            goto L14f
        L14e:
            r4 = 0
        L14f:
            java.lang.String r7 = "345"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r7)
            if (r4 == 0) goto L962
            java.util.Map r4 = r1.getRelationships()
            java.lang.String r7 = "contents"
            if (r4 == 0) goto L17e
            java.lang.Object r4 = r4.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L17e
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L17e
            java.lang.Object r4 = p042bi.n.W(r13, r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            if (r4 == 0) goto L17e
            int r4 = r4.getContentType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L17f
        L17e:
            r4 = 0
        L17f:
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r1.getAttributes()
            if (r8 == 0) goto L188
            r8.getLockupStyle()
        L188:
            r1.getEditorialTitle()
            X8.m0 r8 = r2.editorialModel
            r8.getClass()
            com.apple.android.music.V r9 = new com.apple.android.music.V
            r9.<init>()
            java.lang.String r10 = "multi-room-shelf-divider"
            r9.p(r10)
            e.i r8 = r8.f26051a
            android.content.res.Resources r8 = r8.getResources()
            r10 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r8 = r8.getDimension(r10)
            r9.O(r8)
            r8 = 0
            r9.N(r8)
            r2.add(r9)
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r1.getAttributes()
            if (r8 == 0) goto L1c1
            java.lang.String r8 = r8.getLockupStyle()
            r32 = r8
            r8 = r4
            r4 = r32
            goto L1c3
        L1c1:
            r8 = r4
            r4 = 0
        L1c3:
            if (r4 == 0) goto L8a1
            int r20 = r4.hashCode()
            java.lang.String r10 = ":relationship:"
            java.lang.String r9 = ":carousel"
            java.lang.String r5 = "element:"
            switch(r20) {
                case -1691647196: goto L87c;
                case -1085510111: goto L80f;
                case -1082579487: goto L78e;
                case -604381570: goto L6f6;
                case -535407425: goto L650;
                case -4463014: goto L443;
                case 2228070: goto L21d;
                case 854434316: goto L214;
                case 1084009780: goto L203;
                case 1384221068: goto L1f0;
                case 1694602882: goto L1de;
                default: goto L1d2;
            }
        L1d2:
            r24 = r11
            r25 = r12
            r22 = r14
            r6 = 2
            r7 = 0
            r9 = 3
            r14 = 0
            goto L96e
        L1de:
            java.lang.String r5 = "Exclusive+Copy"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L1e7
            goto L1d2
        L1e7:
            r24 = r11
            r25 = r12
            r22 = r14
            r14 = 0
            goto L707
        L1f0:
            java.lang.String r5 = "Spotlight+Copy"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L1f9
            goto L1d2
        L1f9:
            r24 = r11
            r25 = r12
            r22 = r14
            r6 = 2
            r14 = 0
            goto L88e
        L203:
            java.lang.String r13 = "Spotlight"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L20c
            goto L1d2
        L20c:
            r23 = r1
            r24 = r11
            r25 = r12
            goto L453
        L214:
            java.lang.String r13 = "Grid+ShortCopy"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L226
            goto L1d2
        L21d:
            java.lang.String r13 = "Grid"
            boolean r13 = r4.equals(r13)
            if (r13 != 0) goto L226
            goto L1d2
        L226:
            if (r0 == 0) goto L2df
            if (r8 != 0) goto L22b
            goto L238
        L22b:
            int r0 = r8.intValue()
            r5 = 6
            if (r0 != r5) goto L238
            X8.m0 r0 = r2.editorialModel
            r0.g(r1, r2, r3, r4)
            goto L1d2
        L238:
            if (r8 != 0) goto L23b
            goto L243
        L23b:
            int r0 = r8.intValue()
            r5 = 42
            if (r0 == r5) goto L2d8
        L243:
            if (r8 != 0) goto L246
            goto L250
        L246:
            int r0 = r8.intValue()
            r5 = r17
            if (r0 != r5) goto L250
            goto L2d8
        L250:
            if (r8 != 0) goto L253
            goto L270
        L253:
            int r0 = r8.intValue()
            r5 = 4
            if (r0 != r5) goto L270
            X8.m0 r0 = r2.editorialModel
            r0.getClass()
            r0.i(r1, r2, r4)
        L262:
            r24 = r11
            r25 = r12
        L266:
            r22 = r14
            r6 = 2
            r7 = 0
            r9 = 3
            r14 = 0
        L26c:
            r17 = 1
            goto L96e
        L270:
            if (r8 != 0) goto L273
            goto L27b
        L273:
            int r0 = r8.intValue()
            r5 = 14
            if (r0 == r5) goto L2d1
        L27b:
            if (r8 != 0) goto L27e
            goto L286
        L27e:
            int r0 = r8.intValue()
            r5 = 2
            if (r0 != r5) goto L286
            goto L2d1
        L286:
            if (r8 != 0) goto L289
            goto L2a1
        L289:
            int r0 = r8.intValue()
            r5 = 9
            if (r0 != r5) goto L2a1
            X8.m0 r0 = r2.editorialModel
            boolean r3 = r1 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r3 == 0) goto L29b
            com.apple.android.music.mediaapi.models.EditorialElement r1 = (com.apple.android.music.mediaapi.models.EditorialElement) r1
        L299:
            r3 = 0
            goto L29d
        L29b:
            r1 = 0
            goto L299
        L29d:
            r0.f(r1, r2, r4, r3)
            goto L262
        L2a1:
            if (r8 != 0) goto L2a4
            goto L2ab
        L2a4:
            int r0 = r8.intValue()
            r5 = 3
            if (r0 == r5) goto L2ca
        L2ab:
            if (r8 != 0) goto L2ae
            goto L2b6
        L2ae:
            int r0 = r8.intValue()
            r5 = 33
            if (r0 == r5) goto L2ca
        L2b6:
            if (r8 != 0) goto L2b9
            goto L2c2
        L2b9:
            int r0 = r8.intValue()
            r5 = 27
            if (r0 != r5) goto L2c2
            goto L2ca
        L2c2:
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L262
        L2ca:
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
            goto L262
        L2d1:
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
            goto L262
        L2d8:
            X8.m0 r0 = r2.editorialModel
            r3 = 0
            r0.f(r1, r2, r4, r3)
            goto L262
        L2df:
            X8.m0 r0 = r2.editorialModel
            r0.getClass()
            java.util.Map r3 = r1.getRelationships()
            if (r3 == 0) goto L2f7
            java.lang.Object r3 = r3.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L2f7
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            goto L2f8
        L2f7:
            r3 = 0
        L2f8:
            e.i r7 = r0.f26051a
            com.apple.android.music.common.t0 r8 = X8.m0.l(r7, r1)
            r13 = r1
            com.apple.android.music.mediaapi.models.EditorialElement r13 = (com.apple.android.music.mediaapi.models.EditorialElement) r13
            r23 = r1
            int r1 = r0.f26052b
            r0.d(r13, r8, r1, r2)
            if (r3 == 0) goto L262
            X8.b0 r13 = new X8.b0
            r13.<init>(r0)
            java.lang.String r6 = r23.getId()
            r19 = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r5)
            r7.append(r6)
            r7.append(r9)
            java.lang.String r6 = r7.toString()
            r13.p(r6)
            float r1 = (float) r1
            r13.G(r1)
            int r1 = r0.f26060j
            r13.L(r1)
            com.airbnb.epoxy.Carousel$b r24 = new com.airbnb.epoxy.Carousel$b
            android.content.res.Resources r1 = r19.getResources()
            r6 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r26 = r1.getDimensionPixelSize(r6)
            android.content.res.Resources r1 = r19.getResources()
            r6 = 2131165488(0x7f070130, float:1.7945195E38)
            int r28 = r1.getDimensionPixelSize(r6)
            int r1 = r0.f26059i
            int r6 = r0.f26058h
            r27 = r6
            r29 = r1
            r25 = r6
            r24.<init>(r25, r26, r27, r28, r29)
            r1 = r24
            r13.K(r1)
            java.lang.String r1 = r23.getId()
            r13.E(r1)
            J3.E r1 = new J3.E
            r6 = 2
            r1.<init>(r6)
            r13.H(r1)
            A6.m r1 = new A6.m
            r1.<init>()
            r13.J(r1)
            r23.getId()
            r23.getTitle()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r6 = r3.length
            r7 = 0
        L37f:
            if (r7 >= r6) goto L437
            r9 = r3[r7]
            com.apple.android.music.mediaapi.models.internals.Attributes r19 = r9.getAttributes()
            if (r19 == 0) goto L416
            r19 = r3
            com.apple.android.music.D1 r3 = new com.apple.android.music.D1
            r3.<init>()
            r20 = r6
            java.lang.String r6 = r23.getId()
            r21 = r7
            java.lang.String r7 = r9.getId()
            r24 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r5)
            r11.append(r6)
            r11.append(r10)
            r11.append(r7)
            java.lang.String r6 = r11.toString()
            r3.p(r6)
            java.lang.String r6 = r9.getArtworkBGColor()
            r3.t()
            r3.f37948M = r6
            java.lang.String r6 = r9.getImageUrl()
            r3.t()
            r3.f37949Q = r6
            float r6 = r9.getImageAspectRatio()
            r3.t()
            r3.f37947L = r6
            q8.W2 r6 = r0.f26056f
            r25 = r12
            r7 = 0
            r11 = 0
            com.apple.android.music.model.CollectionItemView r12 = r9.toCollectionItemView(r7, r11)
            int r6 = r6.b(r12)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3.t()
            r3.f37950T = r6
            java.lang.String r6 = r9.getTitle()
            r3.t()
            r3.f37952x = r6
            java.lang.String r6 = r0.k(r9, r4)
            r3.t()
            r3.f37953y = r6
            java.lang.String r6 = r0.j(r9, r4)
            r3.t()
            r3.f37946H = r6
            X8.N r6 = new X8.N
            r6.<init>(r9, r0, r8)
            r3.t()
            r3.f37951k = r6
            H6.b r6 = new H6.b
            r7 = 3
            r6.<init>(r9, r7, r0)
            r3.t()
            r3.l = r6
            goto L424
        L416:
            r19 = r3
            r20 = r6
            r21 = r7
            r24 = r11
            r25 = r12
            r9.getTitle()
            r3 = 0
        L424:
            if (r3 == 0) goto L429
            r1.add(r3)
        L429:
            r17 = 1
            int r7 = r21 + 1
            r3 = r19
            r6 = r20
            r11 = r24
            r12 = r25
            goto L37f
        L437:
            r24 = r11
            r25 = r12
            r13.F(r1)
            r2.add(r13)
            goto L266
        L443:
            r23 = r1
            r24 = r11
            r25 = r12
            java.lang.String r1 = "Spotlight+ShortCopy"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L453
            goto L266
        L453:
            if (r0 == 0) goto L645
            if (r8 != 0) goto L45a
        L457:
            r1 = r23
            goto L46b
        L45a:
            int r0 = r8.intValue()
            r1 = 4
            if (r0 != r1) goto L457
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r1 = r23
            r0.a(r1, r2, r3, r4, r5)
            goto L266
        L46b:
            if (r8 != 0) goto L46e
            goto L476
        L46e:
            int r0 = r8.intValue()
            r6 = 33
            if (r0 == r6) goto L4b5
        L476:
            if (r8 != 0) goto L479
            goto L481
        L479:
            int r0 = r8.intValue()
            r6 = 27
            if (r0 == r6) goto L4b5
        L481:
            if (r8 != 0) goto L484
            goto L48c
        L484:
            int r0 = r8.intValue()
            r6 = 9
            if (r0 == r6) goto L4b5
        L48c:
            if (r8 != 0) goto L48f
            goto L497
        L48f:
            int r0 = r8.intValue()
            r6 = 42
            if (r0 == r6) goto L4b5
        L497:
            if (r8 != 0) goto L49a
            goto L4a1
        L49a:
            int r0 = r8.intValue()
            r6 = 6
            if (r0 == r6) goto L4b5
        L4a1:
            if (r8 != 0) goto L4a4
            goto L4ab
        L4a4:
            int r0 = r8.intValue()
            r6 = 1
            if (r0 == r6) goto L4b5
        L4ab:
            if (r8 != 0) goto L4ae
            goto L4ba
        L4ae:
            int r0 = r8.intValue()
            r6 = 3
            if (r0 != r6) goto L4ba
        L4b5:
            r22 = r14
            r14 = 0
            goto L63f
        L4ba:
            if (r8 != 0) goto L4bd
            goto L4c5
        L4bd:
            int r0 = r8.intValue()
            r6 = 14
            if (r0 == r6) goto L4d9
        L4c5:
            if (r8 != 0) goto L4c8
            goto L4d0
        L4c8:
            int r0 = r8.intValue()
            r6 = 2
            if (r0 != r6) goto L4d0
            goto L4d9
        L4d0:
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L266
        L4d9:
            X8.m0 r0 = r2.editorialModel
            r0.getClass()
            java.util.Map r3 = r1.getRelationships()
            if (r3 == 0) goto L4f1
            java.lang.Object r3 = r3.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L4f1
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            goto L4f2
        L4f1:
            r3 = 0
        L4f2:
            e.i r6 = r0.f26051a
            com.apple.android.music.common.t0 r7 = X8.m0.l(r6, r1)
            r8 = r1
            com.apple.android.music.mediaapi.models.EditorialElement r8 = (com.apple.android.music.mediaapi.models.EditorialElement) r8
            r11 = 1
            r0.d(r8, r7, r11, r2)
            if (r3 == 0) goto L637
            X8.g0 r8 = new X8.g0
            r8.<init>(r0)
            java.lang.String r11 = r1.getId()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r5)
            r12.append(r11)
            r12.append(r9)
            java.lang.String r9 = r12.toString()
            r8.p(r9)
            r11 = 1
            float r9 = (float) r11
            r8.G(r9)
            int r9 = r0.f26060j
            r8.L(r9)
            com.airbnb.epoxy.Carousel$b r26 = new com.airbnb.epoxy.Carousel$b
            android.content.res.Resources r9 = r6.getResources()
            r11 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r28 = r9.getDimensionPixelSize(r11)
            android.content.res.Resources r6 = r6.getResources()
            r9 = 2131165488(0x7f070130, float:1.7945195E38)
            int r30 = r6.getDimensionPixelSize(r9)
            int r6 = r0.f26059i
            int r9 = r0.f26058h
            r29 = r9
            r31 = r6
            r27 = r9
            r26.<init>(r27, r28, r29, r30, r31)
            r6 = r26
            r8.K(r6)
            java.lang.String r6 = r1.getId()
            r8.E(r6)
            com.google.android.gms.internal.measurement.j2 r6 = new com.google.android.gms.internal.measurement.j2
            r9 = 5
            r6.<init>(r9)
            r8.H(r6)
            com.apple.android.music.library3.X0 r6 = new com.apple.android.music.library3.X0
            r6.<init>()
            r8.J(r6)
            r1.getId()
            r1.getTitle()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r9 = r3.length
            r11 = 0
        L575:
            if (r11 >= r9) goto L62d
            r12 = r3[r11]
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r12.getAttributes()
            if (r13 == 0) goto L60b
            java.lang.String r13 = com.apple.android.music.collection.mediaapi.controller.b.c.c(r12, r4)
            r19 = r3
            com.apple.android.music.E1 r3 = new com.apple.android.music.E1
            r3.<init>()
            r20 = r9
            java.lang.String r9 = r1.getId()
            r21 = r11
            java.lang.String r11 = r12.getId()
            r22 = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r5)
            r14.append(r9)
            r14.append(r10)
            r14.append(r11)
            java.lang.String r9 = r14.toString()
            r3.p(r9)
            java.lang.String r9 = r12.getArtworkBGColor()
            r3.t()
            r3.f37966M = r9
            java.lang.String r9 = r12.getImageUrl()
            r3.t()
            r3.f37967Q = r9
            float r9 = r12.getImageAspectRatio()
            r3.t()
            r3.f37965L = r9
            q8.W2 r9 = r0.f26056f
            r18 = r5
            r11 = 0
            r14 = 0
            com.apple.android.music.model.CollectionItemView r5 = r12.toCollectionItemView(r11, r14)
            int r5 = r9.b(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3.t()
            r3.f37968T = r5
            java.lang.String r5 = r12.getTitle()
            r3.t()
            r3.f37970x = r5
            java.lang.String r5 = r12.getSubtitle()
            r3.t()
            r3.f37971y = r5
            r3.t()
            r3.f37964H = r13
            X8.e0 r5 = new X8.e0
            r5.<init>(r12, r0, r7)
            r3.t()
            r3.f37969k = r5
            X8.f0 r5 = new X8.f0
            r5.<init>(r0, r12)
            r3.t()
            r3.l = r5
            goto L61a
        L60b:
            r19 = r3
            r18 = r5
            r20 = r9
            r21 = r11
            r22 = r14
            r14 = 0
            r12.getTitle()
            r3 = 0
        L61a:
            if (r3 == 0) goto L61f
            r6.add(r3)
        L61f:
            r17 = 1
            int r11 = r21 + 1
            r5 = r18
            r3 = r19
            r9 = r20
            r14 = r22
            goto L575
        L62d:
            r22 = r14
            r14 = 0
            r8.F(r6)
            r2.add(r8)
            goto L63a
        L637:
            r22 = r14
            r14 = 0
        L63a:
            r6 = 2
        L63b:
            r7 = 0
        L63c:
            r9 = 3
            goto L26c
        L63f:
            X8.m0 r0 = r2.editorialModel
            r0.g(r1, r2, r3, r4)
            goto L63a
        L645:
            r22 = r14
            r1 = r23
            r14 = 0
            X8.m0 r0 = r2.editorialModel
            r0.e(r1, r2, r4)
            goto L63a
        L650:
            r24 = r11
            r25 = r12
            r22 = r14
            r14 = 0
            java.lang.String r5 = "Default+Copy"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L660
            goto L63a
        L660:
            if (r0 == 0) goto L6ed
            if (r8 != 0) goto L665
            goto L66d
        L665:
            int r0 = r8.intValue()
            r5 = 9
            if (r0 == r5) goto L6e5
        L66d:
            if (r8 != 0) goto L670
            goto L678
        L670:
            int r0 = r8.intValue()
            r5 = 14
            if (r0 == r5) goto L6e5
        L678:
            if (r8 != 0) goto L67b
            goto L683
        L67b:
            int r0 = r8.intValue()
            r5 = 42
            if (r0 == r5) goto L6e5
        L683:
            if (r8 != 0) goto L686
            goto L68d
        L686:
            int r0 = r8.intValue()
            r6 = 2
            if (r0 == r6) goto L6e5
        L68d:
            if (r8 != 0) goto L690
            goto L697
        L690:
            int r0 = r8.intValue()
            r5 = 4
            if (r0 == r5) goto L6e5
        L697:
            if (r8 != 0) goto L69a
            goto L6a2
        L69a:
            int r0 = r8.intValue()
            r5 = 3
            if (r0 != r5) goto L6a2
            goto L6e5
        L6a2:
            if (r8 != 0) goto L6a5
            goto L6b3
        L6a5:
            int r0 = r8.intValue()
            r11 = 1
            if (r0 != r11) goto L6b3
            X8.m0 r0 = r2.editorialModel
            r3 = 0
            r0.f(r1, r2, r4, r3)
            goto L63a
        L6b3:
            if (r8 != 0) goto L6b6
            goto L6bd
        L6b6:
            int r0 = r8.intValue()
            r5 = 6
            if (r0 == r5) goto L6dd
        L6bd:
            if (r8 != 0) goto L6c0
            goto L6c8
        L6c0:
            int r0 = r8.intValue()
            r5 = 33
            if (r0 == r5) goto L6dd
        L6c8:
            if (r8 != 0) goto L6cb
            goto L6d4
        L6cb:
            int r0 = r8.intValue()
            r5 = 27
            if (r0 != r5) goto L6d4
            goto L6dd
        L6d4:
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63a
        L6dd:
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
            goto L63a
        L6e5:
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
            goto L63a
        L6ed:
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63a
        L6f6:
            r24 = r11
            r25 = r12
            r22 = r14
            r14 = 0
            java.lang.String r5 = "Exclusive"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L707
            goto L63a
        L707:
            if (r0 == 0) goto L736
            if (r8 != 0) goto L70c
            goto L71b
        L70c:
            int r0 = r8.intValue()
            r5 = 14
            if (r0 != r5) goto L71b
            X8.m0 r0 = r2.editorialModel
            r0.i(r1, r2, r4)
            goto L63a
        L71b:
            if (r8 != 0) goto L71e
            goto L72d
        L71e:
            int r0 = r8.intValue()
            r6 = 2
            if (r0 != r6) goto L72d
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
            goto L63a
        L72d:
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63a
        L736:
            java.util.Map r0 = r1.getRelationships()
            if (r0 == 0) goto L75b
            java.lang.Object r0 = r0.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L75b
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L75b
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 == 0) goto L75b
            int r0 = r0.getContentType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L75c
        L75b:
            r0 = 0
        L75c:
            if (r0 != 0) goto L75f
            goto L766
        L75f:
            int r5 = r0.intValue()
            r6 = 2
            if (r5 == r6) goto L785
        L766:
            if (r0 != 0) goto L769
            goto L771
        L769:
            int r5 = r0.intValue()
            r6 = 14
            if (r5 == r6) goto L785
        L771:
            if (r0 != 0) goto L774
            goto L77d
        L774:
            int r0 = r0.intValue()
            r5 = 9
            if (r0 != r5) goto L77d
            goto L785
        L77d:
            X8.m0 r0 = r2.editorialModel
            r3 = 0
            r0.e(r1, r2, r3)
            goto L63a
        L785:
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63a
        L78e:
            r24 = r11
            r25 = r12
            r22 = r14
            r14 = 0
            java.lang.String r5 = "SmallStack"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L79f
            goto L63a
        L79f:
            if (r0 == 0) goto L805
            if (r8 != 0) goto L7a4
            goto L7ac
        L7a4:
            int r0 = r8.intValue()
            r5 = 9
            if (r0 == r5) goto L7c0
        L7ac:
            if (r8 != 0) goto L7af
            goto L7b6
        L7af:
            int r0 = r8.intValue()
            r5 = 4
            if (r0 == r5) goto L7c0
        L7b6:
            if (r8 != 0) goto L7b9
            goto L7c2
        L7b9:
            int r0 = r8.intValue()
            r5 = 3
            if (r0 != r5) goto L7c2
        L7c0:
            r6 = 2
            goto L7fd
        L7c2:
            if (r8 != 0) goto L7c5
            goto L7d4
        L7c5:
            int r0 = r8.intValue()
            r11 = 1
            if (r0 != r11) goto L7d4
            X8.m0 r0 = r2.editorialModel
            r3 = 0
            r0.f(r1, r2, r4, r3)
            goto L63a
        L7d4:
            if (r8 != 0) goto L7d7
            goto L7df
        L7d7:
            int r0 = r8.intValue()
            r5 = 14
            if (r0 == r5) goto L7f4
        L7df:
            if (r8 != 0) goto L7e3
            r6 = 2
            goto L7eb
        L7e3:
            int r0 = r8.intValue()
            r6 = 2
            if (r0 != r6) goto L7eb
            goto L7f5
        L7eb:
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63b
        L7f4:
            r6 = 2
        L7f5:
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
            goto L63b
        L7fd:
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
            goto L63b
        L805:
            r6 = 2
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63b
        L80f:
            r24 = r11
            r25 = r12
            r22 = r14
            r6 = 2
            r14 = 0
            java.lang.String r5 = "Default"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L821
            goto L63b
        L821:
            if (r0 == 0) goto L872
            if (r8 != 0) goto L826
            goto L835
        L826:
            int r0 = r8.intValue()
            r11 = 1
            if (r0 != r11) goto L835
            X8.m0 r0 = r2.editorialModel
            r3 = 0
            r0.f(r1, r2, r4, r3)
            goto L63b
        L835:
            if (r8 != 0) goto L838
            goto L840
        L838:
            int r0 = r8.intValue()
            r5 = 42
            if (r0 == r5) goto L86a
        L840:
            if (r8 != 0) goto L843
            goto L84a
        L843:
            int r0 = r8.intValue()
            r5 = 4
            if (r0 == r5) goto L86a
        L84a:
            if (r8 != 0) goto L84d
            goto L855
        L84d:
            int r0 = r8.intValue()
            r5 = 33
            if (r0 == r5) goto L86a
        L855:
            if (r8 != 0) goto L858
            goto L861
        L858:
            int r0 = r8.intValue()
            r5 = 27
            if (r0 != r5) goto L861
            goto L86a
        L861:
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63b
        L86a:
            X8.m0 r0 = r2.editorialModel
            r5 = 0
            r0.a(r1, r2, r3, r4, r5)
            goto L63b
        L872:
            X8.m0 r0 = r2.editorialModel
            r5 = 24
            r4 = 0
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63b
        L87c:
            r24 = r11
            r25 = r12
            r22 = r14
            r6 = 2
            r14 = 0
            java.lang.String r5 = "Exclusive+ShortCopy"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L88e
            goto L63b
        L88e:
            if (r0 == 0) goto L899
            X8.m0 r0 = r2.editorialModel
            r5 = 16
            X8.m0.c(r0, r1, r2, r3, r4, r5)
            goto L63b
        L899:
            X8.m0 r0 = r2.editorialModel
            r7 = 0
            r0.e(r1, r2, r7)
            goto L63c
        L8a1:
            r24 = r11
            r25 = r12
            r22 = r14
            r6 = 2
            r7 = 0
            r14 = 0
            if (r0 == 0) goto L92d
            if (r8 != 0) goto L8af
            goto L8b7
        L8af:
            int r0 = r8.intValue()
            r5 = 9
            if (r0 == r5) goto L922
        L8b7:
            if (r8 != 0) goto L8ba
            goto L8c2
        L8ba:
            int r0 = r8.intValue()
            r5 = 42
            if (r0 == r5) goto L922
        L8c2:
            if (r8 != 0) goto L8c5
            goto L8cc
        L8c5:
            int r0 = r8.intValue()
            r5 = 4
            if (r0 == r5) goto L922
        L8cc:
            if (r8 != 0) goto L8d0
            r9 = 3
            goto L8d7
        L8d0:
            int r0 = r8.intValue()
            r9 = 3
            if (r0 == r9) goto L923
        L8d7:
            if (r8 != 0) goto L8da
            goto L8e2
        L8da:
            int r0 = r8.intValue()
            r5 = 33
            if (r0 == r5) goto L923
        L8e2:
            if (r8 != 0) goto L8e5
            goto L8ee
        L8e5:
            int r0 = r8.intValue()
            r5 = 27
            if (r0 != r5) goto L8ee
            goto L923
        L8ee:
            if (r8 != 0) goto L8f1
            goto L90d
        L8f1:
            int r0 = r8.intValue()
            r11 = 1
            if (r0 != r11) goto L90d
            X8.m0 r0 = r2.editorialModel
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r1.getAttributes()
            if (r3 == 0) goto L905
            java.lang.String r3 = r3.getLockupStyle()
            goto L906
        L905:
            r3 = r7
        L906:
            java.lang.String r4 = r2.recommendationId
            r0.f(r1, r2, r3, r4)
            goto L26c
        L90d:
            X8.m0 r0 = r2.editorialModel
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r1.getAttributes()
            if (r4 == 0) goto L91a
            java.lang.String r4 = r4.getLockupStyle()
            goto L91b
        L91a:
            r4 = r7
        L91b:
            java.lang.String r5 = r2.recommendationId
            r0.b(r1, r2, r3, r4, r5)
            goto L26c
        L922:
            r9 = 3
        L923:
            X8.m0 r0 = r2.editorialModel
            r4 = 0
            java.lang.String r5 = r2.recommendationId
            r0.a(r1, r2, r3, r4, r5)
            goto L26c
        L92d:
            r9 = 3
            if (r8 != 0) goto L931
            goto L94d
        L931:
            int r0 = r8.intValue()
            r11 = 1
            if (r0 != r11) goto L94d
            X8.m0 r0 = r2.editorialModel
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r1.getAttributes()
            if (r3 == 0) goto L945
            java.lang.String r3 = r3.getLockupStyle()
            goto L946
        L945:
            r3 = r7
        L946:
            java.lang.String r4 = r2.recommendationId
            r0.f(r1, r2, r3, r4)
            goto L26c
        L94d:
            X8.m0 r0 = r2.editorialModel
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r1.getAttributes()
            if (r4 == 0) goto L95a
            java.lang.String r4 = r4.getLockupStyle()
            goto L95b
        L95a:
            r4 = r7
        L95b:
            java.lang.String r5 = r2.recommendationId
            r0.b(r1, r2, r3, r4, r5)
            goto L26c
        L962:
            r24 = r11
            r25 = r12
            r22 = r14
            r6 = 2
            r7 = 0
            r9 = 3
            r14 = r13
            goto L26c
        L96e:
            int r0 = r22 + 1
            r2 = r33
            r6 = r34
            r13 = r14
            r3 = r15
            r9 = r17
            r11 = r24
            r12 = r25
            r14 = r0
            goto L7a
        L97f:
            return
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            r0.buildModels2(r1)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            X8.m0 r1 = r1.editorialModel
            com.apple.android.music.room.h r1 = r1.f26057g
            r1.getClass()
            c8.b r0 = r1.f48634b
            r0.c(r2)
            r0.a(r2)
            java.util.LinkedHashSet r0 = r1.f48633a
            r0.add(r2)
            com.apple.android.music.room.h$a r1 = r1.f48635c
            r2.removeOnAttachStateChangeListener(r1)
            r2.addOnAttachStateChangeListener(r1)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L2c
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L2d
        L2c:
            r1 = 0
        L2d:
            if (r1 == 0) goto L32
            r2 = 1
            r1.f33095b0 = r2
        L32:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            X8.m0 r1 = r1.editorialModel
            com.apple.android.music.room.h r1 = r1.f26057g
            r1.getClass()
            c8.b r0 = r1.f48634b
            r0.c(r2)
            java.util.LinkedHashSet r0 = r1.f48633a
            r0.remove(r2)
            com.apple.android.music.room.h$a r1 = r1.f48635c
            r2.removeOnAttachStateChangeListener(r1)
            return
    }
}
