package p685i3;

import kotlin.jvm.internal.C19981l;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: i3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19087b implements InterfaceC7616s.b {

    /* JADX INFO: renamed from: a */
    public final C19086a f61121a;

    public C19087b(C19086a c19086a) {
        this.f61121a = c19086a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19087b) && C19981l.m26521c(this.f61121a, ((C19087b) obj).f61121a);
    }

    public final int hashCode() {
        return this.f61121a.hashCode();
    }

    public final String toString() {
        return "SemanticsModifier(configuration=" + this.f61121a + ')';
    }
}
