package p481xg;

import Bg.g;
import com.google.android.exoplayer2.C;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import p462wg.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f83898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f83899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f83900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f83901d = new a(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f83902e = new a(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f83903f = new m();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicMarkableReference<String> f83904g = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicMarkableReference<e> f83905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Runnable> f83906b = new AtomicReference<>(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f83907c;

        public a(boolean z10) {
            this.f83907c = z10;
            this.f83905a = new AtomicMarkableReference<>(new e(z10 ? C.ROLE_FLAG_EASY_TO_READ : 1024), false);
        }

        public final void a() {
            R3.C c10 = new R3.C(this, 2);
            AtomicReference<Runnable> atomicReference = this.f83906b;
            while (!atomicReference.compareAndSet(null, c10)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            o.this.f83899b.f82339b.a(c10);
        }

        public final boolean b(String str, String str2) {
            synchronized (this) {
                try {
                    if (!this.f83905a.getReference().b(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference<e> atomicMarkableReference = this.f83905a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    a();
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public o(String str, g gVar, i iVar) {
        this.f83900c = str;
        this.f83898a = new h(gVar);
        this.f83899b = iVar;
    }
}
