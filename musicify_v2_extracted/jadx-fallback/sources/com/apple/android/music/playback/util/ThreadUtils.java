package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/playback/util/ThreadUtils;", "", "<init>", "()V", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThreadUtils {
    public static final com.apple.android.music.playback.util.ThreadUtils.Companion Companion = null;
    private static final java.lang.String TAG = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u0005R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/util/ThreadUtils$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "dumpAllThreads", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final java.lang.String dumpAllThreads() {
                r8 = this;
                java.util.Map r0 = java.lang.Thread.getAllStackTraces()
                kotlin.jvm.internal.l.d(r0)
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
                java.lang.String r1 = "====================================================\nDUMP ALL THREADS\n"
            L11:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L5f
                java.lang.Object r2 = r0.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                java.lang.Thread r3 = (java.lang.Thread) r3
                java.lang.Object r2 = r2.getValue()
                java.lang.StackTraceElement[] r2 = (java.lang.StackTraceElement[]) r2
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r1)
                r4.append(r3)
                java.lang.String r1 = "\n"
                r4.append(r1)
                java.lang.String r3 = r4.toString()
                int r4 = r2.length
                r5 = 0
            L3f:
                if (r5 >= r4) goto L5d
                r6 = r2[r5]
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                r7.append(r3)
                java.lang.String r3 = "\t"
                r7.append(r3)
                r7.append(r6)
                r7.append(r1)
                java.lang.String r3 = r7.toString()
                int r5 = r5 + 1
                goto L3f
            L5d:
                r1 = r3
                goto L11
            L5f:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r1)
                java.lang.String r1 = "====================================================\n"
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.getTAG()
                return r0
        }

        public final java.lang.String getTAG() {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.playback.util.ThreadUtils.access$getTAG$cp()
                return r0
        }
    }

    static {
            com.apple.android.music.playback.util.ThreadUtils$Companion r0 = new com.apple.android.music.playback.util.ThreadUtils$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.util.ThreadUtils.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.playback.util.ThreadUtils.TAG = r0
            return
    }

    public ThreadUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.util.ThreadUtils.TAG
            return r0
    }
}
