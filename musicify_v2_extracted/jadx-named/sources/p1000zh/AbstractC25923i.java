package p1000zh;

import com.apple.android.music.library3.librarypin.C13012j;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p039Bh.C0404b;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0876h;
import p167Hh.C1976i;
import p230Kh.C3322c;
import p230Kh.C3328i;
import p230Kh.C3329j;
import p230Kh.C3330k;
import p230Kh.C3333n;
import p230Kh.C3335p;
import p230Kh.C3337r;
import p230Kh.C3338s;
import p230Kh.C3340u;
import p230Kh.C3341v;
import p230Kh.C3344y;
import p311Oh.C4505b;
import p311Oh.C4509f;
import p415Th.InterfaceC6489e;
import p455Vh.C7220a;
import p475Wh.C7482a;

/* JADX INFO: renamed from: zh.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25923i<T> implements InterfaceC25924j<T> {
    /* JADX INFO: renamed from: h */
    public static C3333n m32273h(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new C3333n(obj);
    }

    @Override // p1000zh.InterfaceC25924j
    /* JADX INFO: renamed from: d */
    public final void mo32274d(InterfaceC25925k<? super T> interfaceC25925k) {
        Objects.requireNonNull(interfaceC25925k, "observer is null");
        try {
            mo5204k(interfaceC25925k);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            C7220a.m9702a(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: e */
    public final C3322c m32275e(long j10, TimeUnit timeUnit) {
        C4505b c4505b = C7482a.f25398b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(c4505b, "scheduler is null");
        return new C3322c(this, j10, timeUnit, c4505b);
    }

    /* JADX INFO: renamed from: f */
    public final C3329j m32276f(InterfaceC0876h interfaceC0876h) {
        Objects.requireNonNull(interfaceC0876h, "predicate is null");
        return new C3329j(this, interfaceC0876h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final AbstractC25923i m32277g(InterfaceC0875g interfaceC0875g, int i10) throws Throwable {
        int i11 = AbstractC25917c.f89470a;
        C13012j.m16724i(i10, "maxConcurrency");
        C13012j.m16724i(i11, "bufferSize");
        if (!(this instanceof InterfaceC6489e)) {
            return new C3330k(this, interfaceC0875g, i10, i11);
        }
        T t9 = ((InterfaceC6489e) this).get();
        return t9 == null ? C3328i.f11205a : new C3338s.b(t9, interfaceC0875g);
    }

    /* JADX INFO: renamed from: i */
    public final C3335p m32278i(AbstractC25926l abstractC25926l) {
        int i10 = AbstractC25917c.f89470a;
        Objects.requireNonNull(abstractC25926l, "scheduler is null");
        C13012j.m16724i(i10, "bufferSize");
        return new C3335p(this, abstractC25926l, i10);
    }

    /* JADX INFO: renamed from: j */
    public final C1976i m32279j(InterfaceC0873e interfaceC0873e, InterfaceC0873e interfaceC0873e2) {
        Objects.requireNonNull(interfaceC0873e, "onNext is null");
        Objects.requireNonNull(interfaceC0873e2, "onError is null");
        C1976i c1976i = new C1976i(interfaceC0873e, interfaceC0873e2);
        mo32274d(c1976i);
        return c1976i;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo5204k(InterfaceC25925k<? super T> interfaceC25925k);

    /* JADX INFO: renamed from: l */
    public final C3340u m32280l(C4509f c4509f) {
        Objects.requireNonNull(c4509f, "scheduler is null");
        return new C3340u(this, c4509f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final <R> AbstractC25923i<R> m32281m(InterfaceC0875g<? super T, ? extends InterfaceC25924j<? extends R>> interfaceC0875g) throws Throwable {
        int i10 = AbstractC25917c.f89470a;
        C13012j.m16724i(i10, "bufferSize");
        if (!(this instanceof InterfaceC6489e)) {
            return new C3341v(this, interfaceC0875g, i10);
        }
        T t9 = ((InterfaceC6489e) this).get();
        return t9 == null ? C3328i.f11205a : new C3338s.b(t9, interfaceC0875g);
    }

    /* JADX INFO: renamed from: n */
    public final C3337r m32282n() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C4505b c4505b = C7482a.f25398b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(c4505b, "scheduler is null");
        return new C3337r(this, c4505b);
    }

    /* JADX INFO: renamed from: o */
    public final C3344y m32283o(long j10) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C4505b c4505b = C7482a.f25398b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(c4505b, "scheduler is null");
        return new C3344y(this, j10, c4505b);
    }
}
