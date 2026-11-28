package p388Sa;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Sa.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5772I {

    /* JADX INFO: renamed from: a */
    public final EnumC5771H f19458a;

    /* JADX INFO: renamed from: b */
    public final String f19459b;

    public C5772I(EnumC5771H enumC5771H, String str) {
        this.f19458a = enumC5771H;
        this.f19459b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5772I)) {
            return false;
        }
        C5772I c5772i = (C5772I) obj;
        return this.f19458a == c5772i.f19458a && C19981l.m26521c(this.f19459b, c5772i.f19459b);
    }

    public final int hashCode() {
        return this.f19459b.hashCode() + (this.f19458a.hashCode() * 31);
    }

    public final String toString() {
        return "InternalDebugTextInputState(textInput=" + this.f19458a + ", initialValue=" + this.f19459b + ")";
    }
}
