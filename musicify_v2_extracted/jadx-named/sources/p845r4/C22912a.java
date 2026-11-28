package p845r4;

import java.io.IOException;
import java.util.ArrayDeque;
import p521Z3.C8196j;

/* JADX INFO: renamed from: r4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22912a {

    /* JADX INFO: renamed from: a */
    public final byte[] f76397a = new byte[8];

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<a> f76398b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    public final C22915d f76399c = new C22915d();

    /* JADX INFO: renamed from: d */
    public C22913b.a f76400d;

    /* JADX INFO: renamed from: e */
    public int f76401e;

    /* JADX INFO: renamed from: f */
    public int f76402f;

    /* JADX INFO: renamed from: g */
    public long f76403g;

    /* JADX INFO: renamed from: r4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f76404a;

        /* JADX INFO: renamed from: b */
        public final long f76405b;

        public a(int i10, long j10) {
            this.f76404a = i10;
            this.f76405b = j10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m29236a(C8196j c8196j, int i10) throws IOException {
        byte[] bArr = this.f76397a;
        c8196j.readFully(bArr, 0, i10, false);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (bArr[i11] & 255));
        }
        return j10;
    }
}
