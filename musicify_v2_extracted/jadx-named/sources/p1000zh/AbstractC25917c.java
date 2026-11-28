package p1000zh;

import com.apple.android.music.library3.librarypin.C13012j;
import com.google.android.exoplayer2.util.Log;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1003zk.InterfaceC25949a;
import p188Ih.C2405c;
import p188Ih.C2407e;
import p188Ih.C2408f;
import p188Ih.C2410h;
import p188Ih.C2416n;
import p188Ih.C2420r;
import p188Ih.C2423u;
import p311Oh.C4505b;
import p332Ph.C4667e;
import p374Rh.EnumC5430b;
import p415Th.InterfaceC6489e;
import p455Vh.C7220a;
import p475Wh.C7482a;

/* JADX INFO: renamed from: zh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25917c<T> implements InterfaceC25949a<T> {

    /* JADX INFO: renamed from: a */
    public static final int f89470a = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    /* JADX INFO: renamed from: c */
    public static C2407e m32264c(InterfaceC25919e interfaceC25919e, EnumC25915a enumC25915a) {
        Objects.requireNonNull(enumC25915a, "mode is null");
        return new C2407e(interfaceC25919e, enumC25915a);
    }

    @Override // p1003zk.InterfaceC25949a
    /* JADX INFO: renamed from: a */
    public final void mo32265a(InterfaceC25920f interfaceC25920f) {
        if (interfaceC25920f != null) {
            m32270g(interfaceC25920f);
        } else {
            Objects.requireNonNull(interfaceC25920f, "subscriber is null");
            m32270g(new C4667e(interfaceC25920f));
        }
    }

    /* JADX INFO: renamed from: b */
    public final C2405c m32266b(long j10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C4505b c4505b = C7482a.f25398b;
        EnumC5430b enumC5430b = EnumC5430b.INSTANCE;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(c4505b, "scheduler is null");
        Objects.requireNonNull(enumC5430b, "bufferSupplier is null");
        C13012j.m16724i(Log.LOG_LEVEL_OFF, "count");
        return new C2405c(this, j10, j10, c4505b, enumC5430b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final AbstractC25917c m32267d(InterfaceC0875g interfaceC0875g, int i10, int i11) {
        Objects.requireNonNull(interfaceC0875g, "mapper is null");
        C13012j.m16724i(i10, "maxConcurrency");
        C13012j.m16724i(i11, "bufferSize");
        if (!(this instanceof InterfaceC6489e)) {
            return new C2410h(this, interfaceC0875g, i10, i11);
        }
        T t9 = ((InterfaceC6489e) this).get();
        return t9 == null ? C2408f.f7787b : new C2423u(t9, interfaceC0875g);
    }

    /* JADX INFO: renamed from: e */
    public final C2416n m32268e(AbstractC25926l abstractC25926l) {
        Objects.requireNonNull(abstractC25926l, "scheduler is null");
        int i10 = f89470a;
        C13012j.m16724i(i10, "bufferSize");
        return new C2416n(this, abstractC25926l, i10);
    }

    /* JADX INFO: renamed from: f */
    public final C2420r m32269f() {
        int i10 = f89470a;
        C13012j.m16724i(i10, "bufferSize");
        return new C2420r(this, i10);
    }

    /* JADX INFO: renamed from: g */
    public final void m32270g(InterfaceC25920f<? super T> interfaceC25920f) {
        Objects.requireNonNull(interfaceC25920f, "subscriber is null");
        try {
            mo3784h(interfaceC25920f);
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

    /* JADX INFO: renamed from: h */
    public abstract void mo3784h(InterfaceC25920f interfaceC25920f);
}
