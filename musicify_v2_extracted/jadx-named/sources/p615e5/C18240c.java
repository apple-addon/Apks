package p615e5;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: e5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18240c {

    /* JADX INFO: renamed from: a */
    public final String f58635a;

    /* JADX INFO: renamed from: b */
    public FileChannel f58636b;

    public C18240c(String filename) {
        C19981l.m26525g(filename, "filename");
        this.f58635a = filename.concat(".lck");
    }

    /* JADX INFO: renamed from: a */
    public final void m24253a() throws IOException {
        String str = this.f58635a;
        if (this.f58636b != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f58636b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th2) {
            FileChannel fileChannel = this.f58636b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f58636b = null;
            throw new IllegalStateException(C1364j.m2297c("Unable to lock file: '", str, "'."), th2);
        }
    }
}
