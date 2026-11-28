package com.apple.android.music.playback.renderer;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.apple.android.music.playback.foothill.FootHillContextProvider;
import com.apple.android.music.playback.model.AudioRendererDecoderException;
import com.apple.android.music.playback.model.AudioRendererException;
import com.apple.android.music.playback.model.DrmException;
import com.apple.android.music.playback.player.VocalAttenuationStateProvider;
import com.apple.android.music.playback.player.mediasource.ProtectedSampleStream;
import com.apple.android.music.playback.processors.PremResampleAudioProcessor;
import com.apple.android.music.playback.processors.VocalsAudioProcessor;
import com.apple.android.music.playback.util.AudioRendererUtil;
import com.apple.android.music.playback.util.SVErrorCode;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.renderer.javanative.SVBuffer;
import com.apple.android.music.renderer.javanative.SVError;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.appleextersion.AppCryptoInfo;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p000A.C0004e;
import p138G8.C1592m;
import p149Gj.C1708A;
import p150H.C1787a;
import p195J3.C2446B;
import p195J3.C2495e;
import p195J3.C2521r;
import p306Oc.C4446c;
import p603dc.C18088c;
import p882ta.C23305a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SVAudioRendererV2 extends BaseRenderer implements MediaClock, Handler.Callback, SVAudioConsumptionObserver, AudioSink.Listener, DrmManager.LicenseKeyListener {
    private static final boolean DEBUG = false;
    private static final String TAG = "SVAudioRendererV2";
    private static final int TARGET_LOUDNESS_LUFS;
    private static final int defaultEncoderDelay = 2112;
    private boolean allowPositionDiscontinuity;
    private AppCryptoInfo appCryptoInfo;
    private AudioCapabilities audioCapabilities;
    private SVAudioCodec audioCodec;
    private AudioProcessor[] audioProcessors;
    private int audioRendererId;
    private int audioSessionId;
    private AudioSink audioSink;
    private ByteBuffer audioSpecificInfo;
    private Context context;
    private FootHillContextProvider contextProvider;
    private long currentPosition;
    private DecoderCounters decoderCounters;
    private ArrayList<SVAudioBuffer> decoderInputBuffers;
    private int decoderOutputBitRate;
    private int decoderOutputBitsPerChannel;
    private ArrayList<ByteBuffer> decoderOutputBuffers;
    private String decoderOutputCodec;
    private int decoderOutputFormat;
    private int decoderOutputFramesPerPacket;
    private String decoderOutputMimeType;
    private int decoderOutputNumOfChannels;
    private int decoderOutputSampleRate;
    private final DrmManager drmManager;
    private AudioRendererEventListener.EventDispatcher eventDispatcher;
    private boolean filledFirstBuffer;
    private long filledFirstBufferStartTimestampMs;
    private final DecoderInputBuffer flagsOnlyBuffer;
    private final FormatHolder formatHolder;
    private Handler handler;
    private int inputBufferIdx;
    private Format inputFormat;
    private boolean inputStreamReceivedEOS;
    private ExoPlaybackException internalErrorException;
    private boolean internalErrorHandlingInProgress;
    private boolean isSoundCheckEnabled;
    private SVAudioRendererObserver observer;
    private Format oldInputFormat;
    private int outputBufferIdx;
    private long outputBufferTs;
    private boolean outputStreamChanged;
    private boolean outputStreamReceivedEOS;
    private float pendingVolume;
    private boolean reconfigurationInProgress;
    private boolean reconfigureOutputBuffers;
    private boolean renderedFirstFrame;
    private long renderedFirstFrameStartTimestampMs;
    private PremResampleAudioProcessor resamplingAudioProcessor;
    private float soundCheckGain;
    private int underrunCounter;
    private VocalAttenuationStateProvider vocalAttenuationStateProvider;
    private VocalsAudioProcessor vocalsAudioProcessor;

    /* JADX INFO: compiled from: MusicApp */
    public static class SVAudioRendererException extends Exception {
        public SVAudioRendererException(String str) {
            super(str);
        }
    }

    static {
        String strM26778c = C4446c.m6770h().m26778c();
        Locale locale = Locale.ROOT;
        String lowerCase = strM26778c.toLowerCase(locale);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        String lowerCase2 = "Rivian".toLowerCase(locale);
        C19981l.m26524f(lowerCase2, "toLowerCase(...)");
        TARGET_LOUDNESS_LUFS = C1708A.m2849F(lowerCase, lowerCase2, false) ? -16 : -14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVAudioRendererV2(Context context, int i10, SVAudioRendererObserver sVAudioRendererObserver, AudioCapabilities audioCapabilities, Handler handler, AudioRendererEventListener audioRendererEventListener, FootHillContextProvider footHillContextProvider, DrmManager drmManager) {
        super(1);
        boolean z10 = true;
        this.pendingVolume = 1.0f;
        this.context = context.getApplicationContext();
        this.audioRendererId = i10;
        this.observer = sVAudioRendererObserver;
        this.eventDispatcher = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        this.currentPosition = 0L;
        this.formatHolder = new FormatHolder();
        this.contextProvider = footHillContextProvider;
        this.audioSpecificInfo = ByteBuffer.allocateDirect(64);
        this.decoderInputBuffers = new ArrayList<>(5);
        for (int i11 = 0; i11 < 5; i11++) {
            this.decoderInputBuffers.add(i11, new SVAudioBuffer(SVAudioRendererConfig.INITIAL_INPUT_BUFFER_SIZE));
        }
        this.inputBufferIdx = 0;
        this.flagsOnlyBuffer = new DecoderInputBuffer(0);
        this.decoderCounters = new DecoderCounters();
        this.inputStreamReceivedEOS = false;
        this.outputStreamReceivedEOS = false;
        this.outputStreamChanged = false;
        this.reconfigurationInProgress = false;
        this.reconfigureOutputBuffers = false;
        C23305a c23305a = new C23305a(i10);
        this.audioCodec = c23305a;
        c23305a.setObserver(sVAudioRendererObserver);
        this.appCryptoInfo = null;
        this.audioSessionId = -1;
        AudioDeviceCapabilities audioDeviceCapabilities = AudioDeviceCapabilities.f52433a;
        String[] strArr = {"SM-A810", "SM-G890", "SM-G920", "SM-G925", "SM-G928", "SM-N920"};
        for (int i12 = 0; i12 < 6; i12++) {
            String str = strArr[i12];
            String MODEL = Build.MODEL;
            C19981l.m26524f(MODEL, "MODEL");
            if (C1708A.m2849F(MODEL, str, true)) {
                z10 = false;
                break;
            }
        }
        tag();
        AudioProcessor[] audioProcessorArrCreateAudioProcessors = createAudioProcessors();
        this.audioProcessors = audioProcessorArrCreateAudioProcessors;
        DefaultAudioSink defaultAudioSink = new DefaultAudioSink(audioCapabilities, audioProcessorArrCreateAudioProcessors, z10, false);
        this.audioSink = defaultAudioSink;
        defaultAudioSink.setListener(this);
        this.audioCapabilities = audioCapabilities;
        this.internalErrorException = null;
        this.internalErrorHandlingInProgress = false;
        this.decoderOutputBuffers = new ArrayList<>(8);
        this.outputBufferIdx = -1;
        this.outputBufferTs = 0L;
        this.allowPositionDiscontinuity = false;
        this.decoderOutputSampleRate = 0;
        this.decoderOutputNumOfChannels = 0;
        this.decoderOutputFormat = 0;
        this.decoderOutputFramesPerPacket = 0;
        this.decoderOutputBitsPerChannel = 0;
        this.decoderOutputMimeType = "";
        this.decoderOutputCodec = "";
        this.decoderOutputBitRate = 0;
        this.soundCheckGain = 1.0f;
        this.isSoundCheckEnabled = false;
        this.drmManager = drmManager;
        drmManager.addLicenseKeyListener(this);
        this.renderedFirstFrameStartTimestampMs = C16311C.TIME_UNSET;
        this.filledFirstBufferStartTimestampMs = C16311C.TIME_UNSET;
        this.underrunCounter = 0;
        tag();
    }

    private void broadcastAudioSessionId(int i10) {
        Intent intent = new Intent("android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION");
        intent.putExtra("android.media.extra.AUDIO_SESSION", i10);
        intent.putExtra("android.media.extra.PACKAGE_NAME", this.context.getPackageName());
        this.context.sendBroadcast(intent);
    }

    private boolean changesDecoderOutput(Format format) {
        String str = format.sampleMimeType;
        if (str == null) {
            str = "";
        }
        String str2 = format.codecs;
        String str3 = str2 != null ? str2 : "";
        int i10 = format.sampleRate;
        if (i10 != -1 && i10 != this.decoderOutputSampleRate) {
            return true;
        }
        int i11 = format.channelCount;
        return ((i11 == -1 || i11 == this.decoderOutputNumOfChannels) && format.bitDepth == this.decoderOutputBitsPerChannel && str.equals(this.decoderOutputMimeType) && str3.equals(this.decoderOutputCodec)) ? false : true;
    }

    private String composeAudioStreamInformationMessage() {
        String strM4025d;
        String str = "inputFormat: ";
        if (this.inputFormat != null) {
            str = "inputFormat: " + this.inputFormat.toString();
        }
        String str2 = " outputFormat: sampleRate[ " + this.decoderOutputSampleRate + " ] numOfChannels[ " + this.decoderOutputNumOfChannels + " ] framesPerPacket[ " + this.decoderOutputFramesPerPacket + " ] outputFormat[ " + this.decoderOutputFormat;
        AppCryptoInfo appCryptoInfo = this.appCryptoInfo;
        if (appCryptoInfo != null) {
            int i10 = appCryptoInfo.protectionType;
            if (i10 == 3) {
                byte[] bArr = appCryptoInfo.data1;
                int length = bArr != null ? bArr.length : 0;
                int iHashCode = bArr != null ? bArr.hashCode() : 0;
                byte[] bArr2 = this.appCryptoInfo.data2;
                int length2 = bArr2 != null ? bArr2.length : 0;
                int iHashCode2 = bArr2 != null ? bArr2.hashCode() : 0;
                StringBuilder sbM31d = C0004e.m31d(" encryption: PROTECTION_TYPE_SUBSCRIPTION sinf1 len: ", length, " hash: ", iHashCode, " sinf2 len: ");
                sbM31d.append(length2);
                sbM31d.append(" hash: ");
                sbM31d.append(iHashCode2);
                strM4025d = sbM31d.toString();
            } else if (i10 == 2) {
                byte[] bArr3 = appCryptoInfo.data1;
                strM4025d = C2521r.m4025d(bArr3 != null ? bArr3.length : 0, bArr3 != null ? bArr3.hashCode() : 0, " encryption: PROTECTION_TYPE_PURCHASE_DP_INFO dpInfo len: ", " hash: ");
            } else if (i10 == 6) {
                byte[] bArr4 = appCryptoInfo.data1;
                strM4025d = C2521r.m4025d(bArr4 != null ? bArr4.length : 0, bArr4 != null ? bArr4.hashCode() : 0, " encryption: PROTECTION_TYPE_PURCHASE_SINF dpInfo len: ", " hash: ");
            } else if (i10 == 5) {
                byte[] bArr5 = appCryptoInfo.data1;
                strM4025d = C2521r.m4025d(bArr5 != null ? bArr5.length : 0, bArr5 != null ? bArr5.hashCode() : 0, " encryption: PROTECTION_TYPE_PASTIS_TS keyLen: ", " keyHash: ");
            } else if (i10 == 7) {
                byte[] bArr6 = appCryptoInfo.data1;
                strM4025d = C2521r.m4025d(bArr6 != null ? bArr6.length : 0, bArr6 != null ? bArr6.hashCode() : 0, " encryption: PROTECTION_TYPE_PASTIS_FMP4 keyLen: ", " keyHash: ");
            } else {
                strM4025d = " encryption: ";
            }
        } else {
            strM4025d = " encryption: NONE";
        }
        return C2495e.m3980a(str, str2, strM4025d);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e A[Catch: InitializationException | WriteException -> 0x0133, TryCatch #0 {InitializationException | WriteException -> 0x0133, blocks: (B:27:0x0078, B:29:0x007e, B:31:0x0088, B:37:0x00e3, B:39:0x00e7, B:43:0x00ee, B:45:0x00f2, B:49:0x00f9, B:49:0x00f9, B:51:0x010e, B:51:0x010e, B:52:0x0110, B:52:0x0110, B:54:0x0114, B:54:0x0114, B:56:0x0118, B:56:0x0118, B:60:0x0122, B:60:0x0122, B:62:0x012c, B:62:0x012c, B:63:0x0131, B:63:0x0131, B:33:0x009d, B:35:0x00d1), top: B:67:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088 A[Catch: InitializationException | WriteException -> 0x0133, TryCatch #0 {InitializationException | WriteException -> 0x0133, blocks: (B:27:0x0078, B:29:0x007e, B:31:0x0088, B:37:0x00e3, B:39:0x00e7, B:43:0x00ee, B:45:0x00f2, B:49:0x00f9, B:49:0x00f9, B:51:0x010e, B:51:0x010e, B:52:0x0110, B:52:0x0110, B:54:0x0114, B:54:0x0114, B:56:0x0118, B:56:0x0118, B:60:0x0122, B:60:0x0122, B:62:0x012c, B:62:0x012c, B:63:0x0131, B:63:0x0131, B:33:0x009d, B:35:0x00d1), top: B:67:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x009d A[Catch: InitializationException | WriteException -> 0x0133, TryCatch #0 {InitializationException | WriteException -> 0x0133, blocks: (B:27:0x0078, B:29:0x007e, B:31:0x0088, B:37:0x00e3, B:39:0x00e7, B:43:0x00ee, B:45:0x00f2, B:49:0x00f9, B:49:0x00f9, B:51:0x010e, B:51:0x010e, B:52:0x0110, B:52:0x0110, B:54:0x0114, B:54:0x0114, B:56:0x0118, B:56:0x0118, B:60:0x0122, B:60:0x0122, B:62:0x012c, B:62:0x012c, B:63:0x0131, B:63:0x0131, B:33:0x009d, B:35:0x00d1), top: B:67:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d1 A[Catch: InitializationException | WriteException -> 0x0133, TryCatch #0 {InitializationException | WriteException -> 0x0133, blocks: (B:27:0x0078, B:29:0x007e, B:31:0x0088, B:37:0x00e3, B:39:0x00e7, B:43:0x00ee, B:45:0x00f2, B:49:0x00f9, B:49:0x00f9, B:51:0x010e, B:51:0x010e, B:52:0x0110, B:52:0x0110, B:54:0x0114, B:54:0x0114, B:56:0x0118, B:56:0x0118, B:60:0x0122, B:60:0x0122, B:62:0x012c, B:62:0x012c, B:63:0x0131, B:63:0x0131, B:33:0x009d, B:35:0x00d1), top: B:67:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e A[Catch: ExoPlaybackException -> 0x0110, InitializationException | WriteException -> 0x0133, InitializationException | WriteException -> 0x0133, TRY_LEAVE, TryCatch #0 {InitializationException | WriteException -> 0x0133, blocks: (B:27:0x0078, B:29:0x007e, B:31:0x0088, B:37:0x00e3, B:39:0x00e7, B:43:0x00ee, B:45:0x00f2, B:49:0x00f9, B:49:0x00f9, B:51:0x010e, B:51:0x010e, B:52:0x0110, B:52:0x0110, B:54:0x0114, B:54:0x0114, B:56:0x0118, B:56:0x0118, B:60:0x0122, B:60:0x0122, B:62:0x012c, B:62:0x012c, B:63:0x0131, B:63:0x0131, B:33:0x009d, B:35:0x00d1), top: B:67:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x012c A[Catch: InitializationException | WriteException -> 0x0133, InitializationException | WriteException -> 0x0133, TryCatch #0 {InitializationException | WriteException -> 0x0133, blocks: (B:27:0x0078, B:29:0x007e, B:31:0x0088, B:37:0x00e3, B:39:0x00e7, B:43:0x00ee, B:45:0x00f2, B:49:0x00f9, B:49:0x00f9, B:51:0x010e, B:51:0x010e, B:52:0x0110, B:52:0x0110, B:54:0x0114, B:54:0x0114, B:56:0x0118, B:56:0x0118, B:60:0x0122, B:60:0x0122, B:62:0x012c, B:62:0x012c, B:63:0x0131, B:63:0x0131, B:33:0x009d, B:35:0x00d1), top: B:67:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x009d, please report this as an issue */
    private boolean consumeDecoderOutputBuffers() {
        ByteBuffer byteBuffer;
        boolean zIsEOS;
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (this.reconfigurationInProgress && this.reconfigureOutputBuffers) {
            tag();
            return false;
        }
        int i10 = this.outputBufferIdx;
        if (i10 == -1 || !this.decoderOutputBuffers.get(i10).hasRemaining()) {
            SVBuffer sVBufferBufferToBeRendered = this.audioCodec.bufferToBeRendered();
            if (sVBufferBufferToBeRendered != null) {
                this.outputBufferIdx = sVBufferBufferToBeRendered.m18785id();
                this.outputBufferTs = sVBufferBufferToBeRendered.m18786ts();
                this.outputStreamChanged = sVBufferBufferToBeRendered.outputStreamChanged();
                zIsEOS = sVBufferBufferToBeRendered.isEOS();
                ByteBuffer byteBuffer2 = this.decoderOutputBuffers.get(this.outputBufferIdx);
                if (byteBuffer2 != null) {
                    byteBuffer2.limit(sVBufferBufferToBeRendered.occupancy());
                }
                byteBuffer = byteBuffer2;
            } else {
                byteBuffer = null;
            }
            if (byteBuffer == null) {
                LOGD(C1592m.m2677b(this.audioRendererId, " no buffers to be consumed", new StringBuilder("consumeDecoderOutputBuffers() id: ")));
                return false;
            }
            try {
                if (byteBuffer.limit() > 0) {
                    if (this.audioSink.handleBuffer(byteBuffer, this.outputBufferTs)) {
                        tag();
                        byteBuffer.position();
                        this.audioCodec.bufferConsumed(this.outputBufferIdx);
                        byteBuffer.clear();
                        maybeNotifyFirstDecodedBuffer();
                        z10 = true;
                    } else {
                        LOGD("consumeDecoderOutputBuffers() id: " + this.audioRendererId + " NOT FULLY CONSUMED bufferId: " + this.outputBufferIdx + " ts: " + this.outputBufferTs + " position: " + byteBuffer.position());
                        z10 = false;
                    }
                } else if (zIsEOS) {
                    tag();
                    byteBuffer.position();
                    this.audioCodec.bufferConsumed(this.outputBufferIdx);
                    byteBuffer.clear();
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.inputStreamReceivedEOS || !this.outputStreamChanged) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (this.reconfigurationInProgress && this.outputStreamChanged) {
                    z12 = true;
                }
                if (zIsEOS) {
                    try {
                        tag();
                        Format.toLogString(this.formatHolder.format);
                        initializeAudioSink(this.formatHolder.format);
                        if (this.inputStreamReceivedEOS) {
                            this.outputStreamReceivedEOS = true;
                        }
                    } catch (ExoPlaybackException unused) {
                    }
                }
                if (this.inputStreamReceivedEOS && this.outputStreamReceivedEOS) {
                    tag();
                    z12 = true;
                }
                if (z10 && (z11 || z12)) {
                    tag();
                    this.audioSink.playToEndOfStream();
                    if (z12) {
                        tag();
                        this.reconfigureOutputBuffers = true;
                    }
                }
                this.outputBufferIdx = -1;
            } catch (AudioSink.InitializationException | AudioSink.WriteException unused2) {
            }
            return true;
        }
        byteBuffer = this.decoderOutputBuffers.get(this.outputBufferIdx);
        zIsEOS = false;
        if (byteBuffer == null) {
            LOGD(C1592m.m2677b(this.audioRendererId, " no buffers to be consumed", new StringBuilder("consumeDecoderOutputBuffers() id: ")));
            return false;
        }
        if (byteBuffer.limit() > 0) {
            if (this.audioSink.handleBuffer(byteBuffer, this.outputBufferTs)) {
                tag();
                byteBuffer.position();
                this.audioCodec.bufferConsumed(this.outputBufferIdx);
                byteBuffer.clear();
                maybeNotifyFirstDecodedBuffer();
                z10 = true;
            } else {
                LOGD("consumeDecoderOutputBuffers() id: " + this.audioRendererId + " NOT FULLY CONSUMED bufferId: " + this.outputBufferIdx + " ts: " + this.outputBufferTs + " position: " + byteBuffer.position());
                z10 = false;
            }
        } else if (zIsEOS) {
            tag();
            byteBuffer.position();
            this.audioCodec.bufferConsumed(this.outputBufferIdx);
            byteBuffer.clear();
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.inputStreamReceivedEOS) {
            z11 = false;
        } else {
            z11 = false;
        }
        if (this.reconfigurationInProgress) {
            z12 = true;
        }
        if (zIsEOS) {
            tag();
            Format.toLogString(this.formatHolder.format);
            initializeAudioSink(this.formatHolder.format);
            if (this.inputStreamReceivedEOS) {
                this.outputStreamReceivedEOS = true;
            }
        }
        if (this.inputStreamReceivedEOS) {
            tag();
            z12 = true;
        }
        if (z10) {
            tag();
            this.audioSink.playToEndOfStream();
            if (z12) {
                tag();
                this.reconfigureOutputBuffers = true;
            }
        }
        this.outputBufferIdx = -1;
        return true;
    }

    private void consumeFromInputStream() throws ExoPlaybackException {
        while (true) {
            signalPendingInternalError();
            if (this.inputStreamReceivedEOS) {
                tag();
                return;
            }
            if (this.reconfigurationInProgress) {
                tag();
                return;
            }
            SVAudioBuffer sVAudioBuffer = this.decoderInputBuffers.get(this.inputBufferIdx);
            if (sVAudioBuffer.isWaitingToBeProcessed()) {
                LOGD(C1592m.m2677b(this.inputBufferIdx, " IS WAITING TO BE PROCESSED", new StringBuilder("consumeFromInputStream() nextBufferIdx: ")));
                return;
            }
            LOGD(C1592m.m2677b(this.inputBufferIdx, " IS AVAILABLE", new StringBuilder("consumeFromInputStream() nextBufferIdx: ")));
            int source = readSource(this.formatHolder, sVAudioBuffer.buffer(), false);
            if (source == -5) {
                tag();
                Format.toLogString(this.formatHolder.format);
                if (!AudioRendererUtil.equalsFormatForReconfiguration(this.inputFormat, this.formatHolder.format)) {
                    tag();
                    Objects.toString(this.inputFormat);
                    Objects.toString(this.formatHolder.format);
                    updateAudioSpecificInfo(this.formatHolder.format);
                    setAudioFormat(this.formatHolder.format);
                    this.audioCodec.enqueueAudioConfigurationChange(this.inputFormat, 1, this.audioSpecificInfo);
                    this.reconfigurationInProgress = true;
                }
            } else if (source == -4) {
                maybeNotifyRenderedFirstFrame(sVAudioBuffer);
                decodeAudioBuffer(sVAudioBuffer);
            } else if (source == -3) {
                tag();
                return;
            } else if (source != -1) {
                tag();
            } else {
                tag();
            }
        }
    }

    private AudioProcessor[] createAudioProcessors() {
        if (!VocalAttenuationStateProvider.INSTANCE.isDeviceSupported()) {
            return new AudioProcessor[0];
        }
        this.resamplingAudioProcessor = new PremResampleAudioProcessor();
        VocalsAudioProcessor vocalsAudioProcessor = new VocalsAudioProcessor();
        this.vocalsAudioProcessor = vocalsAudioProcessor;
        return new AudioProcessor[]{this.resamplingAudioProcessor, vocalsAudioProcessor};
    }

    private ByteBuffer[] createOutputBuffers(Format format) {
        this.decoderOutputFramesPerPacket = this.audioCodec.framesPerPacket();
        this.decoderOutputSampleRate = this.audioCodec.samplingRate();
        this.decoderOutputNumOfChannels = this.audioCodec.numberOfChannels();
        tag();
        this.decoderOutputFormat = this.audioCodec.outputFormat();
        tag();
        this.audioCodec.bitsPerChannel();
        int i10 = format.bitDepth;
        this.decoderOutputBitsPerChannel = this.audioCodec.bitsPerChannel();
        String str = format.sampleMimeType;
        if (str == null) {
            str = "";
        }
        this.decoderOutputMimeType = str;
        String str2 = format.codecs;
        this.decoderOutputCodec = str2 != null ? str2 : "";
        this.decoderOutputBitRate = this.audioCodec.numberOfChannels() * this.audioCodec.samplingRate() * 16;
        int i11 = (this.decoderOutputFramesPerPacket * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) / this.decoderOutputSampleRate;
        MimeTypes.AUDIO_AAC.equals(format.sampleMimeType);
        int iCeil = MimeTypes.AUDIO_ALAC.equals(format.sampleMimeType) ? ((this.decoderOutputNumOfChannels * this.decoderOutputBitsPerChannel) / 8) * ((int) Math.ceil(50.0d / ((double) i11))) * this.decoderOutputFramesPerPacket : this.decoderOutputNumOfChannels * 4 * this.decoderOutputFramesPerPacket * 2;
        tag();
        ByteBuffer[] byteBufferArr = new ByteBuffer[8];
        for (int i12 = 0; i12 < 8; i12++) {
            byteBufferArr[i12] = ByteBuffer.allocateDirect(iCeil);
        }
        return byteBufferArr;
    }

    private ExoPlaybackException createRendererException(String str, int i10, int i11) {
        Exception audioRendererDecoderException;
        if (i10 != -41 && i10 != -40) {
            switch (i10) {
                case SVErrorCode.DecryptSampleError /* -28 */:
                case SVErrorCode.ErrorInvalidKDContext /* -27 */:
                case SVErrorCode.ErrorInvalidCKC /* -26 */:
                case SVErrorCode.ErrorInvalidKDExchange /* -25 */:
                case SVErrorCode.ErrorInvalidSPC /* -24 */:
                case SVErrorCode.ErrorGeneratingSPC /* -23 */:
                case SVErrorCode.ErrorGeneratingMovieId /* -22 */:
                case SVErrorCode.ErrorInvalidFPSCert /* -21 */:
                case SVErrorCode.ErrorFairPlay /* -20 */:
                    audioRendererDecoderException = new DrmException(i10, i11, str);
                    break;
                default:
                    audioRendererDecoderException = new AudioRendererException(str, i10, i11);
                    break;
            }
        } else {
            audioRendererDecoderException = new AudioRendererDecoderException(C0002c.m10d(str, composeAudioStreamInformationMessage()));
        }
        return ExoPlaybackException.createForRenderer(audioRendererDecoderException, getIndex(), null, 4);
    }

    private void decodeAudioBuffer(SVAudioBuffer sVAudioBuffer) {
        if (sVAudioBuffer.buffer().isEndOfStream()) {
            tag();
            sVAudioBuffer.buffer().data.position();
            this.inputStreamReceivedEOS = true;
        } else if (sVAudioBuffer.buffer().isDecodeOnly()) {
            tag();
            long j10 = sVAudioBuffer.buffer().timeUs;
            int i10 = this.decoderCounters.inputBufferCount;
            sVAudioBuffer.buffer().data.position();
            sVAudioBuffer.setWaitingToBeProcessed(false);
            sVAudioBuffer.buffer().clear();
            return;
        }
        LicenseKeyData licenseKeyDataObtainNewLicense = (sVAudioBuffer.buffer().appCryptoInfo == null || !sVAudioBuffer.buffer().appCryptoInfo.hasValidKeys()) ? null : this.drmManager.obtainNewLicense(new String(sVAudioBuffer.buffer().appCryptoInfo.data1));
        if (licenseKeyDataObtainNewLicense != null) {
            sVAudioBuffer.buffer().appCryptoInfo.data1 = licenseKeyDataObtainNewLicense.getKey().getBytes(StandardCharsets.UTF_8);
            sVAudioBuffer.buffer().appCryptoInfo.persistentKey = licenseKeyDataObtainNewLicense.isOffline();
        }
        AppCryptoInfo appCryptoInfo = this.appCryptoInfo;
        if (appCryptoInfo == null || !appCryptoInfo.equals(sVAudioBuffer.buffer().appCryptoInfo)) {
            AppCryptoInfo appCryptoInfo2 = new AppCryptoInfo(sVAudioBuffer.buffer().appCryptoInfo);
            this.appCryptoInfo = appCryptoInfo2;
            if (appCryptoInfo2.hasValidKeys()) {
                tag();
                AppCryptoInfo appCryptoInfo3 = this.appCryptoInfo;
                int i11 = appCryptoInfo3.protectionType;
                enqueueDecryptData(appCryptoInfo3);
            }
        }
        this.decoderCounters.inputBufferCount++;
        long j11 = sVAudioBuffer.buffer().timeUs / 1000;
        long j12 = this.decoderCounters.inputBufferCount;
        sVAudioBuffer.setWaitingToBeProcessed(true);
        StringBuilder sb2 = new StringBuilder("decodeAudioBuffer() id: ");
        sb2.append(this.audioRendererId);
        sb2.append(" bufferIdx: ");
        sb2.append(this.inputBufferIdx);
        sb2.append(" bufferTs: ");
        sb2.append(j11);
        C2446B.m3849c(sb2, " seqNum: ", j12, " size: ");
        sb2.append(sVAudioBuffer.buffer().data.position());
        sb2.append(" isEOS: ");
        sb2.append(this.inputStreamReceivedEOS);
        sb2.append(" replacedBufferKey: ");
        sb2.append(licenseKeyDataObtainNewLicense != null);
        LOGD(sb2.toString());
        if (this.audioCodec.enqueueSample(this.inputBufferIdx, sVAudioBuffer.buffer().timeUs, j12, sVAudioBuffer.buffer().data, this.inputStreamReceivedEOS) != 0) {
            tag();
            sVAudioBuffer.buffer().data.position();
            this.inputBufferIdx = (this.inputBufferIdx + 1) % 5;
            return;
        }
        StringBuilder sb3 = new StringBuilder("decodeAudioBuffer() SUCCESS pushing buffer bufferIdx: ");
        sb3.append(this.inputBufferIdx);
        sb3.append(" ts: ");
        sb3.append(sVAudioBuffer.buffer().timeUs);
        C2446B.m3849c(sb3, " seqNum: ", j12, " size: ");
        sb3.append(sVAudioBuffer.buffer().data.position());
        sb3.append(" isEOS: ");
        sb3.append(this.inputStreamReceivedEOS);
        LOGD(sb3.toString());
        this.inputBufferIdx = (this.inputBufferIdx + 1) % 5;
    }

    private void enqueueDecryptData(AppCryptoInfo appCryptoInfo) {
        int iContextIdentitifer = this.contextProvider.contextIdentitifer();
        int i10 = appCryptoInfo.protectionType;
        if (i10 == 3) {
            this.audioCodec.enqueueDecryptData(i10, appCryptoInfo.data1, appCryptoInfo.data2, false, iContextIdentitifer);
            return;
        }
        if (i10 == 2 || i10 == 6) {
            this.audioCodec.enqueueDecryptData(i10, appCryptoInfo.data1, new byte[0], false, iContextIdentitifer);
            return;
        }
        if (i10 != 5 && i10 != 7) {
            this.audioCodec.enqueueDecryptData(i10, null, null, false, iContextIdentitifer);
            return;
        }
        if (appCryptoInfo.data1 == null) {
            tag();
        } else {
            tag();
            int length = appCryptoInfo.data1.length;
        }
        this.audioCodec.enqueueDecryptData(appCryptoInfo.protectionType, appCryptoInfo.data1, null, appCryptoInfo.persistentKey, iContextIdentitifer);
    }

    private void enqueueDecryptDataReplacement(AppCryptoInfo appCryptoInfo, AppCryptoInfo appCryptoInfo2) {
        String.format("enqueueDecryptDataReplacement() for RendererId: %d, audioCodecState: %d", Integer.valueOf(this.audioRendererId), Integer.valueOf(this.audioCodec.state()));
        if (this.audioCodec.state() == 0 || this.audioCodec.state() == 1) {
            return;
        }
        int iContextIdentitifer = this.contextProvider.contextIdentitifer();
        int i10 = appCryptoInfo.protectionType;
        if (i10 == 3) {
            this.audioCodec.enqueueDecryptDataReplacement(i10, appCryptoInfo.data1, appCryptoInfo.data2, appCryptoInfo2.data1, appCryptoInfo2.data2, false, iContextIdentitifer);
            return;
        }
        if (i10 == 2 || i10 == 6) {
            this.audioCodec.enqueueDecryptDataReplacement(i10, appCryptoInfo.data1, new byte[0], appCryptoInfo2.data1, new byte[0], false, iContextIdentitifer);
            return;
        }
        if (i10 != 5 && i10 != 7) {
            this.audioCodec.enqueueDecryptDataReplacement(this.appCryptoInfo.protectionType, null, null, null, null, false, iContextIdentitifer);
            return;
        }
        if (appCryptoInfo.data1 == null) {
            tag();
        } else {
            tag();
            int length = this.appCryptoInfo.data1.length;
        }
        this.audioCodec.enqueueDecryptDataReplacement(appCryptoInfo.protectionType, appCryptoInfo.data1, null, appCryptoInfo2.data1, null, appCryptoInfo.persistentKey, iContextIdentitifer);
    }

    private void initializeAudioCodec(Format format) throws ExoPlaybackException {
        if (format != null && format.maxInputSize > 5760) {
            C18088c.m24075b("Format max input size is over 5k " + format.maxInputSize);
        }
        if (this.audioCodec.state() != 0) {
            if (changesDecoderOutput(format)) {
                tag();
                int i10 = format.sampleRate;
                format.toString();
                this.reconfigurationInProgress = true;
            } else {
                tag();
                Objects.toString(format);
            }
            this.audioCodec.enqueueAudioConfigurationChange(format, 1, this.audioSpecificInfo);
            return;
        }
        SVError sVErrorInit = this.audioCodec.init(format, this.audioSpecificInfo);
        if (sVErrorInit == null || sVErrorInit.errorCode() != 0) {
            this.internalErrorException = ExoPlaybackException.createForRenderer(new AudioRendererException(sVErrorInit.errorDescription(), sVErrorInit.errorCode(), sVErrorInit.componentErrorCode()), getIndex(), format, supportsFormat(format));
            signalPendingInternalError();
        }
        if (requiresOutputBuffers()) {
            ByteBuffer[] byteBufferArrCreateOutputBuffers = createOutputBuffers(format);
            registerOutputBuffers(byteBufferArrCreateOutputBuffers);
            this.decoderOutputBuffers.clear();
            this.decoderOutputBuffers.addAll(Arrays.asList(byteBufferArrCreateOutputBuffers));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    private void initializeAudioSink(Format format) throws ExoPlaybackException {
        int i10;
        int i11;
        tag();
        Format.toLogString(format);
        try {
            int iMax = Math.max(format.encoderDelay, 0);
            int iMax2 = Math.max(format.encoderPadding, 0);
            if (iMax == 0 && MimeTypes.AUDIO_AAC.equals(format.sampleMimeType)) {
                iMax = defaultEncoderDelay;
            }
            int i12 = iMax;
            int iBitsPerChannel = this.audioCodec.bitsPerChannel();
            if (iBitsPerChannel == 16) {
                i10 = 2;
            } else {
                if (iBitsPerChannel == 24) {
                    i11 = 536870912;
                } else if (iBitsPerChannel != 32) {
                    i10 = 2;
                } else {
                    i11 = C16311C.ENCODING_PCM_32BIT;
                }
                i10 = i11;
            }
            this.audioSink.configure(i10, this.decoderOutputNumOfChannels, this.decoderOutputSampleRate, 0, null, i12, iMax2);
            int i13 = this.audioSessionId;
            if (i13 > 0) {
                this.audioSink.setAudioSessionId(i13);
            }
        } catch (AudioSink.ConfigurationException e10) {
            Format.toLogString(format);
            this.internalErrorException = ExoPlaybackException.createForRenderer(new AudioRendererDecoderException(e10.getMessage()), getIndex(), format, supportsFormat(format));
            signalPendingInternalError();
        }
        if (this.isSoundCheckEnabled) {
            setVolumeNormalizationFactor(Float.valueOf(format.loudness));
            tag();
            Format.toLogString(format);
            handleMessage(2, Float.valueOf(this.pendingVolume));
        }
    }

    private void maybeNotifyFirstDecodedBuffer() {
        if (this.filledFirstBuffer) {
            return;
        }
        this.eventDispatcher.filledFirstDecodedBuffer();
        this.filledFirstBuffer = true;
    }

    private void maybeNotifyRenderedFirstFrame(SVAudioBuffer sVAudioBuffer) {
        if (this.renderedFirstFrame) {
            return;
        }
        tag();
        tag();
        long j10 = sVAudioBuffer.buffer().timeUs;
        this.eventDispatcher.renderedFirstFrame();
        this.renderedFirstFrame = true;
    }

    private static void printBytes(byte[] bArr, int i10, int i11) {
        if (bArr.length > i11) {
            while (i10 < i11) {
                String.format("%02x", Byte.valueOf(bArr[i10]));
                i10++;
            }
        }
    }

    private void registerOutputBuffers(ByteBuffer... byteBufferArr) {
        if (byteBufferArr == null || byteBufferArr.length <= 0) {
            tag();
        } else {
            this.audioCodec.registerOutputBuffers(byteBufferArr);
        }
    }

    private void reportToCrashlytics(String str) {
        C18088c.m24076c(new SVAudioRendererException(str));
    }

    private boolean requiresOutputBuffers() {
        int iSamplingRate = this.audioCodec.samplingRate();
        int iNumberOfChannels = this.audioCodec.numberOfChannels();
        int iOutputFormat = this.audioCodec.outputFormat();
        boolean zRequiresOutputBuffers = this.audioCodec.requiresOutputBuffers();
        if (!zRequiresOutputBuffers && iSamplingRate == this.decoderOutputSampleRate && iNumberOfChannels == this.decoderOutputNumOfChannels && iOutputFormat == this.decoderOutputFormat) {
            return zRequiresOutputBuffers;
        }
        tag();
        return true;
    }

    private void setAudioFormat(Format format) {
        this.oldInputFormat = this.inputFormat;
        this.inputFormat = format;
        tag();
        Format format2 = this.inputFormat;
        String str = format2.f53897id;
        String str2 = format2.containerMimeType;
        String str3 = format2.sampleMimeType;
        String str4 = format2.codecs;
        int i10 = format2.maxInputSize;
        int i11 = format2.encoderDelay;
        int i12 = format2.encoderPadding;
        SampleStream stream = getStream();
        this.eventDispatcher.inputFormatChanged(Long.valueOf(stream instanceof ProtectedSampleStream ? ((ProtectedSampleStream) stream).getAssetInfo().getPeriodId() : 0L), this.inputFormat);
    }

    private void setVolumeNormalizationFactor(Float f10) {
        float fCalculateVolumeFromLoudness = !Float.isNaN(f10.floatValue()) ? AudioRendererUtil.calculateVolumeFromLoudness(f10.floatValue(), TARGET_LOUDNESS_LUFS) : 1.0f;
        tag();
        this.soundCheckGain = fCalculateVolumeFromLoudness;
    }

    private void signalInternalErrorIfNeeded(SVError sVError) throws ExoPlaybackException {
        if (sVError == null || sVError.errorCode() == 0 || sVError.errorCode() == -2 || this.internalErrorHandlingInProgress || this.internalErrorException != null) {
            return;
        }
        this.internalErrorHandlingInProgress = true;
        ExoPlaybackException exoPlaybackExceptionCreateForRenderer = ExoPlaybackException.createForRenderer(new AudioRendererException(sVError.errorDescription(), sVError.errorCode(), sVError.componentErrorCode()), getIndex(), null, 4);
        this.internalErrorException = exoPlaybackExceptionCreateForRenderer;
        C18088c.m24076c(exoPlaybackExceptionCreateForRenderer);
        throw this.internalErrorException;
    }

    private void signalPendingInternalError() throws ExoPlaybackException {
        ExoPlaybackException exoPlaybackException;
        if (this.internalErrorHandlingInProgress || (exoPlaybackException = this.internalErrorException) == null) {
            return;
        }
        this.internalErrorHandlingInProgress = true;
        C18088c.m24076c(exoPlaybackException);
        throw this.internalErrorException;
    }

    private String tag() {
        String str;
        if (this.inputFormat != null) {
            str = " " + this.inputFormat.sampleRate + ":" + this.inputFormat.bitDepth + ":" + this.inputFormat.channelCount + ":" + this.audioSpecificInfo.position();
        } else {
            str = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(TAG);
        sb2.append(" ");
        sb2.append(name());
        sb2.append(" ");
        sb2.append(getIndex());
        sb2.append(":");
        return C1592m.m2677b(this.audioRendererId, str, sb2);
    }

    private void updateAudioSpecificInfo(Format format) {
        this.audioSpecificInfo.clear();
        Iterator<byte[]> it = format.initializationData.iterator();
        while (it.hasNext()) {
            this.audioSpecificInfo.put(it.next());
        }
        int iPosition = this.audioSpecificInfo.position();
        for (int i10 = 0; i10 < iPosition; i10++) {
            tag();
            String.format("%02x", Byte.valueOf(this.audioSpecificInfo.get(i10)));
        }
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioConsumptionObserver
    public void bufferToBeFilled(int i10) {
        this.handler.sendMessage(this.handler.obtainMessage(1, i10, 0));
    }

    public void destroy() {
        tag();
        SVAudioCodec sVAudioCodec = this.audioCodec;
        if (sVAudioCodec != null) {
            sVAudioCodec.stop();
            this.audioCodec.destroy();
            this.audioCodec = null;
        }
    }

    public AudioProcessor[] getAudioProcessors() {
        return this.audioProcessors;
    }

    public int getAudioRendererId() {
        return this.audioRendererId;
    }

    public int getAudioSessionId() {
        return this.audioSessionId;
    }

    public int getBitDepth() {
        return this.decoderOutputBitsPerChannel;
    }

    public int getBitRate() {
        return this.decoderOutputBitRate;
    }

    public String getCodec() {
        return this.decoderOutputCodec;
    }

    public String getCodecMimeType() {
        return this.decoderOutputMimeType;
    }

    public Format getInputFormat() {
        return this.inputFormat;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return this.audioSink.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
        long currentPositionUs = this.audioSink.getCurrentPositionUs(isEnded());
        StringBuilder sbM3021g = C1787a.m3021g(currentPositionUs, "getPositionUs() audioSinkPosition: ", " currentPosition: ");
        sbM3021g.append(this.currentPosition);
        LOGD(sbM3021g.toString());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.allowPositionDiscontinuity) {
                currentPositionUs = Math.max(this.currentPosition, currentPositionUs);
            }
            this.currentPosition = currentPositionUs;
            this.allowPositionDiscontinuity = false;
        }
        return this.currentPosition;
    }

    public int getSampleRate() {
        return this.decoderOutputSampleRate;
    }

    public VocalsAudioProcessor getVocalsAudioProcessor() {
        return this.vocalsAudioProcessor;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioConsumptionObserver
    public void handleErrorNotification(int i10, String str, int i11) {
        this.handler.sendMessage(this.handler.obtainMessage(3, i10, i11, str));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            if (i10 != 3) {
                return false;
            }
            this.internalErrorException = createRendererException((String) message.obj, message.arg1, message.arg2);
            return true;
        }
        SVAudioBuffer sVAudioBuffer = this.decoderInputBuffers.get(message.arg1);
        if (this.inputStreamReceivedEOS && sVAudioBuffer.buffer().isEndOfStream()) {
            tag();
        }
        sVAudioBuffer.setWaitingToBeProcessed(false);
        sVAudioBuffer.buffer().clear();
        return true;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void invalidatePeriodId(SampleStream sampleStream, long j10) {
        tag();
        if (sampleStream instanceof ProtectedSampleStream) {
            ((ProtectedSampleStream) sampleStream).getAssetInfo().setPeriodId(j10);
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.inputStreamReceivedEOS && this.outputStreamReceivedEOS && !this.audioSink.hasPendingData();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        SVAudioCodec sVAudioCodec = this.audioCodec;
        boolean z10 = false;
        if (sVAudioCodec == null) {
            return false;
        }
        boolean zHasPendingData = sVAudioCodec.hasPendingData();
        boolean zHasPendingData2 = this.audioSink.hasPendingData();
        boolean z11 = this.inputFormat != null;
        boolean zIsSourceReady = isSourceReady();
        if (zHasPendingData || zHasPendingData2 || (z11 && zIsSourceReady)) {
            z10 = true;
        }
        if (!z10) {
            LOGD("isReady() id: " + this.audioRendererId + " audioCodecHasData: " + zHasPendingData + " audioSinkHasData: " + zHasPendingData2 + " hasValidInputFormat: " + z11 + " sourceIsReady: " + zIsSourceReady + " isReady: " + z10);
        }
        return z10;
    }

    public String name() {
        SVAudioCodec sVAudioCodec = this.audioCodec;
        if (sVAudioCodec == null) {
            return "null";
        }
        try {
            return sVAudioCodec.name();
        } catch (Exception unused) {
            return "null";
        }
    }

    public void notifyStreamChanged() {
        this.eventDispatcher.decoderInitialized("SVAudioCodec", SystemClock.elapsedRealtime(), -1L);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
    public void onAudioSessionId(int i10) {
        tag();
        if (i10 > 0 && this.audioSessionId != i10) {
            tag();
            broadcastAudioSessionId(i10);
        }
        this.audioSessionId = i10;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
    public void onDeviceWithLowerSampleRate(int i10, int i11) {
        this.eventDispatcher.onDeviceWithLowerSampleRate(i10, i11);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
        tag();
        this.renderedFirstFrame = false;
        this.filledFirstBuffer = false;
        this.renderedFirstFrameStartTimestampMs = C16311C.TIME_UNSET;
        this.filledFirstBufferStartTimestampMs = C16311C.TIME_UNSET;
        this.decoderCounters.inputBufferCount = 0;
        this.appCryptoInfo = null;
        this.internalErrorException = null;
        this.internalErrorHandlingInProgress = false;
        this.audioCodec.reset();
        this.audioSink.reset();
        for (int i10 = 0; i10 < this.decoderInputBuffers.size(); i10++) {
            this.decoderInputBuffers.get(i10).reset();
        }
        for (int i11 = 0; i11 < this.decoderOutputBuffers.size(); i11++) {
            this.decoderOutputBuffers.get(i11).clear();
        }
        this.reconfigurationInProgress = false;
        this.inputStreamReceivedEOS = false;
        this.outputStreamReceivedEOS = false;
        this.outputStreamChanged = false;
        this.inputBufferIdx = 0;
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.handler = null;
        this.currentPosition = 0L;
        this.allowPositionDiscontinuity = false;
        this.outputBufferIdx = -1;
        this.outputBufferTs = 0L;
        this.inputFormat = null;
        this.decoderOutputSampleRate = 0;
        this.decoderOutputNumOfChannels = 0;
        this.decoderOutputFormat = 0;
        this.decoderOutputFramesPerPacket = 0;
        this.decoderOutputBitRate = 0;
        this.formatHolder.format = null;
        this.pendingVolume = 1.0f;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onEnabled(boolean z10) throws ExoPlaybackException {
        int iGenerateAudioSessionIdV21;
        tag();
        signalPendingInternalError();
        if (this.handler == null) {
            this.handler = new Handler(Looper.myLooper(), this);
        }
        if (this.audioSessionId <= 0 && (iGenerateAudioSessionIdV21 = C16311C.generateAudioSessionIdV21(this.context)) != -1) {
            this.audioSink.setAudioSessionId(iGenerateAudioSessionIdV21);
            broadcastAudioSessionId(iGenerateAudioSessionIdV21);
            this.audioSessionId = iGenerateAudioSessionIdV21;
        }
        if (this.audioCodec == null) {
            tag();
            C23305a c23305a = new C23305a(this.audioRendererId);
            this.audioCodec = c23305a;
            c23305a.setObserver(this.observer);
        }
    }

    @Override // com.google.android.exoplayer2.drm.appledrm.DrmManager.LicenseKeyListener
    public void onKeyRefreshed(LicenseKeyData licenseKeyData) {
        LicenseKeyData previousLicenseKeyData = licenseKeyData.getPreviousLicenseKeyData();
        AppCryptoInfo appCryptoInfo = this.appCryptoInfo;
        if (appCryptoInfo == null || previousLicenseKeyData == null) {
            return;
        }
        byte[] bArr = appCryptoInfo.data1;
        String key = previousLicenseKeyData.getKey();
        Charset charset = StandardCharsets.UTF_8;
        boolean zEquals = Arrays.equals(bArr, key.getBytes(charset));
        String.format("onKeyRefreshed() for RendererId: %d, isKeyEqual: %b, with matchingHashCodes: oldKey=%d currentRendererKeyToBeReplaced=%d, keyData: %s", Integer.valueOf(this.audioRendererId), Boolean.valueOf(zEquals), Integer.valueOf(Arrays.hashCode(this.appCryptoInfo.data1)), Integer.valueOf(Arrays.hashCode(previousLicenseKeyData.getKey().getBytes())), licenseKeyData);
        if (zEquals) {
            AppCryptoInfo appCryptoInfo2 = new AppCryptoInfo(this.appCryptoInfo);
            AppCryptoInfo appCryptoInfo3 = new AppCryptoInfo(this.appCryptoInfo);
            appCryptoInfo3.data1 = licenseKeyData.getKey().getBytes(charset);
            this.appCryptoInfo.data1 = licenseKeyData.getKey().getBytes(charset);
            enqueueDecryptDataReplacement(appCryptoInfo2, appCryptoInfo3);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
    public void onPositionDiscontinuity() {
        tag();
        if (this.reconfigurationInProgress) {
            tag();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long j10, boolean z10) throws ExoPlaybackException {
        tag();
        signalPendingInternalError();
        this.renderedFirstFrame = false;
        this.filledFirstBuffer = false;
        this.renderedFirstFrameStartTimestampMs = C16311C.TIME_UNSET;
        this.filledFirstBufferStartTimestampMs = C16311C.TIME_UNSET;
        this.currentPosition = j10;
        this.allowPositionDiscontinuity = true;
        this.outputBufferIdx = -1;
        this.outputBufferTs = 0L;
        this.audioSink.flush();
        SVError sVErrorDiscardData = this.audioCodec.discardData();
        this.appCryptoInfo = null;
        signalInternalErrorIfNeeded(sVErrorDiscardData);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onReset() {
        tag();
        try {
            super.onReset();
        } finally {
            this.audioSink.reset();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStarted() throws ExoPlaybackException {
        tag();
        signalPendingInternalError();
        this.inputStreamReceivedEOS = false;
        this.outputStreamReceivedEOS = false;
        this.outputStreamChanged = false;
        if (this.inputFormat == null) {
            tag();
            return;
        }
        SVError sVErrorStart = this.audioCodec.start();
        this.audioSink.play();
        signalInternalErrorIfNeeded(sVErrorStart);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStopped() throws ExoPlaybackException {
        tag();
        signalPendingInternalError();
        SVError sVErrorPause = this.audioCodec.pause();
        this.audioSink.pause();
        signalInternalErrorIfNeeded(sVErrorPause);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStreamChanged(Format[] formatArr, long j10) throws ExoPlaybackException {
        tag();
        int length = formatArr.length;
        notifyStreamChanged();
        this.renderedFirstFrame = false;
        this.filledFirstBuffer = false;
        signalPendingInternalError();
        if (this.underrunCounter > 0) {
            StringBuilder sb2 = new StringBuilder("Underrun count: ");
            sb2.append(this.underrunCounter);
            sb2.append(" format: ");
            Format format = this.inputFormat;
            sb2.append(format == null ? "null" : format.toString());
            C18088c.m24076c(new SVAudioRendererException(sb2.toString()));
            this.underrunCounter = 0;
        }
        this.inputStreamReceivedEOS = false;
        this.outputStreamReceivedEOS = false;
        this.outputStreamChanged = false;
        this.appCryptoInfo = null;
        this.inputFormat = null;
        this.formatHolder.format = null;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
    public void onUnderrun(int i10, long j10, long j11) {
        tag();
        if (this.reconfigurationInProgress) {
            tag();
            this.reconfigureOutputBuffers = true;
        }
        this.underrunCounter++;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j10, long j11) throws ExoPlaybackException {
        LOGD("render() id: " + this.audioRendererId + " positionMs: " + (j10 / 1000) + " elapsedRealtimeMs: " + (j11 / 1000));
        if (this.renderedFirstFrameStartTimestampMs == C16311C.TIME_UNSET && !this.renderedFirstFrame) {
            this.renderedFirstFrameStartTimestampMs = SystemClock.elapsedRealtime();
        }
        if (this.filledFirstBufferStartTimestampMs == C16311C.TIME_UNSET && !this.filledFirstBuffer) {
            this.filledFirstBufferStartTimestampMs = SystemClock.elapsedRealtime();
        }
        if (this.inputFormat == null) {
            LOGD(C1592m.m2677b(this.audioRendererId, " read from sample source until we get a audioStream format", new StringBuilder("render() id: ")));
            this.flagsOnlyBuffer.clear();
            int source = readSource(this.formatHolder, this.flagsOnlyBuffer, true);
            if (source != -5) {
                if (source != -4) {
                    tag();
                    return;
                }
                LOGD("render() RESULT_BUFFER_READ");
                Assertions.checkState(this.flagsOnlyBuffer.isEndOfStream());
                this.inputStreamReceivedEOS = true;
                return;
            }
            Format format = this.formatHolder.format;
            tag();
            Format.toLogString(format);
            updateAudioSpecificInfo(format);
            if (this.audioCodec != null) {
                initializeAudioCodec(format);
            }
            if (this.audioSink != null) {
                initializeAudioSink(format);
                this.audioSink.setAudioSessionId(getAudioSessionId());
            }
            setAudioFormat(format);
            if (getState() == 2) {
                SVError sVErrorStart = this.audioCodec.start();
                this.audioSink.play();
                signalInternalErrorIfNeeded(sVErrorStart);
            }
        }
        boolean z10 = false;
        if (this.reconfigurationInProgress && this.reconfigureOutputBuffers && !this.audioSink.hasPendingData()) {
            tag();
            int iState = this.audioCodec.state();
            this.audioCodec.stop();
            this.audioCodec.clearOutputBuffers();
            this.audioSink.reset();
            initializeAudioCodec(this.inputFormat);
            if (requiresOutputBuffers()) {
                ByteBuffer[] byteBufferArrCreateOutputBuffers = createOutputBuffers(this.inputFormat);
                registerOutputBuffers(byteBufferArrCreateOutputBuffers);
                this.decoderOutputBuffers.clear();
                this.decoderOutputBuffers.addAll(Arrays.asList(byteBufferArrCreateOutputBuffers));
            }
            initializeAudioSink(this.inputFormat);
            if (iState == 2) {
                signalInternalErrorIfNeeded(this.audioCodec.start());
                this.audioSink.play();
            }
            this.reconfigurationInProgress = false;
            this.reconfigureOutputBuffers = false;
            tag();
            getPositionUs();
            z10 = this.renderedFirstFrame && this.filledFirstBuffer;
        }
        consumeDecoderOutputBuffers();
        consumeFromInputStream();
        if (z10) {
            C18088c.m24076c(new Exception("Reconfigure from format: " + this.oldInputFormat + " to format: " + this.inputFormat));
        }
    }

    public void resetEventDispatcher(Handler handler, AudioRendererEventListener audioRendererEventListener) {
        this.eventDispatcher = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.audioSink.setPlaybackParameters(playbackParameters);
    }

    public void setVocalAttenuationStateProvider(VocalAttenuationStateProvider vocalAttenuationStateProvider) {
        this.vocalAttenuationStateProvider = vocalAttenuationStateProvider;
        if (VocalAttenuationStateProvider.INSTANCE.isDeviceSupported()) {
            this.resamplingAudioProcessor.setVocalAttenuationStateProvider(vocalAttenuationStateProvider);
            this.vocalsAudioProcessor.setVocalAttenuationStateProvider(vocalAttenuationStateProvider);
        }
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsFormat(Format format) throws ExoPlaybackException {
        String str = format.sampleMimeType;
        tag();
        signalPendingInternalError();
        int i10 = (MimeTypes.isAudio(str) && (MimeTypes.AUDIO_AAC.equals(format.sampleMimeType) || MimeTypes.AUDIO_ALAC.equals(format.sampleMimeType))) ? 4 : 0;
        int iCreate = RendererCapabilities.create(i10, 0, 0);
        tag();
        Integer.toBinaryString(i10);
        return iCreate;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i10, Object obj) throws ExoPlaybackException {
        tag();
        if (i10 == 2) {
            tag();
            Objects.toString(obj);
            float fFloatValue = ((Float) obj).floatValue();
            this.pendingVolume = fFloatValue;
            if (this.isSoundCheckEnabled) {
                fFloatValue *= this.soundCheckGain;
            }
            this.audioSink.setVolume(fFloatValue);
        } else if (i10 == 10001) {
            tag();
            Objects.toString(obj);
            this.isSoundCheckEnabled = ((Boolean) obj).booleanValue();
            Format format = this.inputFormat;
            setVolumeNormalizationFactor(Float.valueOf(format != null ? format.loudness : Float.NaN));
        }
        signalPendingInternalError();
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioConsumptionObserver
    public void endOfStream() {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    public MediaClock getMediaClock() {
        return this;
    }

    private void LOGD(String str) {
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioConsumptionObserver
    public void updatePlaybackPosition(long j10) {
    }
}
