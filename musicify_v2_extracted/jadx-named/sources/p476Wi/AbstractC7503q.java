package p476Wi;

import kotlin.jvm.internal.C19981l;
import p754lj.EnumC20409c;

/* JADX INFO: renamed from: Wi.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7503q {

    /* JADX INFO: renamed from: a */
    public static final c f25473a = new c(EnumC20409c.BOOLEAN);

    /* JADX INFO: renamed from: b */
    public static final c f25474b = new c(EnumC20409c.CHAR);

    /* JADX INFO: renamed from: c */
    public static final c f25475c = new c(EnumC20409c.BYTE);

    /* JADX INFO: renamed from: d */
    public static final c f25476d = new c(EnumC20409c.SHORT);

    /* JADX INFO: renamed from: e */
    public static final c f25477e = new c(EnumC20409c.INT);

    /* JADX INFO: renamed from: f */
    public static final c f25478f = new c(EnumC20409c.FLOAT);

    /* JADX INFO: renamed from: g */
    public static final c f25479g = new c(EnumC20409c.LONG);

    /* JADX INFO: renamed from: h */
    public static final c f25480h = new c(EnumC20409c.DOUBLE);

    /* JADX INFO: renamed from: Wi.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC7503q {

        /* JADX INFO: renamed from: i */
        public final AbstractC7503q f25481i;

        public a(AbstractC7503q elementType) {
            C19981l.m26525g(elementType, "elementType");
            this.f25481i = elementType;
        }
    }

    /* JADX INFO: renamed from: Wi.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC7503q {

        /* JADX INFO: renamed from: i */
        public final String f25482i;

        public b(String internalName) {
            C19981l.m26525g(internalName, "internalName");
            this.f25482i = internalName;
        }
    }

    /* JADX INFO: renamed from: Wi.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC7503q {

        /* JADX INFO: renamed from: i */
        public final EnumC20409c f25483i;

        public c(EnumC20409c enumC20409c) {
            this.f25483i = enumC20409c;
        }
    }

    public final String toString() {
        return C7504r.m9956b(this);
    }
}
