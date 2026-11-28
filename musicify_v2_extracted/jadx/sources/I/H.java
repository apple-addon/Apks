package I;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6608a = Math.max(1.0E-7f, Math.abs(0.1f));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6609b = Math.max(1.0E-4f, 1.0f) * (-4.2f);

    @Override // I.G
    public final float a(float f10, float f11, long j10) {
        float f12 = this.f6609b;
        return ((f11 / f12) * ((float) Math.exp((f12 * (j10 / 1000000)) / 1000.0f))) + (f10 - (f11 / f12));
    }

    @Override // I.G
    public final float b() {
        return this.f6608a;
    }

    @Override // I.G
    public final long c(float f10) {
        return ((long) ((((float) Math.log(this.f6608a / Math.abs(f10))) * 1000.0f) / this.f6609b)) * 1000000;
    }

    @Override // I.G
    public final float d(float f10, float f11) {
        float fAbs = Math.abs(f11);
        float f12 = this.f6608a;
        if (fAbs <= f12) {
            return f10;
        }
        double dLog = Math.log(Math.abs(f12 / f11));
        float f13 = this.f6609b;
        return ((f11 / f13) * ((float) Math.exp((((double) f13) * ((dLog / ((double) f13)) * ((double) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE))) / ((double) 1000.0f)))) + (f10 - (f11 / f13));
    }

    @Override // I.G
    public final float e(long j10, float f10) {
        return f10 * ((float) Math.exp(((j10 / 1000000) / 1000.0f) * this.f6609b));
    }
}
