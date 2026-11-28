package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/AndroidOptions;", "", "billingMode", "Lcom/apple/mediaservices/amskit/BillingMode;", "<init>", "(Lcom/apple/mediaservices/amskit/BillingMode;)V", "getBillingMode", "()Lcom/apple/mediaservices/amskit/BillingMode;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidOptions {
    public static final com.apple.mediaservices.amskit.AndroidOptions.Companion Companion = null;
    private final com.apple.mediaservices.amskit.BillingMode billingMode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/AndroidOptions$Companion;", "", "<init>", "()V", "default", "Lcom/apple/mediaservices/amskit/AndroidOptions;", "getDefault$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AndroidOptions;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.AndroidOptions getDefault$AMSKit_fullRelease() {
                r1 = this;
                com.apple.mediaservices.amskit.AndroidOptions r1 = new com.apple.mediaservices.amskit.AndroidOptions
                com.apple.mediaservices.amskit.BillingMode r0 = com.apple.mediaservices.amskit.BillingMode.None
                r1.<init>(r0)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.AndroidOptions$Companion r0 = new com.apple.mediaservices.amskit.AndroidOptions$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.AndroidOptions.Companion = r0
            return
    }

    public AndroidOptions(com.apple.mediaservices.amskit.BillingMode r2) {
            r1 = this;
            java.lang.String r0 = "billingMode"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.billingMode = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.AndroidOptions copy$default(com.apple.mediaservices.amskit.AndroidOptions r0, com.apple.mediaservices.amskit.BillingMode r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.mediaservices.amskit.BillingMode r1 = r0.billingMode
        L6:
            com.apple.mediaservices.amskit.AndroidOptions r0 = r0.copy(r1)
            return r0
    }

    public final com.apple.mediaservices.amskit.BillingMode component1() {
            r0 = this;
            com.apple.mediaservices.amskit.BillingMode r0 = r0.billingMode
            return r0
    }

    public final com.apple.mediaservices.amskit.AndroidOptions copy(com.apple.mediaservices.amskit.BillingMode r1) {
            r0 = this;
            java.lang.String r0 = "billingMode"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.AndroidOptions r0 = new com.apple.mediaservices.amskit.AndroidOptions
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.mediaservices.amskit.AndroidOptions
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.AndroidOptions r4 = (com.apple.mediaservices.amskit.AndroidOptions) r4
            com.apple.mediaservices.amskit.BillingMode r3 = r3.billingMode
            com.apple.mediaservices.amskit.BillingMode r4 = r4.billingMode
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final com.apple.mediaservices.amskit.BillingMode getBillingMode() {
            r0 = this;
            com.apple.mediaservices.amskit.BillingMode r0 = r0.billingMode
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.apple.mediaservices.amskit.BillingMode r0 = r0.billingMode
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidOptions(billingMode="
            r0.<init>(r1)
            com.apple.mediaservices.amskit.BillingMode r2 = r2.billingMode
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
