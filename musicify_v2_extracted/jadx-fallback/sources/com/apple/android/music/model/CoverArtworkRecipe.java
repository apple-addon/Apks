package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002=>B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J>\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010*\u0012\u0004\b.\u0010/\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010-R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u00100\u0012\u0004\b4\u0010/\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u00103R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u00105\u0012\u0004\b9\u0010/\u001a\u0004\b6\u0010\u001e\"\u0004\b7\u00108R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010*\u0012\u0004\b<\u0010/\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010-¨\u0006?"}, d2 = {"Lcom/apple/android/music/model/CoverArtworkRecipe;", "Ljava/io/Serializable;", "", "version", "", "id", "Lcom/apple/android/music/model/ColorInfo;", "colorInfo", "textColor", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/CoverArtworkRecipe;Lek/b;Ldk/e;)V", "write$Self", "pack", "()Ljava/lang/String;", "component1", "component2", "()Ljava/lang/Integer;", "component3", "()Lcom/apple/android/music/model/ColorInfo;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;)Lcom/apple/android/music/model/CoverArtworkRecipe;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVersion", "setVersion", "(Ljava/lang/String;)V", "getVersion$annotations", "()V", "Ljava/lang/Integer;", "getId", "setId", "(Ljava/lang/Integer;)V", "getId$annotations", "Lcom/apple/android/music/model/ColorInfo;", "getColorInfo", "setColorInfo", "(Lcom/apple/android/music/model/ColorInfo;)V", "getColorInfo$annotations", "getTextColor", "setTextColor", "getTextColor$annotations", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class CoverArtworkRecipe implements java.io.Serializable {
    public static final com.apple.android.music.model.CoverArtworkRecipe.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private com.apple.android.music.model.ColorInfo colorInfo;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.Integer f45527id;
    private java.lang.String textColor;
    private java.lang.String version;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;", "", "<init>", "()V", "", "recipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "createCoverArtworkRecipe", "(Ljava/lang/String;)Lcom/apple/android/music/model/CoverArtworkRecipe;", "Lbk/c;", "serializer", "()Lbk/c;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.model.CoverArtworkRecipe createCoverArtworkRecipe(java.lang.String r2) {
                r1 = this;
                if (r2 == 0) goto L1b
                gk.c$a r1 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L14
                r1.getClass()     // Catch: java.lang.Exception -> L14
                com.apple.android.music.model.CoverArtworkRecipe$Companion r0 = com.apple.android.music.model.CoverArtworkRecipe.Companion     // Catch: java.lang.Exception -> L14
                bk.c r0 = r0.serializer()     // Catch: java.lang.Exception -> L14
                java.lang.Object r1 = r1.b(r0, r2)     // Catch: java.lang.Exception -> L14
                com.apple.android.music.model.CoverArtworkRecipe r1 = (com.apple.android.music.model.CoverArtworkRecipe) r1     // Catch: java.lang.Exception -> L14
                return r1
            L14:
                r1 = move-exception
                com.apple.android.music.model.CoverArtworkRecipe.access$getTAG$cp()
                r1.getMessage()
            L1b:
                r1 = 0
                return r1
        }

        public final p044bk.c<com.apple.android.music.model.CoverArtworkRecipe> serializer() {
                r0 = this;
                com.apple.android.music.model.CoverArtworkRecipe$$serializer r0 = com.apple.android.music.model.CoverArtworkRecipe$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.CoverArtworkRecipe$Companion r0 = new com.apple.android.music.model.CoverArtworkRecipe$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.CoverArtworkRecipe.Companion = r0
            java.lang.String r0 = "CoverArtworkRecipe"
            com.apple.android.music.model.CoverArtworkRecipe.TAG = r0
            return
    }

    public CoverArtworkRecipe() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ CoverArtworkRecipe(int r1, java.lang.String r2, java.lang.Integer r3, com.apple.android.music.model.ColorInfo r4, java.lang.String r5, fk.k0 r6) {
            r0 = this;
            r0.<init>()
            r6 = r1 & 1
            if (r6 != 0) goto L9
            java.lang.String r2 = "1.0"
        L9:
            r0.version = r2
            r2 = r1 & 2
            if (r2 != 0) goto L17
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.f45527id = r2
            goto L19
        L17:
            r0.f45527id = r3
        L19:
            r2 = r1 & 4
            r3 = 0
            if (r2 != 0) goto L21
            r0.colorInfo = r3
            goto L23
        L21:
            r0.colorInfo = r4
        L23:
            r1 = r1 & 8
            if (r1 != 0) goto L2a
            r0.textColor = r3
            return
        L2a:
            r0.textColor = r5
            return
    }

    public CoverArtworkRecipe(java.lang.String r2, java.lang.Integer r3, com.apple.android.music.model.ColorInfo r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "version"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.version = r2
            r1.f45527id = r3
            r1.colorInfo = r4
            r1.textColor = r5
            return
    }

    public /* synthetic */ CoverArtworkRecipe(java.lang.String r2, java.lang.Integer r3, com.apple.android.music.model.ColorInfo r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r2 = "1.0"
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lf
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        Lf:
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L15
            r4 = r0
        L15:
            r6 = r6 & 8
            if (r6 == 0) goto L1a
            r5 = r0
        L1a:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = pack$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.model.CoverArtworkRecipe.TAG
            return r0
    }

    public static /* synthetic */ com.apple.android.music.model.CoverArtworkRecipe copy$default(com.apple.android.music.model.CoverArtworkRecipe r0, java.lang.String r1, java.lang.Integer r2, com.apple.android.music.model.ColorInfo r3, java.lang.String r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.version
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.Integer r2 = r0.f45527id
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            com.apple.android.music.model.ColorInfo r3 = r0.colorInfo
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.String r4 = r0.textColor
        L18:
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ void getColorInfo$annotations() {
            return
    }

    public static /* synthetic */ void getId$annotations() {
            return
    }

    public static /* synthetic */ void getTextColor$annotations() {
            return
    }

    public static /* synthetic */ void getVersion$annotations() {
            return
    }

    private static final kotlin.Unit pack$lambda$0(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            r1.f58911b = r0
            r0 = 1
            r1.f58910a = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.CoverArtworkRecipe r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto L11
        L7:
            java.lang.String r0 = r3.version
            java.lang.String r1 = "1.0"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L17
        L11:
            java.lang.String r0 = r3.version
            r1 = 0
            r4.w0(r5, r1, r0)
        L17:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1e
            goto L29
        L1e:
            java.lang.Integer r0 = r3.f45527id
            if (r0 != 0) goto L23
            goto L29
        L23:
            int r0 = r0.intValue()
            if (r0 == 0) goto L31
        L29:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.f45527id
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L31:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L38
            goto L3c
        L38:
            com.apple.android.music.model.ColorInfo r0 = r3.colorInfo
            if (r0 == 0) goto L44
        L3c:
            com.apple.android.music.model.ColorInfo$$serializer r0 = com.apple.android.music.model.ColorInfo$$serializer.INSTANCE
            com.apple.android.music.model.ColorInfo r1 = r3.colorInfo
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L44:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L4b
            goto L4f
        L4b:
            java.lang.String r0 = r3.textColor
            if (r0 == 0) goto L57
        L4f:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.textColor
            r1 = 3
            r4.Z(r5, r1, r0, r3)
        L57:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.version
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.f45527id
            return r0
    }

    public final com.apple.android.music.model.ColorInfo component3() {
            r0 = this;
            com.apple.android.music.model.ColorInfo r0 = r0.colorInfo
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.textColor
            return r0
    }

    public final com.apple.android.music.model.CoverArtworkRecipe copy(java.lang.String r1, java.lang.Integer r2, com.apple.android.music.model.ColorInfo r3, java.lang.String r4) {
            r0 = this;
            java.lang.String r0 = "version"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.model.CoverArtworkRecipe r0 = new com.apple.android.music.model.CoverArtworkRecipe
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.model.CoverArtworkRecipe
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.model.CoverArtworkRecipe r5 = (com.apple.android.music.model.CoverArtworkRecipe) r5
            java.lang.String r1 = r4.version
            java.lang.String r3 = r5.version
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.f45527id
            java.lang.Integer r3 = r5.f45527id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            com.apple.android.music.model.ColorInfo r1 = r4.colorInfo
            com.apple.android.music.model.ColorInfo r3 = r5.colorInfo
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r4 = r4.textColor
            java.lang.String r5 = r5.textColor
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final com.apple.android.music.model.ColorInfo getColorInfo() {
            r0 = this;
            com.apple.android.music.model.ColorInfo r0 = r0.colorInfo
            return r0
    }

    public final java.lang.Integer getId() {
            r0 = this;
            java.lang.Integer r0 = r0.f45527id
            return r0
    }

    public final java.lang.String getTextColor() {
            r0 = this;
            java.lang.String r0 = r0.textColor
            return r0
    }

    public final java.lang.String getVersion() {
            r0 = this;
            java.lang.String r0 = r0.version
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.version
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Integer r1 = r3.f45527id
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.apple.android.music.model.ColorInfo r1 = r3.colorInfo
            if (r1 != 0) goto L1c
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.textColor
            if (r3 != 0) goto L28
            goto L2c
        L28:
            int r2 = r3.hashCode()
        L2c:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String pack() {
            r2 = this;
            X.c r0 = new X.c
            r1 = 2
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.model.CoverArtworkRecipe$Companion r1 = com.apple.android.music.model.CoverArtworkRecipe.Companion
            bk.c r1 = r1.serializer()
            java.lang.String r2 = r0.d(r1, r2)
            return r2
    }

    public final void setColorInfo(com.apple.android.music.model.ColorInfo r1) {
            r0 = this;
            r0.colorInfo = r1
            return
    }

    public final void setId(java.lang.Integer r1) {
            r0 = this;
            r0.f45527id = r1
            return
    }

    public final void setTextColor(java.lang.String r1) {
            r0 = this;
            r0.textColor = r1
            return
    }

    public final void setVersion(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.version = r2
            return
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.version
            java.lang.Integer r1 = r5.f45527id
            com.apple.android.music.model.ColorInfo r2 = r5.colorInfo
            java.lang.String r5 = r5.textColor
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "CoverArtworkRecipe(version="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", id="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", colorInfo="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", textColor="
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
