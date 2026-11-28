package p939wk;

import java.io.RandomAccessFile;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24755s extends AbstractC24746j {

    /* JADX INFO: renamed from: d */
    public final RandomAccessFile f84294d;

    public C24755s(RandomAccessFile randomAccessFile) {
        this.f84294d = randomAccessFile;
    }

    @Override // p939wk.AbstractC24746j
    /* JADX INFO: renamed from: a */
    public final synchronized void mo30822a() {
        this.f84294d.close();
    }

    @Override // p939wk.AbstractC24746j
    /* JADX INFO: renamed from: b */
    public final synchronized int mo30823b(long j10, byte[] array, int i10, int i11) {
        C19981l.m26525g(array, "array");
        this.f84294d.seek(j10);
        int i12 = 0;
        while (i12 < i11) {
            int i13 = this.f84294d.read(array, i10, i11 - i12);
            if (i13 == -1) {
                if (i12 != 0) {
                    break;
                }
                return -1;
            }
            i12 += i13;
        }
        return i12;
    }

    @Override // p939wk.AbstractC24746j
    /* JADX INFO: renamed from: c */
    public final synchronized long mo30824c() {
        return this.f84294d.length();
    }
}
