package com.google.android.exoplayer2.audio;

import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import p003A3.RunnableC0047b;
import p047C3.RunnableC0533k0;
import p174I3.RunnableC2254y;
import p196J4.RunnableC2611O1;
import p198J6.RunnableC2840j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AudioRendererEventListener {

    /* JADX INFO: compiled from: MusicApp */
    public static final class EventDispatcher {
        private final Handler handler;
        private final AudioRendererEventListener listener;

        public EventDispatcher(Handler handler, AudioRendererEventListener audioRendererEventListener) {
            this.handler = audioRendererEventListener != null ? (Handler) Assertions.checkNotNull(handler) : null;
            this.listener = audioRendererEventListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$audioSessionId$5(int i10) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioSessionId(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$audioTrackUnderrun$3(int i10, long j10, long j11) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioSinkUnderrun(i10, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$decoderInitialized$1(String str, long j10, long j11) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioDecoderInitialized(str, j10, j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$disabled$4(DecoderCounters decoderCounters) {
            decoderCounters.ensureUpdated();
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioDisabled(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enabled$0(DecoderCounters decoderCounters) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioEnabled(decoderCounters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$filledFirstDecodedBuffer$7() {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onFilledFirstDecodedBuffer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$inputFormatChanged$2(Object obj, Format format) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onAudioInputFormatChanged(obj, format);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDeviceWithLowerSampleRate$8(int i10, int i11) {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onDeviceWithLowerSampleRate(i10, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$renderedFirstFrame$6() {
            ((AudioRendererEventListener) Util.castNonNull(this.listener)).onRenderedAudioFirstFrame();
        }

        public void audioSessionId(final int i10) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53909a.lambda$audioSessionId$5(i10);
                    }
                });
            }
        }

        public void audioTrackUnderrun(final int i10, final long j10, final long j11) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53911a.lambda$audioTrackUnderrun$3(i10, j10, j11);
                    }
                });
            }
        }

        public void decoderInitialized(final String str, final long j10, final long j11) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53905a.lambda$decoderInitialized$1(str, j10, j11);
                    }
                });
            }
        }

        public void disabled(DecoderCounters decoderCounters) {
            decoderCounters.ensureUpdated();
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new RunnableC2611O1(this, 1, decoderCounters));
            }
        }

        public void enabled(DecoderCounters decoderCounters) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new RunnableC0533k0(this, 2, decoderCounters));
            }
        }

        public void filledFirstDecodedBuffer() {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new RunnableC0047b(this, 5));
            }
        }

        public void inputFormatChanged(Object obj, Format format) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new RunnableC2840j(this, obj, format, 1));
            }
        }

        public void onDeviceWithLowerSampleRate(final int i10, final int i11) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.audio.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53902a.lambda$onDeviceWithLowerSampleRate$8(i10, i11);
                    }
                });
            }
        }

        public void renderedFirstFrame() {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new RunnableC2254y(this, 4));
            }
        }
    }

    default void onFilledFirstDecodedBuffer() {
    }

    default void onRenderedAudioFirstFrame() {
    }

    default void onAudioDisabled(DecoderCounters decoderCounters) {
    }

    default void onAudioEnabled(DecoderCounters decoderCounters) {
    }

    default void onAudioSessionId(int i10) {
    }

    default void onAudioInputFormatChanged(Object obj, Format format) {
    }

    default void onDeviceWithLowerSampleRate(int i10, int i11) {
    }

    default void onAudioDecoderInitialized(String str, long j10, long j11) {
    }

    default void onAudioSinkUnderrun(int i10, long j10, long j11) {
    }
}
