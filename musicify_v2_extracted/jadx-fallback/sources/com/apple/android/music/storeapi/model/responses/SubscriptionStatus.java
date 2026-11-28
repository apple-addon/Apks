package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001/Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u0012\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0017\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bHÆ\u0003J\u001d\u0010'\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000eHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010 J~\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00102\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0005HÖ\u0001J\t\u0010.\u001a\u00020\fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR%\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "", "music", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "status", "", "account", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;", "family", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;", "match", "", "", "terms", "", "acceptSilentAuth", "", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)V", "getMusic", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "getStatus", "()I", "getAccount", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;", "getFamily", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;", "getMatch", "()Ljava/util/Map;", "getTerms", "()Ljava/util/List;", "getAcceptSilentAuth", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "equals", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubscriptionStatus {
    public static final com.apple.android.music.storeapi.model.responses.SubscriptionStatus.Companion Companion = null;
    private final java.lang.Boolean acceptSilentAuth;
    private final com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount account;
    private final com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily family;
    private final java.util.Map<java.lang.String, java.lang.Object> match;
    private final com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic music;
    private final int status;
    private final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> terms;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "toSubscriptionStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getDefaultDisabledSubscription", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus getDefaultDisabledSubscription() {
                r10 = this;
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic$Companion r10 = com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic.Companion
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1 = r10.getDisabledSubscription()
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatus
                r8 = 124(0x7c, float:1.74E-43)
                r9 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
        }

        public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus toSubscriptionStatus(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.SubscriptionStatus> r0 = com.apple.android.music.storeapi.model.responses.SubscriptionStatus.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r2 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus$Companion r0 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus.Companion = r0
            return
    }

    public SubscriptionStatus(com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1, int r2, com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r3, com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r4, java.util.Map<java.lang.String, ? extends java.lang.Object> r5, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r6, java.lang.Boolean r7) {
            r0 = this;
            r0.<init>()
            r0.music = r1
            r0.status = r2
            r0.account = r3
            r0.family = r4
            r0.match = r5
            r0.terms = r6
            r0.acceptSilentAuth = r7
            return
    }

    public /* synthetic */ SubscriptionStatus(com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r2, int r3, com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r4, com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r5, java.util.Map r6, java.util.List r7, java.lang.Boolean r8, int r9, kotlin.jvm.internal.C5263g r10) {
            r1 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L6
            r2 = r0
        L6:
            r10 = r9 & 4
            if (r10 == 0) goto Lb
            r4 = r0
        Lb:
            r10 = r9 & 8
            if (r10 == 0) goto L10
            r5 = r0
        L10:
            r10 = r9 & 16
            if (r10 == 0) goto L15
            r6 = r0
        L15:
            r10 = r9 & 32
            if (r10 == 0) goto L1a
            r7 = r0
        L1a:
            r9 = r9 & 64
            if (r9 == 0) goto L1f
            r8 = r0
        L1f:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.SubscriptionStatus copy$default(com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0, com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1, int r2, com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r3, com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r4, java.util.Map r5, java.util.List r6, java.lang.Boolean r7, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1 = r0.music
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            int r2 = r0.status
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r3 = r0.account
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r4 = r0.family
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            java.util.Map<java.lang.String, java.lang.Object> r5 = r0.match
        L1e:
            r9 = r8 & 32
            if (r9 == 0) goto L24
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r6 = r0.terms
        L24:
            r8 = r8 & 64
            if (r8 == 0) goto L2a
            java.lang.Boolean r7 = r0.acceptSilentAuth
        L2a:
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r0 = r0.music
            return r0
    }

    public final int component2() {
            r0 = this;
            int r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount component3() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r0 = r0.account
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily component4() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r0 = r0.family
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component5() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.match
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> component6() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.terms
            return r0
    }

    public final java.lang.Boolean component7() {
            r0 = this;
            java.lang.Boolean r0 = r0.acceptSilentAuth
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus copy(com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1, int r2, com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r3, com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r4, java.util.Map<java.lang.String, ? extends java.lang.Object> r5, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r6, java.lang.Boolean r7) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatus
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.SubscriptionStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r5 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r5
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1 = r4.music
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r3 = r5.music
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.status
            int r3 = r5.status
            if (r1 == r3) goto L1e
            return r2
        L1e:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r1 = r4.account
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r3 = r5.account
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r1 = r4.family
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r3 = r5.family
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.match
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.match
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r1 = r4.terms
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r5.terms
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4a
            return r2
        L4a:
            java.lang.Boolean r4 = r4.acceptSilentAuth
            java.lang.Boolean r5 = r5.acceptSilentAuth
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L55
            return r2
        L55:
            return r0
    }

    public final java.lang.Boolean getAcceptSilentAuth() {
            r0 = this;
            java.lang.Boolean r0 = r0.acceptSilentAuth
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount getAccount() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r0 = r0.account
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily getFamily() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r0 = r0.family
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getMatch() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.match
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic getMusic() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r0 = r0.music
            return r0
    }

    public final int getStatus() {
            r0 = this;
            int r0 = r0.status
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.Object>> getTerms() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.terms
            return r0
    }

    public int hashCode() {
            r4 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r0 = r4.music
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            int r3 = r4.status
            int r0 = I.W.a(r3, r0, r2)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r3 = r4.account
            if (r3 != 0) goto L1a
            r3 = r1
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r3 = r4.family
            if (r3 != 0) goto L26
            r3 = r1
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.util.Map<java.lang.String, java.lang.Object> r3 = r4.match
            if (r3 != 0) goto L32
            r3 = r1
            goto L36
        L32:
            int r3 = r3.hashCode()
        L36:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r3 = r4.terms
            if (r3 != 0) goto L3e
            r3 = r1
            goto L42
        L3e:
            int r3 = r3.hashCode()
        L42:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.Boolean r4 = r4.acceptSilentAuth
            if (r4 != 0) goto L49
            goto L4d
        L49:
            int r1 = r4.hashCode()
        L4d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r8 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r0 = r8.music
            int r1 = r8.status
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r2 = r8.account
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r3 = r8.family
            java.util.Map<java.lang.String, java.lang.Object> r4 = r8.match
            java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r5 = r8.terms
            java.lang.Boolean r8 = r8.acceptSilentAuth
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "SubscriptionStatus(music="
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r0 = ", status="
            r6.append(r0)
            r6.append(r1)
            java.lang.String r0 = ", account="
            r6.append(r0)
            r6.append(r2)
            java.lang.String r0 = ", family="
            r6.append(r0)
            r6.append(r3)
            java.lang.String r0 = ", match="
            r6.append(r0)
            r6.append(r4)
            java.lang.String r0 = ", terms="
            r6.append(r0)
            r6.append(r5)
            java.lang.String r0 = ", acceptSilentAuth="
            r6.append(r0)
            r6.append(r8)
            java.lang.String r8 = ")"
            r6.append(r8)
            java.lang.String r8 = r6.toString()
            return r8
    }
}
