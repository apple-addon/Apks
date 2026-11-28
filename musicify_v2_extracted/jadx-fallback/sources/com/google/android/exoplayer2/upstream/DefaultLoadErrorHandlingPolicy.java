package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultLoadErrorHandlingPolicy implements com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy {
    private static final int DEFAULT_BEHAVIOR_MIN_LOADABLE_RETRY_COUNT = -1;
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT = 3;
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT_PROGRESSIVE_LIVE = 6;
    public static final long DEFAULT_TRACK_BLACKLIST_MS = 60000;
    private final int minimumLoadableRetryCount;

    public DefaultLoadErrorHandlingPolicy() {
            r1 = this;
            r0 = -1
            r1.<init>(r0)
            return
    }

    public DefaultLoadErrorHandlingPolicy(int r1) {
            r0 = this;
            r0.<init>()
            r0.minimumLoadableRetryCount = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy
    public long getBlacklistDurationMsFor(int r1, long r2, java.io.IOException r4, int r5) {
            r0 = this;
            boolean r0 = r4 instanceof com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L1f
            com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException r4 = (com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException) r4
            int r0 = r4.responseCode
            r3 = 404(0x194, float:5.66E-43)
            if (r0 == r3) goto L1b
            r3 = 410(0x19a, float:5.75E-43)
            if (r0 == r3) goto L1b
            r3 = 416(0x1a0, float:5.83E-43)
            if (r0 != r3) goto L1a
            goto L1b
        L1a:
            return r1
        L1b:
            r0 = 60000(0xea60, double:2.9644E-319)
            return r0
        L1f:
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy
    public int getMinimumLoadableRetryCount(int r2) {
            r1 = this;
            int r1 = r1.minimumLoadableRetryCount
            r0 = -1
            if (r1 != r0) goto Lb
            r1 = 7
            if (r2 != r1) goto La
            r1 = 6
            return r1
        La:
            r1 = 3
        Lb:
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy
    public long getRetryDelayMsFor(int r1, long r2, java.io.IOException r4, int r5) {
            r0 = this;
            boolean r0 = r4 instanceof com.google.android.exoplayer2.ParserException
            if (r0 != 0) goto L19
            boolean r0 = r4 instanceof java.io.FileNotFoundException
            if (r0 != 0) goto L19
            boolean r0 = r4 instanceof com.google.android.exoplayer2.upstream.Loader.UnexpectedLoaderException
            if (r0 == 0) goto Ld
            goto L19
        Ld:
            int r5 = r5 + (-1)
            int r5 = r5 * 1000
            r0 = 5000(0x1388, float:7.006E-42)
            int r0 = java.lang.Math.min(r5, r0)
            long r0 = (long) r0
            return r0
        L19:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }
}
