package com.apple.android.music.playback.renderer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SVAudioRendererObserver {
    private java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> audioRenderers;
    private com.apple.android.music.renderer.javanative.SVBufferToBeFilledCallback bufferToBeFilledCallback;
    private com.apple.android.music.renderer.javanative.SVEndOfStreamCallback endOfStreamCallback;
    private com.apple.android.music.renderer.javanative.SVErrorCallback errorCallback;
    private com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver.SVAudioDecoderObserverPtr observerJNIPtr;

    public SVAudioRendererObserver() {
            r3 = this;
            r3.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.audioRenderers = r0
            com.apple.android.music.renderer.javanative.SVBufferToBeFilledCallback r0 = new com.apple.android.music.renderer.javanative.SVBufferToBeFilledCallback
            r0.<init>(r3)
            r3.bufferToBeFilledCallback = r0
            com.apple.android.music.renderer.javanative.SVErrorCallback r0 = new com.apple.android.music.renderer.javanative.SVErrorCallback
            r0.<init>(r3)
            r3.errorCallback = r0
            com.apple.android.music.renderer.javanative.SVEndOfStreamCallback r0 = new com.apple.android.music.renderer.javanative.SVEndOfStreamCallback
            r0.<init>(r3)
            r3.endOfStreamCallback = r0
            com.apple.android.music.renderer.javanative.SVBufferToBeFilledCallback r1 = r3.bufferToBeFilledCallback
            com.apple.android.music.renderer.javanative.SVErrorCallback r2 = r3.errorCallback
            com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr r0 = com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver.SVAudioDecoderObserver.create(r1, r0, r2)
            r3.observerJNIPtr = r0
            return
    }

    public void bufferToBeFilled(int r3, int r4) {
            r2 = this;
            monitor-enter(r2)
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L1d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1d
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1f
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L1d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L1d
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r3 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r3     // Catch: java.lang.Throwable -> L1d
            r3.bufferToBeFilled(r4)     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r3 = move-exception
            goto L21
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            return
        L21:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r3
    }

    public void endOfStream(int r3) {
            r2 = this;
            monitor-enter(r2)
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L1d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1d
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1f
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L1d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L1d
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r3 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r3     // Catch: java.lang.Throwable -> L1d
            r3.endOfStream()     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r3 = move-exception
            goto L21
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            return
        L21:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r3
    }

    public void finalize() {
            r2 = this;
            com.apple.android.music.renderer.javanative.SVBufferToBeFilledCallback r0 = r2.bufferToBeFilledCallback
            r1 = 0
            if (r0 == 0) goto La
            r0.deallocate()
            r2.bufferToBeFilledCallback = r1
        La:
            com.apple.android.music.renderer.javanative.SVErrorCallback r0 = r2.errorCallback
            if (r0 == 0) goto L13
            r0.deallocate()
            r2.errorCallback = r1
        L13:
            com.apple.android.music.renderer.javanative.SVEndOfStreamCallback r0 = r2.endOfStreamCallback
            if (r0 == 0) goto L1c
            r0.deallocate()
            r2.endOfStreamCallback = r1
        L1c:
            com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr r0 = r2.observerJNIPtr
            if (r0 == 0) goto L25
            r0.deallocate()
            r2.observerJNIPtr = r1
        L25:
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r2 = r2.audioRenderers
            r2.clear()
            return
    }

    public com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver.SVAudioDecoderObserverPtr getObserverJNIPtr() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr r0 = r0.observerJNIPtr
            return r0
    }

    public void handleErrorNotification(int r3, com.apple.android.music.renderer.javanative.SVError r4) {
            r2 = this;
            monitor-enter(r2)
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L29
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L29
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L2b
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L29
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L29
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r3 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r3     // Catch: java.lang.Throwable -> L29
            int r0 = r4.errorCode()     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = r4.errorDescription()     // Catch: java.lang.Throwable -> L29
            int r4 = r4.componentErrorCode()     // Catch: java.lang.Throwable -> L29
            r3.handleErrorNotification(r0, r1, r4)     // Catch: java.lang.Throwable -> L29
            goto L2b
        L29:
            r3 = move-exception
            goto L2d
        L2b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            return
        L2d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            throw r3
    }

    public void register(com.apple.android.music.playback.renderer.SVAudioRendererV2 r3) {
            r2 = this;
            monitor-enter(r2)
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L10
            int r1 = r3.getAudioRendererId()     // Catch: java.lang.Throwable -> L10
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L10
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
            throw r3
    }

    public void unregister(com.apple.android.music.playback.renderer.SVAudioRendererV2 r3) {
            r2 = this;
            monitor-enter(r2)
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L1f
            int r1 = r3.getAudioRendererId()     // Catch: java.lang.Throwable -> L1f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L1f
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L21
            java.util.Map<java.lang.Integer, com.apple.android.music.playback.renderer.SVAudioRendererV2> r0 = r2.audioRenderers     // Catch: java.lang.Throwable -> L1f
            int r3 = r3.getAudioRendererId()     // Catch: java.lang.Throwable -> L1f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1f
            r0.remove(r3)     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r3 = move-exception
            goto L23
        L21:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            return
        L23:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r3
    }
}
