package p436Uj;

import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6879f extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final transient InterfaceC18310e f23217a;

    public C6879f(InterfaceC18310e interfaceC18310e) {
        this.f23217a = interfaceC18310e;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return String.valueOf(this.f23217a);
    }
}
