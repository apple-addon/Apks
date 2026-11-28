package O3;

import Uf.l0;
import android.media.MediaCodecInfo;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f14498a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static int a(boolean z10) {
            MediaCodecInfo.VideoCapabilities videoCapabilities;
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
            try {
                z3.r.a aVar = new z3.r.a();
                aVar.f86959n = p509z3.A.n(MimeTypes.VIDEO_H264);
                p509z3.r rVar = new p509z3.r(aVar);
                if (rVar.f86915o != null) {
                    l0 l0VarG = y.g(v.f14581o, rVar, z10, false);
                    for (int i10 = 0; i10 < l0VarG.f22822d; i10++) {
                        if (((r) l0VarG.get(i10)).f14490d != null && (videoCapabilities = ((r) l0VarG.get(i10)).f14490d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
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
            } catch (y.b unused) {
            }
            return 0;
        }
    }
}
