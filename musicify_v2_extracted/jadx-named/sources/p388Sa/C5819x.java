package p388Sa;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Sa.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5819x {

    /* JADX INFO: renamed from: a */
    public final EnumC5818w f19567a;

    /* JADX INFO: renamed from: b */
    public final String f19568b;

    public C5819x(EnumC5818w enumC5818w, String str) {
        this.f19567a = enumC5818w;
        this.f19568b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5819x)) {
            return false;
        }
        C5819x c5819x = (C5819x) obj;
        return this.f19567a == c5819x.f19567a && C19981l.m26521c(this.f19568b, c5819x.f19568b);
    }

    public final int hashCode() {
        return this.f19568b.hashCode() + (this.f19567a.hashCode() * 31);
    }

    public final String toString() {
        return "InternalDebugSelectionState(selection=" + this.f19567a + ", selected=" + this.f19568b + ")";
    }
}
