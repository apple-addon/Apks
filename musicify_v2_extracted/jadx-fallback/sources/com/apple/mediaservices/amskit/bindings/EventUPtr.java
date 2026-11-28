package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Metrics/MetricsLoggingEvent.hpp", "AMSKit/Core/Metrics/MetricsProvider.hpp", "AMSKit/Android/library/src/main/cpp/UniquePtrUtils.hpp"})
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0004\b\t\n\u000bB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00028\u0000H\u0096 ¢\u0006\u0002\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "T", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "get", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "FinanceMetricsEventValueType", "GenericEventUPtr", "LoadUrlMetricsEventUPtr", "MetricsLoggingEventUPtr", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"std::unique_ptr<AMSCore::IMetricsProvider::Event>"})
public abstract class EventUPtr<T extends com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event> extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0002H\u0016R\u0014\u0010\u0003\u001a\u00020\u0002X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;", "get", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FinanceMetricsEventValueType extends com.apple.mediaservices.amskit.bindings.EventUPtr<com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent> {
        private final com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent internal;

        public FinanceMetricsEventValueType(com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r2) {
                r1 = this;
                java.lang.String r0 = "internal"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r0)
                r1.internal = r2
                return
        }

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        public com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent get() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r0 = r0.internal
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event get() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r0 = r0.get()
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r0 = r0.internal
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "<init>", "()V", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"std::unique_ptr<AMSCore::IMetricsProvider::Event>"})
    public static final class GenericEventUPtr extends com.apple.mediaservices.amskit.bindings.EventUPtr<com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event> {
        public static final com.apple.mediaservices.amskit.bindings.EventUPtr.GenericEventUPtr.Companion Companion = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0083 J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr$Companion;", "", "<init>", "()V", "makeExternal", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "topic", "", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "make", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "make$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::IMetricsProvider::Event>"})
            @org.bytedeco.javacpp.annotation.Namespace("")
            private final com.apple.mediaservices.amskit.bindings.EventUPtr.GenericEventUPtr makeExternal(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3) {
                    r0 = this;
                    com.apple.mediaservices.amskit.bindings.EventUPtr$GenericEventUPtr r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.GenericEventUPtr.access$makeExternal(r1, r2, r3)
                    return r0
            }

            public final com.apple.mediaservices.amskit.bindings.EventUPtr<com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event> make$AMSKit_fullRelease(com.apple.mediaservices.amskit.AMSKit r2, java.lang.String r3, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4) {
                    r1 = this;
                    java.lang.String r0 = "amsKit"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "topic"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "bundleInfoWrapper"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amskit.bindings.Session r2 = r2.getSessionOrThrow()
                    com.apple.mediaservices.amskit.bindings.EventUPtr$GenericEventUPtr r1 = r1.makeExternal(r2, r3, r4)
                    return r1
            }
        }

        static {
                com.apple.mediaservices.amskit.bindings.EventUPtr$GenericEventUPtr$Companion r0 = new com.apple.mediaservices.amskit.bindings.EventUPtr$GenericEventUPtr$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.EventUPtr.GenericEventUPtr.Companion = r0
                return
        }

        public GenericEventUPtr() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.EventUPtr.GenericEventUPtr access$makeExternal(com.apple.mediaservices.amskit.bindings.Session r0, java.lang.String r1, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2) {
                com.apple.mediaservices.amskit.bindings.EventUPtr$GenericEventUPtr r0 = makeExternal(r0, r1, r2)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::IMetricsProvider::Event>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static final native com.apple.mediaservices.amskit.bindings.EventUPtr.GenericEventUPtr makeExternal(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0002H\u0096 ¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;", "<init>", "()V", "get", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"std::unique_ptr<AMSCore::LoadURLMetricsEvent>"})
    public static final class LoadUrlMetricsEventUPtr extends com.apple.mediaservices.amskit.bindings.EventUPtr<com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent> {
        public static final com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.Companion Companion = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ'\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0083 J\u001d\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0083 J'\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\f\u001a\u00020\u0013H\u0083 ¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "topic", "", "config", "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "makeExtern", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public static /* synthetic */ com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr make$default(com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.Companion r0, com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.AndroidBundleInfo r2, java.lang.String r3, int r4, java.lang.Object r5) {
                    r4 = r4 & 4
                    if (r4 == 0) goto L5
                    r3 = 0
                L5:
                    com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r0 = r0.make(r1, r2, r3)
                    return r0
            }

            @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
            @org.bytedeco.javacpp.annotation.Namespace("")
            private final com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr makeExtern(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2) {
                    r0 = this;
                    com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.access$makeExtern(r1, r2)
                    return r0
            }

            @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
            @org.bytedeco.javacpp.annotation.Namespace("")
            private final com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr makeExtern(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r3) {
                    r0 = this;
                    com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.access$makeExtern(r1, r2, r3)
                    return r0
            }

            @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
            @org.bytedeco.javacpp.annotation.Namespace("")
            private final com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr makeExtern(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3) {
                    r0 = this;
                    com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.access$makeExtern(r1, r2, r3)
                    return r0
            }

            public final com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr make(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig r4) {
                    r1 = this;
                    java.lang.String r0 = "amsKit"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bundleInfo"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "config"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
                    com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3 = r0.invoke(r3)
                    com.apple.mediaservices.amskit.bindings.Session r2 = r2.getSessionOrThrow()
                    com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r4 = r4.getConfig$AMSKit_fullRelease()
                    com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r1 = r1.makeExtern(r2, r3, r4)
                    return r1
            }

            public final com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr make(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, java.lang.String r4) {
                    r1 = this;
                    java.lang.String r0 = "amsKit"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bundleInfo"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
                    com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3 = r0.invoke(r3)
                    com.apple.mediaservices.amskit.bindings.Session r2 = r2.getSessionOrThrow()
                    if (r4 == 0) goto L20
                    com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr$Companion r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.Companion
                    com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r4 = r0.makeExtern(r2, r3, r4)
                    if (r4 != 0) goto L1f
                    goto L20
                L1f:
                    return r4
                L20:
                    com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r1 = r1.makeExtern(r2, r3)
                    return r1
            }
        }

        static {
                com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr$Companion r0 = new com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.Companion = r0
                return
        }

        public LoadUrlMetricsEventUPtr() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr access$makeExtern(com.apple.mediaservices.amskit.bindings.Session r0, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1) {
                com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r0 = makeExtern(r0, r1)
                return r0
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr access$makeExtern(com.apple.mediaservices.amskit.bindings.Session r0, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r2) {
                com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r0 = makeExtern(r0, r1, r2)
                return r0
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr access$makeExtern(com.apple.mediaservices.amskit.bindings.Session r0, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, java.lang.String r2) {
                com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r0 = makeExtern(r0, r1, r2)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static final native com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr makeExtern(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1);

        @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static final native com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr makeExtern(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r2);

        @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::LoadURLMetricsEvent>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static final native com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr makeExtern(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event get() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.get()
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0002H\u0096 ¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;", "<init>", "()V", "get", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"std::unique_ptr<AMSCore::MetricsLoggingEvent>"})
    public static final class MetricsLoggingEventUPtr extends com.apple.mediaservices.amskit.bindings.EventUPtr<com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent> {
        public static final com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr.Companion Companion = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ1\u0010\r\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0083 ¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "subsystem", "", "category", "makeExtern", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::MetricsLoggingEvent>"})
            @org.bytedeco.javacpp.annotation.Namespace("")
            private final com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr makeExtern(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4) {
                    r0 = this;
                    com.apple.mediaservices.amskit.bindings.EventUPtr$MetricsLoggingEventUPtr r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr.access$makeExtern(r1, r2, r3, r4)
                    return r0
            }

            public final com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr make(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, java.lang.String r4, java.lang.String r5) {
                    r1 = this;
                    java.lang.String r0 = "amsKit"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bundleInfo"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "subsystem"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.lang.String r0 = "category"
                    kotlin.jvm.internal.l.g(r5, r0)
                    com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
                    com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3 = r0.invoke(r3)
                    com.apple.mediaservices.amskit.bindings.Session r2 = r2.getSessionOrThrow()
                    com.apple.mediaservices.amskit.bindings.EventUPtr$MetricsLoggingEventUPtr r1 = r1.makeExtern(r2, r4, r5, r3)
                    return r1
            }
        }

        static {
                com.apple.mediaservices.amskit.bindings.EventUPtr$MetricsLoggingEventUPtr$Companion r0 = new com.apple.mediaservices.amskit.bindings.EventUPtr$MetricsLoggingEventUPtr$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr.Companion = r0
                return
        }

        public MetricsLoggingEventUPtr() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr access$makeExtern(com.apple.mediaservices.amskit.bindings.Session r0, java.lang.String r1, java.lang.String r2, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3) {
                com.apple.mediaservices.amskit.bindings.EventUPtr$MetricsLoggingEventUPtr r0 = makeExtern(r0, r1, r2, r3)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"makeUniquePtrPtr<AMSCore::MetricsLoggingEvent>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static final native com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr makeExtern(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3);

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event get() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.get()
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.EventUPtr
        public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent get();
    }

    private EventUPtr() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ EventUPtr(kotlin.jvm.internal.C5263g r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public native T get();
}
