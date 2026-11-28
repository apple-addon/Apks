package p069D3;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p047C3.C0495I;
import p112F3.C1255m;

/* JADX INFO: renamed from: D3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0780h {

    /* JADX INFO: renamed from: D3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final boolean f2624a;

        public a(d dVar, c cVar) throws b {
            int i10 = cVar.f2625a;
            C1255m.m2200n(i10 == 6 || i10 == 3);
            ByteBuffer byteBuffer = cVar.f2626b;
            int iMin = Math.min(4, byteBuffer.remaining());
            byte[] bArr = new byte[iMin];
            byteBuffer.asReadOnlyBuffer().get(bArr);
            C0495I c0495i = new C0495I(bArr, iMin);
            if (dVar.f2627a) {
                throw new b();
            }
            if (c0495i.m854f()) {
                this.f2624a = false;
                return;
            }
            int iM855g = c0495i.m855g(2);
            boolean zM854f = c0495i.m854f();
            if (dVar.f2628b) {
                throw new b();
            }
            if (!zM854f) {
                this.f2624a = true;
                return;
            }
            boolean zM854f2 = (iM855g == 3 || iM855g == 0) ? true : c0495i.m854f();
            c0495i.m862n();
            if (!dVar.f2630d) {
                throw new b();
            }
            if (c0495i.m854f()) {
                if (!dVar.f2631e) {
                    throw new b();
                }
                c0495i.m862n();
            }
            if (dVar.f2629c) {
                throw new b();
            }
            if (iM855g != 3) {
                c0495i.m862n();
            }
            c0495i.m863o(dVar.f2632f);
            if (iM855g != 2 && iM855g != 0 && !zM854f2) {
                c0495i.m863o(3);
            }
            this.f2624a = ((iM855g == 3 || iM855g == 0) ? 255 : c0495i.m855g(8)) != 0;
        }
    }

    /* JADX INFO: renamed from: D3.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Exception {
    }

    /* JADX INFO: renamed from: D3.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f2625a;

        /* JADX INFO: renamed from: b */
        public final ByteBuffer f2626b;

        public c(int i10, ByteBuffer byteBuffer) {
            this.f2625a = i10;
            this.f2626b = byteBuffer;
        }
    }

    /* JADX INFO: renamed from: D3.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final boolean f2627a;

        /* JADX INFO: renamed from: b */
        public final boolean f2628b;

        /* JADX INFO: renamed from: c */
        public final boolean f2629c;

        /* JADX INFO: renamed from: d */
        public final boolean f2630d;

        /* JADX INFO: renamed from: e */
        public final boolean f2631e;

        /* JADX INFO: renamed from: f */
        public final int f2632f;

        /* JADX INFO: renamed from: g */
        public final int f2633g;

        /* JADX INFO: renamed from: h */
        public final boolean f2634h;

        /* JADX INFO: renamed from: i */
        public final boolean f2635i;

        /* JADX INFO: renamed from: j */
        public final boolean f2636j;

        /* JADX INFO: renamed from: k */
        public final boolean f2637k;

        /* JADX INFO: renamed from: l */
        public final boolean f2638l;

        /* JADX INFO: renamed from: m */
        public final byte f2639m;

        /* JADX INFO: renamed from: n */
        public final byte f2640n;

        /* JADX INFO: renamed from: o */
        public final byte f2641o;

        public d(c cVar) throws b {
            C1255m.m2200n(cVar.f2625a == 1);
            ByteBuffer byteBuffer = cVar.f2626b;
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.asReadOnlyBuffer().get(bArr);
            C0495I c0495i = new C0495I(bArr, iRemaining);
            this.f2633g = c0495i.m855g(3);
            c0495i.m862n();
            boolean zM854f = c0495i.m854f();
            this.f2627a = zM854f;
            if (zM854f) {
                c0495i.m855g(5);
                this.f2628b = false;
                this.f2634h = false;
            } else {
                if (c0495i.m854f()) {
                    c0495i.m863o(64);
                    if (c0495i.m854f()) {
                        int i10 = 0;
                        while (!c0495i.m854f()) {
                            i10++;
                        }
                        if (i10 < 32) {
                            c0495i.m863o(i10);
                        }
                    }
                    boolean zM854f2 = c0495i.m854f();
                    this.f2628b = zM854f2;
                    if (zM854f2) {
                        c0495i.m863o(47);
                    }
                } else {
                    this.f2628b = false;
                }
                this.f2634h = c0495i.m854f();
                int iM855g = c0495i.m855g(5);
                for (int i11 = 0; i11 <= iM855g; i11++) {
                    c0495i.m863o(12);
                    if (i11 == 0) {
                        if (c0495i.m855g(5) > 7) {
                            c0495i.m854f();
                        }
                    } else if (c0495i.m855g(5) > 7) {
                        c0495i.m862n();
                    }
                    if (this.f2628b) {
                        c0495i.m862n();
                    }
                    if (this.f2634h && c0495i.m854f()) {
                        if (i11 == 0) {
                            c0495i.m855g(4);
                        } else {
                            c0495i.m863o(4);
                        }
                    }
                }
            }
            int iM855g2 = c0495i.m855g(4);
            int iM855g3 = c0495i.m855g(4);
            c0495i.m863o(iM855g2 + 1);
            c0495i.m863o(iM855g3 + 1);
            if (this.f2627a) {
                this.f2629c = false;
            } else {
                this.f2629c = c0495i.m854f();
            }
            if (this.f2629c) {
                c0495i.m863o(4);
                c0495i.m863o(3);
            }
            c0495i.m863o(3);
            if (this.f2627a) {
                this.f2631e = true;
                this.f2630d = true;
                this.f2632f = 0;
            } else {
                c0495i.m863o(4);
                boolean zM854f3 = c0495i.m854f();
                if (zM854f3) {
                    c0495i.m863o(2);
                }
                if (c0495i.m854f()) {
                    this.f2630d = true;
                } else {
                    this.f2630d = c0495i.m854f();
                }
                if (!this.f2630d || c0495i.m854f()) {
                    this.f2631e = true;
                } else {
                    this.f2631e = c0495i.m854f();
                }
                if (zM854f3) {
                    this.f2632f = c0495i.m855g(3) + 1;
                } else {
                    this.f2632f = 0;
                }
            }
            c0495i.m863o(3);
            boolean zM854f4 = c0495i.m854f();
            if (this.f2633g == 2 && zM854f4) {
                this.f2635i = c0495i.m854f();
            } else {
                this.f2635i = false;
            }
            if (this.f2633g != 1) {
                this.f2636j = c0495i.m854f();
            } else {
                this.f2636j = false;
            }
            if (c0495i.m854f()) {
                this.f2639m = (byte) c0495i.m855g(8);
                this.f2640n = (byte) c0495i.m855g(8);
                this.f2641o = (byte) c0495i.m855g(8);
            } else {
                this.f2639m = (byte) 0;
                this.f2640n = (byte) 0;
                this.f2641o = (byte) 0;
            }
            if (this.f2636j) {
                c0495i.m862n();
                this.f2637k = false;
                this.f2638l = false;
            } else if (this.f2639m == 1 && this.f2640n == 13 && this.f2641o == 0) {
                this.f2637k = false;
                this.f2638l = false;
            } else {
                c0495i.m862n();
                int i12 = this.f2633g;
                if (i12 == 0) {
                    this.f2637k = true;
                    this.f2638l = true;
                } else if (i12 == 1) {
                    this.f2637k = false;
                    this.f2638l = false;
                } else if (this.f2635i) {
                    boolean zM854f5 = c0495i.m854f();
                    this.f2637k = zM854f5;
                    if (zM854f5) {
                        this.f2638l = c0495i.m854f();
                    } else {
                        this.f2638l = false;
                    }
                } else {
                    this.f2637k = true;
                    this.f2638l = false;
                }
                if (this.f2637k && this.f2638l) {
                    c0495i.m855g(2);
                }
            }
            c0495i.m862n();
        }
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m1423a(ByteBuffer byteBuffer) {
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
