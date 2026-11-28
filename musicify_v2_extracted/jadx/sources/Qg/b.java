package Qg;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Objects;
import p146ge.q;
import p146ge.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f15829b;

    public b(q qVar, r rVar) {
        this.f15828a = rVar;
        Objects.requireNonNull(qVar);
        this.f15829b = qVar;
    }

    public static b c(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new b(channel, fileLockLock);
                } catch (IOException | Error | OverlappingFileLockException unused) {
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException unused4) {
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException unused5) {
            channel = null;
            fileLockLock = null;
        }
    }

    @Override // p146ge.r
    public void a(String str, long j10, int i10, G.b bVar, long j11, long j12) {
        ((q) this.f15829b).f58797g = null;
        r rVar = (r) this.f15828a;
        if (rVar != null) {
            rVar.a(str, j10, i10, bVar, j11, j12);
        }
    }

    @Override // p146ge.r
    public void b(String str, long j10, long j11, long j12) {
        r rVar = (r) this.f15828a;
        if (rVar != null) {
            rVar.b(str, j10, j11, j12);
        }
    }

    public void d() {
        try {
            ((FileLock) this.f15829b).release();
            ((FileChannel) this.f15828a).close();
        } catch (IOException unused) {
        }
    }

    public b() {
        this.f15828a = new B0.c(0, new Reference[16]);
        this.f15829b = new ReferenceQueue();
    }

    public b(FileChannel fileChannel, FileLock fileLock) {
        this.f15828a = fileChannel;
        this.f15829b = fileLock;
    }
}
