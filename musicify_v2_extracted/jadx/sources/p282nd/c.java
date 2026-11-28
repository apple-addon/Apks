package p282nd;

import B3.b;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f65863f = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f65864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList<byte[]> f65865b = new LinkedList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f65867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65868e;

    public c(a aVar) {
        this.f65864a = aVar;
        this.f65867d = aVar == null ? new byte[500] : aVar.a(2);
    }

    public final void a() {
        int length = this.f65866c + this.f65867d.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.f65866c = length;
        int iMax = Math.max(length >> 1, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        if (iMax > 262144) {
            iMax = 262144;
        }
        this.f65865b.add(this.f65867d);
        this.f65867d = new byte[iMax];
        this.f65868e = 0;
    }

    public final void b(int i10) {
        if (this.f65868e >= this.f65867d.length) {
            a();
        }
        byte[] bArr = this.f65867d;
        int i11 = this.f65868e;
        this.f65868e = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    public final byte[] c() {
        int i10 = this.f65866c + this.f65868e;
        if (i10 == 0) {
            return f65863f;
        }
        byte[] bArr = new byte[i10];
        LinkedList<byte[]> linkedList = this.f65865b;
        int i11 = 0;
        for (byte[] bArr2 : linkedList) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i11, length);
            i11 += length;
        }
        System.arraycopy(this.f65867d, 0, bArr, i11, this.f65868e);
        int i12 = i11 + this.f65868e;
        if (i12 != i10) {
            throw new RuntimeException(b.a("Internal error: total len assumed to be ", i10, ", copied ", i12, " bytes"));
        }
        if (!linkedList.isEmpty()) {
            reset();
        }
        return bArr;
    }

    public final void reset() {
        this.f65866c = 0;
        this.f65868e = 0;
        LinkedList<byte[]> linkedList = this.f65865b;
        if (linkedList.isEmpty()) {
            return;
        }
        linkedList.clear();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        while (true) {
            int iMin = Math.min(this.f65867d.length - this.f65868e, i11);
            if (iMin > 0) {
                System.arraycopy(bArr, i10, this.f65867d, this.f65868e, iMin);
                i10 += iMin;
                this.f65868e += iMin;
                i11 -= iMin;
            }
            if (i11 <= 0) {
                return;
            } else {
                a();
            }
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        b(i10);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
    }
}
