package com.apple.android.music.playback.renderer;

import com.apple.android.music.renderer.javanative.SVBufferToBeFilledCallback;
import com.apple.android.music.renderer.javanative.SVEndOfStreamCallback;
import com.apple.android.music.renderer.javanative.SVError;
import com.apple.android.music.renderer.javanative.SVErrorCallback;
import com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SVAudioRendererObserver {
    private SVEndOfStreamCallback endOfStreamCallback;
    private SVFuseAudioDecoderObserver.SVAudioDecoderObserverPtr observerJNIPtr;
    private Map<Integer, SVAudioRendererV2> audioRenderers = new HashMap();
    private SVBufferToBeFilledCallback bufferToBeFilledCallback = new SVBufferToBeFilledCallback(this);
    private SVErrorCallback errorCallback = new SVErrorCallback(this);

    public SVAudioRendererObserver() {
        SVEndOfStreamCallback sVEndOfStreamCallback = new SVEndOfStreamCallback(this);
        this.endOfStreamCallback = sVEndOfStreamCallback;
        this.observerJNIPtr = SVFuseAudioDecoderObserver.SVAudioDecoderObserver.create(this.bufferToBeFilledCallback, sVEndOfStreamCallback, this.errorCallback);
    }

    public void bufferToBeFilled(int i10, int i11) {
        synchronized (this) {
            try {
                if (this.audioRenderers.containsKey(Integer.valueOf(i10))) {
                    this.audioRenderers.get(Integer.valueOf(i10)).bufferToBeFilled(i11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void endOfStream(int i10) {
        synchronized (this) {
            try {
                if (this.audioRenderers.containsKey(Integer.valueOf(i10))) {
                    this.audioRenderers.get(Integer.valueOf(i10)).endOfStream();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void finalize() {
        SVBufferToBeFilledCallback sVBufferToBeFilledCallback = this.bufferToBeFilledCallback;
        if (sVBufferToBeFilledCallback != null) {
            sVBufferToBeFilledCallback.deallocate();
            this.bufferToBeFilledCallback = null;
        }
        SVErrorCallback sVErrorCallback = this.errorCallback;
        if (sVErrorCallback != null) {
            sVErrorCallback.deallocate();
            this.errorCallback = null;
        }
        SVEndOfStreamCallback sVEndOfStreamCallback = this.endOfStreamCallback;
        if (sVEndOfStreamCallback != null) {
            sVEndOfStreamCallback.deallocate();
            this.endOfStreamCallback = null;
        }
        SVFuseAudioDecoderObserver.SVAudioDecoderObserverPtr sVAudioDecoderObserverPtr = this.observerJNIPtr;
        if (sVAudioDecoderObserverPtr != null) {
            sVAudioDecoderObserverPtr.deallocate();
            this.observerJNIPtr = null;
        }
        this.audioRenderers.clear();
    }

    public SVFuseAudioDecoderObserver.SVAudioDecoderObserverPtr getObserverJNIPtr() {
        return this.observerJNIPtr;
    }

    public void handleErrorNotification(int i10, SVError sVError) {
        synchronized (this) {
            try {
                if (this.audioRenderers.containsKey(Integer.valueOf(i10))) {
                    this.audioRenderers.get(Integer.valueOf(i10)).handleErrorNotification(sVError.errorCode(), sVError.errorDescription(), sVError.componentErrorCode());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void register(SVAudioRendererV2 sVAudioRendererV2) {
        synchronized (this) {
            this.audioRenderers.put(Integer.valueOf(sVAudioRendererV2.getAudioRendererId()), sVAudioRendererV2);
        }
    }

    public void unregister(SVAudioRendererV2 sVAudioRendererV2) {
        synchronized (this) {
            try {
                if (this.audioRenderers.containsKey(Integer.valueOf(sVAudioRendererV2.getAudioRendererId()))) {
                    this.audioRenderers.remove(Integer.valueOf(sVAudioRendererV2.getAudioRendererId()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
