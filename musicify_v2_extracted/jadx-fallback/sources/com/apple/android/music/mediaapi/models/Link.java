package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002%&B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b\"\u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b#\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b$\u0010!¨\u0006'"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Link;", "Ljava/io/Serializable;", "", "url", "target", "feature", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Link;Lek/b;Ldk/e;)V", "write$Self", "Landroid/os/Bundle;", "extras", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "toMediaEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "getTarget", "getFeature", "getLabel", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Link implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.Link.Companion Companion = null;
    public static final java.lang.String FEATURE_EXTERNAL = "external";
    public static final java.lang.String FEATURE_REPLAY = "replay";
    public static final java.lang.String TARGET_EXTERNAL = "external";
    private final java.lang.String feature;
    private final java.lang.String label;
    private final java.lang.String target;
    private final java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Link$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Link;", "serializer", "()Lbk/c;", "", "TARGET_EXTERNAL", "Ljava/lang/String;", "FEATURE_REPLAY", "FEATURE_EXTERNAL", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.Link> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Link$$serializer r0 = com.apple.android.music.mediaapi.models.Link$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Link$Companion r0 = new com.apple.android.music.mediaapi.models.Link$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Link.Companion = r0
            return
    }

    public Link() {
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

    public /* synthetic */ Link(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.url = r0
            goto Ld
        Lb:
            r1.url = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.target = r0
            goto L16
        L14:
            r1.target = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.feature = r0
            goto L1f
        L1d:
            r1.feature = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L26
            r1.label = r0
            return
        L26:
            r1.label = r6
            return
    }

    public Link(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.url = r1
            r0.target = r2
            r0.feature = r3
            r0.label = r4
            return
    }

    public /* synthetic */ Link(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.model.CollectionItemView toCollectionItemView$default(com.apple.android.music.mediaapi.models.Link r0, android.os.Bundle r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r1)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.Link r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.url
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.url
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.target
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.target
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.feature
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.feature
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.label
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.label
            r1 = 3
            r4.Z(r5, r1, r0, r3)
        L4c:
            return
    }

    public final java.lang.String getFeature() {
            r0 = this;
            java.lang.String r0 = r0.feature
            return r0
    }

    public final java.lang.String getLabel() {
            r0 = this;
            java.lang.String r0 = r0.label
            return r0
    }

    public final java.lang.String getTarget() {
            r0 = this;
            java.lang.String r0 = r0.target
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r3) {
            r2 = this;
            com.apple.android.music.model.Link r3 = new com.apple.android.music.model.Link
            r3.<init>()
            java.lang.String r0 = r2.label
            r3.setTitle(r0)
            java.lang.String r0 = r2.target
            java.lang.String r1 = "external"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            r3.setExternal(r0)
            java.lang.String r0 = r2.url
            r3.setUrl(r0)
            java.lang.String r2 = r2.feature
            r3.setFeature(r2)
            return r3
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity toMediaEntity() {
            r1 = this;
            com.apple.android.music.mediaapi.models.LinkMediaEntity r0 = new com.apple.android.music.mediaapi.models.LinkMediaEntity
            r0.<init>(r1)
            return r0
    }
}
