package p577c6;

import kotlin.jvm.internal.C19981l;
import p523Z5.AbstractC8229p;
import p523Z5.EnumC8219f;

/* JADX INFO: renamed from: c6.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10147m extends AbstractC10141g {

    /* JADX INFO: renamed from: a */
    public final AbstractC8229p f37167a;

    /* JADX INFO: renamed from: b */
    public final String f37168b;

    /* JADX INFO: renamed from: c */
    public final EnumC8219f f37169c;

    public C10147m(AbstractC8229p abstractC8229p, String str, EnumC8219f enumC8219f) {
        this.f37167a = abstractC8229p;
        this.f37168b = str;
        this.f37169c = enumC8219f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10147m)) {
            return false;
        }
        C10147m c10147m = (C10147m) obj;
        return C19981l.m26521c(this.f37167a, c10147m.f37167a) && C19981l.m26521c(this.f37168b, c10147m.f37168b) && this.f37169c == c10147m.f37169c;
    }

    public final int hashCode() {
        int iHashCode = this.f37167a.hashCode() * 31;
        String str = this.f37168b;
        return this.f37169c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}
