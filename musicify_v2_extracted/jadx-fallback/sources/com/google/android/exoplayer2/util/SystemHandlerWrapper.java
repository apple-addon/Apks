package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SystemHandlerWrapper implements com.google.android.exoplayer2.util.HandlerWrapper {
    private final android.os.Handler handler;

    public SystemHandlerWrapper(android.os.Handler r1) {
            r0 = this;
            r0.<init>()
            r0.handler = r1
            return
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public android.os.Looper getLooper() {
            r0 = this;
            android.os.Handler r0 = r0.handler
            android.os.Looper r0 = r0.getLooper()
            return r0
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public android.os.Message obtainMessage(int r1) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            android.os.Message r0 = r0.obtainMessage(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public android.os.Message obtainMessage(int r1, int r2, int r3) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            android.os.Message r0 = r0.obtainMessage(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public android.os.Message obtainMessage(int r1, int r2, int r3, java.lang.Object r4) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            android.os.Message r0 = r0.obtainMessage(r1, r2, r3, r4)
            return r0
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public android.os.Message obtainMessage(int r1, java.lang.Object r2) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean post(java.lang.Runnable r1) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            boolean r0 = r0.post(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean postDelayed(java.lang.Runnable r1, long r2) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            boolean r0 = r0.postDelayed(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public void removeCallbacksAndMessages(java.lang.Object r1) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            r0.removeCallbacksAndMessages(r1)
            return
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public void removeMessages(int r1) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            r0.removeMessages(r1)
            return
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessage(int r1) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            boolean r0 = r0.sendEmptyMessage(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessageAtTime(int r1, long r2) {
            r0 = this;
            android.os.Handler r0 = r0.handler
            boolean r0 = r0.sendEmptyMessageAtTime(r1, r2)
            return r0
    }
}
