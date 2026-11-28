package p466x0;

import Gj.w;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f82561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82562c;

    public T(String str, char c10) {
        this.f82560a = str;
        this.f82561b = c10;
        this.f82562c = w.B(str, String.valueOf(c10), "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t9 = (T) obj;
        return l.c(this.f82560a, t9.f82560a) && this.f82561b == t9.f82561b;
    }

    public final int hashCode() {
        return Character.hashCode(this.f82561b) + (this.f82560a.hashCode() * 31);
    }

    public final String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.f82560a + ", delimiter=" + this.f82561b + ')';
    }
}
