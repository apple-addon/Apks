package p450Vc;

import ad.C8488h;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import bd.AbstractC9944c;
import com.bumptech.glide.C16269e;
import com.bumptech.glide.C16277k;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.bumptech.glide.ComponentCallbacks2C16278l;
import java.util.ArrayList;
import p142Gc.C1638b;
import p142Gc.C1639c;
import p142Gc.C1641e;
import p183Ic.InterfaceC2368m;
import p225Kc.AbstractC3271l;
import p245Lc.InterfaceC3493b;
import p315P0.C4569o;
import p348Qc.C4785b;
import p604dd.C18096d;
import p622ed.C18272e;
import p622ed.C18279l;

/* JADX INFO: renamed from: Vc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7178f {

    /* JADX INFO: renamed from: a */
    public final C1641e f24449a;

    /* JADX INFO: renamed from: b */
    public final Handler f24450b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f24451c;

    /* JADX INFO: renamed from: d */
    public final ComponentCallbacks2C16278l f24452d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC3493b f24453e;

    /* JADX INFO: renamed from: f */
    public boolean f24454f;

    /* JADX INFO: renamed from: g */
    public boolean f24455g;

    /* JADX INFO: renamed from: h */
    public C16277k<Bitmap> f24456h;

    /* JADX INFO: renamed from: i */
    public a f24457i;

    /* JADX INFO: renamed from: j */
    public boolean f24458j;

    /* JADX INFO: renamed from: k */
    public a f24459k;

    /* JADX INFO: renamed from: l */
    public Bitmap f24460l;

    /* JADX INFO: renamed from: m */
    public InterfaceC2368m<Bitmap> f24461m;

    /* JADX INFO: renamed from: n */
    public a f24462n;

    /* JADX INFO: renamed from: o */
    public int f24463o;

    /* JADX INFO: renamed from: p */
    public int f24464p;

    /* JADX INFO: renamed from: q */
    public int f24465q;

    /* JADX INFO: renamed from: Vc.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC9944c<Bitmap> {

        /* JADX INFO: renamed from: d */
        public final Handler f24466d;

        /* JADX INFO: renamed from: e */
        public final int f24467e;

        /* JADX INFO: renamed from: f */
        public final long f24468f;

        /* JADX INFO: renamed from: g */
        public Bitmap f24469g;

        public a(Handler handler, int i10, long j10) {
            this.f24466d = handler;
            this.f24467e = i10;
            this.f24468f = j10;
        }

        @Override // bd.InterfaceC9950i
        /* JADX INFO: renamed from: d */
        public final void mo9651d(Object obj) {
            this.f24469g = (Bitmap) obj;
            Handler handler = this.f24466d;
            handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f24468f);
        }

        @Override // bd.InterfaceC9950i
        /* JADX INFO: renamed from: g */
        public final void mo9652g(Drawable drawable) {
            this.f24469g = null;
        }
    }

    /* JADX INFO: renamed from: Vc.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo9646a();
    }

    /* JADX INFO: renamed from: Vc.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            C7178f c7178f = C7178f.this;
            if (i10 == 1) {
                c7178f.m9649b((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            c7178f.f24452d.m20112n((a) message.obj);
            return false;
        }
    }

    public C7178f(ComponentCallbacks2C16267c componentCallbacks2C16267c, C1641e c1641e, int i10, int i11, C4785b c4785b, Bitmap bitmap) {
        InterfaceC3493b interfaceC3493b = componentCallbacks2C16267c.f53758a;
        C16269e c16269e = componentCallbacks2C16267c.f53760c;
        ComponentCallbacks2C16278l componentCallbacks2C16278lM20094d = ComponentCallbacks2C16267c.m20094d(c16269e.getBaseContext());
        C16277k<Bitmap> c16277kMo9581J = ComponentCallbacks2C16267c.m20094d(c16269e.getBaseContext()).mo9591j().mo9562a(((C8488h) new C8488h().mo9567g(AbstractC3271l.f10970a).mo9560H()).mo9556A(true).mo9576t(i10, i11));
        this.f24451c = new ArrayList();
        this.f24452d = componentCallbacks2C16278lM20094d;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.f24453e = interfaceC3493b;
        this.f24450b = handler;
        this.f24456h = c16277kMo9581J;
        this.f24449a = c1641e;
        m9650c(c4785b, bitmap);
    }

    /* JADX INFO: renamed from: a */
    public final void m9648a() {
        int i10;
        int i11;
        if (!this.f24454f || this.f24455g) {
            return;
        }
        a aVar = this.f24462n;
        if (aVar != null) {
            this.f24462n = null;
            m9649b(aVar);
            return;
        }
        this.f24455g = true;
        C1641e c1641e = this.f24449a;
        C1639c c1639c = c1641e.f5329l;
        int i12 = c1639c.f5305c;
        if (i12 <= 0 || (i11 = c1641e.f5328k) < 0) {
            i10 = 0;
        } else {
            i10 = (i11 < 0 || i11 >= i12) ? -1 : ((C1638b) c1639c.f5307e.get(i11)).f5300i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i10);
        c1641e.m2749b();
        this.f24459k = new a(this.f24450b, c1641e.f5328k, jUptimeMillis);
        C16277k<Bitmap> c16277kMo9586S = this.f24456h.mo9562a(new C8488h().mo9579z(new C18096d(Double.valueOf(Math.random())))).mo9586S(c1641e);
        c16277kMo9586S.m20110P(this.f24459k, null, c16277kMo9586S, C18272e.f58745a);
    }

    /* JADX INFO: renamed from: b */
    public final void m9649b(a aVar) {
        this.f24455g = false;
        boolean z10 = this.f24458j;
        Handler handler = this.f24450b;
        if (z10) {
            handler.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f24454f) {
            this.f24462n = aVar;
            return;
        }
        if (aVar.f24469g != null) {
            Bitmap bitmap = this.f24460l;
            if (bitmap != null) {
                this.f24453e.mo5416c(bitmap);
                this.f24460l = null;
            }
            a aVar2 = this.f24457i;
            this.f24457i = aVar;
            ArrayList arrayList = this.f24451c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((b) arrayList.get(size)).mo9646a();
            }
            if (aVar2 != null) {
                handler.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m9648a();
    }

    /* JADX INFO: renamed from: c */
    public final void m9650c(InterfaceC2368m<Bitmap> interfaceC2368m, Bitmap bitmap) {
        C4569o.m6867h(interfaceC2368m, "Argument must not be null");
        this.f24461m = interfaceC2368m;
        C4569o.m6867h(bitmap, "Argument must not be null");
        this.f24460l = bitmap;
        this.f24456h = this.f24456h.mo9562a(new C8488h().m10977E(interfaceC2368m, true));
        this.f24463o = C18279l.m24290c(bitmap);
        this.f24464p = bitmap.getWidth();
        this.f24465q = bitmap.getHeight();
    }
}
