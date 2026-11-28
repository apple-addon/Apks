package p715jd;

import com.google.android.exoplayer2.C16311C;
import p780nd.C20799c;
import p780nd.C20804h;

/* JADX INFO: renamed from: jd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19498b {

    /* JADX INFO: renamed from: d */
    public static final char[] f62686d = (char[]) C19497a.f62681a.clone();

    /* JADX INFO: renamed from: e */
    public static final byte[] f62687e = (byte[]) C19497a.f62682b.clone();

    /* JADX INFO: renamed from: a */
    public C20804h f62688a;

    /* JADX INFO: renamed from: b */
    public C20799c f62689b;

    /* JADX INFO: renamed from: c */
    public final char[] f62690c = {'\\', 0, '0', '0', 0, 0};

    /* JADX INFO: renamed from: a */
    public static int m25856a(int i10, int i11) {
        if (i11 >= 56320 && i11 <= 57343) {
            return (i11 - 56320) + ((i10 - 55296) << 10) + C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(i11) + "; illegal combination");
    }

    /* JADX INFO: renamed from: b */
    public static void m25857b(int i10) {
        throw new IllegalArgumentException(C19502f.m25875c(i10));
    }
}
