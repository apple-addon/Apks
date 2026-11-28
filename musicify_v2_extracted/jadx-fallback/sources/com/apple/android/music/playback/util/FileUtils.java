package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/playback/util/FileUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "writeToFile", "", "filename", "", "data", "", "readFromFile", "createDirectoryIfNeeded", "diretory", "deleteFile", "filePath", "createFile", "writeToFileInternal", "readFromFileInternal", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileUtils {
    public static final com.apple.android.music.playback.util.FileUtils.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final android.content.Context context;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/util/FileUtils$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final java.lang.String getTAG() {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.playback.util.FileUtils.access$getTAG$cp()
                return r0
        }
    }

    static {
            com.apple.android.music.playback.util.FileUtils$Companion r0 = new com.apple.android.music.playback.util.FileUtils$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.util.FileUtils.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.playback.util.FileUtils.TAG = r0
            return
    }

    public FileUtils(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.context = r2
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.util.FileUtils.TAG
            return r0
    }

    private final void createFile(java.lang.String r1) {
            r0 = this;
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L19
            boolean r1 = r0.createNewFile()
            if (r1 != 0) goto L12
            return
        L12:
            r1 = 1
            r0.setWritable(r1)
            r0.setReadable(r1)
        L19:
            return
    }

    private final byte[] readFromFileInternal(java.lang.String r2) {
            r1 = this;
            r1 = 0
            byte[] r1 = new byte[r1]
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L21
            boolean r2 = r0.isFile()
            if (r2 == 0) goto L21
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r0)
            byte[] r2 = F3.m.G(r1)
            r1.close()
            return r2
        L21:
            return r1
    }

    private final void writeToFileInternal(java.lang.String r1, byte[] r2) {
            r0 = this;
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L1c
            boolean r1 = r0.isFile()
            if (r1 == 0) goto L1c
            java.io.FileOutputStream r1 = new java.io.FileOutputStream
            r1.<init>(r0)
            r1.write(r2)
            r1.close()
        L1c:
            return
    }

    public final void createDirectoryIfNeeded(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "diretory"
            kotlin.jvm.internal.l.g(r1, r0)
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L13
            r0.mkdir()
        L13:
            return
    }

    public final void deleteFile(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.l.g(r1, r0)
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 == 0) goto L19
            boolean r1 = r0.isFile()
            if (r1 == 0) goto L19
            r0.delete()
        L19:
            return
    }

    public final byte[] readFromFile(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "filename"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.Context r0 = r1.context
            java.io.File r0 = r0.getFilesDir()
            boolean r0 = r0.exists()
            if (r0 == 0) goto L16
            byte[] r1 = r1.readFromFileInternal(r2)
            return r1
        L16:
            android.content.Context r2 = r1.context
            java.io.File r2 = r2.getFilesDir()
            java.util.Objects.toString(r2)
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            android.content.Context r1 = r1.context
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r0 = "readFromFile() ERROR INVALID directory: "
            java.lang.String r1 = J3.G.b(r1, r0)
            r2.<init>(r1)
            throw r2
    }

    public final void writeToFile(java.lang.String r2, byte[] r3) {
            r1 = this;
            java.lang.String r0 = "filename"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r3, r0)
            android.content.Context r0 = r1.context
            java.io.File r0 = r0.getFilesDir()
            boolean r0 = r0.exists()
            if (r0 == 0) goto L1d
            r1.createFile(r2)
            r1.writeToFileInternal(r2, r3)
            return
        L1d:
            android.content.Context r2 = r1.context
            java.io.File r2 = r2.getFilesDir()
            java.util.Objects.toString(r2)
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            android.content.Context r1 = r1.context
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r3 = "writeToFile() ERROR INVALID directory: "
            java.lang.String r1 = J3.G.b(r1, r3)
            r2.<init>(r1)
            throw r2
    }
}
