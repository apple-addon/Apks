package p846r5;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: r5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22916a {

    /* JADX INFO: renamed from: e */
    public static final HashMap f76543e = new HashMap();

    /* JADX INFO: renamed from: a */
    public final boolean f76544a;

    /* JADX INFO: renamed from: b */
    public final File f76545b;

    /* JADX INFO: renamed from: c */
    public final Lock f76546c;

    /* JADX INFO: renamed from: d */
    public FileChannel f76547d;

    public C22916a(String str, File file, boolean z10) {
        Lock lock;
        this.f76544a = z10;
        this.f76545b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = f76543e;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f76546c = lock;
    }

    /* JADX INFO: renamed from: a */
    public final void m29257a(boolean z10) {
        this.f76546c.lock();
        if (z10) {
            File file = this.f76545b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f76547d = channel;
            } catch (IOException unused) {
                this.f76547d = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29258b() {
        try {
            FileChannel fileChannel = this.f76547d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f76546c.unlock();
    }
}
