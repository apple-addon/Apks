package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import p047C3.C0495I;
import p047C3.C0497K;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: G4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1525g implements InterfaceC8200n {

    /* JADX INFO: renamed from: c */
    public final C0497K f4776c;

    /* JADX INFO: renamed from: d */
    public final C0495I f4777d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8202p f4778e;

    /* JADX INFO: renamed from: f */
    public long f4779f;

    /* JADX INFO: renamed from: h */
    public boolean f4781h;

    /* JADX INFO: renamed from: i */
    public boolean f4782i;

    /* JADX INFO: renamed from: a */
    public final C1526h f4774a = new C1526h(null, MimeTypes.AUDIO_AAC, 0, true);

    /* JADX INFO: renamed from: b */
    public final C0497K f4775b = new C0497K(C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);

    /* JADX INFO: renamed from: g */
    public long f4780g = -1;

    public C1525g() {
        C0497K c0497k = new C0497K(10);
        this.f4776c = c0497k;
        byte[] bArr = c0497k.f1631a;
        this.f4777d = new C0495I(bArr, bArr.length);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f4778e = interfaceC8202p;
        this.f4774a.mo2623d(interfaceC8202p, new InterfaceC1515K.c(0, 1));
        interfaceC8202p.endTracks();
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C8196j c8196j = (C8196j) interfaceC8201o;
        int i10 = 0;
        while (true) {
            C0497K c0497k = this.f4776c;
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
        if (this.f4780g == -1) {
            this.f4780g = i10;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = 0;
        do {
            C0497K c0497k2 = this.f4776c;
            c8196j.peekFully(c0497k2.f1631a, 0, 2, false);
            c0497k2.m883N(0);
            if ((c0497k2.m877H() & 65526) == 65520) {
                i12++;
                if (i12 >= 4 && i13 > 188) {
                    return true;
                }
                c8196j.peekFully(c0497k2.f1631a, 0, 4, false);
                C0495I c0495i = this.f4777d;
                c0495i.m861m(14);
                int iM855g = c0495i.m855g(13);
                if (iM855g <= 6) {
                    i11++;
                    c8196j.f28491f = 0;
                    c8196j.m10725c(i11, false);
                } else {
                    c8196j.m10725c(iM855g - 6, false);
                    i13 += iM855g;
                }
            } else {
                i11++;
                c8196j.f28491f = 0;
                c8196j.m10725c(i11, false);
            }
            i12 = 0;
            i13 = 0;
        } while (i11 - i10 < 8192);
        return false;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        this.f4778e.getClass();
        long j10 = ((C8196j) interfaceC8201o).f28488c;
        C0497K c0497k = this.f4775b;
        int i10 = ((C8196j) interfaceC8201o).read(c0497k.f1631a, 0, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
        boolean z10 = i10 == -1;
        if (!this.f4782i) {
            this.f4778e.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
            this.f4782i = true;
        }
        if (z10) {
            return -1;
        }
        c0497k.m883N(0);
        c0497k.m882M(i10);
        boolean z11 = this.f4781h;
        C1526h c1526h = this.f4774a;
        if (!z11) {
            c1526h.f4804u = this.f4779f;
            this.f4781h = true;
        }
        c1526h.mo2621b(c0497k);
        return 0;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f4781h = false;
        this.f4774a.seek();
        this.f4779f = j11;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
