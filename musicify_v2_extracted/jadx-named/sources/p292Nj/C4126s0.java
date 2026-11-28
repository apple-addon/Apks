package p292Nj;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Nj.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4126s0 extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient C4136x0 f13828a;

    public C4126s0(String str, Throwable th2, C4136x0 c4136x0) {
        super(str);
        this.f13828a = c4136x0;
        if (th2 != null) {
            initCause(th2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4126s0)) {
            return false;
        }
        C4126s0 c4126s0 = (C4126s0) obj;
        if (!C19981l.m26521c(c4126s0.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = c4126s0.f13828a;
        if (obj2 == null) {
            obj2 = C4045C0.f13734a;
        }
        Object obj3 = this.f13828a;
        if (obj3 == null) {
            obj3 = C4045C0.f13734a;
        }
        return C19981l.m26521c(obj2, obj3) && C19981l.m26521c(c4126s0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        C19981l.m26522d(message);
        int iHashCode = message.hashCode() * 31;
        Object obj = this.f13828a;
        if (obj == null) {
            obj = C4045C0.f13734a;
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
        Object obj = this.f13828a;
        if (obj == null) {
            obj = C4045C0.f13734a;
        }
        sb2.append(obj);
        return sb2.toString();
    }
}
