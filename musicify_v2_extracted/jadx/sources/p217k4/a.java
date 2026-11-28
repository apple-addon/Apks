package p217k4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Objects;
import p509z3.A;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f61864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r f61865h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f61869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f61870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61871f;

    static {
        r.a aVar = new r.a();
        aVar.f86959n = A.n(MimeTypes.APPLICATION_ID3);
        f61864g = new r(aVar);
        r.a aVar2 = new r.a();
        aVar2.f86959n = A.n(MimeTypes.APPLICATION_SCTE35);
        f61865h = new r(aVar2);
    }

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f61866a = str;
        this.f61867b = str2;
        this.f61868c = j10;
        this.f61869d = j11;
        this.f61870e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f61868c == aVar.f61868c && this.f61869d == aVar.f61869d && Objects.equals(this.f61866a, aVar.f61866a) && Objects.equals(this.f61867b, aVar.f61867b) && Arrays.equals(this.f61870e, aVar.f61870e)) {
                return true;
            }
        }
        return false;
    }

    @Override // z3.z.a
    public final byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.f61870e;
        }
        return null;
    }

    @Override // z3.z.a
    public final r getWrappedMetadataFormat() {
        String str = this.f61866a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f61865h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f61864g;
            default:
                return null;
        }
    }

    public final int hashCode() {
        if (this.f61871f == 0) {
            String str = this.f61866a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f61867b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j10 = this.f61868c;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f61869d;
            this.f61871f = Arrays.hashCode(this.f61870e) + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
        }
        return this.f61871f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f61866a + ", id=" + this.f61869d + ", durationMs=" + this.f61868c + ", value=" + this.f61867b;
    }
}
