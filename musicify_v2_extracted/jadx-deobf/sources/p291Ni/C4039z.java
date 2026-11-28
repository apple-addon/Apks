package p291Ni;

import ai.C8535l;
import bi.C10086y;
import dj.C18164c;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ni.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4039z {

    /* JADX INFO: renamed from: a */
    public final EnumC4007F f13727a;

    /* JADX INFO: renamed from: b */
    public final EnumC4007F f13728b;

    /* JADX INFO: renamed from: c */
    public final Map<C18164c, EnumC4007F> f13729c;

    /* JADX INFO: renamed from: d */
    public final boolean f13730d;

    public C4039z() {
        throw null;
    }

    public C4039z(EnumC4007F enumC4007F, EnumC4007F enumC4007F2) {
        C10086y c10086y = C10086y.f36820a;
        this.f13727a = enumC4007F;
        this.f13728b = enumC4007F2;
        this.f13729c = c10086y;
        C8535l.m11031b(new C4038y(this, 0));
        EnumC4007F enumC4007F3 = EnumC4007F.IGNORE;
        this.f13730d = enumC4007F == enumC4007F3 && enumC4007F2 == enumC4007F3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4039z)) {
            return false;
        }
        C4039z c4039z = (C4039z) obj;
        return this.f13727a == c4039z.f13727a && this.f13728b == c4039z.f13728b && C19981l.m26521c(this.f13729c, c4039z.f13729c);
    }

    public final int hashCode() {
        int iHashCode = this.f13727a.hashCode() * 31;
        EnumC4007F enumC4007F = this.f13728b;
        return this.f13729c.hashCode() + ((iHashCode + (enumC4007F == null ? 0 : enumC4007F.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.f13727a + ", migrationLevel=" + this.f13728b + ", userDefinedLevelForSpecificAnnotation=" + this.f13729c + ')';
    }
}
