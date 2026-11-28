package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b$\b\u0017\u0018\u0000 A2\u00020\u0001:\u0004BCDAB\u0099\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017B\u0097\u0001\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b/\u0010.R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b0\u0010.R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00101\u0012\u0004\b4\u00105\u001a\u0004\b2\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u00107\u001a\u0004\b8\u00109R%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b=\u0010.R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010>\u001a\u0004\b?\u0010@¨\u0006E"}, d2 = {"Lcom/apple/android/music/model/notifications/Payload;", "", "", "version", "Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "category", "", "title", "text", "artworkUrl", "Lgk/l;", "notificationMetrics", "", "isExplicit", "", "Lcom/apple/android/music/model/notifications/Button;", "buttons", "Ljava/util/HashMap;", "additionalProperties", "notAfter", "Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "payloadType", "<init>", "(ILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/model/notifications/Payload;Lek/b;Ldk/e;)V", "getCategory", "()Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "getIsExplicit", "()Z", "I", "getVersion", "()I", "Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getText", "getArtworkUrl", "Lgk/l;", "getNotificationMetrics", "()Lgk/l;", "getNotificationMetrics$annotations", "()V", "Z", "Ljava/util/List;", "getButtons", "()Ljava/util/List;", "Ljava/util/HashMap;", "getAdditionalProperties", "()Ljava/util/HashMap;", "getNotAfter", "Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "getPayloadType", "()Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "Companion", "NotificationType", "PayloadType", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class Payload {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.model.notifications.Payload.Companion Companion = null;
    private final java.util.HashMap<java.lang.String, java.lang.String> additionalProperties;
    private final java.lang.String artworkUrl;
    private final java.util.List<com.apple.android.music.model.notifications.Button> buttons;
    private final com.apple.android.music.model.notifications.Payload.NotificationType category;
    private final boolean isExplicit;
    private final java.lang.String notAfter;
    private final gk.l notificationMetrics;
    private final com.apple.android.music.model.notifications.Payload.PayloadType payloadType;
    private final java.lang.String text;
    private final java.lang.String title;
    private final int version;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Payload$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Payload;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.notifications.Payload> serializer() {
                r0 = this;
                com.apple.android.music.model.notifications.Payload$$serializer r0 = com.apple.android.music.model.notifications.Payload$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "SOCIAL", "CONTENT", "OTHER", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final enum NotificationType extends java.lang.Enum<com.apple.android.music.model.notifications.Payload.NotificationType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.model.notifications.Payload.NotificationType[] $VALUES = null;
        private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
        public static final com.apple.android.music.model.notifications.Payload.NotificationType CONTENT = null;
        public static final com.apple.android.music.model.notifications.Payload.NotificationType.Companion Companion = null;
        public static final com.apple.android.music.model.notifications.Payload.NotificationType OTHER = null;
        public static final com.apple.android.music.model.notifications.Payload.NotificationType SOCIAL = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Payload$NotificationType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            private final /* synthetic */ p044bk.c get$cachedSerializer() {
                    r0 = this;
                    ai.k r0 = com.apple.android.music.model.notifications.Payload.NotificationType.access$get$cachedSerializer$delegate$cp()
                    java.lang.Object r0 = r0.getValue()
                    bk.c r0 = (p044bk.c) r0
                    return r0
            }

            public final p044bk.c<com.apple.android.music.model.notifications.Payload.NotificationType> serializer() {
                    r0 = this;
                    bk.c r0 = r0.get$cachedSerializer()
                    return r0
            }
        }

        private static final /* synthetic */ com.apple.android.music.model.notifications.Payload.NotificationType[] $values() {
                com.apple.android.music.model.notifications.Payload$NotificationType r0 = com.apple.android.music.model.notifications.Payload.NotificationType.SOCIAL
                com.apple.android.music.model.notifications.Payload$NotificationType r1 = com.apple.android.music.model.notifications.Payload.NotificationType.CONTENT
                com.apple.android.music.model.notifications.Payload$NotificationType r2 = com.apple.android.music.model.notifications.Payload.NotificationType.OTHER
                com.apple.android.music.model.notifications.Payload$NotificationType[] r0 = new com.apple.android.music.model.notifications.Payload.NotificationType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.model.notifications.Payload$NotificationType r0 = new com.apple.android.music.model.notifications.Payload$NotificationType
                java.lang.String r1 = "SOCIAL"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.Payload.NotificationType.SOCIAL = r0
                com.apple.android.music.model.notifications.Payload$NotificationType r0 = new com.apple.android.music.model.notifications.Payload$NotificationType
                java.lang.String r1 = "CONTENT"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.Payload.NotificationType.CONTENT = r0
                com.apple.android.music.model.notifications.Payload$NotificationType r0 = new com.apple.android.music.model.notifications.Payload$NotificationType
                java.lang.String r1 = "OTHER"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.Payload.NotificationType.OTHER = r0
                com.apple.android.music.model.notifications.Payload$NotificationType[] r0 = $values()
                com.apple.android.music.model.notifications.Payload.NotificationType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.model.notifications.Payload.NotificationType.$ENTRIES = r0
                com.apple.android.music.model.notifications.Payload$NotificationType$Companion r0 = new com.apple.android.music.model.notifications.Payload$NotificationType$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.model.notifications.Payload.NotificationType.Companion = r0
                ai.m r0 = p020ai.m.PUBLICATION
                N0.i r1 = new N0.i
                r2 = 2
                r1.<init>(r2)
                ai.k r0 = p020ai.l.a(r0, r1)
                com.apple.android.music.model.notifications.Payload.NotificationType.$cachedSerializer$delegate = r0
                return
        }

        private NotificationType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        private static final /* synthetic */ p044bk.c _init_$_anonymous_() {
                com.apple.android.music.model.notifications.Payload$NotificationType[] r0 = values()
                java.lang.String r1 = "social"
                java.lang.String r2 = "content"
                r3 = 0
                java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3}
                java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[][]{r3, r3, r3}
                java.lang.String r3 = "com.apple.android.music.model.notifications.Payload.NotificationType"
                fk.y r0 = L0.a.j(r3, r0, r1, r2)
                return r0
        }

        public static /* synthetic */ p044bk.c a() {
                bk.c r0 = _init_$_anonymous_()
                return r0
        }

        public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
                ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.model.notifications.Payload.NotificationType.$cachedSerializer$delegate
                return r0
        }

        public static p169hi.a<com.apple.android.music.model.notifications.Payload.NotificationType> getEntries() {
                hi.a r0 = com.apple.android.music.model.notifications.Payload.NotificationType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.model.notifications.Payload.NotificationType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.notifications.Payload$NotificationType> r0 = com.apple.android.music.model.notifications.Payload.NotificationType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.notifications.Payload$NotificationType r1 = (com.apple.android.music.model.notifications.Payload.NotificationType) r1
                return r1
        }

        public static com.apple.android.music.model.notifications.Payload.NotificationType[] values() {
                com.apple.android.music.model.notifications.Payload$NotificationType[] r0 = com.apple.android.music.model.notifications.Payload.NotificationType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.notifications.Payload$NotificationType[] r0 = (com.apple.android.music.model.notifications.Payload.NotificationType[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "", "<init>", "(Ljava/lang/String;I)V", "ProfileStatusChange", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final enum PayloadType extends java.lang.Enum<com.apple.android.music.model.notifications.Payload.PayloadType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.model.notifications.Payload.PayloadType[] $VALUES = null;
        private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
        public static final com.apple.android.music.model.notifications.Payload.PayloadType.Companion Companion = null;
        public static final com.apple.android.music.model.notifications.Payload.PayloadType ProfileStatusChange = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Payload$PayloadType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            private final /* synthetic */ p044bk.c get$cachedSerializer() {
                    r0 = this;
                    ai.k r0 = com.apple.android.music.model.notifications.Payload.PayloadType.access$get$cachedSerializer$delegate$cp()
                    java.lang.Object r0 = r0.getValue()
                    bk.c r0 = (p044bk.c) r0
                    return r0
            }

            public final p044bk.c<com.apple.android.music.model.notifications.Payload.PayloadType> serializer() {
                    r0 = this;
                    bk.c r0 = r0.get$cachedSerializer()
                    return r0
            }
        }

        private static final /* synthetic */ com.apple.android.music.model.notifications.Payload.PayloadType[] $values() {
                com.apple.android.music.model.notifications.Payload$PayloadType r0 = com.apple.android.music.model.notifications.Payload.PayloadType.ProfileStatusChange
                com.apple.android.music.model.notifications.Payload$PayloadType[] r0 = new com.apple.android.music.model.notifications.Payload.PayloadType[]{r0}
                return r0
        }

        static {
                com.apple.android.music.model.notifications.Payload$PayloadType r0 = new com.apple.android.music.model.notifications.Payload$PayloadType
                java.lang.String r1 = "ProfileStatusChange"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.Payload.PayloadType.ProfileStatusChange = r0
                com.apple.android.music.model.notifications.Payload$PayloadType[] r0 = $values()
                com.apple.android.music.model.notifications.Payload.PayloadType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.model.notifications.Payload.PayloadType.$ENTRIES = r0
                com.apple.android.music.model.notifications.Payload$PayloadType$Companion r0 = new com.apple.android.music.model.notifications.Payload$PayloadType$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.model.notifications.Payload.PayloadType.Companion = r0
                ai.m r0 = p020ai.m.PUBLICATION
                N0.l r1 = new N0.l
                r2 = 2
                r1.<init>(r2)
                ai.k r0 = p020ai.l.a(r0, r1)
                com.apple.android.music.model.notifications.Payload.PayloadType.$cachedSerializer$delegate = r0
                return
        }

        private PayloadType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        private static final /* synthetic */ p044bk.c _init_$_anonymous_() {
                com.apple.android.music.model.notifications.Payload$PayloadType[] r0 = values()
                java.lang.String r1 = "mercury:social:profile-status-change"
                java.lang.String[] r1 = new java.lang.String[]{r1}
                r2 = 0
                java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[][]{r2}
                java.lang.String r3 = "com.apple.android.music.model.notifications.Payload.PayloadType"
                fk.y r0 = L0.a.j(r3, r0, r1, r2)
                return r0
        }

        public static /* synthetic */ p044bk.c a() {
                bk.c r0 = _init_$_anonymous_()
                return r0
        }

        public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
                ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.model.notifications.Payload.PayloadType.$cachedSerializer$delegate
                return r0
        }

        public static p169hi.a<com.apple.android.music.model.notifications.Payload.PayloadType> getEntries() {
                hi.a r0 = com.apple.android.music.model.notifications.Payload.PayloadType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.model.notifications.Payload.PayloadType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.notifications.Payload$PayloadType> r0 = com.apple.android.music.model.notifications.Payload.PayloadType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.notifications.Payload$PayloadType r1 = (com.apple.android.music.model.notifications.Payload.PayloadType) r1
                return r1
        }

        public static com.apple.android.music.model.notifications.Payload.PayloadType[] values() {
                com.apple.android.music.model.notifications.Payload$PayloadType[] r0 = com.apple.android.music.model.notifications.Payload.PayloadType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.notifications.Payload$PayloadType[] r0 = (com.apple.android.music.model.notifications.Payload.PayloadType[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.model.notifications.Payload$Companion r0 = new com.apple.android.music.model.notifications.Payload$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.notifications.Payload.Companion = r0
            com.apple.android.music.model.notifications.Payload$NotificationType$Companion r0 = com.apple.android.music.model.notifications.Payload.NotificationType.Companion
            bk.c r0 = r0.serializer()
            fk.e r2 = new fk.e
            com.apple.android.music.model.notifications.Button$$serializer r3 = com.apple.android.music.model.notifications.Button$$serializer.INSTANCE
            r2.<init>(r3)
            fk.E r3 = new fk.E
            fk.o0 r4 = fk.o0.f58340a
            r3.<init>(r4, r4)
            com.apple.android.music.model.notifications.Payload$PayloadType$Companion r4 = com.apple.android.music.model.notifications.Payload.PayloadType.Companion
            bk.c r4 = r4.serializer()
            r5 = 11
            bk.c[] r5 = new p044bk.c[r5]
            r6 = 0
            r5[r6] = r1
            r6 = 1
            r5[r6] = r0
            r0 = 2
            r5[r0] = r1
            r0 = 3
            r5[r0] = r1
            r0 = 4
            r5[r0] = r1
            r0 = 5
            r5[r0] = r1
            r0 = 6
            r5[r0] = r1
            r0 = 7
            r5[r0] = r2
            r0 = 8
            r5[r0] = r3
            r0 = 9
            r5[r0] = r1
            r0 = 10
            r5[r0] = r4
            com.apple.android.music.model.notifications.Payload.$childSerializers = r5
            return
    }

    public Payload() {
            r14 = this;
            r12 = 2047(0x7ff, float:2.868E-42)
            r13 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public /* synthetic */ Payload(int r2, int r3, com.apple.android.music.model.notifications.Payload.NotificationType r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, gk.l r8, boolean r9, java.util.List r10, java.util.HashMap r11, java.lang.String r12, com.apple.android.music.model.notifications.Payload.PayloadType r13, fk.k0 r14) {
            r1 = this;
            r1.<init>()
            r14 = r2 & 1
            r0 = 0
            if (r14 != 0) goto Lb
            r1.version = r0
            goto Ld
        Lb:
            r1.version = r3
        Ld:
            r3 = r2 & 2
            r14 = 0
            if (r3 != 0) goto L15
            r1.category = r14
            goto L17
        L15:
            r1.category = r4
        L17:
            r3 = r2 & 4
            if (r3 != 0) goto L1e
            r1.title = r14
            goto L20
        L1e:
            r1.title = r5
        L20:
            r3 = r2 & 8
            if (r3 != 0) goto L27
            r1.text = r14
            goto L29
        L27:
            r1.text = r6
        L29:
            r3 = r2 & 16
            if (r3 != 0) goto L30
            r1.artworkUrl = r14
            goto L32
        L30:
            r1.artworkUrl = r7
        L32:
            r3 = r2 & 32
            if (r3 != 0) goto L39
            r1.notificationMetrics = r14
            goto L3b
        L39:
            r1.notificationMetrics = r8
        L3b:
            r3 = r2 & 64
            if (r3 != 0) goto L42
            r1.isExplicit = r0
            goto L44
        L42:
            r1.isExplicit = r9
        L44:
            r3 = r2 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L4b
            r1.buttons = r14
            goto L4d
        L4b:
            r1.buttons = r10
        L4d:
            r3 = r2 & 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L54
            r1.additionalProperties = r14
            goto L56
        L54:
            r1.additionalProperties = r11
        L56:
            r3 = r2 & 512(0x200, float:7.17E-43)
            if (r3 != 0) goto L5d
            r1.notAfter = r14
            goto L5f
        L5d:
            r1.notAfter = r12
        L5f:
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L66
            r1.payloadType = r14
            return
        L66:
            r1.payloadType = r13
            return
    }

    public Payload(int r1, com.apple.android.music.model.notifications.Payload.NotificationType r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, gk.l r6, boolean r7, java.util.List<com.apple.android.music.model.notifications.Button> r8, java.util.HashMap<java.lang.String, java.lang.String> r9, java.lang.String r10, com.apple.android.music.model.notifications.Payload.PayloadType r11) {
            r0 = this;
            r0.<init>()
            r0.version = r1
            r0.category = r2
            r0.title = r3
            r0.text = r4
            r0.artworkUrl = r5
            r0.notificationMetrics = r6
            r0.isExplicit = r7
            r0.buttons = r8
            r0.additionalProperties = r9
            r0.notAfter = r10
            r0.payloadType = r11
            return
    }

    public /* synthetic */ Payload(int r3, com.apple.android.music.model.notifications.Payload.NotificationType r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, gk.l r8, boolean r9, java.util.List r10, java.util.HashMap r11, java.lang.String r12, com.apple.android.music.model.notifications.Payload.PayloadType r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r2 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L6
            r3 = r0
        L6:
            r15 = r14 & 2
            r1 = 0
            if (r15 == 0) goto Lc
            r4 = r1
        Lc:
            r15 = r14 & 4
            if (r15 == 0) goto L11
            r5 = r1
        L11:
            r15 = r14 & 8
            if (r15 == 0) goto L16
            r6 = r1
        L16:
            r15 = r14 & 16
            if (r15 == 0) goto L1b
            r7 = r1
        L1b:
            r15 = r14 & 32
            if (r15 == 0) goto L20
            r8 = r1
        L20:
            r15 = r14 & 64
            if (r15 == 0) goto L25
            r9 = r0
        L25:
            r15 = r14 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L2a
            r10 = r1
        L2a:
            r15 = r14 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L2f
            r11 = r1
        L2f:
            r15 = r14 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L34
            r12 = r1
        L34:
            r14 = r14 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L39
            r13 = r1
        L39:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.notifications.Payload.$childSerializers
            return r0
    }

    public static /* synthetic */ void getNotificationMetrics$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.model.notifications.Payload r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.notifications.Payload.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            int r1 = r4.version
            if (r1 == 0) goto L13
        Ld:
            int r1 = r4.version
            r2 = 0
            r5.Y(r2, r1, r6)
        L13:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1a
            goto L1e
        L1a:
            com.apple.android.music.model.notifications.Payload$NotificationType r1 = r4.category
            if (r1 == 0) goto L26
        L1e:
            r1 = 1
            r2 = r0[r1]
            com.apple.android.music.model.notifications.Payload$NotificationType r3 = r4.category
            r5.Z(r6, r1, r2, r3)
        L26:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r1 = r4.title
            if (r1 == 0) goto L39
        L31:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.title
            r3 = 2
            r5.Z(r6, r3, r1, r2)
        L39:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L40
            goto L44
        L40:
            java.lang.String r1 = r4.text
            if (r1 == 0) goto L4c
        L44:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.text
            r3 = 3
            r5.Z(r6, r3, r1, r2)
        L4c:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L53
            goto L57
        L53:
            java.lang.String r1 = r4.artworkUrl
            if (r1 == 0) goto L5f
        L57:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.artworkUrl
            r3 = 4
            r5.Z(r6, r3, r1, r2)
        L5f:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L66
            goto L6a
        L66:
            gk.l r1 = r4.notificationMetrics
            if (r1 == 0) goto L72
        L6a:
            gk.n r1 = gk.n.f58932a
            gk.l r2 = r4.notificationMetrics
            r3 = 5
            r5.Z(r6, r3, r1, r2)
        L72:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L79
            goto L7d
        L79:
            boolean r1 = r4.isExplicit
            if (r1 == 0) goto L83
        L7d:
            boolean r1 = r4.isExplicit
            r2 = 6
            r5.y(r6, r2, r1)
        L83:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L8a
            goto L8e
        L8a:
            java.util.List<com.apple.android.music.model.notifications.Button> r1 = r4.buttons
            if (r1 == 0) goto L96
        L8e:
            r1 = 7
            r2 = r0[r1]
            java.util.List<com.apple.android.music.model.notifications.Button> r3 = r4.buttons
            r5.Z(r6, r1, r2, r3)
        L96:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9d
            goto La1
        L9d:
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r4.additionalProperties
            if (r1 == 0) goto Laa
        La1:
            r1 = 8
            r2 = r0[r1]
            java.util.HashMap<java.lang.String, java.lang.String> r3 = r4.additionalProperties
            r5.Z(r6, r1, r2, r3)
        Laa:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lb1
            goto Lb5
        Lb1:
            java.lang.String r1 = r4.notAfter
            if (r1 == 0) goto Lbe
        Lb5:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.notAfter
            r3 = 9
            r5.Z(r6, r3, r1, r2)
        Lbe:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lc5
            goto Lc9
        Lc5:
            com.apple.android.music.model.notifications.Payload$PayloadType r1 = r4.payloadType
            if (r1 == 0) goto Ld2
        Lc9:
            r1 = 10
            r0 = r0[r1]
            com.apple.android.music.model.notifications.Payload$PayloadType r4 = r4.payloadType
            r5.Z(r6, r1, r0, r4)
        Ld2:
            return
    }

    public final java.util.HashMap<java.lang.String, java.lang.String> getAdditionalProperties() {
            r0 = this;
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.additionalProperties
            return r0
    }

    public final java.lang.String getArtworkUrl() {
            r0 = this;
            java.lang.String r0 = r0.artworkUrl
            return r0
    }

    public final java.util.List<com.apple.android.music.model.notifications.Button> getButtons() {
            r0 = this;
            java.util.List<com.apple.android.music.model.notifications.Button> r0 = r0.buttons
            return r0
    }

    public final com.apple.android.music.model.notifications.Payload.NotificationType getCategory() {
            r0 = this;
            com.apple.android.music.model.notifications.Payload$NotificationType r0 = r0.category
            if (r0 != 0) goto L6
            com.apple.android.music.model.notifications.Payload$NotificationType r0 = com.apple.android.music.model.notifications.Payload.NotificationType.OTHER
        L6:
            return r0
    }

    public final boolean getIsExplicit() {
            r0 = this;
            boolean r0 = r0.isExplicit
            return r0
    }

    public final java.lang.String getNotAfter() {
            r0 = this;
            java.lang.String r0 = r0.notAfter
            return r0
    }

    public final gk.l getNotificationMetrics() {
            r0 = this;
            gk.l r0 = r0.notificationMetrics
            return r0
    }

    public final com.apple.android.music.model.notifications.Payload.PayloadType getPayloadType() {
            r0 = this;
            com.apple.android.music.model.notifications.Payload$PayloadType r0 = r0.payloadType
            return r0
    }

    public final java.lang.String getText() {
            r0 = this;
            java.lang.String r0 = r0.text
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final int getVersion() {
            r0 = this;
            int r0 = r0.version
            return r0
    }
}
