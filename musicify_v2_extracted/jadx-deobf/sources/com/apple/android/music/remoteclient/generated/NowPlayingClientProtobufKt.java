package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.protobuf.InterfaceC18020w0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NowPlayingClientProtobufKt {
    public static final NowPlayingClientProtobufKt INSTANCE = new NowPlayingClientProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 c2\u00020\u0001:\u0002cdB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ'\u0010!\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001e\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 J(\u0010#\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001e\u001a\u00020\u001cH\u0087\n¢\u0006\u0004\b\"\u0010 J-\u0010(\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0$H\u0007¢\u0006\u0004\b&\u0010'J.\u0010#\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0$H\u0087\n¢\u0006\u0004\b)\u0010'J0\u0010.\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001cH\u0087\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0007¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u00020\t¢\u0006\u0004\b2\u0010\u000bJ\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010\u000eJ\r\u00104\u001a\u00020\t¢\u0006\u0004\b4\u0010\u000bJ\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R$\u0010;\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020*8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010@\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010C\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R$\u0010F\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020*8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u00108\"\u0004\bE\u0010:R$\u0010L\u001a\u00020G2\u0006\u0010\u001e\u001a\u00020G8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010R\u001a\u00020M2\u0006\u0010\u001e\u001a\u00020M8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0017\u0010U\u001a\u0004\u0018\u00010M*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bS\u0010TR$\u0010X\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010=\"\u0004\bW\u0010?R\u001d\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR$\u0010_\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010\u000e\"\u0004\b]\u0010^R$\u0010b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010=\"\u0004\ba\u0010?¨\u0006e"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "", "clearProcessIdentifier", "()V", "", "hasProcessIdentifier", "()Z", "clearBundleIdentifier", "hasBundleIdentifier", "clearParentApplicationBundleIdentifier", "hasParentApplicationBundleIdentifier", "clearProcessUserIdentifier", "hasProcessUserIdentifier", "clearNowPlayingVisibility", "hasNowPlayingVisibility", "clearTintColor", "hasTintColor", "clearDisplayName", "hasDisplayName", "Ldh/a;", "", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl$ExtendedBundleIdentifierHierarchyProxy;", "value", "addExtendedBundleIdentifierHierarchy", "(Ldh/a;Ljava/lang/String;)V", "add", "plusAssignExtendedBundleIdentifierHierarchy", "plusAssign", "", "values", "addAllExtendedBundleIdentifierHierarchy", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllExtendedBundleIdentifierHierarchy", "", "index", "setExtendedBundleIdentifierHierarchy", "(Ldh/a;ILjava/lang/String;)V", "set", "clearExtendedBundleIdentifierHierarchy", "(Ldh/a;)V", "clear", "clearIsEmptyDeprecated", "hasIsEmptyDeprecated", "clearIconURL", "hasIconURL", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;", "getProcessIdentifier", "()I", "setProcessIdentifier", "(I)V", "processIdentifier", "getBundleIdentifier", "()Ljava/lang/String;", "setBundleIdentifier", "(Ljava/lang/String;)V", "bundleIdentifier", "getParentApplicationBundleIdentifier", "setParentApplicationBundleIdentifier", "parentApplicationBundleIdentifier", "getProcessUserIdentifier", "setProcessUserIdentifier", "processUserIdentifier", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;", "getNowPlayingVisibility", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;", "setNowPlayingVisibility", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientVisibility;)V", "nowPlayingVisibility", "Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;", "getTintColor", "()Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;", "setTintColor", "(Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;)V", "tintColor", "getTintColorOrNull", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/ColorProtobuf;", "tintColorOrNull", "getDisplayName", "setDisplayName", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "getExtendedBundleIdentifierHierarchy", "()Ldh/a;", "extendedBundleIdentifierHierarchy", "getIsEmptyDeprecated", "setIsEmptyDeprecated", "(Z)V", "isEmptyDeprecated", "getIconURL", "setIconURL", "iconURL", "Companion", "ExtendedBundleIdentifierHierarchyProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final NowPlayingClientProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(NowPlayingClientProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl$ExtendedBundleIdentifierHierarchyProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class ExtendedBundleIdentifierHierarchyProxy extends AbstractC18156b {
            private ExtendedBundleIdentifierHierarchyProxy() {
            }
        }

        public /* synthetic */ Dsl(NowPlayingClientProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ NowPlayingClientProtobuf _build() {
            NowPlayingClientProtobuf nowPlayingClientProtobufBuild = this._builder.build();
            C19981l.m26524f(nowPlayingClientProtobufBuild, "build(...)");
            return nowPlayingClientProtobufBuild;
        }

        public final /* synthetic */ void addAllExtendedBundleIdentifierHierarchy(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllExtendedBundleIdentifierHierarchy(values);
        }

        public final /* synthetic */ void addExtendedBundleIdentifierHierarchy(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addExtendedBundleIdentifierHierarchy(value);
        }

        public final void clearBundleIdentifier() {
            this._builder.clearBundleIdentifier();
        }

        public final void clearDisplayName() {
            this._builder.clearDisplayName();
        }

        public final /* synthetic */ void clearExtendedBundleIdentifierHierarchy(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearExtendedBundleIdentifierHierarchy();
        }

        public final void clearIconURL() {
            this._builder.clearIconURL();
        }

        public final void clearIsEmptyDeprecated() {
            this._builder.clearIsEmptyDeprecated();
        }

        public final void clearNowPlayingVisibility() {
            this._builder.clearNowPlayingVisibility();
        }

        public final void clearParentApplicationBundleIdentifier() {
            this._builder.clearParentApplicationBundleIdentifier();
        }

        public final void clearProcessIdentifier() {
            this._builder.clearProcessIdentifier();
        }

        public final void clearProcessUserIdentifier() {
            this._builder.clearProcessUserIdentifier();
        }

        public final void clearTintColor() {
            this._builder.clearTintColor();
        }

        public final String getBundleIdentifier() {
            String bundleIdentifier = this._builder.getBundleIdentifier();
            C19981l.m26524f(bundleIdentifier, "getBundleIdentifier(...)");
            return bundleIdentifier;
        }

        public final String getDisplayName() {
            String displayName = this._builder.getDisplayName();
            C19981l.m26524f(displayName, "getDisplayName(...)");
            return displayName;
        }

        public final /* synthetic */ C18155a getExtendedBundleIdentifierHierarchy() {
            InterfaceC18020w0 extendedBundleIdentifierHierarchyList = this._builder.getExtendedBundleIdentifierHierarchyList();
            C19981l.m26524f(extendedBundleIdentifierHierarchyList, "getExtendedBundleIdentifierHierarchyList(...)");
            return new C18155a(extendedBundleIdentifierHierarchyList);
        }

        public final String getIconURL() {
            String iconURL = this._builder.getIconURL();
            C19981l.m26524f(iconURL, "getIconURL(...)");
            return iconURL;
        }

        public final boolean getIsEmptyDeprecated() {
            return this._builder.getIsEmptyDeprecated();
        }

        public final NowPlayingClientVisibility getNowPlayingVisibility() {
            NowPlayingClientVisibility nowPlayingVisibility = this._builder.getNowPlayingVisibility();
            C19981l.m26524f(nowPlayingVisibility, "getNowPlayingVisibility(...)");
            return nowPlayingVisibility;
        }

        public final String getParentApplicationBundleIdentifier() {
            String parentApplicationBundleIdentifier = this._builder.getParentApplicationBundleIdentifier();
            C19981l.m26524f(parentApplicationBundleIdentifier, "getParentApplicationBundleIdentifier(...)");
            return parentApplicationBundleIdentifier;
        }

        public final int getProcessIdentifier() {
            return this._builder.getProcessIdentifier();
        }

        public final int getProcessUserIdentifier() {
            return this._builder.getProcessUserIdentifier();
        }

        public final ColorProtobuf getTintColor() {
            ColorProtobuf tintColor = this._builder.getTintColor();
            C19981l.m26524f(tintColor, "getTintColor(...)");
            return tintColor;
        }

        public final ColorProtobuf getTintColorOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return NowPlayingClientProtobufKtKt.getTintColorOrNull(dsl._builder);
        }

        public final boolean hasBundleIdentifier() {
            return this._builder.hasBundleIdentifier();
        }

        public final boolean hasDisplayName() {
            return this._builder.hasDisplayName();
        }

        public final boolean hasIconURL() {
            return this._builder.hasIconURL();
        }

        public final boolean hasIsEmptyDeprecated() {
            return this._builder.hasIsEmptyDeprecated();
        }

        public final boolean hasNowPlayingVisibility() {
            return this._builder.hasNowPlayingVisibility();
        }

        public final boolean hasParentApplicationBundleIdentifier() {
            return this._builder.hasParentApplicationBundleIdentifier();
        }

        public final boolean hasProcessIdentifier() {
            return this._builder.hasProcessIdentifier();
        }

        public final boolean hasProcessUserIdentifier() {
            return this._builder.hasProcessUserIdentifier();
        }

        public final boolean hasTintColor() {
            return this._builder.hasTintColor();
        }

        public final /* synthetic */ void plusAssignAllExtendedBundleIdentifierHierarchy(C18155a<String, ExtendedBundleIdentifierHierarchyProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllExtendedBundleIdentifierHierarchy(c18155a, values);
        }

        public final /* synthetic */ void plusAssignExtendedBundleIdentifierHierarchy(C18155a<String, ExtendedBundleIdentifierHierarchyProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addExtendedBundleIdentifierHierarchy(c18155a, value);
        }

        public final void setBundleIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setBundleIdentifier(value);
        }

        public final void setDisplayName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setDisplayName(value);
        }

        public final /* synthetic */ void setExtendedBundleIdentifierHierarchy(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setExtendedBundleIdentifierHierarchy(i10, value);
        }

        public final void setIconURL(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setIconURL(value);
        }

        public final void setIsEmptyDeprecated(boolean z10) {
            this._builder.setIsEmptyDeprecated(z10);
        }

        public final void setNowPlayingVisibility(NowPlayingClientVisibility value) {
            C19981l.m26525g(value, "value");
            this._builder.setNowPlayingVisibility(value);
        }

        public final void setParentApplicationBundleIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setParentApplicationBundleIdentifier(value);
        }

        public final void setProcessIdentifier(int i10) {
            this._builder.setProcessIdentifier(i10);
        }

        public final void setProcessUserIdentifier(int i10) {
            this._builder.setProcessUserIdentifier(i10);
        }

        public final void setTintColor(ColorProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setTintColor(value);
        }

        private Dsl(NowPlayingClientProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private NowPlayingClientProtobufKt() {
    }
}
