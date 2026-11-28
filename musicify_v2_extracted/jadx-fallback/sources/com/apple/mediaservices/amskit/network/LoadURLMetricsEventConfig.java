package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "", "config", "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)V", "getConfig$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadURLMetricsEventConfig {
    public static final com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig config;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;", "", "<init>", "()V", "fromBag", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig> fromBag(com.apple.mediaservices.amskit.bag.Bag r3) {
                r2 = this;
                java.lang.String r2 = "bag"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.mediaservices.amskit.bag.BagImpl r3 = (com.apple.mediaservices.amskit.bag.BagImpl) r3
                com.apple.mediaservices.amskit.bindings.IBag r2 = r3.getBag()
                com.apple.mediaservices.amskit.bindings.ExpectedLoadURLMetricsEventConfig r2 = com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.fromBag(r2)
                com.apple.mediaservices.amskit.bindings.Expected r2 = r2.toExpected()
                boolean r3 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r3 == 0) goto L2f
                com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
                java.lang.Object r2 = r2.getValue()
                com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r2 = (com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig) r2
                com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig r0 = new com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig
                kotlin.jvm.internal.l.d(r2)
                r1 = 0
                r0.<init>(r2, r1)
                com.apple.mediaservices.amskit.bindings.Expected r2 = r3.success(r0)
                return r2
            L2f:
                boolean r3 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r3 == 0) goto L40
                com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
                com.apple.mediaservices.amskit.AMSException r2 = r2.getException()
                com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r2 = r3.failure(r2)
                return r2
            L40:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
        }
    }

    static {
            com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig$Companion r0 = new com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig.Companion = r0
            return
    }

    private LoadURLMetricsEventConfig(com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r1) {
            r0 = this;
            r0.<init>()
            r0.config = r1
            return
    }

    public /* synthetic */ LoadURLMetricsEventConfig(com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r1, kotlin.jvm.internal.C5263g r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public final com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig getConfig$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r0 = r0.config
            return r0
    }
}
