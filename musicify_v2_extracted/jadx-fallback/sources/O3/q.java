package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q extends H3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14486a;

    public q(java.lang.IllegalStateException r3, O3.r r4) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Decoder failed: "
            r0.<init>(r1)
            if (r4 != 0) goto Lb
            r4 = 0
            goto Ld
        Lb:
            java.lang.String r4 = r4.f14487a
        Ld:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r2.<init>(r4, r3)
            boolean r4 = r3 instanceof android.media.MediaCodec.CodecException
            if (r4 == 0) goto L21
            r0 = r3
            android.media.MediaCodec$CodecException r0 = (android.media.MediaCodec.CodecException) r0
            r0.getDiagnosticInfo()
        L21:
            if (r4 == 0) goto L2a
            android.media.MediaCodec$CodecException r3 = (android.media.MediaCodec.CodecException) r3
            int r3 = r3.getErrorCode()
            goto L2b
        L2a:
            r3 = 0
        L2b:
            r2.f14486a = r3
            return
    }
}
