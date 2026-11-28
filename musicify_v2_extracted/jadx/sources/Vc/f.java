package Vc;

import Ic.m;
import P0.o;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gc.e f24131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f24132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f24133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f24134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lc.b f24135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k<Bitmap> f24138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f24139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f24141k;
    public Bitmap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m<Bitmap> f24142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f24143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f24144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f24145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f24146q;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p037bd.c<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Handler f24147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f24148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f24149f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bitmap f24150g;

        public a(Handler handler, int i10, long j10) {
            this.f24147d = handler;
            this.f24148e = i10;
            this.f24149f = j10;
        }

        @Override // p037bd.i
        public final void d(Object obj) {
            this.f24150g = (Bitmap) obj;
            Handler handler = this.f24147d;
            handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f24149f);
        }

        @Override // p037bd.i
        public final void g(Drawable drawable) {
            this.f24150g = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            f fVar = f.this;
            if (i10 == 1) {
                fVar.b((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            fVar.f24134d.n((a) message.obj);
            return false;
        }
    }

    public f(com.bumptech.glide.c cVar, Gc.e eVar, int i10, int i11, Qc.b bVar, Bitmap bitmap) {
        Lc.b bVar2 = cVar.f52344a;
        com.bumptech.glide.e eVar2 = cVar.f52346c;
        l lVarD = com.bumptech.glide.c.d(eVar2.getBaseContext());
        k<Bitmap> kVarJ = com.bumptech.glide.c.d(eVar2.getBaseContext()).j().a(((p015ad.h) new p015ad.h().g(Kc.l.f10846a).H()).A(true).t(i10, i11));
        this.f24133c = new ArrayList();
        this.f24134d = lVarD;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.f24135e = bVar2;
        this.f24132b = handler;
        this.f24138h = kVarJ;
        this.f24131a = eVar;
        c(bVar, bitmap);
    }

    public final void a() {
        int i10;
        int i11;
        if (!this.f24136f || this.f24137g) {
            return;
        }
        a aVar = this.f24143n;
        if (aVar != null) {
            this.f24143n = null;
            b(aVar);
            return;
        }
        this.f24137g = true;
        Gc.e eVar = this.f24131a;
        Gc.c cVar = eVar.l;
        int i12 = cVar.f5267c;
        if (i12 <= 0 || (i11 = eVar.f5290k) < 0) {
            i10 = 0;
        } else {
            i10 = (i11 < 0 || i11 >= i12) ? -1 : ((Gc.b) cVar.f5269e.get(i11)).f5262i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i10);
        eVar.b();
        this.f24141k = new a(this.f24132b, eVar.f5290k, jUptimeMillis);
        k<Bitmap> kVarS = this.f24138h.a(new p015ad.h().z(new p081dd.d(Double.valueOf(Math.random())))).S(eVar);
        kVarS.P(this.f24141k, null, kVarS, p103ed.e.f57228a);
    }

    public final void b(a aVar) {
        this.f24137g = false;
        boolean z10 = this.f24140j;
        Handler handler = this.f24132b;
        if (z10) {
            handler.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f24136f) {
            this.f24143n = aVar;
            return;
        }
        if (aVar.f24150g != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.f24135e.c(bitmap);
                this.l = null;
            }
            a aVar2 = this.f24139i;
            this.f24139i = aVar;
            ArrayList arrayList = this.f24133c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((b) arrayList.get(size)).a();
            }
            if (aVar2 != null) {
                handler.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(m<Bitmap> mVar, Bitmap bitmap) {
        o.h(mVar, "Argument must not be null");
        this.f24142m = mVar;
        o.h(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.f24138h = this.f24138h.a(new p015ad.h().E(mVar, true));
        this.f24144o = p103ed.l.c(bitmap);
        this.f24145p = bitmap.getWidth();
        this.f24146q = bitmap.getHeight();
    }
}
