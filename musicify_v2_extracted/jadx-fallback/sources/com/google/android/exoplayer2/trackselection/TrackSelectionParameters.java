package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class TrackSelectionParameters implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.trackselection.TrackSelectionParameters> CREATOR = null;

    @java.lang.Deprecated
    public static final com.google.android.exoplayer2.trackselection.TrackSelectionParameters DEFAULT = null;
    public static final com.google.android.exoplayer2.trackselection.TrackSelectionParameters DEFAULT_WITHOUT_CONTEXT = null;
    public final int disabledTextTrackSelectionFlags;
    public final java.lang.String preferredAudioLanguage;
    public final java.lang.String preferredTextLanguage;
    public final int preferredTextRoleFlags;
    public final boolean selectUndeterminedTextLanguage;


    /* JADX INFO: compiled from: MusicApp */
    public static class Builder {
        int disabledTextTrackSelectionFlags;
        java.lang.String preferredAudioLanguage;
        java.lang.String preferredTextLanguage;
        int preferredTextRoleFlags;
        boolean selectUndeterminedTextLanguage;

        @java.lang.Deprecated
        public Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.preferredAudioLanguage = r0
                r1.preferredTextLanguage = r0
                r0 = 0
                r1.preferredTextRoleFlags = r0
                r1.selectUndeterminedTextLanguage = r0
                r1.disabledTextTrackSelectionFlags = r0
                return
        }

        public Builder(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(r1)
                return
        }

        public Builder(com.google.android.exoplayer2.trackselection.TrackSelectionParameters r2) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = r2.preferredAudioLanguage
                r1.preferredAudioLanguage = r0
                java.lang.String r0 = r2.preferredTextLanguage
                r1.preferredTextLanguage = r0
                int r0 = r2.preferredTextRoleFlags
                r1.preferredTextRoleFlags = r0
                boolean r0 = r2.selectUndeterminedTextLanguage
                r1.selectUndeterminedTextLanguage = r0
                int r2 = r2.disabledTextTrackSelectionFlags
                r1.disabledTextTrackSelectionFlags = r2
                return
        }

        @android.annotation.TargetApi(19)
        private void setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettingsV19(android.content.Context r3) {
                r2 = this;
                int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
                r1 = 23
                if (r0 >= r1) goto Ld
                android.os.Looper r0 = android.os.Looper.myLooper()
                if (r0 != 0) goto Ld
                goto L2e
            Ld:
                java.lang.String r0 = "captioning"
                java.lang.Object r3 = r3.getSystemService(r0)
                android.view.accessibility.CaptioningManager r3 = (android.view.accessibility.CaptioningManager) r3
                if (r3 == 0) goto L2e
                boolean r0 = r3.isEnabled()
                if (r0 != 0) goto L1e
                goto L2e
            L1e:
                r0 = 1088(0x440, float:1.525E-42)
                r2.preferredTextRoleFlags = r0
                java.util.Locale r3 = r3.getLocale()
                if (r3 == 0) goto L2e
                java.lang.String r3 = com.google.android.exoplayer2.util.Util.getLocaleLanguageTag(r3)
                r2.preferredTextLanguage = r3
            L2e:
                return
        }

        public com.google.android.exoplayer2.trackselection.TrackSelectionParameters build() {
                r6 = this;
                com.google.android.exoplayer2.trackselection.TrackSelectionParameters r0 = new com.google.android.exoplayer2.trackselection.TrackSelectionParameters
                java.lang.String r1 = r6.preferredAudioLanguage
                java.lang.String r2 = r6.preferredTextLanguage
                int r3 = r6.preferredTextRoleFlags
                boolean r4 = r6.selectUndeterminedTextLanguage
                int r5 = r6.disabledTextTrackSelectionFlags
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        public com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setDisabledTextTrackSelectionFlags(int r1) {
                r0 = this;
                r0.disabledTextTrackSelectionFlags = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setPreferredAudioLanguage(java.lang.String r1) {
                r0 = this;
                r0.preferredAudioLanguage = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setPreferredTextLanguage(java.lang.String r1) {
                r0 = this;
                r0.preferredTextLanguage = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(android.content.Context r3) {
                r2 = this;
                int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
                r1 = 19
                if (r0 < r1) goto L9
                r2.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettingsV19(r3)
            L9:
                return r2
        }

        public com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setPreferredTextRoleFlags(int r1) {
                r0 = this;
                r0.preferredTextRoleFlags = r1
                return r0
        }

        public com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder setSelectUndeterminedTextLanguage(boolean r1) {
                r0 = this;
                r0.selectUndeterminedTextLanguage = r1
                return r0
        }
    }

    static {
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters$Builder r0 = new com.google.android.exoplayer2.trackselection.TrackSelectionParameters$Builder
            r0.<init>()
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters r0 = r0.build()
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT = r0
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters.DEFAULT = r0
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters$1 r0 = new com.google.android.exoplayer2.trackselection.TrackSelectionParameters$1
            r0.<init>()
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters.CREATOR = r0
            return
    }

    public TrackSelectionParameters(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = r2.readString()
            r1.preferredAudioLanguage = r0
            java.lang.String r0 = r2.readString()
            r1.preferredTextLanguage = r0
            int r0 = r2.readInt()
            r1.preferredTextRoleFlags = r0
            boolean r0 = com.google.android.exoplayer2.util.Util.readBoolean(r2)
            r1.selectUndeterminedTextLanguage = r0
            int r2 = r2.readInt()
            r1.disabledTextTrackSelectionFlags = r2
            return
    }

    public TrackSelectionParameters(java.lang.String r1, java.lang.String r2, int r3, boolean r4, int r5) {
            r0 = this;
            r0.<init>()
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.normalizeLanguageCode(r1)
            r0.preferredAudioLanguage = r1
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.normalizeLanguageCode(r2)
            r0.preferredTextLanguage = r1
            r0.preferredTextRoleFlags = r3
            r0.selectUndeterminedTextLanguage = r4
            r0.disabledTextTrackSelectionFlags = r5
            return
    }

    public static com.google.android.exoplayer2.trackselection.TrackSelectionParameters getDefaults(android.content.Context r1) {
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters$Builder r0 = new com.google.android.exoplayer2.trackselection.TrackSelectionParameters$Builder
            r0.<init>(r1)
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters r1 = r0.build()
            return r1
    }

    public com.google.android.exoplayer2.trackselection.TrackSelectionParameters.Builder buildUpon() {
            r1 = this;
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters$Builder r0 = new com.google.android.exoplayer2.trackselection.TrackSelectionParameters$Builder
            r0.<init>(r1)
            return r0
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
            if (r5 == 0) goto L3b
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L12
            goto L3b
        L12:
            com.google.android.exoplayer2.trackselection.TrackSelectionParameters r5 = (com.google.android.exoplayer2.trackselection.TrackSelectionParameters) r5
            java.lang.String r2 = r4.preferredAudioLanguage
            java.lang.String r3 = r5.preferredAudioLanguage
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L3b
            java.lang.String r2 = r4.preferredTextLanguage
            java.lang.String r3 = r5.preferredTextLanguage
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L3b
            int r2 = r4.preferredTextRoleFlags
            int r3 = r5.preferredTextRoleFlags
            if (r2 != r3) goto L3b
            boolean r2 = r4.selectUndeterminedTextLanguage
            boolean r3 = r5.selectUndeterminedTextLanguage
            if (r2 != r3) goto L3b
            int r4 = r4.disabledTextTrackSelectionFlags
            int r5 = r5.disabledTextTrackSelectionFlags
            if (r4 != r5) goto L3b
            return r0
        L3b:
            return r1
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.preferredAudioLanguage
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 + r2
            int r0 = r0 * r2
            java.lang.String r3 = r4.preferredTextLanguage
            if (r3 != 0) goto L14
            goto L18
        L14:
            int r1 = r3.hashCode()
        L18:
            int r0 = r0 + r1
            int r0 = r0 * r2
            int r1 = r4.preferredTextRoleFlags
            int r0 = r0 + r1
            int r0 = r0 * r2
            boolean r1 = r4.selectUndeterminedTextLanguage
            int r0 = r0 + r1
            int r0 = r0 * r2
            int r4 = r4.disabledTextTrackSelectionFlags
            int r0 = r0 + r4
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = r0.preferredAudioLanguage
            r1.writeString(r2)
            java.lang.String r2 = r0.preferredTextLanguage
            r1.writeString(r2)
            int r2 = r0.preferredTextRoleFlags
            r1.writeInt(r2)
            boolean r2 = r0.selectUndeterminedTextLanguage
            com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
            int r0 = r0.disabledTextTrackSelectionFlags
            r1.writeInt(r0)
            return
    }
}
