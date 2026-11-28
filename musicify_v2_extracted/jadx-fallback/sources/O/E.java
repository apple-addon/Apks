package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends O.E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O.E.a.EnumC0136a f13731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13732b;

        /* JADX INFO: renamed from: O.E$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final enum EnumC0136a extends java.lang.Enum<O.E.a.EnumC0136a> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ O.E.a.EnumC0136a[] $VALUES = null;
            public static final O.E.a.EnumC0136a No = null;
            public static final O.E.a.EnumC0136a NotInitialized = null;
            public static final O.E.a.EnumC0136a Yes = null;

            static {
                    O.E$a$a r0 = new O.E$a$a
                    java.lang.String r1 = "Yes"
                    r2 = 0
                    r0.<init>(r1, r2)
                    O.E.a.EnumC0136a.Yes = r0
                    O.E$a$a r1 = new O.E$a$a
                    java.lang.String r2 = "No"
                    r3 = 1
                    r1.<init>(r2, r3)
                    O.E.a.EnumC0136a.No = r1
                    O.E$a$a r2 = new O.E$a$a
                    java.lang.String r3 = "NotInitialized"
                    r4 = 2
                    r2.<init>(r3, r4)
                    O.E.a.EnumC0136a.NotInitialized = r2
                    O.E$a$a[] r0 = new O.E.a.EnumC0136a[]{r0, r1, r2}
                    O.E.a.EnumC0136a.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    O.E.a.EnumC0136a.$ENTRIES = r0
                    return
            }

            public EnumC0136a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static O.E.a.EnumC0136a valueOf(java.lang.String r1) {
                    java.lang.Class<O.E$a$a> r0 = O.E.a.EnumC0136a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    O.E$a$a r1 = (O.E.a.EnumC0136a) r1
                    return r1
            }

            public static O.E.a.EnumC0136a[] values() {
                    O.E$a$a[] r0 = O.E.a.EnumC0136a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    O.E$a$a[] r0 = (O.E.a.EnumC0136a[]) r0
                    return r0
            }
        }

        public a() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public a(int r1) {
                r0 = this;
                O.E$a$a r1 = O.E.a.EnumC0136a.NotInitialized
                r0.<init>()
                r0.f13731a = r1
                r1 = 0
                r0.f13732b = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends O.E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p173i1.x f13733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f13734b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends O.E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p173i1.x f13735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f13736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13737c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends O.E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13738a;
    }

    public E() {
            r0 = this;
            r0.<init>()
            return
    }
}
