package wk;

import java.io.RandomAccessFile;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends AbstractC6720j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f82449d;

    public s(RandomAccessFile randomAccessFile) {
        this.f82449d = randomAccessFile;
    }

    @Override // wk.AbstractC6720j
    public final synchronized void a() {
        this.f82449d.close();
    }

    @Override // wk.AbstractC6720j
    public final synchronized int b(long j10, byte[] array, int i10, int i11) {
        kotlin.jvm.internal.l.g(array, "array");
        this.f82449d.seek(j10);
        int i12 = 0;
        while (i12 < i11) {
            int i13 = this.f82449d.read(array, i10, i11 - i12);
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

    @Override // wk.AbstractC6720j
    public final synchronized long c() {
        return this.f82449d.length();
    }
}
