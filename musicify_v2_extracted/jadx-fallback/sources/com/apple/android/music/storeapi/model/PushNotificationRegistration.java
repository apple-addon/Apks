package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/storeapi/model/PushNotificationRegistration;", "", "status", "", "<init>", "(J)V", "getStatus", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PushNotificationRegistration {
    public static final com.apple.android.music.storeapi.model.PushNotificationRegistration.Companion Companion = null;
    private final long status;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/PushNotificationRegistration$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/PushNotificationRegistration;", "toPushNotificationRegistration", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/PushNotificationRegistration;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.PushNotificationRegistration toPushNotificationRegistration(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r2.f76211b
                java.util.Map r1 = Pb.e.d(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                com.google.gson.JsonElement r1 = r2.toJsonTree(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                java.lang.Class<com.apple.android.music.storeapi.model.PushNotificationRegistration> r0 = com.apple.android.music.storeapi.model.PushNotificationRegistration.class
                java.lang.Object r1 = r2.fromJson(r1, r0)
                java.lang.String r2 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.storeapi.model.PushNotificationRegistration r1 = (com.apple.android.music.storeapi.model.PushNotificationRegistration) r1
                return r1
        }
    }

    static {
            com.apple.android.music.storeapi.model.PushNotificationRegistration$Companion r0 = new com.apple.android.music.storeapi.model.PushNotificationRegistration$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.PushNotificationRegistration.Companion = r0
            return
    }

    public PushNotificationRegistration(long r1) {
            r0 = this;
            r0.<init>()
            r0.status = r1
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.PushNotificationRegistration copy$default(com.apple.android.music.storeapi.model.PushNotificationRegistration r0, long r1, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L6
            long r1 = r0.status
        L6:
            com.apple.android.music.storeapi.model.PushNotificationRegistration r0 = r0.copy(r1)
            return r0
    }

    public final long component1() {
            r2 = this;
            long r0 = r2.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.PushNotificationRegistration copy(long r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.PushNotificationRegistration r0 = new com.apple.android.music.storeapi.model.PushNotificationRegistration
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.android.music.storeapi.model.PushNotificationRegistration
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.PushNotificationRegistration r6 = (com.apple.android.music.storeapi.model.PushNotificationRegistration) r6
            long r3 = r5.status
            long r5 = r6.status
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L15
            return r2
        L15:
            return r0
    }

    public final long getStatus() {
            r2 = this;
            long r0 = r2.status
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.status
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            long r0 = r3.status
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r2 = "PushNotificationRegistration(status="
            r3.<init>(r2)
            r3.append(r0)
            java.lang.String r0 = ")"
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
    }
}
