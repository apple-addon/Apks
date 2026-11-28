package com.apple.mediaservices.amskit;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AndroidOptions;", "", "billingMode", "Lcom/apple/mediaservices/amskit/BillingMode;", "<init>", "(Lcom/apple/mediaservices/amskit/BillingMode;)V", "getBillingMode", "()Lcom/apple/mediaservices/amskit/BillingMode;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AndroidOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BillingMode billingMode;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AndroidOptions$Companion;", "", "<init>", "()V", "default", "Lcom/apple/mediaservices/amskit/AndroidOptions;", "getDefault$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AndroidOptions;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AndroidOptions getDefault$AMSKit_fullRelease() {
            return new AndroidOptions(BillingMode.None);
        }

        private Companion() {
        }
    }

    public AndroidOptions(BillingMode billingMode) {
        C19981l.m26525g(billingMode, "billingMode");
        this.billingMode = billingMode;
    }

    public static /* synthetic */ AndroidOptions copy$default(AndroidOptions androidOptions, BillingMode billingMode, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            billingMode = androidOptions.billingMode;
        }
        return androidOptions.copy(billingMode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillingMode getBillingMode() {
        return this.billingMode;
    }

    public final AndroidOptions copy(BillingMode billingMode) {
        C19981l.m26525g(billingMode, "billingMode");
        return new AndroidOptions(billingMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AndroidOptions) && this.billingMode == ((AndroidOptions) other).billingMode;
    }

    public final BillingMode getBillingMode() {
        return this.billingMode;
    }

    public int hashCode() {
        return this.billingMode.hashCode();
    }

    public String toString() {
        return "AndroidOptions(billingMode=" + this.billingMode + ')';
    }
}
