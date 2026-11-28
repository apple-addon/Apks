package p073D7;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D7.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0813s {

    /* JADX INFO: renamed from: a */
    public final String f2744a;

    /* JADX INFO: renamed from: b */
    public final int f2745b;

    /* JADX INFO: renamed from: c */
    public final String f2746c;

    public C0813s(String str, int i10) {
        this.f2744a = str;
        this.f2745b = i10;
        if (i10 != 0) {
            str = str + "#" + i10;
        }
        this.f2746c = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0813s) && C19981l.m26521c(((C0813s) obj).f2746c, this.f2746c);
    }

    public final int hashCode() {
        return this.f2746c.hashCode();
    }

    public final String toString() {
        return this.f2746c;
    }
}
