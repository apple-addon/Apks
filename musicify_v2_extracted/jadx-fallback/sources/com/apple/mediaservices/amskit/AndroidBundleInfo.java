package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface AndroidBundleInfo {

    /* JADX INFO: compiled from: MusicApp */
    public static class BagProfile {
        public final java.lang.String name;
        public final java.lang.String version;

        public BagProfile(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.name = r1
                r0.version = r2
                return
        }
    }

    static java.util.List<java.lang.String> getKnownClientIds() {
            java.util.List r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.getKnownClientIdentifiers()
            return r0
    }

    default java.lang.String getAccountClientIdentifier() {
            r0 = this;
            java.lang.String r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.getClientIdentifierAppStore()
            return r0
    }

    default com.apple.mediaservices.amskit.AndroidBundleInfo.BagProfile getBagProfile() {
            r0 = this;
            r0 = 0
            return r0
    }

    default java.lang.String getBundleIdentifierForMetrics() {
            r0 = this;
            java.lang.String r0 = r0.getIdentifier()
            return r0
    }

    java.lang.String getIdentifier();

    default java.lang.String getMediaAPIClientIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.getIdentifier()
            return r0
    }

    java.lang.String getName();

    java.lang.String getVersion();
}
