package D3;

import C3.I;
import F3.m;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2623a;

        public a(d dVar, c cVar) throws b {
            int i10 = cVar.f2624a;
            m.n(i10 == 6 || i10 == 3);
            ByteBuffer byteBuffer = cVar.f2625b;
            int iMin = Math.min(4, byteBuffer.remaining());
            byte[] bArr = new byte[iMin];
            byteBuffer.asReadOnlyBuffer().get(bArr);
            I i11 = new I(bArr, iMin);
            if (dVar.f2626a) {
                throw new b();
            }
            if (i11.f()) {
                this.f2623a = false;
                return;
            }
            int iG = i11.g(2);
            boolean zF = i11.f();
            if (dVar.f2627b) {
                throw new b();
            }
            if (!zF) {
                this.f2623a = true;
                return;
            }
            boolean zF2 = (iG == 3 || iG == 0) ? true : i11.f();
            i11.n();
            if (!dVar.f2629d) {
                throw new b();
            }
            if (i11.f()) {
                if (!dVar.f2630e) {
                    throw new b();
                }
                i11.n();
            }
            if (dVar.f2628c) {
                throw new b();
            }
            if (iG != 3) {
                i11.n();
            }
            i11.o(dVar.f2631f);
            if (iG != 2 && iG != 0 && !zF2) {
                i11.o(3);
            }
            this.f2623a = ((iG == 3 || iG == 0) ? 255 : i11.g(8)) != 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ByteBuffer f2625b;

        public c(int i10, ByteBuffer byteBuffer) {
            this.f2624a = i10;
            this.f2625b = byteBuffer;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f2630e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f2631f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f2632g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f2633h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f2634i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f2635j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f2636k;
        public final boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final byte f2637m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final byte f2638n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final byte f2639o;

        public d(c cVar) throws b {
            m.n(cVar.f2624a == 1);
            ByteBuffer byteBuffer = cVar.f2625b;
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.asReadOnlyBuffer().get(bArr);
            I i10 = new I(bArr, iRemaining);
            this.f2632g = i10.g(3);
            i10.n();
            boolean zF = i10.f();
            this.f2626a = zF;
            if (zF) {
                i10.g(5);
                this.f2627b = false;
                this.f2633h = false;
            } else {
                if (i10.f()) {
                    i10.o(64);
                    if (i10.f()) {
                        int i11 = 0;
                        while (!i10.f()) {
                            i11++;
                        }
                        if (i11 < 32) {
                            i10.o(i11);
                        }
                    }
                    boolean zF2 = i10.f();
                    this.f2627b = zF2;
                    if (zF2) {
                        i10.o(47);
                    }
                } else {
                    this.f2627b = false;
                }
                this.f2633h = i10.f();
                int iG = i10.g(5);
                for (int i12 = 0; i12 <= iG; i12++) {
                    i10.o(12);
                    if (i12 == 0) {
                        if (i10.g(5) > 7) {
                            i10.f();
                        }
                    } else if (i10.g(5) > 7) {
                        i10.n();
                    }
                    if (this.f2627b) {
                        i10.n();
                    }
                    if (this.f2633h && i10.f()) {
                        if (i12 == 0) {
                            i10.g(4);
                        } else {
                            i10.o(4);
                        }
                    }
                }
            }
            int iG2 = i10.g(4);
            int iG3 = i10.g(4);
            i10.o(iG2 + 1);
            i10.o(iG3 + 1);
            if (this.f2626a) {
                this.f2628c = false;
            } else {
                this.f2628c = i10.f();
            }
            if (this.f2628c) {
                i10.o(4);
                i10.o(3);
            }
            i10.o(3);
            if (this.f2626a) {
                this.f2630e = true;
                this.f2629d = true;
                this.f2631f = 0;
            } else {
                i10.o(4);
                boolean zF3 = i10.f();
                if (zF3) {
                    i10.o(2);
                }
                if (i10.f()) {
                    this.f2629d = true;
                } else {
                    this.f2629d = i10.f();
                }
                if (!this.f2629d || i10.f()) {
                    this.f2630e = true;
                } else {
                    this.f2630e = i10.f();
                }
                if (zF3) {
                    this.f2631f = i10.g(3) + 1;
                } else {
                    this.f2631f = 0;
                }
            }
            i10.o(3);
            boolean zF4 = i10.f();
            if (this.f2632g == 2 && zF4) {
                this.f2634i = i10.f();
            } else {
                this.f2634i = false;
            }
            if (this.f2632g != 1) {
                this.f2635j = i10.f();
            } else {
                this.f2635j = false;
            }
            if (i10.f()) {
                this.f2637m = (byte) i10.g(8);
                this.f2638n = (byte) i10.g(8);
                this.f2639o = (byte) i10.g(8);
            } else {
                this.f2637m = (byte) 0;
                this.f2638n = (byte) 0;
                this.f2639o = (byte) 0;
            }
            if (this.f2635j) {
                i10.n();
                this.f2636k = false;
                this.l = false;
            } else if (this.f2637m == 1 && this.f2638n == 13 && this.f2639o == 0) {
                this.f2636k = false;
                this.l = false;
            } else {
                i10.n();
                int i13 = this.f2632g;
                if (i13 == 0) {
                    this.f2636k = true;
                    this.l = true;
                } else if (i13 == 1) {
                    this.f2636k = false;
                    this.l = false;
                } else if (this.f2634i) {
                    boolean zF5 = i10.f();
                    this.f2636k = zF5;
                    if (zF5) {
                        this.l = i10.f();
                    } else {
                        this.l = false;
                    }
                } else {
                    this.f2636k = true;
                    this.l = false;
                }
                if (this.f2636k && this.l) {
                    i10.g(2);
                }
            }
            i10.n();
        }
    }

    public static ArrayList a(ByteBuffer byteBuffer) {
        int iRemaining;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b10 = byteBufferAsReadOnlyBuffer.get();
                int i10 = (b10 >> 3) & 15;
                if (((b10 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                if (((b10 >> 1) & 1) != 0) {
                    iRemaining = 0;
                    for (int i11 = 0; i11 < 8; i11++) {
                        byte b11 = byteBufferAsReadOnlyBuffer.get();
                        iRemaining |= (b11 & 127) << (i11 * 7);
                        if ((b11 & 128) == 0) {
                            break;
                        }
                    }
                } else {
                    iRemaining = byteBufferAsReadOnlyBuffer.remaining();
                }
                if (byteBufferAsReadOnlyBuffer.position() + iRemaining > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iRemaining);
                arrayList.add(new c(i10, byteBufferDuplicate));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iRemaining);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }
}
