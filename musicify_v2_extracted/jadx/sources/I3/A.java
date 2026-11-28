package I3;

import R3.InterfaceC1871v;
import android.media.AudioTrack;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6964c;

    public /* synthetic */ A(Object obj, int i10, Object obj2) {
        this.f6962a = i10;
        this.f6963b = obj;
        this.f6964c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        boolean z10;
        switch (this.f6962a) {
            case 0:
                androidx.media3.exoplayer.c cVar = (androidx.media3.exoplayer.c) this.f6963b;
                androidx.media3.exoplayer.d.e eVar = (androidx.media3.exoplayer.d.e) this.f6964c;
                int i11 = cVar.f31693J - eVar.f31833c;
                cVar.f31693J = i11;
                boolean z11 = true;
                if (eVar.f31834d) {
                    cVar.f31694K = eVar.f31835e;
                    cVar.f31695L = true;
                }
                if (i11 == 0) {
                    p509z3.M m10 = eVar.f31832b.f7140a;
                    int iZ = -1;
                    if (!cVar.f31737o0.f7140a.p() && m10.p()) {
                        cVar.f31739p0 = -1;
                        cVar.f31741q0 = 0L;
                    }
                    if (!m10.p()) {
                        List listAsList = Arrays.asList(((v0) m10).l);
                        F3.m.y(listAsList.size() == cVar.f31738p.size());
                        for (int i12 = 0; i12 < listAsList.size(); i12++) {
                            ((androidx.media3.exoplayer.c.d) cVar.f31738p.get(i12)).f31759c = (p509z3.M) listAsList.get(i12);
                        }
                    }
                    boolean z12 = cVar.f31695L;
                    long j10 = com.google.android.exoplayer2.C.TIME_UNSET;
                    if (z12) {
                        boolean z13 = eVar.f31832b.f7140a.p() && cVar.f31737o0.f7140a.p();
                        boolean zEquals = eVar.f31832b.f7141b.equals(cVar.f31737o0.f7141b);
                        boolean z14 = eVar.f31832b.f7143d == cVar.f31737o0.f7157s;
                        if (z13 || (zEquals && z14)) {
                            z11 = false;
                        }
                        if (z11) {
                            iZ = cVar.Z();
                            if (m10.p() || eVar.f31832b.f7141b.b()) {
                                j10 = eVar.f31832b.f7143d;
                            } else {
                                s0 s0Var = eVar.f31832b;
                                InterfaceC1871v.b bVar = s0Var.f7141b;
                                long j11 = s0Var.f7143d;
                                Object obj = bVar.f16825a;
                                z3.M.b bVar2 = cVar.f31736o;
                                m10.g(obj, bVar2);
                                j10 = j11 + bVar2.f86508e;
                            }
                        }
                        i10 = iZ;
                        z10 = z11;
                    } else {
                        i10 = -1;
                        z10 = false;
                    }
                    cVar.f31695L = false;
                    cVar.K0(eVar.f31832b, 1, z10, cVar.f31694K, j10, i10, false);
                }
                break;
            default:
                ((DefaultAudioSink) this.f6963b).lambda$flush$1((AudioTrack) this.f6964c);
                break;
        }
    }
}
