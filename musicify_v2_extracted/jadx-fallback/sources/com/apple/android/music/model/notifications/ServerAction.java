package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 #2\u00020\u0001:\u0003$%#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BO\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001aJ\u0019\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010!R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010 R\"\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"¨\u0006&"}, d2 = {"Lcom/apple/android/music/model/notifications/ServerAction;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "url", "Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "method", "body", "", "headers", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;Ljava/lang/String;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/ServerAction;Lek/b;Ldk/e;)V", "write$Self", "getUrl", "()Ljava/lang/String;", "getMethod", "()Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "getBody", "getHeaders", "()Ljava/util/Map;", "Ljava/lang/String;", "Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "Ljava/util/Map;", "Companion", "ServerActionMethod", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ServerAction implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.model.notifications.ServerAction.Companion Companion = null;
    private java.lang.String body;
    private java.util.Map<java.lang.String, java.lang.String> headers;
    private com.apple.android.music.model.notifications.ServerAction.ServerActionMethod method;
    private java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/ServerAction$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/ServerAction;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.notifications.ServerAction> serializer() {
                r0 = this;
                com.apple.android.music.model.notifications.ServerAction$$serializer r0 = com.apple.android.music.model.notifications.ServerAction$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "", "<init>", "(Ljava/lang/String;I)V", "GET", "POST", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ServerActionMethod extends java.lang.Enum<com.apple.android.music.model.notifications.ServerAction.ServerActionMethod> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.model.notifications.ServerAction.ServerActionMethod[] $VALUES = null;
        public static final com.apple.android.music.model.notifications.ServerAction.ServerActionMethod GET = null;
        public static final com.apple.android.music.model.notifications.ServerAction.ServerActionMethod POST = null;

        private static final /* synthetic */ com.apple.android.music.model.notifications.ServerAction.ServerActionMethod[] $values() {
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r0 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.GET
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r1 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.POST
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod[] r0 = new com.apple.android.music.model.notifications.ServerAction.ServerActionMethod[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r0 = new com.apple.android.music.model.notifications.ServerAction$ServerActionMethod
                java.lang.String r1 = "GET"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.GET = r0
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r0 = new com.apple.android.music.model.notifications.ServerAction$ServerActionMethod
                java.lang.String r1 = "POST"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.POST = r0
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod[] r0 = $values()
                com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.$ENTRIES = r0
                return
        }

        private ServerActionMethod(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.model.notifications.ServerAction.ServerActionMethod> getEntries() {
                hi.a r0 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.$ENTRIES
                return r0
        }

        public static com.apple.android.music.model.notifications.ServerAction.ServerActionMethod valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.notifications.ServerAction$ServerActionMethod> r0 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r1 = (com.apple.android.music.model.notifications.ServerAction.ServerActionMethod) r1
                return r1
        }

        public static com.apple.android.music.model.notifications.ServerAction.ServerActionMethod[] values() {
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod[] r0 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod[] r0 = (com.apple.android.music.model.notifications.ServerAction.ServerActionMethod[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.model.notifications.ServerAction$Companion r0 = new com.apple.android.music.model.notifications.ServerAction$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.notifications.ServerAction.Companion = r0
            java.lang.String r0 = "com.apple.android.music.model.notifications.ServerAction.ServerActionMethod"
            com.apple.android.music.model.notifications.ServerAction$ServerActionMethod[] r2 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.values()
            fk.y r0 = L0.a.k(r0, r2)
            fk.L r2 = new fk.L
            fk.o0 r3 = fk.o0.f58340a
            r2.<init>(r3, r3)
            r3 = 4
            bk.c[] r3 = new p044bk.c[r3]
            r4 = 0
            r3[r4] = r1
            r4 = 1
            r3[r4] = r0
            r0 = 2
            r3[r0] = r1
            r0 = 3
            r3[r0] = r2
            com.apple.android.music.model.notifications.ServerAction.$childSerializers = r3
            return
    }

    public ServerAction() {
            r2 = this;
            r2.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            java.lang.String r1 = "emptyMap(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.headers = r0
            return
    }

    public /* synthetic */ ServerAction(int r2, java.lang.String r3, com.apple.android.music.model.notifications.ServerAction.ServerActionMethod r4, java.lang.String r5, java.util.Map r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.url = r0
            goto Ld
        Lb:
            r1.url = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.method = r0
            goto L16
        L14:
            r1.method = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.body = r0
            goto L1f
        L1d:
            r1.body = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L2d
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            java.lang.String r3 = "emptyMap(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r1.headers = r2
            return
        L2d:
            r1.headers = r6
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.notifications.ServerAction.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.notifications.ServerAction r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.notifications.ServerAction.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.url
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.url
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r1 = r4.method
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r2 = r0[r1]
            com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r3 = r4.method
            r5.Z(r6, r1, r2, r3)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            java.lang.String r1 = r4.body
            if (r1 == 0) goto L3b
        L33:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.body
            r3 = 2
            r5.Z(r6, r3, r1, r2)
        L3b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L42
            goto L51
        L42:
            java.util.Map<java.lang.String, java.lang.String> r1 = r4.headers
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            java.lang.String r3 = "emptyMap(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L59
        L51:
            r1 = 3
            r0 = r0[r1]
            java.util.Map<java.lang.String, java.lang.String> r4 = r4.headers
            r5.v(r6, r1, r0, r4)
        L59:
            return
    }

    public final java.lang.String getBody() {
            r0 = this;
            java.lang.String r0 = r0.body
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> getHeaders() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.headers
            return r0
    }

    public final com.apple.android.music.model.notifications.ServerAction.ServerActionMethod getMethod() {
            r0 = this;
            com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r0 = r0.method
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }
}
