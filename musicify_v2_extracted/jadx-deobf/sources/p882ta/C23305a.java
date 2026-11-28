package p882ta;

import com.apple.android.music.playback.renderer.SVAudioCodec;
import com.apple.android.music.playback.renderer.SVAudioRendererObserver;
import com.apple.android.music.renderer.javanative.SVAudioDecoderConfig;
import com.apple.android.music.renderer.javanative.SVAudioDecoderJNI;
import com.apple.android.music.renderer.javanative.SVBuffer;
import com.apple.android.music.renderer.javanative.SVError;
import com.google.android.exoplayer2.Format;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: ta.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23305a implements SVAudioCodec {

    /* JADX INFO: renamed from: a */
    public SVAudioDecoderJNI f77913a;

    /* JADX INFO: renamed from: b */
    public ArrayList<SVBuffer> f77914b = new ArrayList<>();

    public C23305a(int i10) {
        this.f77913a = new SVAudioDecoderJNI(i10);
    }

    /* JADX INFO: renamed from: a */
    public static SVAudioDecoderJNI.AudioFormatDescription m29613a(Format format) {
        SVAudioDecoderJNI.AudioFormatDescription audioFormatDescription = new SVAudioDecoderJNI.AudioFormatDescription();
        audioFormatDescription.format(format.pcmEncoding);
        audioFormatDescription.sampleRate(format.sampleRate);
        audioFormatDescription.framesPerPacket(4096L);
        audioFormatDescription.numberOfChannels(format.channelCount);
        return audioFormatDescription;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int bitsPerChannel() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.bitsPerChannel();
        }
        return 0;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void bufferConsumed(int i10) {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            sVAudioDecoderJNI.bufferConsumed(i10);
        }
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final SVBuffer bufferToBeRendered() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.bufferToBeRendered();
        }
        return null;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void clearOutputBuffers() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            sVAudioDecoderJNI.clearOutputBuffers();
            this.f77914b.clear();
        }
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void destroy() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            sVAudioDecoderJNI.deallocate();
            this.f77913a = null;
        }
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final SVError discardData() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.discardData();
        }
        return null;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int enqueueAudioConfigurationChange(Format format, int i10, ByteBuffer byteBuffer) {
        if (this.f77913a == null) {
            return 0;
        }
        SVAudioDecoderJNI.AudioFormatDescription audioFormatDescriptionM29613a = m29613a(format);
        SVAudioDecoderConfig.SVAudioDecoderConfigSRef sVAudioDecoderConfigSRefCreate = SVAudioDecoderConfig.SVAudioDecoderConfigSRef.create(i10, byteBuffer);
        this.f77913a.enqueueAudioConfigChange(format.sampleMimeType, audioFormatDescriptionM29613a, 0L, sVAudioDecoderConfigSRefCreate);
        sVAudioDecoderConfigSRefCreate.deallocate();
        return 0;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void enqueueDecryptData(int i10, byte[] bArr, byte[] bArr2, boolean z10, int i11) {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            sVAudioDecoderJNI.enqueueDecryptionData(i10, bArr, bArr != null ? bArr.length : 0, bArr2, bArr2 != null ? bArr2.length : 0, z10, i11);
        }
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void enqueueDecryptDataReplacement(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z10, int i11) {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI == null) {
            return;
        }
        sVAudioDecoderJNI.enqueueDecryptionDataReplacement(i10, bArr, bArr != null ? bArr.length : 0, bArr2, bArr2 != null ? bArr2.length : 0, bArr3, bArr3 != null ? bArr3.length : 0, bArr4, bArr4 != null ? bArr4.length : 0, z10, i11);
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int enqueueSample(int i10, long j10, long j11, ByteBuffer byteBuffer, boolean z10) {
        if (this.f77913a == null) {
            return -1;
        }
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        int iEnqueueSample = this.f77913a.enqueueSample(i10, j10, j11, byteBuffer, iPosition, z10);
        byteBuffer.position(iPosition);
        return iEnqueueSample;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int framesPerPacket() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.framesPerPacket();
        }
        return 0;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final boolean hasPendingData() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.hasPendingData();
        }
        return false;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final SVError init(Format format, ByteBuffer byteBuffer) {
        if (this.f77913a == null) {
            return null;
        }
        SVAudioDecoderJNI.AudioFormatDescription audioFormatDescriptionM29613a = m29613a(format);
        SVAudioDecoderConfig.SVAudioDecoderConfigSRef sVAudioDecoderConfigSRefCreate = SVAudioDecoderConfig.SVAudioDecoderConfigSRef.create(byteBuffer, 0, 0);
        SVError sVErrorInit = this.f77913a.init(format.sampleMimeType, audioFormatDescriptionM29613a, sVAudioDecoderConfigSRefCreate);
        sVAudioDecoderConfigSRefCreate.deallocate();
        return sVErrorInit;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final String name() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        return sVAudioDecoderJNI != null ? sVAudioDecoderJNI.name() : "null";
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int numberOfChannels() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.numberOfChannels();
        }
        return 0;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int outputFormat() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.outputFormat();
        }
        return 0;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final SVError pause() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.pause();
        }
        return null;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final boolean registerOutputBuffers(ByteBuffer... byteBufferArr) {
        int i10 = 0;
        if (this.f77913a == null || byteBufferArr == null || byteBufferArr.length <= 0) {
            return false;
        }
        ArrayList<SVBuffer> arrayList = new ArrayList<>();
        boolean z10 = false;
        while (i10 < byteBufferArr.length) {
            SVBuffer sVBuffer = new SVBuffer(i10, byteBufferArr[i10]);
            boolean zRegisterOutputBuffer = this.f77913a.registerOutputBuffer(sVBuffer);
            if (!zRegisterOutputBuffer) {
                sVBuffer.deallocate();
                z10 = zRegisterOutputBuffer;
                break;
            }
            arrayList.add(sVBuffer);
            i10++;
            z10 = zRegisterOutputBuffer;
        }
        ArrayList<SVBuffer> arrayList2 = this.f77914b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        this.f77914b = arrayList;
        return z10;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final boolean requiresOutputBuffers() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.requiresOutputBuffers();
        }
        return false;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final SVError reset() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        SVError sVErrorReset = sVAudioDecoderJNI != null ? sVAudioDecoderJNI.reset() : null;
        this.f77914b.clear();
        return sVErrorReset;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int samplingRate() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.samplingRate();
        }
        return 0;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void setObserver(SVAudioRendererObserver sVAudioRendererObserver) {
        this.f77913a.setObserver(sVAudioRendererObserver.getObserverJNIPtr());
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final SVError start() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.start();
        }
        return null;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int state() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.state();
        }
        return 0;
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final SVError stop() {
        SVAudioDecoderJNI sVAudioDecoderJNI = this.f77913a;
        if (sVAudioDecoderJNI != null) {
            return sVAudioDecoderJNI.stop();
        }
        return null;
    }
}
