package p282nd;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final char[] f65884i = new char[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<char[]> f65886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f65889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f65890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f65891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char[] f65892h;

    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r1
      0x0027: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:6:0x0025, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    public final char[] a() {
        if (this.f65886b == null) {
            this.f65886b = new ArrayList<>();
        }
        this.f65887c = true;
        this.f65886b.add(this.f65889e);
        int length = this.f65889e.length;
        this.f65888d += length;
        this.f65890f = 0;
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
        this.f65889e = cArr;
        return cArr;
    }

    public final String toString() {
        if (this.f65891g == null) {
            char[] cArr = this.f65892h;
            if (cArr != null) {
                this.f65891g = new String(cArr);
            } else {
                if (this.f65885a >= 0) {
                    this.f65891g = "";
                    return "";
                }
                int i10 = this.f65888d;
                int i11 = this.f65890f;
                if (i10 == 0) {
                    this.f65891g = i11 != 0 ? new String(this.f65889e, 0, i11) : "";
                } else {
                    StringBuilder sb2 = new StringBuilder(i10 + i11);
                    ArrayList<char[]> arrayList = this.f65886b;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i12 = 0; i12 < size; i12++) {
                            char[] cArr2 = this.f65886b.get(i12);
                            sb2.append(cArr2, 0, cArr2.length);
                        }
                    }
                    sb2.append(this.f65889e, 0, this.f65890f);
                    this.f65891g = sb2.toString();
                }
            }
        }
        return this.f65891g;
    }
}
