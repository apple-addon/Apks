package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface LoaderErrorThrower {

    /* JADX INFO: compiled from: MusicApp */
    public static final class Dummy implements com.google.android.exoplayer2.upstream.LoaderErrorThrower {
        public Dummy() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        public void maybeThrowError() throws java.io.IOException {
                r0 = this;
                return
        }

        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        public void maybeThrowError(int r1) throws java.io.IOException {
                r0 = this;
                return
        }
    }

    void maybeThrowError() throws java.io.IOException;

    void maybeThrowError(int r1) throws java.io.IOException;
}
