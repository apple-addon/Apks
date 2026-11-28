package p352Qg;

import android.content.Context;
import ge.C18747q;
import ge.InterfaceC18748r;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Objects;
import p022B0.C0212c;
import p129G.C1477b;

/* JADX INFO: renamed from: Qg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4791b implements InterfaceC18748r {

    /* JADX INFO: renamed from: a */
    public final Object f16024a;

    /* JADX INFO: renamed from: b */
    public final Object f16025b;

    public C4791b(C18747q c18747q, InterfaceC18748r interfaceC18748r) {
        this.f16024a = interfaceC18748r;
        Objects.requireNonNull(c18747q);
        this.f16025b = c18747q;
    }

    /* JADX INFO: renamed from: c */
    public static C4791b m7069c(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new C4791b(channel, fileLockLock);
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

    @Override // ge.InterfaceC18748r
    /* JADX INFO: renamed from: a */
    public void mo7070a(String str, long j10, int i10, C1477b c1477b, long j11, long j12) {
        ((C18747q) this.f16025b).f60355g = null;
        InterfaceC18748r interfaceC18748r = (InterfaceC18748r) this.f16024a;
        if (interfaceC18748r != null) {
            interfaceC18748r.mo7070a(str, j10, i10, c1477b, j11, j12);
        }
    }

    @Override // ge.InterfaceC18748r
    /* JADX INFO: renamed from: b */
    public void mo7071b(String str, long j10, long j11, long j12) {
        InterfaceC18748r interfaceC18748r = (InterfaceC18748r) this.f16024a;
        if (interfaceC18748r != null) {
            interfaceC18748r.mo7071b(str, j10, j11, j12);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7072d() {
        try {
            ((FileLock) this.f16025b).release();
            ((FileChannel) this.f16024a).close();
        } catch (IOException unused) {
        }
    }

    public C4791b() {
        this.f16024a = new C0212c(0, new Reference[16]);
        this.f16025b = new ReferenceQueue();
    }

    public C4791b(FileChannel fileChannel, FileLock fileLock) {
        this.f16024a = fileChannel;
        this.f16025b = fileLock;
    }
}
