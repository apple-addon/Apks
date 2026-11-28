package p170I;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;

/* JADX INFO: renamed from: I.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2055H implements InterfaceC2053G {

    /* JADX INFO: renamed from: a */
    public final float f6673a = Math.max(1.0E-7f, Math.abs(0.1f));

    /* JADX INFO: renamed from: b */
    public final float f6674b = Math.max(1.0E-4f, 1.0f) * (-4.2f);

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: a */
    public final float mo3030a(float f10, float f11, long j10) {
        float f12 = this.f6674b;
        return ((f11 / f12) * ((float) Math.exp((f12 * (j10 / 1000000)) / 1000.0f))) + (f10 - (f11 / f12));
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: b */
    public final float mo3031b() {
        return this.f6673a;
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: c */
    public final long mo3032c(float f10) {
        return ((long) ((((float) Math.log(this.f6673a / Math.abs(f10))) * 1000.0f) / this.f6674b)) * 1000000;
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: d */
    public final float mo3033d(float f10, float f11) {
        float fAbs = Math.abs(f11);
        float f12 = this.f6673a;
        if (fAbs <= f12) {
            return f10;
        }
        double dLog = Math.log(Math.abs(f12 / f11));
        float f13 = this.f6674b;
        return ((f11 / f13) * ((float) Math.exp((((double) f13) * ((dLog / ((double) f13)) * ((double) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE))) / ((double) 1000.0f)))) + (f10 - (f11 / f13));
    }

    @Override // p170I.InterfaceC2053G
    /* JADX INFO: renamed from: e */
    public final float mo3034e(long j10, float f10) {
        return f10 * ((float) Math.exp(((j10 / 1000000) / 1000.0f) * this.f6674b));
    }
}
