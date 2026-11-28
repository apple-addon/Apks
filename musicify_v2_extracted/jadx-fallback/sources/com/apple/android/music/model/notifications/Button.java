package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b+\b\u0007\u0018\u0000 G2\u00020\u0001:\u0003HGIB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0014\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u007f\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0002\u0010\u0019J'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b*\u0010&J\u000f\u0010+\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b+\u0010&J\u000f\u0010,\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b,\u0010&J\u000f\u0010-\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b-\u0010&J\u000f\u0010.\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u00104R\u001e\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\n\u00105\u0012\u0004\b6\u0010\u0003R\u001e\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\f\u00107\u0012\u0004\b8\u0010\u0003R*\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u00109\u0012\u0004\b>\u0010\u0003\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u00107\u0012\u0004\b?\u0010\u0003R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010@\u0012\u0004\bA\u0010\u0003R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0012\u00107\u0012\u0004\bB\u0010\u0003R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0013\u00107\u0012\u0004\bC\u0010\u0003R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0014\u00107\u0012\u0004\bD\u0010\u0003R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0015\u00107\u0012\u0004\bE\u0010\u0003R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0016\u00107\u0012\u0004\bF\u0010\u0003¨\u0006J"}, d2 = {"Lcom/apple/android/music/model/notifications/Button;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "seen0", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "type", "", "clientActionDeepLink", "Lgk/l;", "metrics", "title", "Lcom/apple/android/music/model/notifications/ServerAction;", "serverAction", "actionType", "targetType", "eventType", "eventVersion", "targetId", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;Ljava/lang/String;Lgk/l;Ljava/lang/String;Lcom/apple/android/music/model/notifications/ServerAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/Button;Lek/b;Ldk/e;)V", "write$Self", "getType", "()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "getClientActionDeepLink", "()Ljava/lang/String;", "getTitle", "getServerAction", "()Lcom/apple/android/music/model/notifications/ServerAction;", "getActionType", "getTargetType", "getEventType", "getEventVersion", "getTargetId", "describeContents", "()I", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "getType$annotations", "Ljava/lang/String;", "getClientActionDeepLink$annotations", "Lgk/l;", "getMetrics", "()Lgk/l;", "setMetrics", "(Lgk/l;)V", "getMetrics$annotations", "getTitle$annotations", "Lcom/apple/android/music/model/notifications/ServerAction;", "getServerAction$annotations", "getActionType$annotations", "getTargetType$annotations", "getEventType$annotations", "getEventVersion$annotations", "getTargetId$annotations", "CREATOR", "NotificationClicksTypes", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Button implements android.os.Parcelable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.model.notifications.Button.CREATOR CREATOR = null;
    private java.lang.String actionType;
    private java.lang.String clientActionDeepLink;
    private java.lang.String eventType;
    private java.lang.String eventVersion;
    private gk.l metrics;
    private com.apple.android.music.model.notifications.ServerAction serverAction;
    private java.lang.String targetId;
    private java.lang.String targetType;
    private java.lang.String title;
    private com.apple.android.music.model.notifications.Button.NotificationClicksTypes type;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/model/notifications/Button$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/model/notifications/Button;", "<init>", "()V", "Landroid/os/Parcel;", "source", "createFromParcel", "(Landroid/os/Parcel;)Lcom/apple/android/music/model/notifications/Button;", "", "size", "", "newArray", "(I)[Lcom/apple/android/music/model/notifications/Button;", "Lbk/c;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @fk.V
    public static final class CREATOR implements android.os.Parcelable.Creator<com.apple.android.music.model.notifications.Button> {
        private CREATOR() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ CREATOR(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.apple.android.music.model.notifications.Button createFromParcel(android.os.Parcel r1) {
                r0 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.model.notifications.Button r0 = new com.apple.android.music.model.notifications.Button
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.model.notifications.Button createFromParcel(android.os.Parcel r1) {
                r0 = this;
                com.apple.android.music.model.notifications.Button r0 = r0.createFromParcel(r1)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.apple.android.music.model.notifications.Button[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.model.notifications.Button[] r0 = new com.apple.android.music.model.notifications.Button[r1]
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.model.notifications.Button[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.model.notifications.Button[] r0 = r0.newArray(r1)
                return r0
        }

        public final p044bk.c<com.apple.android.music.model.notifications.Button> serializer() {
                r0 = this;
                com.apple.android.music.model.notifications.Button$$serializer r0 = com.apple.android.music.model.notifications.Button$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "", "<init>", "(Ljava/lang/String;I)V", "TAP", "BUTTON", "OTHER", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final enum NotificationClicksTypes extends java.lang.Enum<com.apple.android.music.model.notifications.Button.NotificationClicksTypes> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.model.notifications.Button.NotificationClicksTypes[] $VALUES = null;
        private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
        public static final com.apple.android.music.model.notifications.Button.NotificationClicksTypes BUTTON = null;
        public static final com.apple.android.music.model.notifications.Button.NotificationClicksTypes.Companion Companion = null;
        public static final com.apple.android.music.model.notifications.Button.NotificationClicksTypes OTHER = null;
        public static final com.apple.android.music.model.notifications.Button.NotificationClicksTypes TAP = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
                    ai.k r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.access$get$cachedSerializer$delegate$cp()
                    java.lang.Object r0 = r0.getValue()
                    bk.c r0 = (p044bk.c) r0
                    return r0
            }

            public final p044bk.c<com.apple.android.music.model.notifications.Button.NotificationClicksTypes> serializer() {
                    r0 = this;
                    bk.c r0 = r0.get$cachedSerializer()
                    return r0
            }
        }

        private static final /* synthetic */ com.apple.android.music.model.notifications.Button.NotificationClicksTypes[] $values() {
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.TAP
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r1 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.BUTTON
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r2 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.OTHER
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes[] r0 = new com.apple.android.music.model.notifications.Button.NotificationClicksTypes[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r0 = new com.apple.android.music.model.notifications.Button$NotificationClicksTypes
                java.lang.String r1 = "TAP"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.Button.NotificationClicksTypes.TAP = r0
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r0 = new com.apple.android.music.model.notifications.Button$NotificationClicksTypes
                java.lang.String r1 = "BUTTON"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.Button.NotificationClicksTypes.BUTTON = r0
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r0 = new com.apple.android.music.model.notifications.Button$NotificationClicksTypes
                java.lang.String r1 = "OTHER"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.model.notifications.Button.NotificationClicksTypes.OTHER = r0
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes[] r0 = $values()
                com.apple.android.music.model.notifications.Button.NotificationClicksTypes.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.model.notifications.Button.NotificationClicksTypes.$ENTRIES = r0
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes$Companion r0 = new com.apple.android.music.model.notifications.Button$NotificationClicksTypes$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.model.notifications.Button.NotificationClicksTypes.Companion = r0
                ai.m r0 = p020ai.m.PUBLICATION
                Vb.O r1 = new Vb.O
                r2 = 2
                r1.<init>(r2)
                ai.k r0 = p020ai.l.a(r0, r1)
                com.apple.android.music.model.notifications.Button.NotificationClicksTypes.$cachedSerializer$delegate = r0
                return
        }

        private NotificationClicksTypes(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        private static final /* synthetic */ p044bk.c _init_$_anonymous_() {
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes[] r0 = values()
                java.lang.String r1 = "tap"
                java.lang.String r2 = "button"
                r3 = 0
                java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3}
                java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[][]{r3, r3, r3}
                java.lang.String r3 = "com.apple.android.music.model.notifications.Button.NotificationClicksTypes"
                fk.y r0 = L0.a.j(r3, r0, r1, r2)
                return r0
        }

        public static /* synthetic */ p044bk.c a() {
                bk.c r0 = _init_$_anonymous_()
                return r0
        }

        public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
                ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.$cachedSerializer$delegate
                return r0
        }

        public static p169hi.a<com.apple.android.music.model.notifications.Button.NotificationClicksTypes> getEntries() {
                hi.a r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.$ENTRIES
                return r0
        }

        public static com.apple.android.music.model.notifications.Button.NotificationClicksTypes valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.notifications.Button$NotificationClicksTypes> r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r1 = (com.apple.android.music.model.notifications.Button.NotificationClicksTypes) r1
                return r1
        }

        public static com.apple.android.music.model.notifications.Button.NotificationClicksTypes[] values() {
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes[] r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes[] r0 = (com.apple.android.music.model.notifications.Button.NotificationClicksTypes[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.model.notifications.Button$CREATOR r0 = new com.apple.android.music.model.notifications.Button$CREATOR
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.notifications.Button.CREATOR = r0
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes$Companion r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.Companion
            bk.c r0 = r0.serializer()
            r2 = 10
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            r0 = 2
            r2[r0] = r1
            r0 = 3
            r2[r0] = r1
            r0 = 4
            r2[r0] = r1
            r0 = 5
            r2[r0] = r1
            r0 = 6
            r2[r0] = r1
            r0 = 7
            r2[r0] = r1
            r0 = 8
            r2[r0] = r1
            r0 = 9
            r2[r0] = r1
            com.apple.android.music.model.notifications.Button.$childSerializers = r2
            return
    }

    public Button() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Button(int r2, com.apple.android.music.model.notifications.Button.NotificationClicksTypes r3, java.lang.String r4, gk.l r5, java.lang.String r6, com.apple.android.music.model.notifications.ServerAction r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, fk.k0 r13) {
            r1 = this;
            r1.<init>()
            r13 = r2 & 1
            r0 = 0
            if (r13 != 0) goto Lb
            r1.type = r0
            goto Ld
        Lb:
            r1.type = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.clientActionDeepLink = r0
            goto L16
        L14:
            r1.clientActionDeepLink = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.metrics = r0
            goto L1f
        L1d:
            r1.metrics = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.title = r0
            goto L28
        L26:
            r1.title = r6
        L28:
            r3 = r2 & 16
            if (r3 != 0) goto L2f
            r1.serverAction = r0
            goto L31
        L2f:
            r1.serverAction = r7
        L31:
            r3 = r2 & 32
            if (r3 != 0) goto L38
            r1.actionType = r0
            goto L3a
        L38:
            r1.actionType = r8
        L3a:
            r3 = r2 & 64
            if (r3 != 0) goto L41
            r1.targetType = r0
            goto L43
        L41:
            r1.targetType = r9
        L43:
            r3 = r2 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L4a
            r1.eventType = r0
            goto L4c
        L4a:
            r1.eventType = r10
        L4c:
            r3 = r2 & 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L53
            r1.eventVersion = r0
            goto L55
        L53:
            r1.eventVersion = r11
        L55:
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L5c
            r1.targetId = r0
            return
        L5c:
            r1.targetId = r12
            return
    }

    public Button(android.os.Parcel r5) {
            r4 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>()
            int r0 = r5.readInt()
            r1 = -1
            r2 = 0
            if (r0 != r1) goto L12
            r0 = r2
            goto L18
        L12:
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes[] r1 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.values()
            r0 = r1[r0]
        L18:
            r4.type = r0
            java.lang.String r0 = r5.readString()
            r4.clientActionDeepLink = r0
            java.lang.String r0 = r5.readString()
            if (r0 == 0) goto L3d
            Sa.C r1 = new Sa.C     // Catch: java.lang.Exception -> L37
            r3 = 3
            r1.<init>(r3)     // Catch: java.lang.Exception -> L37
            gk.r r1 = gk.s.a(r1)     // Catch: java.lang.Exception -> L37
            gk.l r0 = r1.e(r0)     // Catch: java.lang.Exception -> L37
            r4.metrics = r0     // Catch: java.lang.Exception -> L37
            goto L3d
        L37:
            r0 = move-exception
            r0.toString()
            r4.metrics = r2
        L3d:
            java.lang.String r0 = r5.readString()
            r4.title = r0
            java.io.Serializable r0 = r5.readSerializable()
            boolean r1 = r0 instanceof com.apple.android.music.model.notifications.ServerAction
            if (r1 == 0) goto L4e
            r2 = r0
            com.apple.android.music.model.notifications.ServerAction r2 = (com.apple.android.music.model.notifications.ServerAction) r2
        L4e:
            r4.serverAction = r2
            java.lang.String r0 = r5.readString()
            r4.actionType = r0
            java.lang.String r0 = r5.readString()
            r4.targetType = r0
            java.lang.String r0 = r5.readString()
            r4.eventType = r0
            java.lang.String r0 = r5.readString()
            r4.eventVersion = r0
            java.lang.String r5 = r5.readString()
            r4.targetId = r5
            return
    }

    private static final kotlin.Unit _init_$lambda$0(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            r1.f58913d = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = _init_$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.notifications.Button.$childSerializers
            return r0
    }

    private static /* synthetic */ void getActionType$annotations() {
            return
    }

    private static /* synthetic */ void getClientActionDeepLink$annotations() {
            return
    }

    private static /* synthetic */ void getEventType$annotations() {
            return
    }

    private static /* synthetic */ void getEventVersion$annotations() {
            return
    }

    public static /* synthetic */ void getMetrics$annotations() {
            return
    }

    private static /* synthetic */ void getServerAction$annotations() {
            return
    }

    private static /* synthetic */ void getTargetId$annotations() {
            return
    }

    private static /* synthetic */ void getTargetType$annotations() {
            return
    }

    private static /* synthetic */ void getTitle$annotations() {
            return
    }

    private static /* synthetic */ void getType$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.notifications.Button r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.notifications.Button.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r1 = r3.type
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r2 = r3.type
            r4.Z(r5, r1, r0, r2)
        L15:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r0 = r3.clientActionDeepLink
            if (r0 == 0) goto L28
        L20:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.clientActionDeepLink
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L28:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2f
            goto L33
        L2f:
            gk.l r0 = r3.metrics
            if (r0 == 0) goto L3b
        L33:
            gk.n r0 = gk.n.f58932a
            gk.l r1 = r3.metrics
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L3b:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L42
            goto L46
        L42:
            java.lang.String r0 = r3.title
            if (r0 == 0) goto L4e
        L46:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.title
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4e:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L55
            goto L59
        L55:
            com.apple.android.music.model.notifications.ServerAction r0 = r3.serverAction
            if (r0 == 0) goto L61
        L59:
            com.apple.android.music.model.notifications.ServerAction$$serializer r0 = com.apple.android.music.model.notifications.ServerAction$$serializer.INSTANCE
            com.apple.android.music.model.notifications.ServerAction r1 = r3.serverAction
            r2 = 4
            r4.Z(r5, r2, r0, r1)
        L61:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L68
            goto L6c
        L68:
            java.lang.String r0 = r3.actionType
            if (r0 == 0) goto L74
        L6c:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.actionType
            r2 = 5
            r4.Z(r5, r2, r0, r1)
        L74:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7b
            goto L7f
        L7b:
            java.lang.String r0 = r3.targetType
            if (r0 == 0) goto L87
        L7f:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.targetType
            r2 = 6
            r4.Z(r5, r2, r0, r1)
        L87:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L8e
            goto L92
        L8e:
            java.lang.String r0 = r3.eventType
            if (r0 == 0) goto L9a
        L92:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.eventType
            r2 = 7
            r4.Z(r5, r2, r0, r1)
        L9a:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto La1
            goto La5
        La1:
            java.lang.String r0 = r3.eventVersion
            if (r0 == 0) goto Lae
        La5:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.eventVersion
            r2 = 8
            r4.Z(r5, r2, r0, r1)
        Lae:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lb5
            goto Lb9
        Lb5:
            java.lang.String r0 = r3.targetId
            if (r0 == 0) goto Lc2
        Lb9:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.targetId
            r1 = 9
            r4.Z(r5, r1, r0, r3)
        Lc2:
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getActionType() {
            r0 = this;
            java.lang.String r0 = r0.actionType
            return r0
    }

    public final java.lang.String getClientActionDeepLink() {
            r0 = this;
            java.lang.String r0 = r0.clientActionDeepLink
            return r0
    }

    public final java.lang.String getEventType() {
            r0 = this;
            java.lang.String r0 = r0.eventType
            return r0
    }

    public final java.lang.String getEventVersion() {
            r0 = this;
            java.lang.String r0 = r0.eventVersion
            return r0
    }

    public final gk.l getMetrics() {
            r0 = this;
            gk.l r0 = r0.metrics
            return r0
    }

    public final com.apple.android.music.model.notifications.ServerAction getServerAction() {
            r0 = this;
            com.apple.android.music.model.notifications.ServerAction r0 = r0.serverAction
            return r0
    }

    public final java.lang.String getTargetId() {
            r0 = this;
            java.lang.String r0 = r0.targetId
            return r0
    }

    public final java.lang.String getTargetType() {
            r0 = this;
            java.lang.String r0 = r0.targetType
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final com.apple.android.music.model.notifications.Button.NotificationClicksTypes getType() {
            r0 = this;
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r0 = r0.type
            if (r0 != 0) goto L6
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.OTHER
        L6:
            return r0
    }

    public final void setMetrics(gk.l r1) {
            r0 = this;
            r0.metrics = r1
            return
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = "dest"
            kotlin.jvm.internal.l.g(r1, r2)
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r2 = r0.type
            if (r2 == 0) goto Le
            int r2 = r2.ordinal()
            goto Lf
        Le:
            r2 = -1
        Lf:
            r1.writeInt(r2)
            java.lang.String r2 = r0.clientActionDeepLink
            r1.writeString(r2)
            gk.l r2 = r0.metrics
            if (r2 == 0) goto L20
            java.lang.String r2 = r2.toString()
            goto L21
        L20:
            r2 = 0
        L21:
            r1.writeString(r2)
            java.lang.String r2 = r0.title
            r1.writeString(r2)
            com.apple.android.music.model.notifications.ServerAction r2 = r0.serverAction
            r1.writeSerializable(r2)
            java.lang.String r2 = r0.actionType
            r1.writeString(r2)
            java.lang.String r2 = r0.targetType
            r1.writeString(r2)
            java.lang.String r2 = r0.eventType
            r1.writeString(r2)
            java.lang.String r2 = r0.eventVersion
            r1.writeString(r2)
            java.lang.String r0 = r0.targetId
            r1.writeString(r0)
            return
    }
}
