package O3;

import android.media.MediaCodec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q extends H3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14486a;

    public q(IllegalStateException illegalStateException, r rVar) {
        StringBuilder sb2 = new StringBuilder("Decoder failed: ");
        sb2.append(rVar == null ? null : rVar.f14487a);
        super(sb2.toString(), illegalStateException);
        boolean z10 = illegalStateException instanceof MediaCodec.CodecException;
        if (z10) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.f14486a = z10 ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
