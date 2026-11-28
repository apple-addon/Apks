package com.apple.android.music.playback.util;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p195J3.C2456G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/playback/util/FileUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "writeToFile", "", "filename", "", "data", "", "readFromFile", "createDirectoryIfNeeded", "diretory", "deleteFile", "filePath", "createFile", "writeToFileInternal", "readFromFileInternal", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FileUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;
    private final Context context;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/playback/util/FileUtils$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final String getTAG() {
            return FileUtils.TAG;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    public FileUtils(Context context) {
        C19981l.m26525g(context, "context");
        this.context = context;
    }

    private final void createFile(String filename) {
        File file = new File(filename);
        if (file.exists() || !file.createNewFile()) {
            return;
        }
        file.setWritable(true);
        file.setReadable(true);
    }

    private final byte[] readFromFileInternal(String filename) throws IOException {
        byte[] bArr = new byte[0];
        File file = new File(filename);
        if (!file.exists() || !file.isFile()) {
            return bArr;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArrM2182G = C1255m.m2182G(fileInputStream);
        fileInputStream.close();
        return bArrM2182G;
    }

    private final void writeToFileInternal(String filename, byte[] data) throws IOException {
        File file = new File(filename);
        if (file.exists() && file.isFile()) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(data);
            fileOutputStream.close();
        }
    }

    public final void createDirectoryIfNeeded(String diretory) {
        C19981l.m26525g(diretory, "diretory");
        File file = new File(diretory);
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    public final void deleteFile(String filePath) {
        C19981l.m26525g(filePath, "filePath");
        File file = new File(filePath);
        if (file.exists() && file.isFile()) {
            file.delete();
        }
    }

    public final byte[] readFromFile(String filename) {
        C19981l.m26525g(filename, "filename");
        if (this.context.getFilesDir().exists()) {
            return readFromFileInternal(filename);
        }
        Objects.toString(this.context.getFilesDir());
        throw new RuntimeException(C2456G.m3868b(this.context.getFilesDir(), "readFromFile() ERROR INVALID directory: "));
    }

    public final void writeToFile(String filename, byte[] data) throws IOException {
        C19981l.m26525g(filename, "filename");
        C19981l.m26525g(data, "data");
        if (!this.context.getFilesDir().exists()) {
            Objects.toString(this.context.getFilesDir());
            throw new RuntimeException(C2456G.m3868b(this.context.getFilesDir(), "writeToFile() ERROR INVALID directory: "));
        }
        createFile(filename);
        writeToFileInternal(filename, data);
    }
}
