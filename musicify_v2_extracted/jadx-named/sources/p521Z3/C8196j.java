package p521Z3;

import com.google.android.exoplayer2.C16311C;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p047C3.C0519d0;
import p112F3.InterfaceC1248f;
import p987z3.C25745x;

/* JADX INFO: renamed from: Z3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8196j implements InterfaceC8201o {

    /* JADX INFO: renamed from: b */
    public final InterfaceC1248f f28487b;

    /* JADX INFO: renamed from: c */
    public final long f28488c;

    /* JADX INFO: renamed from: d */
    public long f28489d;

    /* JADX INFO: renamed from: f */
    public int f28491f;

    /* JADX INFO: renamed from: g */
    public int f28492g;

    /* JADX INFO: renamed from: e */
    public byte[] f28490e = new byte[C16311C.DEFAULT_BUFFER_SEGMENT_SIZE];

    /* JADX INFO: renamed from: a */
    public final byte[] f28486a = new byte[4096];

    static {
        C25745x.m32169a("media3.extractor");
    }

    public C8196j(InterfaceC1248f interfaceC1248f, long j10, long j11) {
        this.f28487b = interfaceC1248f;
        this.f28489d = j10;
        this.f28488c = j11;
    }

    @Override // p521Z3.InterfaceC8201o
    public final void advancePeekPosition(int i10) throws IOException {
        m10725c(i10, false);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10725c(int i10, boolean z10) throws IOException {
        m10726d(i10);
        int iM10728f = this.f28492g - this.f28491f;
        while (iM10728f < i10) {
            C8196j c8196j = this;
            int i11 = i10;
            boolean z11 = z10;
            iM10728f = c8196j.m10728f(this.f28490e, this.f28491f, i11, iM10728f, z11);
            if (iM10728f == -1) {
                return false;
            }
            c8196j.f28492g = c8196j.f28491f + iM10728f;
            this = c8196j;
            i10 = i11;
            z10 = z11;
        }
        this.f28491f += i10;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m10726d(int i10) {
        int i11 = this.f28491f + i10;
        byte[] bArr = this.f28490e;
        if (i11 > bArr.length) {
            this.f28490e = Arrays.copyOf(this.f28490e, C0519d0.m996j(bArr.length * 2, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE + i11, i11 + 524288));
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m10727e(byte[] bArr, int i10, int i11) throws IOException {
        C8196j c8196j;
        int iMin;
        m10726d(i11);
        int i12 = this.f28492g;
        int i13 = this.f28491f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            c8196j = this;
            iMin = c8196j.m10728f(this.f28490e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c8196j.f28492g += iMin;
        } else {
            c8196j = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(c8196j.f28490e, c8196j.f28491f, bArr, i10, iMin);
        c8196j.f28491f += iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: f */
    public final int m10728f(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f28487b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: g */
    public final int m10729g(int i10) throws IOException {
        C8196j c8196j;
        int iMin = Math.min(this.f28492g, i10);
        m10731i(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f28486a;
            c8196j = this;
            iMin = c8196j.m10728f(bArr, 0, Math.min(i10, bArr.length), 0, true);
        } else {
            c8196j = this;
        }
        if (iMin != -1) {
            c8196j.f28489d += (long) iMin;
        }
        return iMin;
    }

    @Override // p521Z3.InterfaceC8201o
    public final long getLength() {
        return this.f28488c;
    }

    @Override // p521Z3.InterfaceC8201o
    public final long getPeekPosition() {
        return this.f28489d + ((long) this.f28491f);
    }

    @Override // p521Z3.InterfaceC8201o
    public final long getPosition() {
        return this.f28489d;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m10730h(int i10, boolean z10) throws IOException {
        int iMin = Math.min(this.f28492g, i10);
        m10731i(iMin);
        int iM10728f = iMin;
        while (iM10728f < i10 && iM10728f != -1) {
            byte[] bArr = this.f28486a;
            iM10728f = m10728f(bArr, -iM10728f, Math.min(i10, bArr.length + iM10728f), iM10728f, z10);
        }
        if (iM10728f != -1) {
            this.f28489d += (long) iM10728f;
        }
        return iM10728f != -1;
    }

    /* JADX INFO: renamed from: i */
    public final void m10731i(int i10) {
        int i11 = this.f28492g - i10;
        this.f28492g = i11;
        this.f28491f = 0;
        byte[] bArr = this.f28490e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[C16311C.DEFAULT_BUFFER_SEGMENT_SIZE + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f28490e = bArr2;
    }

    @Override // p521Z3.InterfaceC8201o
    public final boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!m10725c(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f28490e, this.f28491f - i11, bArr, i10, i11);
        return true;
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        C8196j c8196j;
        int i12 = this.f28492g;
        int iM10728f = 0;
        if (i12 != 0) {
            int iMin = Math.min(i12, i11);
            System.arraycopy(this.f28490e, 0, bArr, i10, iMin);
            m10731i(iMin);
            iM10728f = iMin;
        }
        if (iM10728f == 0) {
            c8196j = this;
            iM10728f = c8196j.m10728f(bArr, i10, i11, 0, true);
        } else {
            c8196j = this;
        }
        if (iM10728f != -1) {
            c8196j.f28489d += (long) iM10728f;
        }
        return iM10728f;
    }

    @Override // p521Z3.InterfaceC8201o
    public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
        readFully(bArr, i10, i11, false);
    }

    @Override // p521Z3.InterfaceC8201o
    public final void resetPeekPosition() {
        this.f28491f = 0;
    }

    @Override // p521Z3.InterfaceC8201o
    public final void skipFully(int i10) throws IOException {
        m10730h(i10, false);
    }

    @Override // p521Z3.InterfaceC8201o
    public final boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iMin;
        int i12 = this.f28492g;
        if (i12 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i12, i11);
            System.arraycopy(this.f28490e, 0, bArr, i10, iMin);
            m10731i(iMin);
        }
        int iM10728f = iMin;
        while (iM10728f < i11 && iM10728f != -1) {
            iM10728f = m10728f(bArr, i10, i11, iM10728f, z10);
        }
        if (iM10728f != -1) {
            this.f28489d += (long) iM10728f;
        }
        return iM10728f != -1;
    }

    @Override // p521Z3.InterfaceC8201o
    public final void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        peekFully(bArr, i10, i11, false);
    }
}
