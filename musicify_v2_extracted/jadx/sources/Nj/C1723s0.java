package Nj;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Nj.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1723s0 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient C1733x0 f13654a;

    public C1723s0(String str, Throwable th2, C1733x0 c1733x0) {
        super(str);
        this.f13654a = c1733x0;
        if (th2 != null) {
            initCause(th2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1723s0)) {
            return false;
        }
        C1723s0 c1723s0 = (C1723s0) obj;
        if (!kotlin.jvm.internal.l.c(c1723s0.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = c1723s0.f13654a;
        if (obj2 == null) {
            obj2 = C0.f13560a;
        }
        Object obj3 = this.f13654a;
        if (obj3 == null) {
            obj3 = C0.f13560a;
        }
        return kotlin.jvm.internal.l.c(obj2, obj3) && kotlin.jvm.internal.l.c(c1723s0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.l.d(message);
        int iHashCode = message.hashCode() * 31;
        Object obj = this.f13654a;
        if (obj == null) {
            obj = C0.f13560a;
        }
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("; job=");
        Object obj = this.f13654a;
        if (obj == null) {
            obj = C0.f13560a;
        }
        sb2.append(obj);
        return sb2.toString();
    }
}
