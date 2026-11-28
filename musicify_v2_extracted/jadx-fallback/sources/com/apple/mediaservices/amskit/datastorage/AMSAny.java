package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000f¢\u0006\u0004\b\u0004\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0011¢\u0006\u0004\b\u0004\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0013¢\u0006\u0004\b\u0004\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0015¢\u0006\u0004\b\u0004\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0017¢\u0006\u0004\b\u0004\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0019¢\u0006\u0004\b\u0004\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0007J\b\u0010!\u001a\u00020\u000bH\u0016J\u0013\u0010\"\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010$\u001a\u00020%H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "", "internal", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V", "()V", "nothing", "", "(Ljava/lang/Void;)V", "value", "", "(Ljava/lang/String;)V", "", "(J)V", "", "(D)V", "", "(Z)V", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V", "", "([B)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "toJson", "option", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "toString", "equals", "other", "hashCode", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSAny {
    public static final com.apple.mediaservices.amskit.datastorage.AMSAny.Companion Companion = null;
    private final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;", "", "<init>", "()V", "", "json", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "fromJson", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "string", "fromString", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "Lai/z;", "value", "invoke-VKZWuLQ", "(J)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "invoke", "LHj/a;", "invoke-LRDsOJo", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAny a(com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAny r0 = fromJson$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.datastorage.AMSAny fromJson$lambda$0(com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAny r0 = r0.wrap()
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny> fromJson(java.lang.String r2) {
                r1 = this;
                java.lang.String r1 = "json"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r1 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r1 = r1.decode(r2)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                Bc.a r2 = new Bc.a
                r0 = 0
                r2.<init>(r0)
                com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAny fromString(java.lang.String r2) {
                r1 = this;
                java.lang.String r1 = "string"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.datastorage.AMSAny r1 = new com.apple.mediaservices.amskit.datastorage.AMSAny
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2 = r0.fromString(r2)
                r1.<init>(r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke-LRDsOJo, reason: not valid java name */
        public final com.apple.mediaservices.amskit.datastorage.AMSAny m209invokeLRDsOJo(long r3) {
                r2 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAny r2 = new com.apple.mediaservices.amskit.datastorage.AMSAny
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r0 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint
                r1 = 0
                r0.<init>(r3, r1)
                r2.<init>(r0)
                return r2
        }

        /* JADX INFO: renamed from: invoke-VKZWuLQ, reason: not valid java name */
        public final com.apple.mediaservices.amskit.datastorage.AMSAny m210invokeVKZWuLQ(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = r0.fromULong(r1)
                com.apple.mediaservices.amskit.datastorage.AMSAny r0 = r0.wrap()
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.datastorage.AMSAny$Companion r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.datastorage.AMSAny.Companion = r0
            return
    }

    public AMSAny() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public AMSAny(double r2) {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public AMSAny(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public AMSAny(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public AMSAny(com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public AMSAny(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public AMSAny(com.apple.mediaservices.amskit.datastorage.AMSAnyVector r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r2 = r2.getInternal$AMSKit_fullRelease()
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public AMSAny(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2 = r0.fromString(r2)
            r1.<init>(r2)
            return
    }

    public AMSAny(java.lang.Void r1) {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            r1.<init>()
            r0.<init>(r1)
            return
    }

    public AMSAny(boolean r2) {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public AMSAny(byte[] r3) {
            r2 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion
            int r1 = r3.length
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r3 = r0.fromDataBuffer(r3, r1)
            r2.<init>(r3)
            return
    }

    public static /* synthetic */ java.lang.String toJson$default(com.apple.mediaservices.amskit.datastorage.AMSAny r0, java.util.EnumSet r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            com.apple.mediaservices.amskit.datastorage.EncodeOptions r1 = com.apple.mediaservices.amskit.datastorage.EncodeOptions.None
            java.util.EnumSet r1 = java.util.EnumSet.of(r1)
        La:
            java.lang.String r0 = r0.toJson(r1)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            if (r6 != r5) goto L4
            r5 = 1
            return r5
        L4:
            boolean r0 = r6 instanceof java.lang.Long
            if (r0 == 0) goto L15
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            java.lang.Number r6 = (java.lang.Number) r6
            long r0 = r6.longValue()
            boolean r5 = r5.isEqualTo(r0)
            return r5
        L15:
            boolean r0 = r6 instanceof p020ai.z
            if (r0 == 0) goto L24
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            ai.z r6 = (p020ai.z) r6
            long r0 = r6.f29130a
            boolean r5 = r5.isEqualToULong(r0)
            return r5
        L24:
            boolean r0 = r6 instanceof java.lang.Double
            if (r0 == 0) goto L35
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            java.lang.Number r6 = (java.lang.Number) r6
            double r0 = r6.doubleValue()
            boolean r5 = r5.isEqualTo(r0)
            return r5
        L35:
            boolean r0 = r6 instanceof java.lang.Boolean
            if (r0 == 0) goto L46
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            boolean r5 = r5.isEqualTo(r6)
            return r5
        L46:
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.bindings.Chrono.TimePoint
            if (r0 == 0) goto L53
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r6 = (com.apple.mediaservices.amskit.bindings.Chrono.TimePoint) r6
            boolean r5 = r5.isEqualTo(r6)
            return r5
        L53:
            boolean r0 = r6 instanceof Hj.a
            r1 = 0
            if (r0 == 0) goto L68
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r0 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint
            Hj.a r6 = (Hj.a) r6
            long r2 = r6.f6552a
            r0.<init>(r2, r1)
            boolean r5 = r5.isEqualTo(r0)
            return r5
        L68:
            boolean r0 = r6 instanceof java.lang.String
            if (r0 == 0) goto L75
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            java.lang.String r6 = (java.lang.String) r6
            boolean r5 = r5.isEqualTo(r6)
            return r5
        L75:
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.datastorage.AMSAnyMap
            if (r0 == 0) goto L86
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r6 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r6
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r6 = r6.getInternal$AMSKit_fullRelease()
            boolean r5 = r5.isEqualTo(r6)
            return r5
        L86:
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.datastorage.AMSAnyVector
            if (r0 == 0) goto L97
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r6 = (com.apple.mediaservices.amskit.datastorage.AMSAnyVector) r6
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r6 = r6.getInternal$AMSKit_fullRelease()
            boolean r5 = r5.isEqualTo(r6)
            return r5
        L97:
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.datastorage.AMSAny
            if (r0 == 0) goto La6
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            com.apple.mediaservices.amskit.datastorage.AMSAny r6 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r6
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r6 = r6.internal
            boolean r5 = r5.isEqualTo(r6)
            return r5
        La6:
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.datastorage.AMSAnyImpl
            if (r0 == 0) goto Lb3
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r6 = (com.apple.mediaservices.amskit.datastorage.AMSAnyImpl) r6
            boolean r5 = r5.isEqualTo(r6)
            return r5
        Lb3:
            boolean r0 = r6 instanceof byte[]
            if (r0 == 0) goto Lf3
            com.apple.mediaservices.amskit.bindings.DataBufferView$Companion r0 = com.apple.mediaservices.amskit.bindings.DataBufferView.Companion
            byte[] r6 = (byte[]) r6
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r6)
            org.bytedeco.javacpp.BytePointer r2 = new org.bytedeco.javacpp.BytePointer     // Catch: java.lang.Throwable -> Leb
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Leb
            com.apple.mediaservices.amskit.bindings.DataBufferView r3 = new com.apple.mediaservices.amskit.bindings.DataBufferView     // Catch: java.lang.Throwable -> Le4
            int r4 = r6.length     // Catch: java.lang.Throwable -> Le4
            r3.<init>(r2, r4, r1)     // Catch: java.lang.Throwable -> Le4
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r5 = r5.internal     // Catch: java.lang.Throwable -> Ldd
            boolean r5 = r5.isEqualTo(r3)     // Catch: java.lang.Throwable -> Ldd
            r3.close()     // Catch: java.lang.Throwable -> Le4
            r2.close()     // Catch: java.lang.Throwable -> Leb
            java.lang.ref.Reference.reachabilityFence(r6)
            java.lang.ref.Reference.reachabilityFence(r0)
            return r5
        Ldd:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> Ldf
        Ldf:
            r1 = move-exception
            N5.b0.b(r3, r5)     // Catch: java.lang.Throwable -> Le4
            throw r1     // Catch: java.lang.Throwable -> Le4
        Le4:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> Le6
        Le6:
            r1 = move-exception
            N5.b0.b(r2, r5)     // Catch: java.lang.Throwable -> Leb
            throw r1     // Catch: java.lang.Throwable -> Leb
        Leb:
            r5 = move-exception
            java.lang.ref.Reference.reachabilityFence(r6)
            java.lang.ref.Reference.reachabilityFence(r0)
            throw r5
        Lf3:
            r5 = 0
            return r5
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = r0.internal
            return r0
    }

    public int hashCode() {
            r1 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1 = r1.internal
            int r1 = r0.hash(r1)
            return r1
    }

    public final java.lang.String toJson(java.util.EnumSet<com.apple.mediaservices.amskit.datastorage.EncodeOptions> r2) {
            r1 = this;
            java.lang.String r0 = "option"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1 = r1.internal
            byte r2 = com.apple.mediaservices.amskit.datastorage.EncodeOptionsKt.toByte(r2)
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.encode(r1, r2)
            java.lang.String r1 = r1.intoString()
            return r1
    }

    public java.lang.String toString() {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = r0.internal
            java.lang.String r0 = r0.toString()
            return r0
    }
}
