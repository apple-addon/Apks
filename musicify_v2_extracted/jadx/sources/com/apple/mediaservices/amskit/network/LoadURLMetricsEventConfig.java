package com.apple.mediaservices.amskit.network;

import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.Expected;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "", "config", "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)V", "getConfig$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadURLMetricsEventConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig config;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;", "", "<init>", "()V", "fromBag", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final Expected<LoadURLMetricsEventConfig> fromBag(Bag bag) {
            l.g(bag, "bag");
            Expected<com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig> expected = com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.fromBag(((BagImpl) bag).getBag()).toExpected();
            if (expected instanceof Expected.Success) {
                com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig loadURLMetricsEventConfig = (com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig) ((Expected.Success) expected).getValue();
                Expected.Companion companion = Expected.INSTANCE;
                l.d(loadURLMetricsEventConfig);
                return companion.success(new LoadURLMetricsEventConfig(loadURLMetricsEventConfig, null));
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }

        private Companion() {
        }
    }

    public /* synthetic */ LoadURLMetricsEventConfig(com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig loadURLMetricsEventConfig, C5263g c5263g) {
        this(loadURLMetricsEventConfig);
    }

    /* JADX INFO: renamed from: getConfig$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig getConfig() {
        return this.config;
    }

    private LoadURLMetricsEventConfig(com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig loadURLMetricsEventConfig) {
        this.config = loadURLMetricsEventConfig;
    }
}
