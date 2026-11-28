package p1000zh;

import java.util.Objects;
import p039Bh.C0404b;
import p083Dh.InterfaceC0873e;
import p209Jh.C2922b;

/* JADX INFO: renamed from: zh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25921g<T> {
    /* JADX INFO: renamed from: a */
    public final C2922b m32271a(InterfaceC0873e interfaceC0873e, InterfaceC0873e interfaceC0873e2) {
        Objects.requireNonNull(interfaceC0873e, "onSuccess is null");
        C2922b c2922b = new C2922b(interfaceC0873e, interfaceC0873e2);
        m32272b(c2922b);
        return c2922b;
    }

    /* JADX INFO: renamed from: b */
    public final void m32272b(InterfaceC25922h<? super T> interfaceC25922h) {
        try {
            mo4748c(interfaceC25922h);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo4748c(InterfaceC25922h<? super T> interfaceC25922h);
}
