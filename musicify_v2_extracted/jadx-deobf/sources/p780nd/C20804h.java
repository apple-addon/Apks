package p780nd;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;

/* JADX INFO: renamed from: nd.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20804h {

    /* JADX INFO: renamed from: i */
    public static final char[] f67540i = new char[0];

    /* JADX INFO: renamed from: a */
    public int f67541a;

    /* JADX INFO: renamed from: b */
    public ArrayList<char[]> f67542b;

    /* JADX INFO: renamed from: c */
    public boolean f67543c;

    /* JADX INFO: renamed from: d */
    public int f67544d;

    /* JADX INFO: renamed from: e */
    public char[] f67545e;

    /* JADX INFO: renamed from: f */
    public int f67546f;

    /* JADX INFO: renamed from: g */
    public String f67547g;

    /* JADX INFO: renamed from: h */
    public char[] f67548h;

    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r1
      0x0027: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:6:0x0025, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final char[] m27384a() {
        if (this.f67542b == null) {
            this.f67542b = new ArrayList<>();
        }
        this.f67543c = true;
        this.f67542b.add(this.f67545e);
        int length = this.f67545e.length;
        this.f67544d += length;
        this.f67546f = 0;
        int i10 = length + (length >> 1);
        int i11 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        if (i10 < 1000) {
            i10 = i11;
        } else {
            i11 = 262144;
            if (i10 > 262144) {
                i10 = i11;
            }
        }
        char[] cArr = new char[i10];
        this.f67545e = cArr;
        return cArr;
    }

    public final String toString() {
        if (this.f67547g == null) {
            char[] cArr = this.f67548h;
            if (cArr != null) {
                this.f67547g = new String(cArr);
            } else {
                if (this.f67541a >= 0) {
                    this.f67547g = "";
                    return "";
                }
                int i10 = this.f67544d;
                int i11 = this.f67546f;
                if (i10 == 0) {
                    this.f67547g = i11 != 0 ? new String(this.f67545e, 0, i11) : "";
                } else {
                    StringBuilder sb2 = new StringBuilder(i10 + i11);
                    ArrayList<char[]> arrayList = this.f67542b;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i12 = 0; i12 < size; i12++) {
                            char[] cArr2 = this.f67542b.get(i12);
                            sb2.append(cArr2, 0, cArr2.length);
                        }
                    }
                    sb2.append(this.f67545e, 0, this.f67546f);
                    this.f67547g = sb2.toString();
                }
            }
        }
        return this.f67547g;
    }
}
