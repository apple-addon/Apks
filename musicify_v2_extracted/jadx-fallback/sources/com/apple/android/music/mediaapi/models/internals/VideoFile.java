package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002'&B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b$\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010#¨\u0006("}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/VideoFile;", "Landroid/os/Parcelable;", "", "assetUrl", "", "width", "height", "durationMillis", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/VideoFile;Lek/b;Ldk/e;)V", "write$Self", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getAssetUrl", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getWidth", "()Ljava/lang/Integer;", "getHeight", "getDurationMillis", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class VideoFile implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.mediaapi.models.internals.VideoFile> CREATOR = null;
    public static final com.apple.android.music.mediaapi.models.internals.VideoFile.Companion Companion = null;
    private final java.lang.String assetUrl;
    private final java.lang.Integer durationMillis;
    private final java.lang.Integer height;
    private final java.lang.Integer width;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/VideoFile$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/VideoFile;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.VideoFile> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.VideoFile$$serializer r0 = com.apple.android.music.mediaapi.models.internals.VideoFile$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements android.os.Parcelable.Creator<com.apple.android.music.mediaapi.models.internals.VideoFile> {
        public Creator() {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.mediaapi.models.internals.VideoFile createFromParcel(android.os.Parcel r6) {
                r5 = this;
                java.lang.String r5 = "parcel"
                kotlin.jvm.internal.l.g(r6, r5)
                com.apple.android.music.mediaapi.models.internals.VideoFile r5 = new com.apple.android.music.mediaapi.models.internals.VideoFile
                java.lang.String r0 = r6.readString()
                int r1 = r6.readInt()
                r2 = 0
                if (r1 != 0) goto L14
                r1 = r2
                goto L1c
            L14:
                int r1 = r6.readInt()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            L1c:
                int r3 = r6.readInt()
                if (r3 != 0) goto L24
                r3 = r2
                goto L2c
            L24:
                int r3 = r6.readInt()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            L2c:
                int r4 = r6.readInt()
                if (r4 != 0) goto L33
                goto L3b
            L33:
                int r6 = r6.readInt()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            L3b:
                r5.<init>(r0, r1, r3, r2)
                return r5
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.mediaapi.models.internals.VideoFile createFromParcel(android.os.Parcel r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.VideoFile r0 = r0.createFromParcel(r1)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final com.apple.android.music.mediaapi.models.internals.VideoFile[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.VideoFile[] r0 = new com.apple.android.music.mediaapi.models.internals.VideoFile[r1]
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.mediaapi.models.internals.VideoFile[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.VideoFile[] r0 = r0.newArray(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.VideoFile$Companion r0 = new com.apple.android.music.mediaapi.models.internals.VideoFile$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.VideoFile.Companion = r0
            com.apple.android.music.mediaapi.models.internals.VideoFile$Creator r0 = new com.apple.android.music.mediaapi.models.internals.VideoFile$Creator
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.VideoFile.CREATOR = r0
            return
    }

    public /* synthetic */ VideoFile(int r2, java.lang.String r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.Integer r6, fk.k0 r7) {
            r1 = this;
            r7 = r2 & 15
            r0 = 15
            if (r0 != r7) goto L12
            r1.<init>()
            r1.assetUrl = r3
            r1.width = r4
            r1.height = r5
            r1.durationMillis = r6
            return
        L12:
            com.apple.android.music.mediaapi.models.internals.VideoFile$$serializer r1 = com.apple.android.music.mediaapi.models.internals.VideoFile$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public VideoFile(java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3, java.lang.Integer r4) {
            r0 = this;
            r0.<init>()
            r0.assetUrl = r1
            r0.width = r2
            r0.height = r3
            r0.durationMillis = r4
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.VideoFile r3, ek.b r4, p088dk.e r5) {
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.assetUrl
            r2 = 0
            r4.Z(r5, r2, r0, r1)
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.width
            r2 = 1
            r4.Z(r5, r2, r0, r1)
            java.lang.Integer r1 = r3.height
            r2 = 2
            r4.Z(r5, r2, r0, r1)
            java.lang.Integer r3 = r3.durationMillis
            r1 = 3
            r4.Z(r5, r1, r0, r3)
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getAssetUrl() {
            r0 = this;
            java.lang.String r0 = r0.assetUrl
            return r0
    }

    public final java.lang.Integer getDurationMillis() {
            r0 = this;
            java.lang.Integer r0 = r0.durationMillis
            return r0
    }

    public final java.lang.Integer getHeight() {
            r0 = this;
            java.lang.Integer r0 = r0.height
            return r0
    }

    public final java.lang.Integer getWidth() {
            r0 = this;
            java.lang.Integer r0 = r0.width
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            java.lang.String r4 = "dest"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = r2.assetUrl
            r3.writeString(r4)
            java.lang.Integer r4 = r2.width
            r0 = 1
            r1 = 0
            if (r4 != 0) goto L14
            r3.writeInt(r1)
            goto L1e
        L14:
            r3.writeInt(r0)
            int r4 = r4.intValue()
            r3.writeInt(r4)
        L1e:
            java.lang.Integer r4 = r2.height
            if (r4 != 0) goto L26
            r3.writeInt(r1)
            goto L30
        L26:
            r3.writeInt(r0)
            int r4 = r4.intValue()
            r3.writeInt(r4)
        L30:
            java.lang.Integer r2 = r2.durationMillis
            if (r2 != 0) goto L38
            r3.writeInt(r1)
            return
        L38:
            r3.writeInt(r0)
            int r2 = r2.intValue()
            r3.writeInt(r2)
            return
    }
}
