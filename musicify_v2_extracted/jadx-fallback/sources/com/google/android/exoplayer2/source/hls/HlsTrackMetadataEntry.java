package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HlsTrackMetadataEntry implements com.google.android.exoplayer2.metadata.Metadata.Entry {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry> CREATOR = null;
    public final java.lang.String groupId;
    public final java.lang.String name;
    public final java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo> variantInfos;


    /* JADX INFO: compiled from: MusicApp */
    public static final class VariantInfo implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo> CREATOR = null;
        public final java.lang.String audioGroupId;
        public final long bitrate;
        public final java.lang.String captionGroupId;
        public final java.lang.String subtitleGroupId;
        public final java.lang.String videoGroupId;


        static {
                com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo$1 r0 = new com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo$1
                r0.<init>()
                com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo.CREATOR = r0
                return
        }

        public VariantInfo(long r1, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
                r0 = this;
                r0.<init>()
                r0.bitrate = r1
                r0.videoGroupId = r3
                r0.audioGroupId = r4
                r0.subtitleGroupId = r5
                r0.captionGroupId = r6
                return
        }

        public VariantInfo(android.os.Parcel r3) {
                r2 = this;
                r2.<init>()
                long r0 = r3.readLong()
                r2.bitrate = r0
                java.lang.String r0 = r3.readString()
                r2.videoGroupId = r0
                java.lang.String r0 = r3.readString()
                r2.audioGroupId = r0
                java.lang.String r0 = r3.readString()
                r2.subtitleGroupId = r0
                java.lang.String r3 = r3.readString()
                r2.captionGroupId = r3
                return
        }

        @Override // android.os.Parcelable
        public int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r6 != r7) goto L4
                return r0
            L4:
                r1 = 0
                if (r7 == 0) goto L43
                java.lang.Class r2 = r7.getClass()
                java.lang.Class<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r3 = com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo.class
                if (r3 == r2) goto L10
                goto L43
            L10:
                com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo r7 = (com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo) r7
                long r2 = r6.bitrate
                long r4 = r7.bitrate
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L43
                java.lang.String r2 = r6.videoGroupId
                java.lang.String r3 = r7.videoGroupId
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L43
                java.lang.String r2 = r6.audioGroupId
                java.lang.String r3 = r7.audioGroupId
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L43
                java.lang.String r2 = r6.subtitleGroupId
                java.lang.String r3 = r7.subtitleGroupId
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L43
                java.lang.String r6 = r6.captionGroupId
                java.lang.String r7 = r7.captionGroupId
                boolean r6 = android.text.TextUtils.equals(r6, r7)
                if (r6 == 0) goto L43
                return r0
            L43:
                return r1
        }

        public int hashCode() {
                r4 = this;
                long r0 = r4.bitrate
                r2 = 32
                long r2 = r0 >>> r2
                long r0 = r0 ^ r2
                int r0 = (int) r0
                int r0 = r0 * 31
                java.lang.String r1 = r4.videoGroupId
                r2 = 0
                if (r1 == 0) goto L14
                int r1 = r1.hashCode()
                goto L15
            L14:
                r1 = r2
            L15:
                int r0 = r0 + r1
                int r0 = r0 * 31
                java.lang.String r1 = r4.audioGroupId
                if (r1 == 0) goto L21
                int r1 = r1.hashCode()
                goto L22
            L21:
                r1 = r2
            L22:
                int r0 = r0 + r1
                int r0 = r0 * 31
                java.lang.String r1 = r4.subtitleGroupId
                if (r1 == 0) goto L2e
                int r1 = r1.hashCode()
                goto L2f
            L2e:
                r1 = r2
            L2f:
                int r0 = r0 + r1
                int r0 = r0 * 31
                java.lang.String r4 = r4.captionGroupId
                if (r4 == 0) goto L3a
                int r2 = r4.hashCode()
            L3a:
                int r0 = r0 + r2
                return r0
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel r3, int r4) {
                r2 = this;
                long r0 = r2.bitrate
                r3.writeLong(r0)
                java.lang.String r4 = r2.videoGroupId
                r3.writeString(r4)
                java.lang.String r4 = r2.audioGroupId
                r3.writeString(r4)
                java.lang.String r4 = r2.subtitleGroupId
                r3.writeString(r4)
                java.lang.String r2 = r2.captionGroupId
                r3.writeString(r2)
                return
        }
    }

    static {
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$1 r0 = new com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$1
            r0.<init>()
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.CREATOR = r0
            return
    }

    public HlsTrackMetadataEntry(android.os.Parcel r5) {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = r5.readString()
            r4.groupId = r0
            java.lang.String r0 = r5.readString()
            r4.name = r0
            int r0 = r5.readInt()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L19:
            if (r2 >= r0) goto L2d
            java.lang.Class<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r3 = com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
            android.os.Parcelable r3 = r5.readParcelable(r3)
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo r3 = (com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo) r3
            r1.add(r3)
            int r2 = r2 + 1
            goto L19
        L2d:
            java.util.List r5 = java.util.Collections.unmodifiableList(r1)
            r4.variantInfos = r5
            return
    }

    public HlsTrackMetadataEntry(java.lang.String r1, java.lang.String r2, java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo> r3) {
            r0 = this;
            r0.<init>()
            r0.groupId = r1
            r0.name = r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            r0.variantInfos = r1
            return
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
            r1 = 0
            if (r5 == 0) goto L31
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry> r3 = com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.class
            if (r3 == r2) goto L10
            goto L31
        L10:
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry r5 = (com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry) r5
            java.lang.String r2 = r4.groupId
            java.lang.String r3 = r5.groupId
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L31
            java.lang.String r2 = r4.name
            java.lang.String r3 = r5.name
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L31
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r4 = r4.variantInfos
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r5 = r5.variantInfos
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r1
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.groupId
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.name
            if (r2 == 0) goto L15
            int r1 = r2.hashCode()
        L15:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r3 = r3.variantInfos
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.groupId
            java.lang.String r1 = "]"
            java.lang.String r2 = "HlsTrackMetadataEntry ["
            if (r0 == 0) goto L1e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r2 = r3.groupId
            r0.append(r2)
            java.lang.String r2 = ", "
            r0.append(r2)
            java.lang.String r3 = r3.name
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
        L1e:
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r0 = r3.variantInfos
            if (r0 == 0) goto L3f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3f
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r3 = r3.variantInfos
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo r3 = (com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo) r3
            if (r3 == 0) goto L3f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r3 = r3.audioGroupId
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
        L3f:
            java.lang.String r3 = "HlsTrackMetadataEntry"
            return r3
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            java.lang.String r5 = r3.groupId
            r4.writeString(r5)
            java.lang.String r5 = r3.name
            r4.writeString(r5)
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r5 = r3.variantInfos
            int r5 = r5.size()
            r4.writeInt(r5)
            r0 = 0
            r1 = r0
        L15:
            if (r1 >= r5) goto L25
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r2 = r3.variantInfos
            java.lang.Object r2 = r2.get(r1)
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            r4.writeParcelable(r2, r0)
            int r1 = r1 + 1
            goto L15
        L25:
            return
    }
}
