package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002-,B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u0012\u0004\b$\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u0011\u0010+\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/apple/android/music/model/notifications/Message;", "", "Lgk/l;", "aps", "", "contentType", "", "pushTypeIndex", "Lcom/apple/android/music/model/notifications/AccountFlags;", "accountFlags", "<init>", "(Lgk/l;Ljava/lang/String;ILcom/apple/android/music/model/notifications/AccountFlags;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILgk/l;Ljava/lang/String;ILcom/apple/android/music/model/notifications/AccountFlags;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/Message;Lek/b;Ldk/e;)V", "write$Self", "toString", "()Ljava/lang/String;", "Lgk/l;", "getAps", "()Lgk/l;", "getAps$annotations", "()V", "Ljava/lang/String;", "getContentType", "getContentType$annotations", "I", "getPushTypeIndex$annotations", "Lcom/apple/android/music/model/notifications/AccountFlags;", "getAccountFlags", "()Lcom/apple/android/music/model/notifications/AccountFlags;", "Lcom/apple/android/music/model/notifications/PushType;", "getPushType", "()Lcom/apple/android/music/model/notifications/PushType;", "pushType", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Message {
    public static final com.apple.android.music.model.notifications.Message.Companion Companion = null;
    private final com.apple.android.music.model.notifications.AccountFlags accountFlags;
    private final gk.l aps;
    private final java.lang.String contentType;
    private final int pushTypeIndex;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/Message$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Message;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.notifications.Message> serializer() {
                r0 = this;
                com.apple.android.music.model.notifications.Message$$serializer r0 = com.apple.android.music.model.notifications.Message$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.notifications.Message$Companion r0 = new com.apple.android.music.model.notifications.Message$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.notifications.Message.Companion = r0
            return
    }

    public /* synthetic */ Message(int r3, gk.l r4, java.lang.String r5, int r6, com.apple.android.music.model.notifications.AccountFlags r7, fk.k0 r8) {
            r2 = this;
            r8 = r3 & 4
            r0 = 0
            r1 = 4
            if (r1 != r8) goto L27
            r2.<init>()
            r8 = r3 & 1
            if (r8 != 0) goto L10
            r2.aps = r0
            goto L12
        L10:
            r2.aps = r4
        L12:
            r4 = r3 & 2
            if (r4 != 0) goto L19
            r2.contentType = r0
            goto L1b
        L19:
            r2.contentType = r5
        L1b:
            r2.pushTypeIndex = r6
            r3 = r3 & 8
            if (r3 != 0) goto L24
            r2.accountFlags = r0
            return
        L24:
            r2.accountFlags = r7
            return
        L27:
            com.apple.android.music.model.notifications.Message$$serializer r2 = com.apple.android.music.model.notifications.Message$$serializer.INSTANCE
            dk.e r2 = r2.getDescriptor()
            Ji.e.h(r3, r1, r2)
            throw r0
    }

    public Message(gk.l r1, java.lang.String r2, int r3, com.apple.android.music.model.notifications.AccountFlags r4) {
            r0 = this;
            r0.<init>()
            r0.aps = r1
            r0.contentType = r2
            r0.pushTypeIndex = r3
            r0.accountFlags = r4
            return
    }

    public /* synthetic */ Message(gk.l r2, java.lang.String r3, int r4, com.apple.android.music.model.notifications.AccountFlags r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L10
            r5 = r0
        L10:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void getAps$annotations() {
            return
    }

    public static /* synthetic */ void getContentType$annotations() {
            return
    }

    private static /* synthetic */ void getPushTypeIndex$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.notifications.Message r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            gk.l r0 = r3.aps
            if (r0 == 0) goto L13
        Lb:
            gk.n r0 = gk.n.f58932a
            gk.l r1 = r3.aps
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.contentType
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.contentType
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            int r0 = r3.pushTypeIndex
            r1 = 2
            r4.Y(r1, r0, r5)
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L33
            goto L37
        L33:
            com.apple.android.music.model.notifications.AccountFlags r0 = r3.accountFlags
            if (r0 == 0) goto L3f
        L37:
            com.apple.android.music.model.notifications.AccountFlags$$serializer r0 = com.apple.android.music.model.notifications.AccountFlags$$serializer.INSTANCE
            com.apple.android.music.model.notifications.AccountFlags r3 = r3.accountFlags
            r1 = 3
            r4.Z(r5, r1, r0, r3)
        L3f:
            return
    }

    public final com.apple.android.music.model.notifications.AccountFlags getAccountFlags() {
            r0 = this;
            com.apple.android.music.model.notifications.AccountFlags r0 = r0.accountFlags
            return r0
    }

    public final gk.l getAps() {
            r0 = this;
            gk.l r0 = r0.aps
            return r0
    }

    public final java.lang.String getContentType() {
            r0 = this;
            java.lang.String r0 = r0.contentType
            return r0
    }

    public final com.apple.android.music.model.notifications.PushType getPushType() {
            r1 = this;
            com.apple.android.music.model.notifications.PushType$Companion r0 = com.apple.android.music.model.notifications.PushType.Companion
            int r1 = r1.pushTypeIndex
            com.apple.android.music.model.notifications.PushType r1 = r0.getPushType(r1)
            if (r1 != 0) goto Lc
            com.apple.android.music.model.notifications.PushType r1 = com.apple.android.music.model.notifications.PushType.Unknown
        Lc:
            return r1
    }

    public java.lang.String toString() {
            r6 = this;
            com.apple.android.music.model.notifications.PushType r0 = r6.getPushType()
            int r1 = r6.pushTypeIndex
            java.lang.String r2 = r6.contentType
            com.apple.android.music.model.notifications.AccountFlags r3 = r6.accountFlags
            gk.l r6 = r6.aps
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Message(pushType="
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ", pushTypeIndex="
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = ", contentType="
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ", accountFlags="
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ", aps="
            r4.append(r0)
            r4.append(r6)
            java.lang.String r6 = ")"
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            return r6
    }
}
