package p174I3;

import android.media.AudioTrack;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.C9201d;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import java.util.Arrays;
import java.util.List;
import p112F3.C1255m;
import p360R3.InterfaceC4999v;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: I3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2179A implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7030a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7031b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7032c;

    public /* synthetic */ RunnableC2179A(Object obj, int i10, Object obj2) {
        this.f7030a = i10;
        this.f7031b = obj;
        this.f7032c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        boolean z10;
        switch (this.f7030a) {
            case 0:
                C9200c c9200c = (C9200c) this.f7031b;
                C9201d.e eVar = (C9201d.e) this.f7032c;
                int i11 = c9200c.f32162J - eVar.f32305c;
                c9200c.f32162J = i11;
                boolean z11 = true;
                if (eVar.f32306d) {
                    c9200c.f32163K = eVar.f32307e;
                    c9200c.f32164L = true;
                }
                if (i11 == 0) {
                    AbstractC25712M abstractC25712M = eVar.f32304b.f7212a;
                    int iMo4095Z = -1;
                    if (!c9200c.f32207o0.f7212a.m32091p() && abstractC25712M.m32091p()) {
                        c9200c.f32209p0 = -1;
                        c9200c.f32211q0 = 0L;
                    }
                    if (!abstractC25712M.m32091p()) {
                        List listAsList = Arrays.asList(((C2249v0) abstractC25712M).f7245l);
                        C1255m.m2211y(listAsList.size() == c9200c.f32208p.size());
                        for (int i12 = 0; i12 < listAsList.size(); i12++) {
                            ((C9200c.d) c9200c.f32208p.get(i12)).f32230c = (AbstractC25712M) listAsList.get(i12);
                        }
                    }
                    boolean z12 = c9200c.f32164L;
                    long j10 = C16311C.TIME_UNSET;
                    if (z12) {
                        boolean z13 = eVar.f32304b.f7212a.m32091p() && c9200c.f32207o0.f7212a.m32091p();
                        boolean zEquals = eVar.f32304b.f7213b.equals(c9200c.f32207o0.f7213b);
                        boolean z14 = eVar.f32304b.f7215d == c9200c.f32207o0.f7230s;
                        if (z13 || (zEquals && z14)) {
                            z11 = false;
                        }
                        if (z11) {
                            iMo4095Z = c9200c.mo4095Z();
                            if (abstractC25712M.m32091p() || eVar.f32304b.f7213b.m7293b()) {
                                j10 = eVar.f32304b.f7215d;
                            } else {
                                C2243s0 c2243s0 = eVar.f32304b;
                                InterfaceC4999v.b bVar = c2243s0.f7213b;
                                long j11 = c2243s0.f7215d;
                                Object obj = bVar.f17038a;
                                AbstractC25712M.b bVar2 = c9200c.f32206o;
                                abstractC25712M.mo3568g(obj, bVar2);
                                j10 = j11 + bVar2.f88428e;
                            }
                        }
                        i10 = iMo4095Z;
                        z10 = z11;
                    } else {
                        i10 = -1;
                        z10 = false;
                    }
                    c9200c.f32164L = false;
                    c9200c.m12862K0(eVar.f32304b, 1, z10, c9200c.f32163K, j10, i10, false);
                }
                break;
            default:
                ((DefaultAudioSink) this.f7031b).lambda$flush$1((AudioTrack) this.f7032c);
                break;
        }
    }
}
