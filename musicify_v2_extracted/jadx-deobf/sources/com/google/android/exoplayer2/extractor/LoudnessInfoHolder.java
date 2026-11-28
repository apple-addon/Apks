package com.google.android.exoplayer2.extractor;

import bi.AbstractC10062a;
import bi.AbstractC10064c;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1720k;
import p149Gj.C1725p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m26487d2 = {"Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;", "", "<init>", "()V", "normalizationInfo", "Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;", "value", "", "loudness", "getLoudness", "()F", "setFromMetadata", "", TtmlNode.TAG_METADATA, "Lcom/google/android/exoplayer2/metadata/Metadata;", "setFromComment", "data", "", "hasLoudnessInfo", "Companion", "ExoPlayerCore_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LoudnessInfoHolder {
    private static final String LOUDNESS_COMMENT_PATTERN = "^ ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})";
    private static final String LOUDNESS_DESCRIPTION = "iTunNORM";
    private static final String LOUDNESS_DOMAIN = "com.apple.iTunes";
    private static final float REFERENCE_LOUDNESS_LUFS = -16.0f;
    private static final float kNormalizationPowerGainCoeff = 1000.0f;
    private float loudness = Float.NaN;
    private Companion.NormalizationData normalizationInfo;
    private static final String TAG = C19965G.f64588a.mo26494b(LoudnessInfoHolder.class).mo26515i();

    private final boolean setFromComment(String data) {
        Pattern patternCompile = Pattern.compile(LOUDNESS_COMMENT_PATTERN);
        C19981l.m26524f(patternCompile, "compile(...)");
        C19981l.m26525g(data, "input");
        Matcher matcher = patternCompile.matcher(data);
        C19981l.m26524f(matcher, "matcher(...)");
        C1720k c1720kM2944d = C1725p.m2944d(matcher, 0, data);
        if (c1720kM2944d != null) {
            try {
                AbstractC10064c.d dVar = new AbstractC10064c.d((AbstractC10064c) c1720kM2944d.m2932b(), 1, ((AbstractC10062a) c1720kM2944d.m2932b()).mo822d());
                Companion.NormalizationData normalizationData = new Companion.NormalizationData(new int[]{Integer.parseInt((String) dVar.get(0), 16), Integer.parseInt((String) dVar.get(1), 16)}, new int[]{Integer.parseInt((String) dVar.get(2), 16), Integer.parseInt((String) dVar.get(3), 16)}, new int[]{Integer.parseInt((String) dVar.get(4), 16), Integer.parseInt((String) dVar.get(5), 16)}, new int[]{Integer.parseInt((String) dVar.get(6), 16), Integer.parseInt((String) dVar.get(7), 16)}, new int[]{Integer.parseInt((String) dVar.get(8), 16), Integer.parseInt((String) dVar.get(9), 16)});
                this.normalizationInfo = normalizationData;
                float fMax = Math.max(normalizationData.getAvgPerceivedPowerCoeff()[0], normalizationData.getAvgPerceivedPowerCoeff()[1]);
                float fMax2 = Math.max(normalizationData.getPeakAmplitude()[0], normalizationData.getPeakAmplitude()[1]);
                normalizationData.toString();
                if (fMax > 0.0f) {
                    float fSqrt = (float) Math.sqrt(kNormalizationPowerGainCoeff / fMax);
                    if (fMax2 > 0.0f && fSqrt * fMax2 >= 29200.0f) {
                        fSqrt = 29200.0f / fMax2;
                    }
                    float f10 = 10;
                    this.loudness = ((float) Math.rint((REFERENCE_LOUDNESS_LUFS - (((float) Math.log10(fSqrt)) * 20.0f)) * f10)) / f10;
                    String.format("%5.2f", Arrays.copyOf(new Object[]{Float.valueOf(fSqrt)}, 1));
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    public final float getLoudness() {
        return this.loudness;
    }

    public final boolean hasLoudnessInfo() {
        return (this.normalizationInfo == null || Float.isNaN(this.loudness)) ? false : true;
    }

    public final boolean setFromMetadata(com.google.android.exoplayer2.metadata.Metadata metadata) {
        C19981l.m26525g(metadata, "metadata");
        int length = metadata.length();
        for (int i10 = 0; i10 < length; i10++) {
            com.google.android.exoplayer2.metadata.Metadata.Entry entry = metadata.get(i10);
            if (entry instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entry;
                if (LOUDNESS_DOMAIN.equals(internalFrame.domain) && LOUDNESS_DESCRIPTION.equals(internalFrame.description)) {
                    String text = internalFrame.text;
                    C19981l.m26524f(text, "text");
                    if (setFromComment(text)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
