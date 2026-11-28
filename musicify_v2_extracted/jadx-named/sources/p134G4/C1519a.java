package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import p047C3.C0497K;
import p521Z3.C8175E;
import p521Z3.C8188b;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: G4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1519a implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final C1520b f4739a = new C1520b(MimeTypes.AUDIO_AC3);

    /* JADX INFO: renamed from: b */
    public final C0497K f4740b = new C0497K(2786);

    /* JADX INFO: renamed from: c */
    public boolean f4741c;

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f4739a.mo2623d(interfaceC8202p, new InterfaceC1515K.c(0, 1));
        interfaceC8202p.endTracks();
        interfaceC8202p.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C8196j c8196j;
        int iM10710a;
        C0497K c0497k = new C0497K(10);
        int i10 = 0;
        while (true) {
            c8196j = (C8196j) interfaceC8201o;
            c8196j.peekFully(c0497k.f1631a, 0, 10, false);
            c0497k.m883N(0);
            if (c0497k.m873D() != 4801587) {
                break;
            }
            c0497k.m884O(3);
            int iM907z = c0497k.m907z();
            i10 += iM907z + 10;
            c8196j.m10725c(iM907z, false);
        }
        c8196j.f28491f = 0;
        c8196j.m10725c(i10, false);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            c8196j.peekFully(c0497k.f1631a, 0, 6, false);
            c0497k.m883N(0);
            if (c0497k.m877H() != 2935) {
                c8196j.f28491f = 0;
                i12++;
                if (i12 - i10 >= 8192) {
                    break;
                }
                c8196j.m10725c(i12, false);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                byte[] bArr = c0497k.f1631a;
                if (bArr.length < 6) {
                    iM10710a = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iM10710a = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b10 = bArr[4];
                    iM10710a = C8188b.m10710a((b10 & 192) >> 6, b10 & 63);
                }
                if (iM10710a == -1) {
                    break;
                }
                c8196j.m10725c(iM10710a - 6, false);
            }
        }
        return false;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        C0497K c0497k = this.f4740b;
        int i10 = ((C8196j) interfaceC8201o).read(c0497k.f1631a, 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        c0497k.m883N(0);
        c0497k.m882M(i10);
        boolean z10 = this.f4741c;
        C1520b c1520b = this.f4739a;
        if (!z10) {
            c1520b.f4755n = 0L;
            this.f4741c = true;
        }
        c1520b.mo2621b(c0497k);
        return 0;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f4741c = false;
        this.f4739a.seek();
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
