package p277N3;

import android.content.Context;
import android.graphics.Point;
import androidx.media3.exoplayer.InterfaceC9235k;
import java.io.IOException;
import java.nio.ByteBuffer;
import p047C3.C0519d0;
import p112F3.C1245c;
import p112F3.C1255m;
import p154H3.AbstractC1891g;
import p154H3.AbstractC1892h;
import p154H3.C1889e;
import p154H3.C1890f;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: N3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3815b extends AbstractC1892h<C1890f, AbstractC3818e, C3816c> {

    /* JADX INFO: renamed from: n */
    public final Context f12833n;

    /* JADX INFO: renamed from: o */
    public final int f12834o;

    /* JADX INFO: renamed from: N3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f12835a;

        public a(Context context) {
            context.getClass();
            this.f12835a = context;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0073, code lost:
        
            if (android.os.Build.VERSION.SDK_INT >= 34) goto L42;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int m5810a(C25739r c25739r) {
            String str = c25739r.f88847o;
            if (str == null || !C25700A.m32066k(str)) {
                return InterfaceC9235k.m13040e(0, 0, 0, 0);
            }
            int i10 = C0519d0.f1713a;
            String str2 = c25739r.f88847o;
            str2.getClass();
            switch (str2) {
                case "image/avif":
                case "image/heic":
                case "image/heif":
                case "image/jpeg":
                case "image/webp":
                case "image/bmp":
                case "image/png":
                    return InterfaceC9235k.m13040e(4, 0, 0, 0);
            }
            return InterfaceC9235k.m13040e(1, 0, 0, 0);
        }
    }

    public C3815b(Context context) {
        super(new C1890f[1], new AbstractC3818e[1]);
        this.f12833n = context;
        this.f12834o = -1;
    }

    @Override // p154H3.AbstractC1892h
    /* JADX INFO: renamed from: c */
    public final C1890f mo3186c() {
        return new C1890f(1);
    }

    @Override // p154H3.AbstractC1892h
    /* JADX INFO: renamed from: d */
    public final AbstractC1891g mo3187d() {
        return new C3814a(this);
    }

    @Override // p154H3.AbstractC1892h
    /* JADX INFO: renamed from: e */
    public final C1889e mo3188e(Throwable th2) {
        return new C3816c("Unexpected decode error", th2);
    }

    @Override // p154H3.AbstractC1892h
    /* JADX INFO: renamed from: f */
    public final C1889e mo3189f(C1890f c1890f, AbstractC1891g abstractC1891g, boolean z10) {
        AbstractC3818e abstractC3818e = (AbstractC3818e) abstractC1891g;
        ByteBuffer byteBuffer = c1890f.f6118d;
        byteBuffer.getClass();
        C1255m.m2211y(byteBuffer.hasArray());
        C1255m.m2200n(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.f12834o;
            if (iMax == -1) {
                Context context = this.f12833n;
                if (context != null) {
                    Point pointM1008v = C0519d0.m1008v(context);
                    int i10 = pointM1008v.x;
                    int i11 = pointM1008v.y;
                    C25739r c25739r = c1890f.f6116b;
                    if (c25739r != null) {
                        int i12 = c25739r.f88823N;
                        if (i12 != -1) {
                            i10 *= i12;
                        }
                        int i13 = c25739r.f88824O;
                        if (i13 != -1) {
                            i11 *= i13;
                        }
                    }
                    iMax = (Math.max(i10, i11) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            abstractC3818e.f12836d = C1245c.m2174a(byteBuffer.array(), byteBuffer.remaining(), iMax);
            abstractC3818e.f6123b = c1890f.f6120f;
            return null;
        } catch (C25701B e10) {
            return new C3816c("Could not decode image data with BitmapFactory.", e10);
        } catch (IOException e11) {
            return new C3816c(e11);
        }
    }
}
