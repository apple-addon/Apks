package com.apple.mediaservices.amskit.privacy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;", "", "<init>", "()V", "accept", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "identifier", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "syncOption", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;", "privacyProvider", "Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNeedsAcceptance", "", "getStatus", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;", "merge", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;", "acknowledgementData", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "PrivacyIdentifier", "SyncOptions", "Status", "MergeResult", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AcceptPrivacyTask {
    public static final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;", "", "intValue", "", "<init>", "(I)V", "hasLocalMissing", "", "getHasLocalMissing", "()Z", "hasRemoteMissing", "getHasRemoteMissing", "isSame", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MergeResult {
        private final int intValue;

        public MergeResult(int r1) {
                r0 = this;
                r0.<init>()
                r0.intValue = r1
                return
        }

        public final boolean getHasLocalMissing() {
                r1 = this;
                int r1 = r1.intValue
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.localMissing
                int r0 = r0.value
                r1 = r1 & r0
                if (r1 != r0) goto Lb
                r1 = 1
                return r1
            Lb:
                r1 = 0
                return r1
        }

        public final boolean getHasRemoteMissing() {
                r1 = this;
                int r1 = r1.intValue
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.remoteMissing
                int r0 = r0.value
                r1 = r1 & r0
                if (r1 != r0) goto Lb
                r1 = 1
                return r1
            Lb:
                r1 = 0
                return r1
        }

        public final boolean isSame() {
                r1 = this;
                int r1 = r1.intValue
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$MergeResult r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MergeResult.same
                int r0 = r0.value
                if (r1 != r0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "", "identifier", "", "<init>", "(Ljava/lang/String;)V", "getIdentifier$AMSKit_fullRelease", "()Ljava/lang/String;", "DevicesIdentifier", "MusicIdentifier", "TVIdentifier", "Custom", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$Custom;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$DevicesIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$TVIdentifier;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class PrivacyIdentifier {
        private final java.lang.String identifier;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$Custom;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "identifier", "", "<init>", "(Ljava/lang/String;)V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Custom extends com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier {
            public Custom(java.lang.String r2) {
                    r1 = this;
                    java.lang.String r0 = "identifier"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r0 = 0
                    r1.<init>(r2, r0)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$DevicesIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class DevicesIdentifier extends com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier {
            public static final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.DevicesIdentifier INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier$DevicesIdentifier r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier$DevicesIdentifier
                    r0.<init>()
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.DevicesIdentifier.INSTANCE = r0
                    return
            }

            private DevicesIdentifier() {
                    r2 = this;
                    java.lang.String r0 = "com.apple.onboarding.analyticsdevice"
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.DevicesIdentifier
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = -347969176(0xffffffffeb426968, float:-2.3502938E26)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "DevicesIdentifier"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class MusicIdentifier extends com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier {
            public static final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier
                    r0.<init>()
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier.INSTANCE = r0
                    return
            }

            private MusicIdentifier() {
                    r2 = this;
                    java.lang.String r0 = "com.apple.onboarding.applemusic"
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = 704825648(0x2a02c930, float:1.161612E-13)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "MusicIdentifier"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$TVIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class TVIdentifier extends com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier {
            public static final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.TVIdentifier INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier$TVIdentifier r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier$TVIdentifier
                    r0.<init>()
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.TVIdentifier.INSTANCE = r0
                    return
            }

            private TVIdentifier() {
                    r2 = this;
                    java.lang.String r0 = "com.apple.onboarding.tvapp"
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.TVIdentifier
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = -905730199(0xffffffffca03a769, float:-2157018.2)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "TVIdentifier"
                    return r0
            }
        }

        private PrivacyIdentifier(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.identifier = r1
                return
        }

        public /* synthetic */ PrivacyIdentifier(java.lang.String r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public final java.lang.String getIdentifier$AMSKit_fullRelease() {
                r0 = this;
                java.lang.String r0 = r0.identifier
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;", "", "intValue", "", "<init>", "(Ljava/lang/String;II)V", "getIntValue$AMSKit_fullRelease", "()I", "None", "AcceptedCurrent", "AcceptedPrevious", "Rejected", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Status extends java.lang.Enum<com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status AcceptedCurrent = null;
        public static final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status AcceptedPrevious = null;
        public static final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status None = null;
        public static final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status Rejected = null;
        private final int intValue;

        private static final /* synthetic */ com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status[] $values() {
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.None
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r1 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.AcceptedCurrent
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r2 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.AcceptedPrevious
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r3 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.Rejected
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status[] r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.none
                int r1 = r1.value
                java.lang.String r2 = "None"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.None = r0
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.acceptedCurrent
                int r1 = r1.value
                java.lang.String r2 = "AcceptedCurrent"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.AcceptedCurrent = r0
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.acceptedPrevious
                int r1 = r1.value
                java.lang.String r2 = "AcceptedPrevious"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.AcceptedPrevious = r0
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.rejected
                int r1 = r1.value
                java.lang.String r2 = "Rejected"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.Rejected = r0
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status[] r0 = $values()
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.$ENTRIES = r0
                return
        }

        private Status(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.intValue = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status> r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r1 = (com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status[] values() {
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status[] r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status[] r0 = (com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status[]) r0
                return r0
        }

        public final int getIntValue$AMSKit_fullRelease() {
                r0 = this;
                int r0 = r0.intValue
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;", "", "NoSync", "Sync", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$NoSync;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SyncOptions {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÀ\u0003¢\u0006\u0002\b\nJ\u0017\u0010\u000b\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$NoSync;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;", "clientIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/ClientIdentifier;", "<init>", "(Ljava/lang/String;)V", "getClientIdentifier$AMSKit_fullRelease", "()Ljava/lang/String;", "component1", "component1$AMSKit_fullRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NoSync implements com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions {
            private final java.lang.String clientIdentifier;

            public NoSync(java.lang.String r2) {
                    r1 = this;
                    java.lang.String r0 = "clientIdentifier"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>()
                    r1.clientIdentifier = r2
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.NoSync copy$default(com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.NoSync r0, java.lang.String r1, int r2, java.lang.Object r3) {
                    r2 = r2 & 1
                    if (r2 == 0) goto L6
                    java.lang.String r1 = r0.clientIdentifier
                L6:
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$NoSync r0 = r0.copy(r1)
                    return r0
            }

            public final java.lang.String component1$AMSKit_fullRelease() {
                    r0 = this;
                    java.lang.String r0 = r0.clientIdentifier
                    return r0
            }

            public final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.NoSync copy(java.lang.String r1) {
                    r0 = this;
                    java.lang.String r0 = "clientIdentifier"
                    kotlin.jvm.internal.l.g(r1, r0)
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$NoSync r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$NoSync
                    r0.<init>(r1)
                    return r0
            }

            public boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.NoSync
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$NoSync r4 = (com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.NoSync) r4
                    java.lang.String r3 = r3.clientIdentifier
                    java.lang.String r4 = r4.clientIdentifier
                    boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                    if (r3 != 0) goto L17
                    return r2
                L17:
                    return r0
            }

            public final java.lang.String getClientIdentifier$AMSKit_fullRelease() {
                    r0 = this;
                    java.lang.String r0 = r0.clientIdentifier
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    java.lang.String r0 = r0.clientIdentifier
                    int r0 = r0.hashCode()
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "NoSync(clientIdentifier="
                    r0.<init>(r1)
                    java.lang.String r2 = r2.clientIdentifier
                    r1 = 41
                    java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "<init>", "(Lcom/apple/mediaservices/amskit/bag/BagService;)V", "getBagService$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "component1", "component1$AMSKit_fullRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Sync implements com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions {
            private final com.apple.mediaservices.amskit.bag.BagService bagService;

            public Sync(com.apple.mediaservices.amskit.bag.BagService r2) {
                    r1 = this;
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>()
                    r1.bagService = r2
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.Sync copy$default(com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.Sync r0, com.apple.mediaservices.amskit.bag.BagService r1, int r2, java.lang.Object r3) {
                    r2 = r2 & 1
                    if (r2 == 0) goto L6
                    com.apple.mediaservices.amskit.bag.BagService r1 = r0.bagService
                L6:
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$Sync r0 = r0.copy(r1)
                    return r0
            }

            public final com.apple.mediaservices.amskit.bag.BagService component1$AMSKit_fullRelease() {
                    r0 = this;
                    com.apple.mediaservices.amskit.bag.BagService r0 = r0.bagService
                    return r0
            }

            public final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.Sync copy(com.apple.mediaservices.amskit.bag.BagService r1) {
                    r0 = this;
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r1, r0)
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$Sync r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$Sync
                    r0.<init>(r1)
                    return r0
            }

            public boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.Sync
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$Sync r4 = (com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.Sync) r4
                    com.apple.mediaservices.amskit.bag.BagService r3 = r3.bagService
                    com.apple.mediaservices.amskit.bag.BagService r4 = r4.bagService
                    boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                    if (r3 != 0) goto L17
                    return r2
                L17:
                    return r0
            }

            public final com.apple.mediaservices.amskit.bag.BagService getBagService$AMSKit_fullRelease() {
                    r0 = this;
                    com.apple.mediaservices.amskit.bag.BagService r0 = r0.bagService
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    com.apple.mediaservices.amskit.bag.BagService r0 = r0.bagService
                    int r0 = r0.hashCode()
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Sync(bagService="
                    r0.<init>(r1)
                    com.apple.mediaservices.amskit.bag.BagService r2 = r2.bagService
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }
    }

    static {
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask r0 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask
            r0.<init>()
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.INSTANCE = r0
            return
    }

    private AcceptPrivacyTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object accept(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier r3, com.apple.mediaservices.amskit.accounts.MediaAccount r4, com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions r5, com.apple.mediaservices.amskit.privacy.PrivacyProvider r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r7) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Session r1 = r2.getSessionOrThrow()
            boolean r2 = r5 instanceof com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.NoSync
            if (r2 == 0) goto L19
            com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings$SyncOption$NoSync r2 = new com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings$SyncOption$NoSync
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$NoSync r5 = (com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.NoSync) r5
            java.lang.String r5 = r5.getClientIdentifier$AMSKit_fullRelease()
            r2.<init>(r5)
            com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings$SyncOption r5 = new com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings$SyncOption
            r5.<init>(r2)
            goto L38
        L19:
            boolean r2 = r5 instanceof com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.Sync
            if (r2 == 0) goto L4e
            com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings$SyncOption$Sync r2 = new com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings$SyncOption$Sync
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$Sync r5 = (com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.SyncOptions.Sync) r5
            com.apple.mediaservices.amskit.bag.BagService r5 = r5.getBagService$AMSKit_fullRelease()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"
            kotlin.jvm.internal.l.e(r5, r0)
            com.apple.mediaservices.amskit.bag.BagServiceImpl r5 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r5
            com.apple.mediaservices.amskit.bindings.BagService r5 = r5.getBag()
            r2.<init>(r5)
            com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings$SyncOption r5 = new com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings$SyncOption
            r5.<init>(r2)
        L38:
            java.lang.String r2 = r3.getIdentifier$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r4.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.privacy.AndroidPrivacyProviderBindings r4 = r6.toBinding$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.UnitTask r1 = com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.accept(r1, r2, r3, r5, r4)
            r2 = 0
            java.lang.Object r1 = r1.await(r2, r7)
            return r1
        L4e:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public final boolean getNeedsAcceptance(com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier r1, com.apple.mediaservices.amskit.accounts.MediaAccount r2, com.apple.mediaservices.amskit.privacy.PrivacyProvider r3) {
            r0 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "privacyProvider"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r1.getIdentifier$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.privacy.AndroidPrivacyProviderBindings r2 = r3.toBinding$AMSKit_fullRelease()
            boolean r0 = com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.getNeedsAcceptance(r0, r1, r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status getStatus(com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier r1, com.apple.mediaservices.amskit.accounts.MediaAccount r2, com.apple.mediaservices.amskit.privacy.PrivacyProvider r3) {
            r0 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "privacyProvider"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r1.getIdentifier$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.privacy.AndroidPrivacyProviderBindings r2 = r3.toBinding$AMSKit_fullRelease()
            int r0 = com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.getStatus(r0, r1, r2)
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.none
            int r1 = r1.value
            if (r0 != r1) goto L28
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.None
            return r0
        L28:
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.acceptedCurrent
            int r1 = r1.value
            if (r0 != r1) goto L31
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.AcceptedCurrent
            return r0
        L31:
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.acceptedPrevious
            int r1 = r1.value
            if (r0 != r1) goto L3a
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.AcceptedPrevious
            return r0
        L3a:
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$Status r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.Status.rejected
            int r1 = r1.value
            if (r0 != r1) goto L43
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$Status r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.Status.Rejected
            return r0
        L43:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "unknown status returned from AcceptPrivacyTask: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public final com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.MergeResult merge(com.apple.mediaservices.amskit.accounts.MediaAccount r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r0 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "acknowledgementData"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0 = r1.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r2.getInternal$AMSKit_fullRelease()
            int r0 = com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.merge(r0, r1)
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$MergeResult r1 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$MergeResult
            r1.<init>(r0)
            return r1
    }
}
