package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Metrics/MetricsLoggingEvent.hpp", "AMSKit/Core/Metrics/MetricsProvider.hpp", "AMSKit/Android/library/src/main/cpp/UniquePtrUtils.hpp"})
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0004\b\t\n\u000bB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00028\u0000H\u0096 ¢\u0006\u0002\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "T", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "get", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "FinanceMetricsEventValueType", "GenericEventUPtr", "LoadUrlMetricsEventUPtr", "MetricsLoggingEventUPtr", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"std::unique_ptr<AMSCore::IMetricsProvider::Event>"})
public abstract class EventUPtr<T extends IMetricsProvider.Event> extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0002H\u0016R\u0014\u0010\u0003\u001a\u00020\u0002X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;", "get", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class FinanceMetricsEventValueType extends EventUPtr<FinanceMetricsEvent> {
        private final FinanceMetricsEvent internal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinanceMetricsEventValueType(FinanceMetricsEvent internal) {
            super(null);
            C19981l.m26525g(internal, "internal");
            this.internal = internal;
        }

        public final FinanceMetricsEvent getInternal$AMSKit_fullRelease() {
            return this.internal;
        }

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        /* JADX INFO: renamed from: get, reason: from getter */
        public FinanceMetricsEvent getInternal() {
            return this.internal;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "<init>", "()V", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"std::unique_ptr<AMSCore::IMetricsProvider::Event>"})
    public static final class GenericEventUPtr extends EventUPtr<IMetricsProvider.Event> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0083 J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr$Companion;", "", "<init>", "()V", "makeExternal", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", com.apple.android.music.figarometrics.events.Event.TOPIC, "", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "make", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "make$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            @Name({"makeUniquePtrPtr<AMSCore::IMetricsProvider::Event>"})
            @Namespace("")
            private final GenericEventUPtr makeExternal(@ByRef Session session, @ByVal @StdString String topic, @ByRef BundleInfoWrapper bundleInfoWrapper) {
                return GenericEventUPtr.makeExternal(session, topic, bundleInfoWrapper);
            }

            public final EventUPtr<IMetricsProvider.Event> make$AMSKit_fullRelease(AMSKit amsKit, String topic, BundleInfoWrapper bundleInfoWrapper) {
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(topic, "topic");
                C19981l.m26525g(bundleInfoWrapper, "bundleInfoWrapper");
                return makeExternal(amsKit.getSessionOrThrow(), topic, bundleInfoWrapper);
            }

            private Companion() {
            }
        }

        public GenericEventUPtr() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"makeUniquePtrPtr<AMSCore::IMetricsProvider::Event>"})
        @Namespace("")
        public static final native GenericEventUPtr makeExternal(@ByRef Session session, @ByVal @StdString String str, @ByRef BundleInfoWrapper bundleInfoWrapper);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0002H\u0096 ¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;", "<init>", "()V", "get", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"std::unique_ptr<AMSCore::LoadURLMetricsEvent>"})
    public static final class LoadUrlMetricsEventUPtr extends EventUPtr<LoadURLMetricsEvent> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ'\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0083 J\u001d\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0083 J'\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\f\u001a\u00020\u0013H\u0083 ¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", com.apple.android.music.figarometrics.events.Event.TOPIC, "", "config", "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "makeExtern", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public static /* synthetic */ LoadUrlMetricsEventUPtr make$default(Companion companion, AMSKit aMSKit, AndroidBundleInfo androidBundleInfo, String str, int i10, Object obj) {
                if ((i10 & 4) != 0) {
                    str = null;
                }
                return companion.make(aMSKit, androidBundleInfo, str);
            }

            @Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
            @Namespace("")
            private final LoadUrlMetricsEventUPtr makeExtern(@ByRef Session session, @ByRef BundleInfoWrapper bundleInfoWrapper) {
                return LoadUrlMetricsEventUPtr.makeExtern(session, bundleInfoWrapper);
            }

            public final LoadUrlMetricsEventUPtr make(AMSKit amsKit, AndroidBundleInfo bundleInfo, String topic) {
                LoadUrlMetricsEventUPtr loadUrlMetricsEventUPtrMakeExtern;
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(bundleInfo, "bundleInfo");
                BundleInfoWrapper bundleInfoWrapperInvoke = BundleInfoWrapper.INSTANCE.invoke(bundleInfo);
                Session sessionOrThrow = amsKit.getSessionOrThrow();
                return (topic == null || (loadUrlMetricsEventUPtrMakeExtern = LoadUrlMetricsEventUPtr.INSTANCE.makeExtern(sessionOrThrow, bundleInfoWrapperInvoke, topic)) == null) ? makeExtern(sessionOrThrow, bundleInfoWrapperInvoke) : loadUrlMetricsEventUPtrMakeExtern;
            }

            private Companion() {
            }

            @Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
            @Namespace("")
            private final LoadUrlMetricsEventUPtr makeExtern(@ByRef Session session, @ByRef BundleInfoWrapper bundleInfoWrapper, @ByVal LoadURLMetricsEventConfig config) {
                return LoadUrlMetricsEventUPtr.makeExtern(session, bundleInfoWrapper, config);
            }

            @Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
            @Namespace("")
            private final LoadUrlMetricsEventUPtr makeExtern(@ByRef Session session, @ByRef BundleInfoWrapper bundleInfoWrapper, @ByVal @StdString String topic) {
                return LoadUrlMetricsEventUPtr.makeExtern(session, bundleInfoWrapper, topic);
            }

            public final LoadUrlMetricsEventUPtr make(AMSKit amsKit, AndroidBundleInfo bundleInfo, com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig config) {
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(bundleInfo, "bundleInfo");
                C19981l.m26525g(config, "config");
                return makeExtern(amsKit.getSessionOrThrow(), BundleInfoWrapper.INSTANCE.invoke(bundleInfo), config.getConfig());
            }
        }

        public LoadUrlMetricsEventUPtr() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
        @Namespace("")
        public static final native LoadUrlMetricsEventUPtr makeExtern(@ByRef Session session, @ByRef BundleInfoWrapper bundleInfoWrapper);

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
        @Namespace("")
        public static final native LoadUrlMetricsEventUPtr makeExtern(@ByRef Session session, @ByRef BundleInfoWrapper bundleInfoWrapper, @ByVal LoadURLMetricsEventConfig loadURLMetricsEventConfig);

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
        @Namespace("")
        public static final native LoadUrlMetricsEventUPtr makeExtern(@ByRef Session session, @ByRef BundleInfoWrapper bundleInfoWrapper, @ByVal @StdString String str);

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        /* JADX INFO: renamed from: get */
        public native LoadURLMetricsEvent getInternal();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0002H\u0096 ¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;", "<init>", "()V", "get", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"std::unique_ptr<AMSCore::MetricsLoggingEvent>"})
    public static final class MetricsLoggingEventUPtr extends EventUPtr<MetricsLoggingEvent> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ1\u0010\r\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0083 ¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "subsystem", "", "category", "makeExtern", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            @Name({"makeUniquePtrPtr<AMSCore::MetricsLoggingEvent>"})
            @Namespace("")
            private final MetricsLoggingEventUPtr makeExtern(@ByRef Session session, @ByVal @StdString String subsystem, @ByVal @StdString String category, @ByRef BundleInfoWrapper bundleInfoWrapper) {
                return MetricsLoggingEventUPtr.makeExtern(session, subsystem, category, bundleInfoWrapper);
            }

            public final MetricsLoggingEventUPtr make(AMSKit amsKit, AndroidBundleInfo bundleInfo, String subsystem, String category) {
                C19981l.m26525g(amsKit, "amsKit");
                C19981l.m26525g(bundleInfo, "bundleInfo");
                C19981l.m26525g(subsystem, "subsystem");
                C19981l.m26525g(category, "category");
                return makeExtern(amsKit.getSessionOrThrow(), subsystem, category, BundleInfoWrapper.INSTANCE.invoke(bundleInfo));
            }

            private Companion() {
            }
        }

        public MetricsLoggingEventUPtr() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"makeUniquePtrPtr<AMSCore::MetricsLoggingEvent>"})
        @Namespace("")
        public static final native MetricsLoggingEventUPtr makeExtern(@ByRef Session session, @ByVal @StdString String str, @ByVal @StdString String str2, @ByRef BundleInfoWrapper bundleInfoWrapper);

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        /* JADX INFO: renamed from: get */
        public native MetricsLoggingEvent getInternal();
    }

    public /* synthetic */ EventUPtr(C19976g c19976g) {
        this();
    }

    /* JADX INFO: renamed from: get */
    public native T getInternal();

    private EventUPtr() {
    }
}
