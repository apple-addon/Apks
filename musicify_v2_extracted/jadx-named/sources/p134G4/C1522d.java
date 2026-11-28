package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import p047C3.C0497K;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: G4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1522d implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final C1523e f4756a = new C1523e(null, 0, MimeTypes.AUDIO_AC4);

    /* JADX INFO: renamed from: b */
    public final C0497K f4757b = new C0497K(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);

    /* JADX INFO: renamed from: c */
    public boolean f4758c;

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f4756a.mo2623d(interfaceC8202p, new InterfaceC1515K.c(0, 1));
        interfaceC8202p.endTracks();
        interfaceC8202p.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C8196j c8196j;
        int i10;
        C0497K c0497k = new C0497K(10);
        int i11 = 0;
        while (true) {
            c8196j = (C8196j) interfaceC8201o;
            c8196j.peekFully(c0497k.f1631a, 0, 10, false);
            c0497k.m883N(0);
            if (c0497k.m873D() != 4801587) {
                break;
            }
            c0497k.m884O(3);
            int iM907z = c0497k.m907z();
            i11 += iM907z + 10;
            c8196j.m10725c(iM907z, false);
        }
        c8196j.f28491f = 0;
        c8196j.m10725c(i11, false);
        int i12 = 0;
        int i13 = i11;
        while (true) {
            int i14 = 7;
            c8196j.peekFully(c0497k.f1631a, 0, 7, false);
            c0497k.m883N(0);
            int iM877H = c0497k.m877H();
            if (iM877H == 44096 || iM877H == 44097) {
                i12++;
                if (i12 >= 4) {
                    return true;
                }
                byte[] bArr = c0497k.f1631a;
                if (bArr.length < 7) {
                    i10 = -1;
                } else {
                    int i15 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i15 == 65535) {
                        i15 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i14 = 4;
                    }
                    if (iM877H == 44097) {
                        i14 += 2;
                    }
                    i10 = i15 + i14;
                }
                if (i10 == -1) {
                    break;
                }
                c8196j.m10725c(i10 - 7, false);
            } else {
                c8196j.f28491f = 0;
                i13++;
                if (i13 - i11 >= 8192) {
                    break;
                }
                c8196j.m10725c(i13, false);
                i12 = 0;
            }
        }
        return false;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        C0497K c0497k = this.f4757b;
        int i10 = ((C8196j) interfaceC8201o).read(c0497k.f1631a, 0, C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        if (i10 == -1) {
            return -1;
        }
        c0497k.m883N(0);
        c0497k.m882M(i10);
        boolean z10 = this.f4758c;
        C1523e c1523e = this.f4756a;
        if (!z10) {
            c1523e.f4772n = 0L;
            this.f4758c = true;
        }
        c1523e.mo2621b(c0497k);
        return 0;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f4758c = false;
        this.f4756a.seek();
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
