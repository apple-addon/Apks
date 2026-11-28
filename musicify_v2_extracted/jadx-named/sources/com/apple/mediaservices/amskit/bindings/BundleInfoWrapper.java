package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.ValueGetter;
import p128Fj.C1471t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/Java/AndroidBundleInfo.hpp"})
@Name({"AMSCore::IBundleInfo"})
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\t\u001a\u00020\u0007H\u0087 J\t\u0010\n\u001a\u00020\u0007H\u0087 J\t\u0010\u000b\u001a\u00020\u0007H\u0087 J\t\u0010\f\u001a\u00020\u0007H\u0087 J\t\u0010\r\u001a\u00020\u000eH\u0087 ¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toAndroidBundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getAccountClientIdentifier", "", "getIdentifier", "getBundleIdentifierForMetrics", "getMediaAPIClientIdentifier", "getName", "getVersion", "getBagProfile", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;", "BagProfile", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BundleInfoWrapper extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "version", "getVersion", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class BagProfile extends Pointer {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 ¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;", "", "<init>", "()V", "first", "", "bagProfile", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;", "second", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Name({"get<0>"})
            @Namespace("::std")
            @StdString
            public final String first(@ByRef BagProfile bagProfile) {
                return BagProfile.first(bagProfile);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Name({"get<1>"})
            @Namespace("::std")
            @StdString
            public final String second(@ByRef BagProfile bagProfile) {
                return BagProfile.second(bagProfile);
            }

            private Companion() {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"get<0>"})
        @Namespace("::std")
        @StdString
        public static final native String first(@ByRef BagProfile bagProfile);

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"get<1>"})
        @Namespace("::std")
        @StdString
        public static final native String second(@ByRef BagProfile bagProfile);

        public final String getName() {
            return INSTANCE.first(this);
        }

        public final String getVersion() {
            return INSTANCE.second(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0011\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002JI\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\n2\f\b\u0001\u0010\u000f\u001a\u00060\nj\u0002`\u0010H\u0083 J]\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\n2\b\b\u0001\u0010\u0011\u001a\u00020\n2\b\b\u0001\u0010\u0012\u001a\u00020\n2\f\b\u0001\u0010\u000f\u001a\u00060\nj\u0002`\u0010H\u0083 J\t\u0010\u0013\u001a\u00020\u0014H\u0083 J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0016H\u0007J\t\u0010\u0017\u001a\u00020\nH\u0087 ¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "androidBundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "invoke", AMSStableIdentifier.COLUMN_IDENTIFIER, "", "bundleIdentifierForMetrics", "mediaAPIClientIdentifier", "name", "version", "accountClientIdentifier", "Lcom/apple/mediaservices/amskit/accounts/ClientIdentifier;", "bagProfile", "bagVersion", "getKnownClientIdentifiersImpl", "Lcom/apple/mediaservices/amskit/bindings/StringVector;", "getKnownClientIdentifiers", "", "getClientIdentifierAppStore", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @ByVal
        @Name({"getKnownClientIdentifiers"})
        @Namespace("::AMSCore::AndroidBundleInfo")
        private final StringVector getKnownClientIdentifiersImpl() {
            return BundleInfoWrapper.getKnownClientIdentifiersImpl();
        }

        @Name({"std::make_shared<AMSCore::AndroidBundleInfo>", ""})
        @Namespace("")
        @SharedPtr
        private final BundleInfoWrapper make(@ByVal @StdString String identifier, @ByVal @StdString String bundleIdentifierForMetrics, @ByVal @StdString String mediaAPIClientIdentifier, @ByVal @StdString String name, @ByVal @StdString String version, @ByVal @StdString String accountClientIdentifier) {
            return BundleInfoWrapper.make(identifier, bundleIdentifierForMetrics, mediaAPIClientIdentifier, name, version, accountClientIdentifier);
        }

        @ByVal
        @NoOffset
        @Name({"ClientIdentifierAppStore"})
        @StdString
        @ValueGetter
        public final String getClientIdentifierAppStore() {
            return BundleInfoWrapper.getClientIdentifierAppStore();
        }

        public final List<String> getKnownClientIdentifiers() {
            return C1471t.m2521M(StringVectorUtilsKt.asSequence(getKnownClientIdentifiersImpl()));
        }

        public final BundleInfoWrapper invoke(AndroidBundleInfo androidBundleInfo) {
            C19981l.m26525g(androidBundleInfo, "androidBundleInfo");
            return make(androidBundleInfo);
        }

        private Companion() {
        }

        @Name({"std::make_shared<AMSCore::AndroidBundleInfo>", ""})
        @Namespace("")
        @SharedPtr
        private final BundleInfoWrapper make(@ByVal @StdString String identifier, @ByVal @StdString String bundleIdentifierForMetrics, @ByVal @StdString String mediaAPIClientIdentifier, @ByVal @StdString String name, @ByVal @StdString String version, @ByVal @StdString String bagProfile, @ByVal @StdString String bagVersion, @ByVal @StdString String accountClientIdentifier) {
            return BundleInfoWrapper.make(identifier, bundleIdentifierForMetrics, mediaAPIClientIdentifier, name, version, bagProfile, bagVersion, accountClientIdentifier);
        }

        public final BundleInfoWrapper make(AndroidBundleInfo androidBundleInfo) {
            C19981l.m26525g(androidBundleInfo, "androidBundleInfo");
            AndroidBundleInfo.BagProfile bagProfile = androidBundleInfo.getBagProfile();
            if (bagProfile != null) {
                String identifier = androidBundleInfo.getIdentifier();
                C19981l.m26524f(identifier, "getIdentifier(...)");
                String bundleIdentifierForMetrics = androidBundleInfo.getBundleIdentifierForMetrics();
                C19981l.m26524f(bundleIdentifierForMetrics, "getBundleIdentifierForMetrics(...)");
                String mediaAPIClientIdentifier = androidBundleInfo.getMediaAPIClientIdentifier();
                C19981l.m26524f(mediaAPIClientIdentifier, "getMediaAPIClientIdentifier(...)");
                String name = androidBundleInfo.getName();
                C19981l.m26524f(name, "getName(...)");
                String version = androidBundleInfo.getVersion();
                C19981l.m26524f(version, "getVersion(...)");
                String name2 = bagProfile.name;
                C19981l.m26524f(name2, "name");
                String version2 = bagProfile.version;
                C19981l.m26524f(version2, "version");
                String accountClientIdentifier = androidBundleInfo.getAccountClientIdentifier();
                C19981l.m26524f(accountClientIdentifier, "getAccountClientIdentifier(...)");
                return make(identifier, bundleIdentifierForMetrics, mediaAPIClientIdentifier, name, version, name2, version2, accountClientIdentifier);
            }
            String identifier2 = androidBundleInfo.getIdentifier();
            C19981l.m26524f(identifier2, "getIdentifier(...)");
            String bundleIdentifierForMetrics2 = androidBundleInfo.getBundleIdentifierForMetrics();
            C19981l.m26524f(bundleIdentifierForMetrics2, "getBundleIdentifierForMetrics(...)");
            String mediaAPIClientIdentifier2 = androidBundleInfo.getMediaAPIClientIdentifier();
            C19981l.m26524f(mediaAPIClientIdentifier2, "getMediaAPIClientIdentifier(...)");
            String name3 = androidBundleInfo.getName();
            C19981l.m26524f(name3, "getName(...)");
            String version3 = androidBundleInfo.getVersion();
            C19981l.m26524f(version3, "getVersion(...)");
            String accountClientIdentifier2 = androidBundleInfo.getAccountClientIdentifier();
            C19981l.m26524f(accountClientIdentifier2, "getAccountClientIdentifier(...)");
            return make(identifier2, bundleIdentifierForMetrics2, mediaAPIClientIdentifier2, name3, version3, accountClientIdentifier2);
        }
    }

    @ByVal
    @NoOffset
    @Name({"ClientIdentifierAppStore"})
    @StdString
    @ValueGetter
    public static final native String getClientIdentifierAppStore();

    public static final List<String> getKnownClientIdentifiers() {
        return INSTANCE.getKnownClientIdentifiers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ByVal
    @Name({"getKnownClientIdentifiers"})
    @Namespace("::AMSCore::AndroidBundleInfo")
    public static final native StringVector getKnownClientIdentifiersImpl();

    public static final BundleInfoWrapper make(AndroidBundleInfo androidBundleInfo) {
        return INSTANCE.make(androidBundleInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Name({"std::make_shared<AMSCore::AndroidBundleInfo>", ""})
    @Namespace("")
    @SharedPtr
    public static final native BundleInfoWrapper make(@ByVal @StdString String str, @ByVal @StdString String str2, @ByVal @StdString String str3, @ByVal @StdString String str4, @ByVal @StdString String str5, @ByVal @StdString String str6);

    /* JADX INFO: Access modifiers changed from: private */
    @Name({"std::make_shared<AMSCore::AndroidBundleInfo>", ""})
    @Namespace("")
    @SharedPtr
    public static final native BundleInfoWrapper make(@ByVal @StdString String str, @ByVal @StdString String str2, @ByVal @StdString String str3, @ByVal @StdString String str4, @ByVal @StdString String str5, @ByVal @StdString String str6, @ByVal @StdString String str7, @ByVal @StdString String str8);

    @StdString
    public final native String getAccountClientIdentifier();

    @ByVal
    public final native BagProfile getBagProfile();

    @StdString
    public final native String getBundleIdentifierForMetrics();

    @StdString
    public final native String getIdentifier();

    @StdString
    public final native String getMediaAPIClientIdentifier();

    @StdString
    public final native String getName();

    @StdString
    public final native String getVersion();

    public final AndroidBundleInfo toAndroidBundleInfo() {
        return new AndroidBundleInfo() { // from class: com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.toAndroidBundleInfo.1
            @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
            public String getAccountClientIdentifier() {
                return BundleInfoWrapper.this.getAccountClientIdentifier();
            }

            @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
            public AndroidBundleInfo.BagProfile getBagProfile() {
                BagProfile bagProfile = BundleInfoWrapper.this.getBagProfile();
                return new AndroidBundleInfo.BagProfile(bagProfile.getName(), bagProfile.getVersion());
            }

            @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
            public String getBundleIdentifierForMetrics() {
                return BundleInfoWrapper.this.getBundleIdentifierForMetrics();
            }

            @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
            public String getIdentifier() {
                return BundleInfoWrapper.this.getIdentifier();
            }

            @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
            public String getMediaAPIClientIdentifier() {
                return BundleInfoWrapper.this.getMediaAPIClientIdentifier();
            }

            @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
            public String getName() {
                return BundleInfoWrapper.this.getName();
            }

            @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
            public String getVersion() {
                return BundleInfoWrapper.this.getVersion();
            }
        };
    }
}
