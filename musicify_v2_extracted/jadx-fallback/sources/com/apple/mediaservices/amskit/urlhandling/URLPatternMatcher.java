package com.apple.mediaservices.amskit.urlhandling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;", "", "<init>", "()V", "match", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;", "url", "Ljava/net/URL;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "Type", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class URLPatternMatcher {
    public static final com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Dynamic", "Web", "WebLegacy", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Type extends java.lang.Enum<com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type Dynamic = null;
        public static final com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type Web = null;
        public static final com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type WebLegacy = null;
        private final byte value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type[] $values() {
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Dynamic
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Web
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r2 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.WebLegacy
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type[] r0 = new com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = new com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.dynamic
                byte r1 = r1.value
                java.lang.String r2 = "Dynamic"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Dynamic = r0
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = new com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.web
                byte r1 = r1.value
                java.lang.String r2 = "Web"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Web = r0
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = new com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Type r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Type.webLegacy
                byte r1 = r1.value
                java.lang.String r2 = "WebLegacy"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.WebLegacy = r0
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type[] r0 = $values()
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.$ENTRIES = r0
                return
        }

        private Type(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type> r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type[] values() {
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type[] r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type[] r0 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher r0 = new com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher
            r0.<init>()
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.INSTANCE = r0
            return
    }

    private URLPatternMatcher() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type a(java.lang.Byte r0) {
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = match$lambda$1(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type match$lambda$1(java.lang.Byte r4) {
            hi.a r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.getEntries()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type) r1
            byte r2 = r1.getValue$AMSKit_fullRelease()
            byte r3 = r4.byteValue()
            if (r2 != r3) goto L8
            return r1
        L1f:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r4.<init>(r0)
            throw r4
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type> match(java.net.URL r1, com.apple.mediaservices.amskit.bag.Bag r2) {
            r0 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.AMSURL r0 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r1)
            com.apple.mediaservices.amskit.bag.BagImpl r2 = (com.apple.mediaservices.amskit.bag.BagImpl) r2
            com.apple.mediaservices.amskit.bindings.IBag r1 = r2.getBag()
            com.apple.mediaservices.amskit.bindings.ExpectedByte r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.match(r0, r1)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.toExpected()
            Ec.a r1 = new Ec.a
            r2 = 0
            r1.<init>(r2)
            com.apple.mediaservices.amskit.bindings.Expected r0 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r0, r1)
            return r0
    }
}
