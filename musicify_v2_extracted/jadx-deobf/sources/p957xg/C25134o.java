package p957xg;

import com.google.android.exoplayer2.C16311C;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import p038Bg.C0402g;
import p360R3.RunnableC4959C;
import p935wg.C24705i;

/* JADX INFO: renamed from: xg.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25134o {

    /* JADX INFO: renamed from: a */
    public final C25127h f85755a;

    /* JADX INFO: renamed from: b */
    public final C24705i f85756b;

    /* JADX INFO: renamed from: c */
    public String f85757c;

    /* JADX INFO: renamed from: d */
    public final a f85758d = new a(false);

    /* JADX INFO: renamed from: e */
    public final a f85759e = new a(true);

    /* JADX INFO: renamed from: f */
    public final C25132m f85760f = new C25132m();

    /* JADX INFO: renamed from: g */
    public final AtomicMarkableReference<String> f85761g = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: renamed from: xg.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a */
        public final AtomicMarkableReference<C25124e> f85762a;

        /* JADX INFO: renamed from: b */
        public final AtomicReference<Runnable> f85763b = new AtomicReference<>(null);

        /* JADX INFO: renamed from: c */
        public final boolean f85764c;

        public a(boolean z10) {
            this.f85764c = z10;
            this.f85762a = new AtomicMarkableReference<>(new C25124e(z10 ? C16311C.ROLE_FLAG_EASY_TO_READ : 1024), false);
        }

        /* JADX INFO: renamed from: a */
        public final void m31281a() {
            RunnableC4959C runnableC4959C = new RunnableC4959C(this, 2);
            AtomicReference<Runnable> atomicReference = this.f85763b;
            while (!atomicReference.compareAndSet(null, runnableC4959C)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            C25134o.this.f85756b.f84183b.m30703a(runnableC4959C);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m31282b(String str, String str2) {
            synchronized (this) {
                try {
                    if (!this.f85762a.getReference().m31256b(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference<C25124e> atomicMarkableReference = this.f85762a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    m31281a();
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C25134o(String str, C0402g c0402g, C24705i c24705i) {
        this.f85757c = str;
        this.f85755a = new C25127h(c0402g);
        this.f85756b = c24705i;
    }
}
