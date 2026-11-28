package G4;

import J3.C1365w;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: G4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1143k implements InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<K.a> f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.M[] f4800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4804f = com.google.android.exoplayer2.C.TIME_UNSET;

    public C1143k(List list) {
        this.f4799a = list;
        this.f4800b = new Z3.M[list.size()];
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        boolean z10;
        boolean z11;
        if (this.f4801c) {
            if (this.f4802d == 2) {
                if (k10.a() == 0) {
                    z11 = false;
                } else {
                    if (k10.A() != 32) {
                        this.f4801c = false;
                    }
                    this.f4802d--;
                    z11 = this.f4801c;
                }
                if (!z11) {
                    return;
                }
            }
            if (this.f4802d == 1) {
                if (k10.a() == 0) {
                    z10 = false;
                } else {
                    if (k10.A() != 0) {
                        this.f4801c = false;
                    }
                    this.f4802d--;
                    z10 = this.f4801c;
                }
                if (!z10) {
                    return;
                }
            }
            int i10 = k10.f1639b;
            int iA = k10.a();
            for (Z3.M m10 : this.f4800b) {
                k10.N(i10);
                m10.b(iA, k10);
            }
            this.f4803e += iA;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
        if (this.f4801c) {
            F3.m.y(this.f4804f != com.google.android.exoplayer2.C.TIME_UNSET);
            for (Z3.M m10 : this.f4800b) {
                m10.e(this.f4804f, 1, this.f4803e, 0, null);
            }
            this.f4801c = false;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        int i10 = 0;
        while (true) {
            Z3.M[] mArr = this.f4800b;
            if (i10 >= mArr.length) {
                return;
            }
            K.a aVar = this.f4799a.get(i10);
            cVar.a();
            cVar.b();
            Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 3);
            z3.r.a aVar2 = new z3.r.a();
            cVar.b();
            aVar2.f86947a = cVar.f4711e;
            aVar2.f86958m = p509z3.A.n("video/mp2t");
            aVar2.f86959n = p509z3.A.n(MimeTypes.APPLICATION_DVBSUBS);
            aVar2.f86962q = Collections.singletonList(aVar.f4702b);
            aVar2.f86950d = aVar.f4701a;
            C1365w.a(aVar2, mTrack);
            mArr[i10] = mTrack;
            i10++;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f4801c = true;
        this.f4804f = j10;
        this.f4803e = 0;
        this.f4802d = 2;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4801c = false;
        this.f4804f = com.google.android.exoplayer2.C.TIME_UNSET;
    }
}
