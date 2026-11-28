package p354r4;

import Z3.C2802j;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f74679a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<C0817a> f74680b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f74681c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b.a f74682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74685g;

    /* JADX INFO: renamed from: r4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0817a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f74687b;

        public C0817a(int i10, long j10) {
            this.f74686a = i10;
            this.f74687b = j10;
        }
    }

    public final long a(C2802j c2802j, int i10) throws IOException {
        byte[] bArr = this.f74679a;
        c2802j.readFully(bArr, 0, i10, false);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (bArr[i11] & 255));
        }
        return j10;
    }
}
