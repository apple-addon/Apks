package com.apple.android.music.data.emoji.db.entities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "", "id", "", "name", "", "subGroups", "", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getSubGroups", "()Ljava/util/List;", "setSubGroups", "(Ljava/util/List;)V", "getIconDrawableID", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiGroup {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f42996id;
    private final java.lang.String name;
    private java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> subGroups;

    public EmojiGroup(int r8, java.lang.String r9) {
            r7 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r9, r0)
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public EmojiGroup(int r2, java.lang.String r3, java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r4) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "subGroups"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f42996id = r2
            r1.name = r3
            r1.subGroups = r4
            return
    }

    public /* synthetic */ EmojiGroup(int r1, java.lang.String r2, java.util.List r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L6
            bi.x r3 = p042bi.x.f36258a
        L6:
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.entities.EmojiGroup copy$default(com.apple.android.music.data.emoji.db.entities.EmojiGroup r0, int r1, java.lang.String r2, java.util.List r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            int r1 = r0.f42996id
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.name
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r3 = r0.subGroups
        L12:
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.f42996id
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> component3() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r0 = r0.subGroups
            return r0
    }

    public final com.apple.android.music.data.emoji.db.entities.EmojiGroup copy(int r1, java.lang.String r2, java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r3) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "subGroups"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r0 = new com.apple.android.music.data.emoji.db.entities.EmojiGroup
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.data.emoji.db.entities.EmojiGroup
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r5 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r5
            int r1 = r4.f42996id
            int r3 = r5.f42996id
            if (r1 == r3) goto L13
            return r2
        L13:
            java.lang.String r1 = r4.name
            java.lang.String r3 = r5.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r4 = r4.subGroups
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r5 = r5.subGroups
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final int getIconDrawableID() {
            r5 = this;
            java.lang.String r0 = r5.name
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "emotion"
            r4 = 0
            boolean r0 = Gj.A.F(r0, r3, r4)
            if (r0 == 0) goto L18
            goto Lc0
        L18:
            java.lang.String r0 = r5.name
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "people"
            boolean r0 = Gj.A.F(r0, r3, r4)
            if (r0 == 0) goto L2d
            r5 = 2131232007(0x7f080507, float:1.8080111E38)
            return r5
        L2d:
            java.lang.String r0 = r5.name
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "animal"
            boolean r0 = Gj.A.F(r0, r3, r4)
            if (r0 == 0) goto L42
            r5 = 2131232005(0x7f080505, float:1.8080107E38)
            return r5
        L42:
            java.lang.String r0 = r5.name
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "food"
            boolean r0 = Gj.A.F(r0, r3, r4)
            if (r0 == 0) goto L57
            r5 = 2131232004(0x7f080504, float:1.8080105E38)
            return r5
        L57:
            java.lang.String r0 = r5.name
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "travel"
            boolean r0 = Gj.A.F(r0, r3, r4)
            if (r0 == 0) goto L6c
            r5 = 2131232010(0x7f08050a, float:1.8080117E38)
            return r5
        L6c:
            java.lang.String r0 = r5.name
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "activities"
            boolean r0 = Gj.A.F(r0, r3, r4)
            if (r0 == 0) goto L81
            r5 = 2131232002(0x7f080502, float:1.80801E38)
            return r5
        L81:
            java.lang.String r0 = r5.name
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "objects"
            boolean r0 = Gj.A.F(r0, r3, r4)
            if (r0 == 0) goto L96
            r5 = 2131232006(0x7f080506, float:1.808011E38)
            return r5
        L96:
            java.lang.String r0 = r5.name
            java.lang.String r0 = r0.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "symbols"
            boolean r0 = Gj.A.F(r0, r3, r4)
            if (r0 == 0) goto Lab
            r5 = 2131232009(0x7f080509, float:1.8080115E38)
            return r5
        Lab:
            java.lang.String r5 = r5.name
            java.lang.String r5 = r5.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r5, r2)
            java.lang.String r0 = "flag"
            boolean r5 = Gj.A.F(r5, r0, r4)
            if (r5 == 0) goto Lc0
            r5 = 2131232003(0x7f080503, float:1.8080103E38)
            return r5
        Lc0:
            r5 = 2131232001(0x7f080501, float:1.8080099E38)
            return r5
    }

    public final int getId() {
            r0 = this;
            int r0 = r0.f42996id
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> getSubGroups() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r0 = r0.subGroups
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.f42996id
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.name
            int r0 = J3.C.a(r0, r1, r2)
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r3 = r3.subGroups
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final void setSubGroups(java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.subGroups = r2
            return
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.f42996id
            java.lang.String r1 = r4.name
            java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r4 = r4.subGroups
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "EmojiGroup(id="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", name="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", subGroups="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = G4.I.b(r2, r4, r0)
            return r4
    }
}
