package p205jd;

import com.google.android.exoplayer2.C;
import p282nd.c;
import p282nd.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f61097d = (char[]) a.f61092a.clone();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f61098e = (byte[]) a.f61093b.clone();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f61099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f61100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char[] f61101c = {'\\', 0, '0', '0', 0, 0};

    public static int a(int i10, int i11) {
        if (i11 >= 56320 && i11 <= 57343) {
            return (i11 - 56320) + ((i10 - 55296) << 10) + C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(i11) + "; illegal combination");
    }

    public static void b(int i10) {
        throw new IllegalArgumentException(f.c(i10));
    }
}
