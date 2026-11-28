package p941x0;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: renamed from: x0.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24792T {

    /* JADX INFO: renamed from: a */
    public final String f84405a;

    /* JADX INFO: renamed from: b */
    public final char f84406b;

    /* JADX INFO: renamed from: c */
    public final String f84407c;

    public C24792T(String str, char c10) {
        this.f84405a = str;
        this.f84406b = c10;
        this.f84407c = C1732w.m2970B(str, String.valueOf(c10), "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24792T)) {
            return false;
        }
        C24792T c24792t = (C24792T) obj;
        return C19981l.m26521c(this.f84405a, c24792t.f84405a) && this.f84406b == c24792t.f84406b;
    }

    public final int hashCode() {
        return Character.hashCode(this.f84406b) + (this.f84405a.hashCode() * 31);
    }

    public final String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.f84405a + ", delimiter=" + this.f84406b + ')';
    }
}
