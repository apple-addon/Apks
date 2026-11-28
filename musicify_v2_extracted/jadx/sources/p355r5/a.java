package p355r5;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f74821e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f74822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f74823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f74824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileChannel f74825d;

    public a(String str, File file, boolean z10) {
        Lock lock;
        this.f74822a = z10;
        this.f74823b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = f74821e;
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
        this.f74824c = lock;
    }

    public final void a(boolean z10) {
        this.f74824c.lock();
        if (z10) {
            File file = this.f74823b;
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
                this.f74825d = channel;
            } catch (IOException unused) {
                this.f74825d = null;
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f74825d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f74824c.unlock();
    }
}
