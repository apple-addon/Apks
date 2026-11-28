package Vc;

import Ic.k;
import Kc.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements k<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0250a f24109f = new C0250a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f24110g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f24112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f24113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0250a f24114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vc.b f24115e;

    /* JADX INFO: renamed from: Vc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0250a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayDeque f24116a;

        public b() {
            char[] cArr = l.f57242a;
            this.f24116a = new ArrayDeque(0);
        }

        public final synchronized void a(Gc.d dVar) {
            dVar.f5277b = null;
            dVar.f5278c = null;
            this.f24116a.offer(dVar);
        }
    }

    public a(Context context, ArrayList arrayList, Lc.b bVar, Lc.g gVar) {
        C0250a c0250a = f24109f;
        this.f24111a = context.getApplicationContext();
        this.f24112b = arrayList;
        this.f24114d = c0250a;
        this.f24115e = new Vc.b(bVar, gVar);
        this.f24113c = f24110g;
    }

    @Override // Ic.k
    public final boolean a(ByteBuffer byteBuffer, Ic.i iVar) throws IOException {
        return !((Boolean) iVar.c(h.f24154b)).booleanValue() && com.bumptech.glide.load.a.c(this.f24112b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // Ic.k
    public final v<c> b(ByteBuffer byteBuffer, int i10, int i11, Ic.i iVar) throws IOException {
        Gc.d dVar;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.f24113c;
        synchronized (bVar) {
            try {
                Gc.d dVar2 = (Gc.d) bVar.f24116a.poll();
                if (dVar2 == null) {
                    dVar2 = new Gc.d();
                }
                dVar = dVar2;
                dVar.f5277b = null;
                Arrays.fill(dVar.f5276a, (byte) 0);
                dVar.f5278c = new Gc.c();
                dVar.f5279d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
                dVar.f5277b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                dVar.f5277b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            return c(byteBuffer2, i10, i11, dVar, iVar);
        } finally {
            this.f24113c.a(dVar);
        }
    }

    public final d c(ByteBuffer byteBuffer, int i10, int i11, Gc.d dVar, Ic.i iVar) {
        boolean zIsLoggable;
        int i12 = p103ed.h.f57232a;
        SystemClock.elapsedRealtimeNanos();
        try {
            Gc.c cVarB = dVar.b();
            if (cVarB.f5267c > 0 && cVarB.f5266b == 0) {
                Bitmap.Config config = iVar.c(h.f24153a) == Ic.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iMin = Math.min(cVarB.f5271g / i11, cVarB.f5270f / i10);
                int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
                Log.isLoggable("BufferGifDecoder", 2);
                C0250a c0250a = this.f24114d;
                Vc.b bVar = this.f24115e;
                c0250a.getClass();
                Gc.e eVar = new Gc.e(bVar, cVarB, byteBuffer, iMax);
                eVar.d(config);
                eVar.b();
                Bitmap bitmapA = eVar.a();
                if (bitmapA != null) {
                    return new d(new c(new c.a(new f(com.bumptech.glide.c.a(this.f24111a), eVar, i10, i11, Qc.b.f15819b, bitmapA))));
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
