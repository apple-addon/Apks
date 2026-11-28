package com.apple.mediaservices.amsuikit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "", "payload", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPayload", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Page", "Click", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Page;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AMSUIMetricsEvent {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0010\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "payload", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "overlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V", "component1", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "copy", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPayload", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Click implements com.apple.mediaservices.amsuikit.AMSUIMetricsEvent {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap payload;

        public Click(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "payload"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.payload = r2
                return
        }

        public Click(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, p308oi.l<? super gk.z, kotlin.Unit> r3) {
                r1 = this;
                java.lang.String r0 = "builderAction"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$Companion r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.Companion
                java.lang.String r0 = r0.getTypeClick()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = com.apple.mediaservices.amsuikit.AMSUIMetricsEventKt.access$buildPayload(r0, r2, r3)
                r1.<init>(r2)
                return
        }

        public /* synthetic */ Click(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, p308oi.l r2, int r3, kotlin.jvm.internal.C5263g r4) {
                r0 = this;
                r3 = r3 & 1
                if (r3 == 0) goto L5
                r1 = 0
            L5:
                r0.<init>(r1, r2)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Click copy$default(com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Click r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r0.payload
            L6:
                com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Click r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component1() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.payload
                return r0
        }

        public final com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Click copy(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1) {
                r0 = this;
                java.lang.String r0 = "payload"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Click r0 = new com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Click
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Click
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Click r4 = (com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Click) r4
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.payload
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.payload
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.AMSUIMetricsEvent
        public com.apple.mediaservices.amskit.datastorage.AMSAnyMap getPayload() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.payload
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.payload
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Click(payload="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r2.payload
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0010\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Page;", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "payload", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "overlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V", "component1", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "copy", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Page;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPayload", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Page implements com.apple.mediaservices.amsuikit.AMSUIMetricsEvent {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap payload;

        public Page(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "payload"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.payload = r2
                return
        }

        public Page(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, p308oi.l<? super gk.z, kotlin.Unit> r3) {
                r1 = this;
                java.lang.String r0 = "builderAction"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$Companion r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.Companion
                java.lang.String r0 = r0.getTypePage()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = com.apple.mediaservices.amsuikit.AMSUIMetricsEventKt.access$buildPayload(r0, r2, r3)
                r1.<init>(r2)
                return
        }

        public /* synthetic */ Page(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, p308oi.l r2, int r3, kotlin.jvm.internal.C5263g r4) {
                r0 = this;
                r3 = r3 & 1
                if (r3 == 0) goto L5
                r1 = 0
            L5:
                r0.<init>(r1, r2)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Page copy$default(com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Page r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r0.payload
            L6:
                com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Page r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component1() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.payload
                return r0
        }

        public final com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Page copy(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1) {
                r0 = this;
                java.lang.String r0 = "payload"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Page r0 = new com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Page
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Page
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Page r4 = (com.apple.mediaservices.amsuikit.AMSUIMetricsEvent.Page) r4
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.payload
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.payload
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.AMSUIMetricsEvent
        public com.apple.mediaservices.amskit.datastorage.AMSAnyMap getPayload() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.payload
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.payload
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Page(payload="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r2.payload
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    com.apple.mediaservices.amskit.datastorage.AMSAnyMap getPayload();
}
