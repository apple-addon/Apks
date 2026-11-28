package p297O3;

import android.media.MediaCodecInfo;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import p434Uf.C6809l0;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: O3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4336s {

    /* JADX INFO: renamed from: a */
    public static Boolean f14684a;

    /* JADX INFO: renamed from: O3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m6607a(boolean z10) {
            MediaCodecInfo.VideoCapabilities videoCapabilities;
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
            try {
                C25739r.a aVar = new C25739r.a();
                aVar.f88893n = C25700A.m32069n(MimeTypes.VIDEO_H264);
                C25739r c25739r = new C25739r(aVar);
                if (c25739r.f88847o != null) {
                    C6809l0 c6809l0M6651g = C4342y.m6651g(InterfaceC4339v.f14767o, c25739r, z10, false);
                    for (int i10 = 0; i10 < c6809l0M6651g.f23114d; i10++) {
                        if (((C4335r) c6809l0M6651g.get(i10)).f14675d != null && (videoCapabilities = ((C4335r) c6809l0M6651g.get(i10)).f14675d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(CFTypes.kCFStringEncodingWindowsLatin1, 720, 60);
                            for (int i11 = 0; i11 < supportedPerformancePoints.size(); i11++) {
                                if (supportedPerformancePoints.get(i11).covers(performancePoint)) {
                                    return 2;
                                }
                            }
                            return 1;
                        }
                    }
                }
            } catch (C4342y.b unused) {
            }
            return 0;
        }
    }
}
