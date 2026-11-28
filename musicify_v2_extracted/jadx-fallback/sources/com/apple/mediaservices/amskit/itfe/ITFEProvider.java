package com.apple.mediaservices.amskit.itfe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u000f\u001a\u00020\fJ\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u000f\u001a\u00020\fJ\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;", "", "provider", "Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;)V", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "getITFEs", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "", "enableITFE", "", "itfe", "enableITFEs", "itfes", "disableITFE", "disableITFEs", "clearITFEs", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ITFEProvider {
    private final com.apple.mediaservices.amskit.bindings.ITFEProvider provider;

    public ITFEProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.ITFEProvider r2 = r2.getItfeProvider$AMSKit_fullRelease()
            java.lang.String r0 = "<get-itfeProvider>(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r1.<init>(r2)
            return
    }

    private ITFEProvider(com.apple.mediaservices.amskit.bindings.ITFEProvider r1) {
            r0 = this;
            r0.<init>()
            r0.provider = r1
            return
    }

    public static /* synthetic */ java.util.List a(com.apple.mediaservices.amskit.bindings.StringVector r0) {
            java.util.List r0 = getITFEs$lambda$0(r0)
            return r0
    }

    private static final java.util.List getITFEs$lambda$0(com.apple.mediaservices.amskit.bindings.StringVector r0) {
            kotlin.jvm.internal.l.d(r0)
            Fj.i r0 = com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.asSequence(r0)
            java.util.List r0 = Fj.t.M(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> clearITFEs() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ITFEProvider r0 = r0.provider
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = r0.clearITFEs()
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.toExpected()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> disableITFE(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "itfe"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.ITFEProvider r1 = r1.provider
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r1 = r1.disableITFE(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            return r1
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> disableITFEs(java.util.List<java.lang.String> r7) {
            r6 = this;
            java.lang.String r0 = "itfes"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.mediaservices.amskit.bindings.StringVector r0 = new com.apple.mediaservices.amskit.bindings.StringVector
            int r1 = r7.size()
            long r1 = (long) r1
            r0.<init>(r1)
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L2a
            r1 = 0
        L14:
            boolean r2 = r7.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L31
            java.lang.Object r2 = r7.next()     // Catch: java.lang.Throwable -> L2a
            int r3 = r1 + 1
            if (r1 < 0) goto L2c
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = (long) r1     // Catch: java.lang.Throwable -> L2a
            r0.put(r4, r2)     // Catch: java.lang.Throwable -> L2a
            r1 = r3
            goto L14
        L2a:
            r6 = move-exception
            goto L3f
        L2c:
            p042bi.o.z()     // Catch: java.lang.Throwable -> L2a
            r6 = 0
            throw r6     // Catch: java.lang.Throwable -> L2a
        L31:
            com.apple.mediaservices.amskit.bindings.ITFEProvider r6 = r6.provider     // Catch: java.lang.Throwable -> L2a
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r6 = r6.disableITFEs(r0)     // Catch: java.lang.Throwable -> L2a
            com.apple.mediaservices.amskit.bindings.Expected r6 = r6.toExpected()     // Catch: java.lang.Throwable -> L2a
            r0.close()
            return r6
        L3f:
            throw r6     // Catch: java.lang.Throwable -> L40
        L40:
            r7 = move-exception
            N5.b0.b(r0, r6)
            throw r7
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> enableITFE(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "itfe"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.ITFEProvider r1 = r1.provider
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r1 = r1.enableITFE(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            return r1
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> enableITFEs(java.util.List<java.lang.String> r7) {
            r6 = this;
            java.lang.String r0 = "itfes"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.mediaservices.amskit.bindings.StringVector r0 = new com.apple.mediaservices.amskit.bindings.StringVector
            int r1 = r7.size()
            long r1 = (long) r1
            r0.<init>(r1)
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L2a
            r1 = 0
        L14:
            boolean r2 = r7.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L31
            java.lang.Object r2 = r7.next()     // Catch: java.lang.Throwable -> L2a
            int r3 = r1 + 1
            if (r1 < 0) goto L2c
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = (long) r1     // Catch: java.lang.Throwable -> L2a
            r0.put(r4, r2)     // Catch: java.lang.Throwable -> L2a
            r1 = r3
            goto L14
        L2a:
            r6 = move-exception
            goto L3f
        L2c:
            p042bi.o.z()     // Catch: java.lang.Throwable -> L2a
            r6 = 0
            throw r6     // Catch: java.lang.Throwable -> L2a
        L31:
            com.apple.mediaservices.amskit.bindings.ITFEProvider r6 = r6.provider     // Catch: java.lang.Throwable -> L2a
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r6 = r6.enableITFEs(r0)     // Catch: java.lang.Throwable -> L2a
            com.apple.mediaservices.amskit.bindings.Expected r6 = r6.toExpected()     // Catch: java.lang.Throwable -> L2a
            r0.close()
            return r6
        L3f:
            throw r6     // Catch: java.lang.Throwable -> L40
        L40:
            r7 = move-exception
            N5.b0.b(r0, r6)
            throw r7
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<java.util.List<java.lang.String>> getITFEs() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.ITFEProvider r2 = r2.provider
            com.apple.mediaservices.amskit.bindings.ExpectedStringVector r2 = r2.getITFEs()
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.toExpected()
            Dc.a r0 = new Dc.a
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.Expected r2 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r2, r0)
            return r2
    }
}
