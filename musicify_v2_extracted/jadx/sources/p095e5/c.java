package p095e5;

import F9.j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileChannel f57121b;

    public c(String filename) {
        l.g(filename, "filename");
        this.f57120a = filename.concat(".lck");
    }

    public final void a() throws IOException {
        String str = this.f57120a;
        if (this.f57121b != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f57121b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th2) {
            FileChannel fileChannel = this.f57121b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f57121b = null;
            throw new IllegalStateException(j.c("Unable to lock file: '", str, "'."), th2);
        }
    }
}
