package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00052\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector;", "", "<init>", "()V", "StreamType", "Companion", "DetectorInterface", "BaseDetector", "M3u8Detector", "M3uDetector", "PlsDetector", "ShoutcastDetector", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamTypeDetector {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.queue.StreamTypeDetector.Companion Companion = null;
    private static final java.lang.String TAG = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;", "<init>", "()V", "textOnly", "", "body", "andExtraCars", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class BaseDetector implements com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface {
        public BaseDetector() {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.String textOnly(java.lang.String r5, java.lang.String r6) {
                r4 = this;
                java.lang.String r4 = "body"
                kotlin.jvm.internal.l.g(r5, r4)
                java.lang.String r4 = "andExtraCars"
                kotlin.jvm.internal.l.g(r6, r4)
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                int r0 = r5.length()
                r1 = 0
            L14:
                if (r1 >= r0) goto L2c
                char r2 = r5.charAt(r1)
                boolean r3 = java.lang.Character.isLetter(r2)
                if (r3 != 0) goto L26
                boolean r3 = Gj.A.G(r6, r2)
                if (r3 == 0) goto L29
            L26:
                r4.append(r2)
            L29:
                int r1 = r1 + 1
                goto L14
            L2c:
                java.lang.String r4 = r4.toString()
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "streamTypeFromResponseBody", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "body", "contentType", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.playback.queue.StreamTypeDetector.StreamType streamTypeFromResponseBody(java.lang.String r7, java.lang.String r8) {
                r6 = this;
                java.lang.String r6 = "body"
                kotlin.jvm.internal.l.g(r7, r6)
                java.lang.String r6 = "contentType"
                kotlin.jvm.internal.l.g(r8, r6)
                com.apple.android.music.playback.queue.StreamTypeDetector$M3u8Detector r6 = new com.apple.android.music.playback.queue.StreamTypeDetector$M3u8Detector
                r6.<init>()
                com.apple.android.music.playback.queue.StreamTypeDetector$M3uDetector r0 = new com.apple.android.music.playback.queue.StreamTypeDetector$M3uDetector
                r0.<init>()
                com.apple.android.music.playback.queue.StreamTypeDetector$PlsDetector r1 = new com.apple.android.music.playback.queue.StreamTypeDetector$PlsDetector
                r1.<init>()
                com.apple.android.music.playback.queue.StreamTypeDetector$ShoutcastDetector r2 = new com.apple.android.music.playback.queue.StreamTypeDetector$ShoutcastDetector
                r2.<init>()
                r3 = 4
                com.apple.android.music.playback.queue.StreamTypeDetector$BaseDetector[] r4 = new com.apple.android.music.playback.queue.StreamTypeDetector.BaseDetector[r3]
                r5 = 0
                r4[r5] = r6
                r6 = 1
                r4[r6] = r0
                r0 = 2
                r4[r0] = r1
                r0 = 3
                r4[r0] = r2
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Unknown
            L2f:
                if (r5 >= r3) goto L52
                r1 = r4[r5]
                boolean r2 = r1.canUnderstandStream(r7, r8)
                if (r2 != 0) goto L3a
                goto L50
            L3a:
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r2 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Unknown
                if (r0 != r2) goto L43
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = r1.getType()
                goto L50
            L43:
                com.apple.android.music.playback.queue.StreamTypeDetector.access$getTAG$cp()
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = r1.getType()
                java.util.Objects.toString(r0)
                java.util.Objects.toString(r1)
            L50:
                int r5 = r5 + r6
                goto L2f
            L52:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bb\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;", "", "canUnderstandStream", "", "body", "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DetectorInterface {
        boolean canUnderstandStream(java.lang.String r1, java.lang.String r2);

        com.apple.android.music.playback.queue.StreamTypeDetector.StreamType getType();
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3u8Detector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "<init>", "()V", "canUnderstandStream", "", "body", "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class M3u8Detector extends com.apple.android.music.playback.queue.StreamTypeDetector.BaseDetector {
        public M3u8Detector() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public boolean canUnderstandStream(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "contentType"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.CharSequence r2 = Gj.A.k0(r2)
                java.lang.String r2 = r2.toString()
                java.lang.String r3 = "#"
                java.lang.String r1 = r1.textOnly(r2, r3)
                java.lang.String r2 = "#ext"
                r3 = 1
                boolean r1 = Gj.w.E(r1, r2, r3)
                return r1
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public com.apple.android.music.playback.queue.StreamTypeDetector.StreamType getType() {
                r0 = this;
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U8
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3uDetector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "<init>", "()V", "canUnderstandStream", "", "body", "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class M3uDetector extends com.apple.android.music.playback.queue.StreamTypeDetector.BaseDetector {
        public M3uDetector() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public boolean canUnderstandStream(java.lang.String r4, java.lang.String r5) {
                r3 = this;
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "contentType"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.CharSequence r5 = Gj.A.k0(r5)
                java.lang.String r5 = r5.toString()
                java.lang.String r0 = "audio/x-mpegurl"
                r1 = 1
                boolean r5 = Gj.A.F(r5, r0, r1)
                java.lang.String r0 = ":/"
                if (r5 == 0) goto L31
                java.lang.CharSequence r5 = Gj.A.k0(r4)
                java.lang.String r5 = r5.toString()
                java.lang.String r5 = r3.textOnly(r5, r0)
                java.lang.String r2 = "http://"
                boolean r5 = Gj.w.E(r5, r2, r1)
                if (r5 != 0) goto L45
            L31:
                java.lang.CharSequence r4 = Gj.A.k0(r4)
                java.lang.String r4 = r4.toString()
                java.lang.String r3 = r3.textOnly(r4, r0)
                java.lang.String r4 = "https://"
                boolean r3 = Gj.w.E(r3, r4, r1)
                if (r3 == 0) goto L46
            L45:
                return r1
            L46:
                r3 = 0
                return r3
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public com.apple.android.music.playback.queue.StreamTypeDetector.StreamType getType() {
                r0 = this;
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$PlsDetector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "<init>", "()V", "canUnderstandStream", "", "body", "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlsDetector extends com.apple.android.music.playback.queue.StreamTypeDetector.BaseDetector {
        public PlsDetector() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public boolean canUnderstandStream(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "contentType"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.CharSequence r2 = Gj.A.k0(r2)
                java.lang.String r2 = r2.toString()
                java.lang.String r3 = "[]"
                java.lang.String r1 = r1.textOnly(r2, r3)
                java.lang.String r2 = "[playlist]"
                r3 = 1
                boolean r1 = Gj.w.E(r1, r2, r3)
                return r1
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public com.apple.android.music.playback.queue.StreamTypeDetector.StreamType getType() {
                r0 = this;
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.PLS
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$ShoutcastDetector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "<init>", "()V", "canUnderstandStream", "", "body", "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ShoutcastDetector extends com.apple.android.music.playback.queue.StreamTypeDetector.BaseDetector {
        public ShoutcastDetector() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public boolean canUnderstandStream(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r1 = "body"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "contentType"
                kotlin.jvm.internal.l.g(r3, r1)
                java.lang.CharSequence r1 = Gj.A.k0(r3)
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "audio"
                r0 = 1
                boolean r1 = Gj.A.F(r1, r2, r0)
                if (r1 == 0) goto L2c
                java.lang.CharSequence r1 = Gj.A.k0(r3)
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "audio/x-mpegurl"
                boolean r1 = Gj.A.F(r1, r2, r0)
                if (r1 != 0) goto L2c
                return r0
            L2c:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public com.apple.android.music.playback.queue.StreamTypeDetector.StreamType getType() {
                r0 = this;
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Shoutcast
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "M3U8", "M3U", "PLS", "Shoutcast", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum StreamType extends java.lang.Enum<com.apple.android.music.playback.queue.StreamTypeDetector.StreamType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.playback.queue.StreamTypeDetector.StreamType[] $VALUES = null;
        public static final com.apple.android.music.playback.queue.StreamTypeDetector.StreamType M3U = null;
        public static final com.apple.android.music.playback.queue.StreamTypeDetector.StreamType M3U8 = null;
        public static final com.apple.android.music.playback.queue.StreamTypeDetector.StreamType PLS = null;
        public static final com.apple.android.music.playback.queue.StreamTypeDetector.StreamType Shoutcast = null;
        public static final com.apple.android.music.playback.queue.StreamTypeDetector.StreamType Unknown = null;

        private static final /* synthetic */ com.apple.android.music.playback.queue.StreamTypeDetector.StreamType[] $values() {
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Unknown
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U8
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r2 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r3 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.PLS
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r4 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Shoutcast
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType[] r0 = new com.apple.android.music.playback.queue.StreamTypeDetector.StreamType[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = new com.apple.android.music.playback.queue.StreamTypeDetector$StreamType
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Unknown = r0
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = new com.apple.android.music.playback.queue.StreamTypeDetector$StreamType
                java.lang.String r1 = "M3U8"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U8 = r0
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = new com.apple.android.music.playback.queue.StreamTypeDetector$StreamType
                java.lang.String r1 = "M3U"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U = r0
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = new com.apple.android.music.playback.queue.StreamTypeDetector$StreamType
                java.lang.String r1 = "PLS"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.PLS = r0
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = new com.apple.android.music.playback.queue.StreamTypeDetector$StreamType
                java.lang.String r1 = "Shoutcast"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Shoutcast = r0
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType[] r0 = $values()
                com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.$ENTRIES = r0
                return
        }

        private StreamType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.playback.queue.StreamTypeDetector.StreamType> getEntries() {
                hi.a r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.playback.queue.StreamTypeDetector.StreamType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.queue.StreamTypeDetector$StreamType> r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = (com.apple.android.music.playback.queue.StreamTypeDetector.StreamType) r1
                return r1
        }

        public static com.apple.android.music.playback.queue.StreamTypeDetector.StreamType[] values() {
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType[] r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType[] r0 = (com.apple.android.music.playback.queue.StreamTypeDetector.StreamType[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.playback.queue.StreamTypeDetector$Companion r0 = new com.apple.android.music.playback.queue.StreamTypeDetector$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.StreamTypeDetector.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.playback.queue.StreamTypeDetector.TAG = r0
            return
    }

    public StreamTypeDetector() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.queue.StreamTypeDetector.TAG
            return r0
    }
}
