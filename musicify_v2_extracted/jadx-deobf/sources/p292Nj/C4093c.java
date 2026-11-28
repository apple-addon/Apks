package p292Nj;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C19981l;
import p436Uj.C6898y;

/* JADX INFO: renamed from: Nj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4093c<T> {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13776b = AtomicIntegerFieldUpdater.newUpdater(C4093c.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a */
    public final InterfaceC4066N<T>[] f13777a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: Nj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC4134w0 {

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f13778h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: e */
        public final C4111l f13779e;

        /* JADX INFO: renamed from: f */
        public InterfaceC4090a0 f13780f;

        public a(C4111l c4111l) {
            this.f13779e = c4111l;
        }

        @Override // p292Nj.AbstractC4134w0
        /* JADX INFO: renamed from: i */
        public final boolean mo6140i() {
            return false;
        }

        @Override // p292Nj.AbstractC4134w0
        /* JADX INFO: renamed from: j */
        public final void mo6141j(Throwable th2) {
            C4111l c4111l = this.f13779e;
            if (th2 != null) {
                c4111l.getClass();
                C6898y c6898yM6237F = c4111l.m6237F(new C4129u(th2, false), null);
                if (c6898yM6237F != null) {
                    c4111l.mo6227N(c6898yM6237F);
                    b bVar = (b) f13778h.get(this);
                    if (bVar != null) {
                        bVar.m6207b();
                        return;
                    }
                    return;
                }
                return;
            }
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C4093c.f13776b;
            C4093c<T> c4093c = C4093c.this;
            if (atomicIntegerFieldUpdater.decrementAndGet(c4093c) == 0) {
                InterfaceC4066N<T>[] interfaceC4066NArr = c4093c.f13777a;
                ArrayList arrayList = new ArrayList(interfaceC4066NArr.length);
                for (InterfaceC4066N<T> interfaceC4066N : interfaceC4066NArr) {
                    arrayList.add(interfaceC4066N.m6170c());
                }
                c4111l.resumeWith(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: Nj.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC4105i {

        /* JADX INFO: renamed from: a */
        public final C4093c<T>.a[] f13782a;

        public b(a[] aVarArr) {
            this.f13782a = aVarArr;
        }

        @Override // p292Nj.InterfaceC4105i
        /* JADX INFO: renamed from: a */
        public final void mo6206a(Throwable th2) {
            m6207b();
        }

        /* JADX INFO: renamed from: b */
        public final void m6207b() {
            for (C4093c<T>.a aVar : this.f13782a) {
                InterfaceC4090a0 interfaceC4090a0 = aVar.f13780f;
                if (interfaceC4090a0 == null) {
                    C19981l.m26531m(PersonalSocialProfile.Attribute.HANDLE);
                    throw null;
                }
                interfaceC4090a0.dispose();
            }
        }

        public final String toString() {
            return "DisposeHandlersOnCancel[" + this.f13782a + ']';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4093c(InterfaceC4066N<? extends T>[] interfaceC4066NArr) {
        this.f13777a = interfaceC4066NArr;
        this.notCompletedCount$volatile = interfaceC4066NArr.length;
    }
}
