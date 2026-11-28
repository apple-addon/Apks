package com.apple.mediaservices.amskit;

import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface AndroidBundleInfo {

    /* JADX INFO: compiled from: MusicApp */
    public static class BagProfile {
        public final String name;
        public final String version;

        public BagProfile(String str, String str2) {
            this.name = str;
            this.version = str2;
        }
    }

    static List<String> getKnownClientIds() {
        return BundleInfoWrapper.getKnownClientIdentifiers();
    }

    default String getAccountClientIdentifier() {
        return BundleInfoWrapper.getClientIdentifierAppStore();
    }

    default BagProfile getBagProfile() {
        return null;
    }

    default String getBundleIdentifierForMetrics() {
        return getIdentifier();
    }

    String getIdentifier();

    default String getMediaAPIClientIdentifier() {
        return getIdentifier();
    }

    String getName();

    String getVersion();
}
