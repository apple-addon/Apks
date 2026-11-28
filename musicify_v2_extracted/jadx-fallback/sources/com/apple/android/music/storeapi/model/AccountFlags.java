package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001d\b\u0016\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J\u0016\u0010\b\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\fJ\u0016\u0010\b\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\rJ\u0016\u0010\b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0004R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/storeapi/model/AccountFlags;", "", "flagsContainer", "", "", "<init>", "(Ljava/util/Map;)V", "flags", "getFlag", "name", "defaultValue", "", "", "", "", "hasFlag", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountFlags {
    public static final com.apple.android.music.storeapi.model.AccountFlags.Companion Companion = null;
    public static final java.lang.String FlagAutoPlay = "autoPlay";
    private java.util.Map<java.lang.String, ? extends java.lang.Object> flags;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/storeapi/model/AccountFlags$Companion;", "", "<init>", "()V", "FlagAutoPlay", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    static {
            com.apple.android.music.storeapi.model.AccountFlags$Companion r0 = new com.apple.android.music.storeapi.model.AccountFlags$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.AccountFlags.Companion = r0
            return
    }

    public AccountFlags(java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "flagsContainer"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.flags = r2
            return
    }

    public final double getFlag(java.lang.String r2, double r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r1.flags
            r0 = 0
            if (r1 == 0) goto L23
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L14
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
        L14:
            boolean r2 = r1 instanceof java.lang.Double
            if (r2 == 0) goto L1b
            r0 = r1
            java.lang.Double r0 = (java.lang.Double) r0
        L1b:
            if (r0 == 0) goto L22
            double r1 = r0.doubleValue()
            return r1
        L22:
            return r3
        L23:
            java.lang.String r1 = "flags"
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    public final int getFlag(java.lang.String r2, int r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r1.flags
            r0 = 0
            if (r1 == 0) goto L23
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
        L14:
            boolean r2 = r1 instanceof java.lang.Integer
            if (r2 == 0) goto L1b
            r0 = r1
            java.lang.Integer r0 = (java.lang.Integer) r0
        L1b:
            if (r0 == 0) goto L22
            int r1 = r0.intValue()
            return r1
        L22:
            return r3
        L23:
            java.lang.String r1 = "flags"
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    public final long getFlag(java.lang.String r2, long r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r1.flags
            r0 = 0
            if (r1 == 0) goto L23
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L14
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
        L14:
            boolean r2 = r1 instanceof java.lang.Long
            if (r2 == 0) goto L1b
            r0 = r1
            java.lang.Long r0 = (java.lang.Long) r0
        L1b:
            if (r0 == 0) goto L22
            long r1 = r0.longValue()
            return r1
        L22:
            return r3
        L23:
            java.lang.String r1 = "flags"
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    public final java.lang.String getFlag(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r1.flags
            r0 = 0
            if (r1 == 0) goto L21
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L16
            r1 = r3
        L16:
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L1d
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
        L1d:
            if (r0 != 0) goto L20
            return r3
        L20:
            return r0
        L21:
            java.lang.String r1 = "flags"
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    public final boolean getFlag(java.lang.String r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r1.flags
            r0 = 0
            if (r1 == 0) goto L23
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L14
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
        L14:
            boolean r2 = r1 instanceof java.lang.Boolean
            if (r2 == 0) goto L1b
            r0 = r1
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L1b:
            if (r0 == 0) goto L22
            boolean r1 = r0.booleanValue()
            return r1
        L22:
            return r3
        L23:
            java.lang.String r1 = "flags"
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    public final boolean hasFlag(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r1.flags
            if (r1 == 0) goto Le
            boolean r1 = r1.containsKey(r2)
            return r1
        Le:
            java.lang.String r1 = "flags"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }
}
