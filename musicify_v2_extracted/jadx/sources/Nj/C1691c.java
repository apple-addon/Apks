package Nj;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Nj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1691c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13602b = AtomicIntegerFieldUpdater.newUpdater(C1691c.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N<T>[] f13603a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: Nj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC1731w0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f13604h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C1709l f13605e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public InterfaceC1688a0 f13606f;

        public a(C1709l c1709l) {
            this.f13605e = c1709l;
        }

        @Override // Nj.AbstractC1731w0
        public final boolean i() {
            return false;
        }

        @Override // Nj.AbstractC1731w0
        public final void j(Throwable th2) {
            C1709l c1709l = this.f13605e;
            if (th2 != null) {
                c1709l.getClass();
                Uj.y yVarF = c1709l.F(new C1726u(th2, false), null);
                if (yVarF != null) {
                    c1709l.N(yVarF);
                    b bVar = (b) f13604h.get(this);
                    if (bVar != null) {
                        bVar.b();
                        return;
                    }
                    return;
                }
                return;
            }
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C1691c.f13602b;
            C1691c<T> c1691c = C1691c.this;
            if (atomicIntegerFieldUpdater.decrementAndGet(c1691c) == 0) {
                N<T>[] nArr = c1691c.f13603a;
                ArrayList arrayList = new ArrayList(nArr.length);
                for (N<T> n10 : nArr) {
                    arrayList.add(n10.c());
                }
                c1709l.resumeWith(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: Nj.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC1703i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1691c<T>.a[] f13608a;

        public b(a[] aVarArr) {
            this.f13608a = aVarArr;
        }

        @Override // Nj.InterfaceC1703i
        public final void a(Throwable th2) {
            b();
        }

        public final void b() {
            for (C1691c<T>.a aVar : this.f13608a) {
                InterfaceC1688a0 interfaceC1688a0 = aVar.f13606f;
                if (interfaceC1688a0 == null) {
                    kotlin.jvm.internal.l.m(PersonalSocialProfile.Attribute.HANDLE);
                    throw null;
                }
                interfaceC1688a0.dispose();
            }
        }

        public final String toString() {
            return "DisposeHandlersOnCancel[" + this.f13608a + ']';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1691c(N<? extends T>[] nArr) {
        this.f13603a = nArr;
        this.notCompletedCount$volatile = nArr.length;
    }
}
