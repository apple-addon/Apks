package p780nd;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.OutputStream;
import java.util.LinkedList;
import p025B3.C0230b;

/* JADX INFO: renamed from: nd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20799c extends OutputStream {

    /* JADX INFO: renamed from: f */
    public static final byte[] f67519f = new byte[0];

    /* JADX INFO: renamed from: a */
    public final C20797a f67520a;

    /* JADX INFO: renamed from: b */
    public final LinkedList<byte[]> f67521b = new LinkedList<>();

    /* JADX INFO: renamed from: c */
    public int f67522c;

    /* JADX INFO: renamed from: d */
    public byte[] f67523d;

    /* JADX INFO: renamed from: e */
    public int f67524e;

    public C20799c(C20797a c20797a) {
        this.f67520a = c20797a;
        this.f67523d = c20797a == null ? new byte[500] : c20797a.m27376a(2);
    }

    /* JADX INFO: renamed from: a */
    public final void m27379a() {
        int length = this.f67522c + this.f67523d.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.f67522c = length;
        int iMax = Math.max(length >> 1, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        if (iMax > 262144) {
            iMax = 262144;
        }
        this.f67521b.add(this.f67523d);
        this.f67523d = new byte[iMax];
        this.f67524e = 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m27380b(int i10) {
        if (this.f67524e >= this.f67523d.length) {
            m27379a();
        }
        byte[] bArr = this.f67523d;
        int i11 = this.f67524e;
        this.f67524e = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m27381c() {
        int i10 = this.f67522c + this.f67524e;
        if (i10 == 0) {
            return f67519f;
        }
        byte[] bArr = new byte[i10];
        LinkedList<byte[]> linkedList = this.f67521b;
        int i11 = 0;
        for (byte[] bArr2 : linkedList) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i11, length);
            i11 += length;
        }
        System.arraycopy(this.f67523d, 0, bArr, i11, this.f67524e);
        int i12 = i11 + this.f67524e;
        if (i12 != i10) {
            throw new RuntimeException(C0230b.m479a("Internal error: total len assumed to be ", i10, ", copied ", i12, " bytes"));
        }
        if (!linkedList.isEmpty()) {
            reset();
        }
        return bArr;
    }

    public final void reset() {
        this.f67522c = 0;
        this.f67524e = 0;
        LinkedList<byte[]> linkedList = this.f67521b;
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
            int iMin = Math.min(this.f67523d.length - this.f67524e, i11);
            if (iMin > 0) {
                System.arraycopy(bArr, i10, this.f67523d, this.f67524e, iMin);
                i10 += iMin;
                this.f67524e += iMin;
                i11 -= iMin;
            }
            if (i11 <= 0) {
                return;
            } else {
                m27379a();
            }
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        m27380b(i10);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
    }
}
