package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Reaction;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "id", "", "(Ljava/lang/String;)V", "reaction", "Lcom/apple/android/music/model/Reaction;", "(Lcom/apple/android/music/model/Reaction;)V", "getContentType", "", "toCollectionItemView", "Lcom/apple/android/music/model/CollectionItemView;", "extras", "Landroid/os/Bundle;", "shouldMapRelationship", "", "getSubtitle", "getDescription", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Reaction extends com.apple.android.music.mediaapi.models.MediaEntity {
    public Reaction() {
            r0 = this;
            r0.<init>()
            return
    }

    public Reaction(com.apple.android.music.model.Reaction r196) {
            r195 = this;
            r0 = r195
            r1 = r196
            java.lang.String r2 = "reaction"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.<init>()
            long r2 = r1.getPersonPersistentID()
            long r4 = r1.getPlaylistItemPersistentID()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r2 = "_"
            r6.append(r2)
            r6.append(r4)
            java.lang.String r2 = r6.toString()
            r0.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.REACTIONS
            java.lang.String r2 = r2.getType()
            r0.setType(r2)
            java.lang.String r149 = r1.getReaction()
            java.lang.String r7 = r1.getPersonName()
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = new com.apple.android.music.mediaapi.models.internals.Attributes
            r193 = 16777215(0xffffff, float:2.3509886E-38)
            r194 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = 0
            r94 = 0
            r95 = 0
            r96 = 0
            r97 = 0
            r98 = 0
            r99 = 0
            r100 = 0
            r101 = 0
            r102 = 0
            r103 = 0
            r104 = 0
            r105 = 0
            r106 = 0
            r107 = 0
            r108 = 0
            r109 = 0
            r110 = 0
            r111 = 0
            r112 = 0
            r113 = 0
            r114 = 0
            r115 = 0
            r116 = 0
            r117 = 0
            r118 = 0
            r119 = 0
            r120 = 0
            r121 = 0
            r122 = 0
            r123 = 0
            r124 = 0
            r125 = 0
            r126 = 0
            r127 = 0
            r128 = 0
            r129 = 0
            r130 = 0
            r131 = 0
            r132 = 0
            r133 = 0
            r134 = 0
            r135 = 0
            r136 = 0
            r137 = 0
            r138 = 0
            r139 = 0
            r140 = 0
            r141 = 0
            r142 = 0
            r143 = 0
            r144 = 0
            r145 = 0
            r146 = 0
            r147 = 0
            r148 = 0
            r150 = 0
            r151 = 0
            r152 = 0
            r153 = 0
            r154 = 0
            r155 = 0
            r156 = 0
            r157 = 0
            r158 = 0
            r159 = 0
            r160 = 0
            r161 = 0
            r162 = 0
            r163 = 0
            r164 = 0
            r165 = 0
            r166 = 0
            r167 = 0
            r168 = 0
            r169 = 0
            r170 = 0
            r171 = 0
            r172 = 0
            r173 = 0
            r174 = 0
            r175 = 0
            r176 = 0
            r177 = 0
            r178 = 0
            r179 = 0
            r180 = 0
            r181 = 0
            r182 = 0
            r183 = 0
            r184 = 0
            r185 = 0
            r186 = 0
            r187 = 0
            r188 = -9
            r189 = -1
            r190 = -1
            r191 = -1
            r192 = -131073(0xfffffffffffdffff, float:NaN)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192, r193, r194)
            r0.setAttributes(r3)
            com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes r2 = new com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes
            r2.<init>(r1)
            r0.setLibraryAttributes(r2)
            return
    }

    public Reaction(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.REACTIONS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 53
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r3 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r3.getAttributes()
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.getReaction()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L17
            java.lang.String r1 = r3.getName()
        L17:
            java.lang.String r3 = "Reaction: "
            java.lang.String r2 = " from "
            java.lang.String r3 = J4.C1480w1.d(r3, r0, r2, r1)
            return r3
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r5, boolean r6) {
            r4 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r4.getLibraryAttributes()
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes
            r0 = 0
            if (r6 == 0) goto Lc
            com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes) r5
            goto Ld
        Lc:
            r5 = r0
        Ld:
            com.apple.android.music.model.Reaction r6 = new com.apple.android.music.model.Reaction
            r6.<init>()
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            if (r1 == 0) goto L1d
            java.lang.String r1 = r1.getReaction()
            goto L1e
        L1d:
            r1 = r0
        L1e:
            r6.setReaction(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L2c
            java.lang.String r4 = r4.getName()
            goto L2d
        L2c:
            r4 = r0
        L2d:
            r6.setPersonName(r4)
            if (r5 == 0) goto L36
            java.lang.String r0 = r5.getPersonCloudIdentifier()
        L36:
            r6.setPersonCloudIdentifier(r0)
            r0 = 0
            if (r5 == 0) goto L42
            long r2 = r5.getReactionDate()
            goto L43
        L42:
            r2 = r0
        L43:
            r6.setReactionDate(r2)
            if (r5 == 0) goto L4d
            long r2 = r5.getPersonPersistentId()
            goto L4e
        L4d:
            r2 = r0
        L4e:
            r6.setPersonPersistentID(r2)
            if (r5 == 0) goto L58
            long r2 = r5.getPlaylistItemPersistentId()
            goto L59
        L58:
            r2 = r0
        L59:
            r6.setPlaylistItemPersistentID(r2)
            if (r5 == 0) goto L63
            long r2 = r5.getPlaylistPersistentId()
            goto L64
        L63:
            r2 = r0
        L64:
            r6.setPlaylistPersistentID(r2)
            if (r5 == 0) goto L6d
            long r0 = r5.getPersistentId()
        L6d:
            r6.setPersistentID(r0)
            return r6
    }
}
