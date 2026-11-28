package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagFactory;", "", "<init>", "()V", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BagFactory {
    public static final com.apple.android.music.storeapi.modelprivate.BagFactory.Companion Companion = null;
    private static final java.lang.String TAG = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagFactory$Companion;", "", "<init>", "()V", "TAG", "", "fromResponse", "Lcom/apple/android/music/storeapi/model/Bag;", "response", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "requestHeaders", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "extractHeadersToWatchFromVaryHeaders", "responseHeaders", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        private final com.apple.android.music.storeapi.modelprivate.Headers extractHeadersToWatchFromVaryHeaders(com.apple.android.music.storeapi.modelprivate.Headers r4, com.apple.android.music.storeapi.modelprivate.Headers r5) {
                r3 = this;
                com.apple.android.music.storeapi.modelprivate.Headers r3 = new com.apple.android.music.storeapi.modelprivate.Headers
                r3.<init>()
                java.lang.String r0 = "vary"
                java.util.List r5 = r5.headersWithKey(r0)
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
            L11:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L77
                java.lang.Object r0 = r5.next()
                kotlin.Pair r0 = (kotlin.Pair) r0
                java.lang.Object r0 = r0.getSecond()
                com.apple.android.music.storeapi.modelprivate.BagFactory.access$getTAG$cp()
                java.util.Objects.toString(r0)
                boolean r1 = r0 instanceof java.lang.String
                r2 = 0
                if (r1 == 0) goto L2f
                java.lang.String r0 = (java.lang.String) r0
                goto L30
            L2f:
                r0 = r2
            L30:
                if (r0 == 0) goto L47
                java.lang.CharSequence r0 = Gj.A.k0(r0)
                java.lang.String r0 = r0.toString()
                if (r0 == 0) goto L47
                java.lang.String r1 = ","
                java.lang.String[] r1 = new java.lang.String[]{r1}
                r2 = 6
                java.util.List r2 = Gj.A.a0(r0, r1, r2)
            L47:
                if (r2 == 0) goto L11
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r0 = r2.iterator()
            L4f:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L11
                java.lang.Object r1 = r0.next()
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.storeapi.modelprivate.BagFactory.access$getTAG$cp()
                java.lang.CharSequence r1 = Gj.A.k0(r1)
                java.lang.String r1 = r1.toString()
                java.util.List r1 = r4.headersWithKey(r1)
                com.apple.android.music.storeapi.modelprivate.BagFactory.access$getTAG$cp()
                r2 = r1
                java.util.Collection r2 = (java.util.Collection) r2
                r2.size()
                r3.putAll(r1)
                goto L4f
            L77:
                com.apple.android.music.storeapi.modelprivate.BagFactory.access$getTAG$cp()
                r3.count()
                r3.toString()
                return r3
        }

        public final com.apple.android.music.storeapi.model.Bag fromResponse(com.apple.android.music.storeapi.modelprivate.Response r9, com.apple.android.music.storeapi.modelprivate.Headers r10) {
                r8 = this;
                java.lang.String r0 = "response"
                kotlin.jvm.internal.l.g(r9, r0)
                java.lang.String r0 = "requestHeaders"
                kotlin.jvm.internal.l.g(r10, r0)
                com.apple.android.music.storeapi.model.Bag r0 = new com.apple.android.music.storeapi.model.Bag
                java.lang.String r1 = r9.bodyAsString()
                r0.<init>(r1)
                com.apple.android.music.storeapi.model.Bag$Source r1 = com.apple.android.music.storeapi.model.Bag.Source.Network
                r0.setSource(r1)
                java.lang.String r1 = "X-Dsid"
                r10.get(r1)
                r1 = 0
                java.lang.String r3 = "X-Set-Apple-Store-Front"
                java.lang.String r3 = r10.get(r3)
                java.lang.String r4 = "X-Apple-Store-Front"
                java.lang.String r4 = r10.get(r4)
                com.apple.android.music.storeapi.modelprivate.Headers r5 = r9.getHeaders()
                java.lang.String r6 = "x-apple-max-age"
                java.lang.String r5 = r5.get(r6)
                java.lang.String r6 = ""
                if (r5 == 0) goto L4a
                java.lang.String r7 = "["
                java.lang.String r5 = Gj.w.B(r5, r7, r6)
                java.lang.String r7 = "]"
                java.lang.String r5 = Gj.w.B(r5, r7, r6)
                int r5 = java.lang.Integer.parseInt(r5)
                goto L4b
            L4a:
                r5 = 0
            L4b:
                com.apple.android.music.storeapi.modelprivate.Headers r9 = r9.getHeaders()
                com.apple.android.music.storeapi.modelprivate.Headers r8 = r8.extractHeadersToWatchFromVaryHeaders(r10, r9)
                java.lang.System.currentTimeMillis()
                com.apple.android.music.storeapi.modelprivate.BagFactory.access$getTAG$cp()
                r0.setAccountIdentifier(r1)
                if (r3 != 0) goto L63
                if (r4 != 0) goto L62
                r3 = r6
                goto L63
            L62:
                r3 = r4
            L63:
                r0.setStoreFrontIdentifier(r3)
                com.apple.android.music.storeapi.modelprivate.Headers r9 = r0.getVaryHeaders()
                r9.putAll(r8)
                long r8 = java.lang.System.currentTimeMillis()
                int r5 = r5 * 1000
                long r1 = (long) r5
                long r8 = r8 + r1
                r0.setMaxAge(r8)
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.modelprivate.BagFactory$Companion r0 = new com.apple.android.music.storeapi.modelprivate.BagFactory$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.modelprivate.BagFactory.Companion = r0
            java.lang.String r0 = "BagFactory"
            com.apple.android.music.storeapi.modelprivate.BagFactory.TAG = r0
            return
    }

    public BagFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.storeapi.modelprivate.BagFactory.TAG
            return r0
    }
}
