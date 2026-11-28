package p921w1;

import ai.InterfaceC8529f;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: w1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24260a<T extends InterfaceC8529f<? extends Boolean>> {

    /* JADX INFO: renamed from: a */
    public final String f81952a;

    /* JADX INFO: renamed from: b */
    public final T f81953b;

    public C24260a(String str, T t9) {
        this.f81952a = str;
        this.f81953b = t9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24260a)) {
            return false;
        }
        C24260a c24260a = (C24260a) obj;
        return C19981l.m26521c(this.f81952a, c24260a.f81952a) && C19981l.m26521c(this.f81953b, c24260a.f81953b);
    }

    public final int hashCode() {
        String str = this.f81952a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        T t9 = this.f81953b;
        return iHashCode + (t9 != null ? t9.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f81952a + ", action=" + this.f81953b + ')';
    }
}
