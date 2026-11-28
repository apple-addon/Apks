package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;
import p047C3.C0497K;
import p112F3.C1255m;
import p195J3.C2531w;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1529k implements InterfaceC1530l {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC1515K.a> f4826a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8183M[] f4827b;

    /* JADX INFO: renamed from: c */
    public boolean f4828c;

    /* JADX INFO: renamed from: d */
    public int f4829d;

    /* JADX INFO: renamed from: e */
    public int f4830e;

    /* JADX INFO: renamed from: f */
    public long f4831f = C16311C.TIME_UNSET;

    public C1529k(List list) {
        this.f4826a = list;
        this.f4827b = new InterfaceC8183M[list.size()];
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        boolean z10;
        boolean z11;
        if (this.f4828c) {
            if (this.f4829d == 2) {
                if (c0497k.m885a() == 0) {
                    z11 = false;
                } else {
                    if (c0497k.m870A() != 32) {
                        this.f4828c = false;
                    }
                    this.f4829d--;
                    z11 = this.f4828c;
                }
                if (!z11) {
                    return;
                }
            }
            if (this.f4829d == 1) {
                if (c0497k.m885a() == 0) {
                    z10 = false;
                } else {
                    if (c0497k.m870A() != 0) {
                        this.f4828c = false;
                    }
                    this.f4829d--;
                    z10 = this.f4828c;
                }
                if (!z10) {
                    return;
                }
            }
            int i10 = c0497k.f1632b;
            int iM885a = c0497k.m885a();
            for (InterfaceC8183M interfaceC8183M : this.f4827b) {
                c0497k.m883N(i10);
                interfaceC8183M.mo7219b(iM885a, c0497k);
            }
            this.f4830e += iM885a;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
        if (this.f4828c) {
            C1255m.m2211y(this.f4831f != C16311C.TIME_UNSET);
            for (InterfaceC8183M interfaceC8183M : this.f4827b) {
                interfaceC8183M.mo5384e(this.f4831f, 1, this.f4830e, 0, null);
            }
            this.f4828c = false;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        int i10 = 0;
        while (true) {
            InterfaceC8183M[] interfaceC8183MArr = this.f4827b;
            if (i10 >= interfaceC8183MArr.length) {
                return;
            }
            InterfaceC1515K.a aVar = this.f4826a.get(i10);
            cVar.m2611a();
            cVar.m2612b();
            InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 3);
            C25739r.a aVar2 = new C25739r.a();
            cVar.m2612b();
            aVar2.f88880a = cVar.f4733e;
            aVar2.f88892m = C25700A.m32069n("video/mp2t");
            aVar2.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_DVBSUBS);
            aVar2.f88896q = Collections.singletonList(aVar.f4724b);
            aVar2.f88883d = aVar.f4723a;
            C2531w.m4039a(aVar2, interfaceC8183MTrack);
            interfaceC8183MArr[i10] = interfaceC8183MTrack;
            i10++;
        }
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f4828c = true;
        this.f4831f = j10;
        this.f4830e = 0;
        this.f4829d = 2;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4828c = false;
        this.f4831f = C16311C.TIME_UNSET;
    }
}
