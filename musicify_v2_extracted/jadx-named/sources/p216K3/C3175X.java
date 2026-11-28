package p216K3;

import java.nio.ByteBuffer;
import p003A3.AbstractC0058m;
import p003A3.InterfaceC0057l;
import p047C3.C0519d0;

/* JADX INFO: renamed from: K3.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3175X extends AbstractC0058m {

    /* JADX INFO: renamed from: i */
    public int f10424i;

    /* JADX INFO: renamed from: j */
    public int f10425j;

    /* JADX INFO: renamed from: k */
    public boolean f10426k;

    /* JADX INFO: renamed from: l */
    public int f10427l;

    /* JADX INFO: renamed from: m */
    public byte[] f10428m;

    /* JADX INFO: renamed from: n */
    public int f10429n;

    /* JADX INFO: renamed from: o */
    public long f10430o;

    @Override // p003A3.InterfaceC0057l
    /* JADX INFO: renamed from: b */
    public final long mo149b(long j10) {
        return Math.max(0L, j10 - C0519d0.m975T(this.f170b.f164a, this.f10425j + this.f10424i));
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: d */
    public final InterfaceC0057l.a mo151d(InterfaceC0057l.a aVar) throws InterfaceC0057l.c {
        if (!C0519d0.m964I(aVar.f166c)) {
            throw new InterfaceC0057l.c(aVar);
        }
        this.f10426k = true;
        return (this.f10424i == 0 && this.f10425j == 0) ? InterfaceC0057l.a.f163e : aVar;
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: e */
    public final void mo152e() {
        if (this.f10426k) {
            this.f10426k = false;
            int i10 = this.f10425j;
            int i11 = this.f170b.f167d;
            this.f10428m = new byte[i10 * i11];
            this.f10427l = this.f10424i * i11;
        }
        this.f10429n = 0;
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: f */
    public final void mo153f() {
        if (this.f10426k) {
            int i10 = this.f10429n;
            if (i10 > 0) {
                this.f10430o += (long) (i10 / this.f170b.f167d);
            }
            this.f10429n = 0;
        }
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: g */
    public final void mo154g() {
        this.f10428m = C0519d0.f1718f;
    }

    @Override // p003A3.AbstractC0058m, p003A3.InterfaceC0057l
    public final ByteBuffer getOutput() {
        int i10;
        if (super.isEnded() && (i10 = this.f10429n) > 0) {
            m155h(i10).put(this.f10428m, 0, this.f10429n).flip();
            this.f10429n = 0;
        }
        return super.getOutput();
    }

    @Override // p003A3.AbstractC0058m, p003A3.InterfaceC0057l
    public final boolean isEnded() {
        return super.isEnded() && this.f10429n == 0;
    }

    @Override // p003A3.InterfaceC0057l
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f10427l);
        this.f10430o += (long) (iMin / this.f170b.f167d);
        this.f10427l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f10427l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f10429n + i11) - this.f10428m.length;
        ByteBuffer byteBufferM155h = m155h(length);
        int iM996j = C0519d0.m996j(length, 0, this.f10429n);
        byteBufferM155h.put(this.f10428m, 0, iM996j);
        int iM996j2 = C0519d0.m996j(length - iM996j, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iM996j2);
        byteBufferM155h.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iM996j2;
        int i13 = this.f10429n - iM996j;
        this.f10429n = i13;
        byte[] bArr = this.f10428m;
        System.arraycopy(bArr, iM996j, bArr, 0, i13);
        byteBuffer.get(this.f10428m, this.f10429n, i12);
        this.f10429n += i12;
        byteBufferM155h.flip();
    }
}
