package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlayerTrackInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.model.MediaPlayerTrackInfo> CREATOR = null;
    private final java.lang.String displayName;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f45705id;
    private final java.lang.String languageTag;
    private final int roleFlags;
    private final int type;


    static {
            com.apple.android.music.playback.model.MediaPlayerTrackInfo$1 r0 = new com.apple.android.music.playback.model.MediaPlayerTrackInfo$1
            r0.<init>()
            com.apple.android.music.playback.model.MediaPlayerTrackInfo.CREATOR = r0
            return
    }

    public MediaPlayerTrackInfo(int r2, int r3, java.lang.String r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public MediaPlayerTrackInfo(int r1, int r2, java.lang.String r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.type = r1
            r0.f45705id = r2
            r0.languageTag = r3
            java.lang.String r1 = r0.createDisplayName()
            r0.displayName = r1
            r0.roleFlags = r4
            return
    }

    public MediaPlayerTrackInfo(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.readInt()
            r1.type = r0
            int r0 = r2.readInt()
            r1.f45705id = r0
            java.lang.String r0 = r2.readString()
            r1.languageTag = r0
            java.lang.String r0 = r2.readString()
            r1.displayName = r0
            int r2 = r2.readInt()
            r1.roleFlags = r2
            return
    }

    private static java.lang.String capitaliseLanguageString(java.lang.String r5) {
            java.lang.String r5 = r5.toLowerCase()
            char[] r5 = r5.toCharArray()
            r0 = 0
            r1 = r0
            r2 = r1
        Lb:
            int r3 = r5.length
            if (r1 >= r3) goto L38
            if (r2 != 0) goto L22
            char r3 = r5[r1]
            boolean r3 = java.lang.Character.isLetter(r3)
            if (r3 == 0) goto L22
            char r2 = r5[r1]
            char r2 = java.lang.Character.toUpperCase(r2)
            r5[r1] = r2
            r2 = 1
            goto L35
        L22:
            char r3 = r5[r1]
            boolean r3 = java.lang.Character.isWhitespace(r3)
            if (r3 != 0) goto L34
            char r3 = r5[r1]
            r4 = 46
            if (r3 == r4) goto L34
            r4 = 39
            if (r3 != r4) goto L35
        L34:
            r2 = r0
        L35:
            int r1 = r1 + 1
            goto Lb
        L38:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            return r5
    }

    private java.lang.String createDisplayName() {
            r3 = this;
            int r0 = r3.type
            r1 = 3
            r2 = 0
            if (r0 == r1) goto L9
            r1 = 4
            if (r0 != r1) goto L2a
        L9:
            java.lang.String r3 = r3.getLanguageTag()
            if (r3 == 0) goto L27
            java.lang.String r0 = "cmn"
            boolean r1 = r3.contains(r0)
            if (r1 == 0) goto L1d
            java.lang.String r1 = "zh"
            java.lang.String r3 = r3.replace(r0, r1)
        L1d:
            java.util.Locale r0 = java.util.Locale.forLanguageTag(r3)
            if (r0 == 0) goto L27
            java.lang.String r2 = r0.getDisplayName()
        L27:
            if (r2 != 0) goto L2a
            r2 = r3
        L2a:
            if (r2 == 0) goto L31
            java.lang.String r3 = capitaliseLanguageString(r2)
            return r3
        L31:
            java.lang.String r3 = ""
            return r3
    }

    private static java.lang.String formatType(int r1) {
            r0 = 1
            if (r1 == r0) goto L17
            r0 = 2
            if (r1 == r0) goto L14
            r0 = 3
            if (r1 == r0) goto L11
            r0 = 4
            if (r1 == r0) goto Le
            r1 = 0
            return r1
        Le:
            java.lang.String r1 = "subtitle"
            return r1
        L11:
            java.lang.String r1 = "closed caption"
            return r1
        L14:
            java.lang.String r1 = "video"
            return r1
        L17:
            java.lang.String r1 = "audio"
            return r1
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.model.MediaPlayerTrackInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r5 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r5
            int r1 = r4.type
            int r3 = r5.type
            if (r1 != r3) goto L25
            java.lang.String r1 = r4.languageTag
            if (r1 == 0) goto L25
            java.lang.String r3 = r5.languageTag
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L25
            int r4 = r4.roleFlags
            int r5 = r5.roleFlags
            if (r4 != r5) goto L25
            return r0
        L25:
            return r2
    }

    public java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.displayName
            return r0
    }

    public int getId() {
            r0 = this;
            int r0 = r0.f45705id
            return r0
    }

    public java.lang.String getLanguageTag() {
            r0 = this;
            java.lang.String r0 = r0.languageTag
            return r0
    }

    public int getRoleFlags() {
            r0 = this;
            int r0 = r0.roleFlags
            return r0
    }

    public int getType() {
            r0 = this;
            int r0 = r0.type
            return r0
    }

    public int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.type
            int r0 = r0 + r1
            java.lang.String r1 = r2.languageTag
            if (r1 == 0) goto L10
            int r0 = r0 * 31
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L10:
            int r2 = r2.roleFlags
            if (r2 == 0) goto L17
            int r0 = r0 * 31
            int r0 = r0 + r2
        L17:
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.util.Locale r0 = java.util.Locale.getDefault()
            int r1 = r4.type
            java.lang.String r1 = formatType(r1)
            int r2 = r4.f45705id
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = r4.languageTag
            int r4 = r4.roleFlags
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r1, r2, r3, r4}
            java.lang.String r1 = "MediaPlayerTrackInfo{type = %s, id = %d, language = %s roleFlags: %d}"
            java.lang.String r4 = java.lang.String.format(r0, r1, r4)
            return r4
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.type
            r1.writeInt(r2)
            int r2 = r0.f45705id
            r1.writeInt(r2)
            java.lang.String r2 = r0.languageTag
            r1.writeString(r2)
            java.lang.String r2 = r0.displayName
            r1.writeString(r2)
            int r0 = r0.roleFlags
            r1.writeInt(r0)
            return
    }
}
