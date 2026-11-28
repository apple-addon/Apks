package p450Vc;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.bumptech.glide.load.C16280a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import p142Gc.C1639c;
import p142Gc.C1640d;
import p142Gc.C1641e;
import p183Ic.C2364i;
import p183Ic.EnumC2357b;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p245Lc.C3498g;
import p245Lc.InterfaceC3493b;
import p348Qc.C4785b;
import p622ed.C18275h;
import p622ed.C18279l;

/* JADX INFO: renamed from: Vc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7173a implements InterfaceC2366k<ByteBuffer, C7175c> {

    /* JADX INFO: renamed from: f */
    public static final a f24427f = new a();

    /* JADX INFO: renamed from: g */
    public static final b f24428g = new b();

    /* JADX INFO: renamed from: a */
    public final Context f24429a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f24430b;

    /* JADX INFO: renamed from: c */
    public final b f24431c;

    /* JADX INFO: renamed from: d */
    public final a f24432d;

    /* JADX INFO: renamed from: e */
    public final C7174b f24433e;

    /* JADX INFO: renamed from: Vc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    /* JADX INFO: renamed from: Vc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final ArrayDeque f24434a;

        public b() {
            char[] cArr = C18279l.f58759a;
            this.f24434a = new ArrayDeque(0);
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m9645a(C1640d c1640d) {
            c1640d.f5315b = null;
            c1640d.f5316c = null;
            this.f24434a.offer(c1640d);
        }
    }

    public C7173a(Context context, ArrayList arrayList, InterfaceC3493b interfaceC3493b, C3498g c3498g) {
        a aVar = f24427f;
        this.f24429a = context.getApplicationContext();
        this.f24430b = arrayList;
        this.f24432d = aVar;
        this.f24433e = new C7174b(interfaceC3493b, c3498g);
        this.f24431c = f24428g;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(ByteBuffer byteBuffer, C2364i c2364i) throws IOException {
        return !((Boolean) c2364i.m3733c(C7180h.f24473b)).booleanValue() && C16280a.m20119c(this.f24430b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<C7175c> mo3735b(ByteBuffer byteBuffer, int i10, int i11, C2364i c2364i) throws IOException {
        C1640d c1640d;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.f24431c;
        synchronized (bVar) {
            try {
                C1640d c1640d2 = (C1640d) bVar.f24434a.poll();
                if (c1640d2 == null) {
                    c1640d2 = new C1640d();
                }
                c1640d = c1640d2;
                c1640d.f5315b = null;
                Arrays.fill(c1640d.f5314a, (byte) 0);
                c1640d.f5316c = new C1639c();
                c1640d.f5317d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
                c1640d.f5315b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                c1640d.f5315b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            return m9644c(byteBuffer2, i10, i11, c1640d, c2364i);
        } finally {
            this.f24431c.m9645a(c1640d);
        }
    }

    /* JADX INFO: renamed from: c */
    public final C7176d m9644c(ByteBuffer byteBuffer, int i10, int i11, C1640d c1640d, C2364i c2364i) {
        boolean zIsLoggable;
        int i12 = C18275h.f58749a;
        SystemClock.elapsedRealtimeNanos();
        try {
            C1639c c1639cM2744b = c1640d.m2744b();
            if (c1639cM2744b.f5305c > 0 && c1639cM2744b.f5304b == 0) {
                Bitmap.Config config = c2364i.m3733c(C7180h.f24472a) == EnumC2357b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iMin = Math.min(c1639cM2744b.f5309g / i11, c1639cM2744b.f5308f / i10);
                int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
                Log.isLoggable("BufferGifDecoder", 2);
                a aVar = this.f24432d;
                C7174b c7174b = this.f24433e;
                aVar.getClass();
                C1641e c1641e = new C1641e(c7174b, c1639cM2744b, byteBuffer, iMax);
                c1641e.m2751d(config);
                c1641e.m2749b();
                Bitmap bitmapMo2742a = c1641e.mo2742a();
                if (bitmapMo2742a != null) {
                    return new C7176d(new C7175c(new C7175c.a(new C7178f(ComponentCallbacks2C16267c.m20091a(this.f24429a), c1641e, i10, i11, C4785b.f16015b, bitmapMo2742a))));
                }
                if (zIsLoggable) {
                    return null;
                }
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}
