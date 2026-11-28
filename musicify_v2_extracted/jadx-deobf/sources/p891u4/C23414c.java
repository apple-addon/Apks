package p891u4;

import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;
import p047C3.C0497K;
import p047C3.C0519d0;
import p521Z3.C8175E;
import p521Z3.C8186P;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: u4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23414c implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public InterfaceC8202p f78182a;

    /* JADX INFO: renamed from: b */
    public AbstractC23419h f78183b;

    /* JADX INFO: renamed from: c */
    public boolean f78184c;

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f78182a = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        try {
            return m29706f((C8196j) interfaceC8201o);
        } catch (C25701B unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x017a  */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        byte[] bArr;
        this.f78182a.getClass();
        if (this.f78183b == null) {
            C8196j c8196j = (C8196j) interfaceC8201o;
            if (!m29706f(c8196j)) {
                throw C25701B.m32071a(null, "Failed to determine bitstream type");
            }
            c8196j.f28491f = 0;
        }
        if (!this.f78184c) {
            InterfaceC8183M interfaceC8183MTrack = this.f78182a.track(0, 1);
            this.f78182a.endTracks();
            AbstractC23419h abstractC23419h = this.f78183b;
            abstractC23419h.f78202c = this.f78182a;
            abstractC23419h.f78201b = interfaceC8183MTrack;
            abstractC23419h.mo29705d(true);
            this.f78184c = true;
        }
        AbstractC23419h abstractC23419h2 = this.f78183b;
        abstractC23419h2.f78201b.getClass();
        int i10 = C0519d0.f1713a;
        int i11 = abstractC23419h2.f78207h;
        C23415d c23415d = abstractC23419h2.f78200a;
        if (i11 != 0) {
            if (i11 == 1) {
                ((C8196j) interfaceC8201o).m10730h((int) abstractC23419h2.f78205f, false);
                abstractC23419h2.f78207h = 2;
                return 0;
            }
            if (i11 != 2) {
                if (i11 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            C8196j c8196j2 = (C8196j) interfaceC8201o;
            long jMo29702a = abstractC23419h2.f78203d.mo29702a(c8196j2);
            if (jMo29702a >= 0) {
                c8175e.f28370a = jMo29702a;
                return 1;
            }
            if (jMo29702a < -1) {
                abstractC23419h2.mo29712a(-(jMo29702a + 2));
            }
            if (!abstractC23419h2.f78211l) {
                InterfaceC8176F interfaceC8176FCreateSeekMap = abstractC23419h2.f78203d.createSeekMap();
                interfaceC8176FCreateSeekMap.getClass();
                abstractC23419h2.f78202c.mo5365b(interfaceC8176FCreateSeekMap);
                abstractC23419h2.f78201b.mo10697g(interfaceC8176FCreateSeekMap.getDurationUs());
                abstractC23419h2.f78211l = true;
            }
            if (abstractC23419h2.f78210k <= 0 && !c23415d.m29708b(c8196j2)) {
                abstractC23419h2.f78207h = 3;
                return -1;
            }
            abstractC23419h2.f78210k = 0L;
            C0497K c0497k = c23415d.f78186b;
            long jMo29703b = abstractC23419h2.mo29703b(c0497k);
            if (jMo29703b >= 0) {
                long j10 = abstractC23419h2.f78206g;
                if (j10 + jMo29703b >= abstractC23419h2.f78204e) {
                    long j11 = (j10 * 1000000) / ((long) abstractC23419h2.f78208i);
                    abstractC23419h2.f78201b.mo7219b(c0497k.f1633c, c0497k);
                    abstractC23419h2.f78201b.mo5384e(j11, 1, c0497k.f1633c, 0, null);
                    abstractC23419h2.f78204e = -1L;
                }
            }
            abstractC23419h2.f78206g += jMo29703b;
            return 0;
        }
        while (true) {
            C8196j c8196j3 = (C8196j) interfaceC8201o;
            if (!c23415d.m29708b(c8196j3)) {
                abstractC23419h2.f78207h = 3;
                return -1;
            }
            long j12 = c8196j3.f28489d;
            long j13 = abstractC23419h2.f78205f;
            abstractC23419h2.f78210k = j12 - j13;
            AbstractC23419h.a aVar = abstractC23419h2.f78209j;
            C0497K c0497k2 = c23415d.f78186b;
            if (!abstractC23419h2.mo29704c(c0497k2, j13, aVar)) {
                C25739r c25739r = abstractC23419h2.f78209j.f78213a;
                abstractC23419h2.f78208i = c25739r.f88817H;
                if (!abstractC23419h2.f78212m) {
                    abstractC23419h2.f78201b.mo5385f(c25739r);
                    abstractC23419h2.f78212m = true;
                }
                C23413b.a aVar2 = abstractC23419h2.f78209j.f78214b;
                if (aVar2 == null) {
                    long j14 = ((C8196j) interfaceC8201o).f28488c;
                    if (j14 == -1) {
                        abstractC23419h2.f78203d = new AbstractC23419h.b();
                    } else {
                        C23416e c23416e = c23415d.f78185a;
                        abstractC23419h2.f78203d = new C23412a(abstractC23419h2, abstractC23419h2.f78205f, j14, c23416e.f78193d + c23416e.f78194e, c23416e.f78191b, (c23416e.f78190a & 4) != 0);
                    }
                    abstractC23419h2.f78207h = 2;
                    bArr = c0497k2.f1631a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    c0497k2.m881L(Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, c0497k2.f1633c)), c0497k2.f1633c);
                    return 0;
                }
                abstractC23419h2.f78203d = aVar2;
                abstractC23419h2.f78207h = 2;
                bArr = c0497k2.f1631a;
                if (bArr.length == 65025) {
                    return 0;
                }
                c0497k2.m881L(Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, c0497k2.f1633c)), c0497k2.f1633c);
                return 0;
            }
            abstractC23419h2.f78205f = ((C8196j) interfaceC8201o).f28489d;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m29706f(C8196j c8196j) throws IOException {
        boolean zM10707d;
        C23416e c23416e = new C23416e();
        if (c23416e.m29709a(c8196j, true) && (c23416e.f78190a & 2) == 2) {
            int iMin = Math.min(c23416e.f78194e, 8);
            C0497K c0497k = new C0497K(iMin);
            c8196j.peekFully(c0497k.f1631a, 0, iMin, false);
            c0497k.m883N(0);
            if (c0497k.m885a() >= 5 && c0497k.m870A() == 127 && c0497k.m872C() == 1179402563) {
                this.f78183b = new C23413b();
                return true;
            }
            c0497k.m883N(0);
            try {
                zM10707d = C8186P.m10707d(1, c0497k, true);
            } catch (C25701B unused) {
                zM10707d = false;
            }
            if (zM10707d) {
                this.f78183b = new C23420i();
            } else {
                c0497k.m883N(0);
                if (C23418g.m29711e(c0497k, C23418g.f78197o)) {
                    this.f78183b = new C23418g();
                }
            }
            return true;
        }
        return false;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        AbstractC23419h abstractC23419h = this.f78183b;
        if (abstractC23419h != null) {
            C23415d c23415d = abstractC23419h.f78200a;
            C23416e c23416e = c23415d.f78185a;
            c23416e.f78190a = 0;
            c23416e.f78191b = 0L;
            c23416e.f78192c = 0;
            c23416e.f78193d = 0;
            c23416e.f78194e = 0;
            c23415d.f78186b.m880K(0);
            c23415d.f78187c = -1;
            c23415d.f78189e = false;
            if (j10 == 0) {
                abstractC23419h.mo29705d(!abstractC23419h.f78211l);
                return;
            }
            if (abstractC23419h.f78207h != 0) {
                long j12 = (((long) abstractC23419h.f78208i) * j11) / 1000000;
                abstractC23419h.f78204e = j12;
                InterfaceC23417f interfaceC23417f = abstractC23419h.f78203d;
                int i10 = C0519d0.f1713a;
                interfaceC23417f.startSeek(j12);
                abstractC23419h.f78207h = 2;
            }
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
