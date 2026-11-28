package N3;

import C3.d0;
import F3.C1120c;
import F3.m;
import H3.g;
import H3.h;
import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends h<H3.f, e, c> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f12679n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f12680o;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f12681a;

        public a(Context context) {
            context.getClass();
            this.f12681a = context;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0073, code lost:
        
            if (android.os.Build.VERSION.SDK_INT >= 34) goto L42;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int a(p509z3.r r5) {
            /*
                r4 = this;
                r4 = 4
                r0 = 1
                java.lang.String r1 = r5.f86915o
                r2 = 0
                if (r1 == 0) goto L7f
                boolean r1 = p509z3.A.k(r1)
                if (r1 != 0) goto Lf
                goto L7f
            Lf:
                int r1 = C3.d0.f1720a
                java.lang.String r5 = r5.f86915o
                r5.getClass()
                r1 = -1
                int r3 = r5.hashCode()
                switch(r3) {
                    case -1487656890: goto L61;
                    case -1487464693: goto L56;
                    case -1487464690: goto L4b;
                    case -1487394660: goto L40;
                    case -1487018032: goto L35;
                    case -879272239: goto L2a;
                    case -879258763: goto L1f;
                    default: goto L1e;
                }
            L1e:
                goto L6b
            L1f:
                java.lang.String r3 = "image/png"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L28
                goto L6b
            L28:
                r1 = 6
                goto L6b
            L2a:
                java.lang.String r3 = "image/bmp"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L33
                goto L6b
            L33:
                r1 = 5
                goto L6b
            L35:
                java.lang.String r3 = "image/webp"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L3e
                goto L6b
            L3e:
                r1 = r4
                goto L6b
            L40:
                java.lang.String r3 = "image/jpeg"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L49
                goto L6b
            L49:
                r1 = 3
                goto L6b
            L4b:
                java.lang.String r3 = "image/heif"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L54
                goto L6b
            L54:
                r1 = 2
                goto L6b
            L56:
                java.lang.String r3 = "image/heic"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L5f
                goto L6b
            L5f:
                r1 = r0
                goto L6b
            L61:
                java.lang.String r3 = "image/avif"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L6a
                goto L6b
            L6a:
                r1 = r2
            L6b:
                switch(r1) {
                    case 0: goto L6f;
                    case 1: goto L75;
                    case 2: goto L75;
                    case 3: goto L75;
                    case 4: goto L75;
                    case 5: goto L75;
                    case 6: goto L75;
                    default: goto L6e;
                }
            L6e:
                goto L7a
            L6f:
                int r5 = android.os.Build.VERSION.SDK_INT
                r1 = 34
                if (r5 < r1) goto L7a
            L75:
                int r4 = androidx.media3.exoplayer.k.e(r4, r2, r2, r2)
                return r4
            L7a:
                int r4 = androidx.media3.exoplayer.k.e(r0, r2, r2, r2)
                return r4
            L7f:
                int r4 = androidx.media3.exoplayer.k.e(r2, r2, r2, r2)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: N3.b.a.a(z3.r):int");
        }
    }

    public b(Context context) {
        super(new H3.f[1], new e[1]);
        this.f12679n = context;
        this.f12680o = -1;
    }

    @Override // H3.h
    public final H3.f c() {
        return new H3.f(1);
    }

    @Override // H3.h
    public final g d() {
        return new N3.a(this);
    }

    @Override // H3.h
    public final H3.e e(Throwable th2) {
        return new c("Unexpected decode error", th2);
    }

    @Override // H3.h
    public final H3.e f(H3.f fVar, g gVar, boolean z10) {
        e eVar = (e) gVar;
        ByteBuffer byteBuffer = fVar.f6068d;
        byteBuffer.getClass();
        m.y(byteBuffer.hasArray());
        m.n(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.f12680o;
            if (iMax == -1) {
                Context context = this.f12679n;
                if (context != null) {
                    Point pointV = d0.v(context);
                    int i10 = pointV.x;
                    int i11 = pointV.y;
                    r rVar = fVar.f6066b;
                    if (rVar != null) {
                        int i12 = rVar.f86892N;
                        if (i12 != -1) {
                            i10 *= i12;
                        }
                        int i13 = rVar.f86893O;
                        if (i13 != -1) {
                            i11 *= i13;
                        }
                    }
                    iMax = (Math.max(i10, i11) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            eVar.f12682d = C1120c.a(byteBuffer.array(), byteBuffer.remaining(), iMax);
            eVar.f6073b = fVar.f6070f;
            return null;
        } catch (B e10) {
            return new c("Could not decode image data with BitmapFactory.", e10);
        } catch (IOException e11) {
            return new c(e11);
        }
    }
}
