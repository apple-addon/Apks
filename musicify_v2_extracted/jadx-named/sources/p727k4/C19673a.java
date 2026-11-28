package p727k4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Objects;
import p987z3.C25700A;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: k4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19673a implements C25747z.a {

    /* JADX INFO: renamed from: g */
    public static final C25739r f63468g;

    /* JADX INFO: renamed from: h */
    public static final C25739r f63469h;

    /* JADX INFO: renamed from: a */
    public final String f63470a;

    /* JADX INFO: renamed from: b */
    public final String f63471b;

    /* JADX INFO: renamed from: c */
    public final long f63472c;

    /* JADX INFO: renamed from: d */
    public final long f63473d;

    /* JADX INFO: renamed from: e */
    public final byte[] f63474e;

    /* JADX INFO: renamed from: f */
    public int f63475f;

    static {
        C25739r.a aVar = new C25739r.a();
        aVar.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_ID3);
        f63468g = new C25739r(aVar);
        C25739r.a aVar2 = new C25739r.a();
        aVar2.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_SCTE35);
        f63469h = new C25739r(aVar2);
    }

    public C19673a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f63470a = str;
        this.f63471b = str2;
        this.f63472c = j10;
        this.f63473d = j11;
        this.f63474e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C19673a.class == obj.getClass()) {
            C19673a c19673a = (C19673a) obj;
            if (this.f63472c == c19673a.f63472c && this.f63473d == c19673a.f63473d && Objects.equals(this.f63470a, c19673a.f63470a) && Objects.equals(this.f63471b, c19673a.f63471b) && Arrays.equals(this.f63474e, c19673a.f63474e)) {
                return true;
            }
        }
        return false;
    }

    @Override // p987z3.C25747z.a
    public final byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.f63474e;
        }
        return null;
    }

    @Override // p987z3.C25747z.a
    public final C25739r getWrappedMetadataFormat() {
        String str = this.f63470a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f63469h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f63468g;
            default:
                return null;
        }
    }

    public final int hashCode() {
        if (this.f63475f == 0) {
            String str = this.f63470a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f63471b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j10 = this.f63472c;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f63473d;
            this.f63475f = Arrays.hashCode(this.f63474e) + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
        }
        return this.f63475f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f63470a + ", id=" + this.f63473d + ", durationMs=" + this.f63472c + ", value=" + this.f63471b;
    }
}
