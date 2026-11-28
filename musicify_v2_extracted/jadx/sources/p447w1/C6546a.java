package p447w1;

import kotlin.jvm.internal.l;
import p020ai.InterfaceC2826f;

/* JADX INFO: renamed from: w1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6546a<T extends InterfaceC2826f<? extends Boolean>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f80128b;

    public C6546a(String str, T t9) {
        this.f80127a = str;
        this.f80128b = t9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6546a)) {
            return false;
        }
        C6546a c6546a = (C6546a) obj;
        return l.c(this.f80127a, c6546a.f80127a) && l.c(this.f80128b, c6546a.f80128b);
    }

    public final int hashCode() {
        String str = this.f80127a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        T t9 = this.f80128b;
        return iHashCode + (t9 != null ? t9.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f80127a + ", action=" + this.f80128b + ')';
    }
}
