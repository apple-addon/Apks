package p297O3;

import android.media.MediaCodec;
import p154H3.C1889e;

/* JADX INFO: renamed from: O3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C4334q extends C1889e {

    /* JADX INFO: renamed from: a */
    public final int f14671a;

    public C4334q(IllegalStateException illegalStateException, C4335r c4335r) {
        StringBuilder sb2 = new StringBuilder("Decoder failed: ");
        sb2.append(c4335r == null ? null : c4335r.f14672a);
        super(sb2.toString(), illegalStateException);
        boolean z10 = illegalStateException instanceof MediaCodec.CodecException;
        if (z10) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.f14671a = z10 ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
