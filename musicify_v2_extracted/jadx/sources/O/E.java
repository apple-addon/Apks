package O;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public EnumC0136a f13731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13732b;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: O.E$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC0136a {
            private static final /* synthetic */ p169hi.a $ENTRIES;
            private static final /* synthetic */ EnumC0136a[] $VALUES;
            public static final EnumC0136a No;
            public static final EnumC0136a NotInitialized;
            public static final EnumC0136a Yes;

            static {
                EnumC0136a enumC0136a = new EnumC0136a("Yes", 0);
                Yes = enumC0136a;
                EnumC0136a enumC0136a2 = new EnumC0136a("No", 1);
                No = enumC0136a2;
                EnumC0136a enumC0136a3 = new EnumC0136a("NotInitialized", 2);
                NotInitialized = enumC0136a3;
                EnumC0136a[] enumC0136aArr = {enumC0136a, enumC0136a2, enumC0136a3};
                $VALUES = enumC0136aArr;
                $ENTRIES = C4609h0.e(enumC0136aArr);
            }

            public EnumC0136a() {
                throw null;
            }

            public static EnumC0136a valueOf(String str) {
                return (EnumC0136a) Enum.valueOf(EnumC0136a.class, str);
            }

            public static EnumC0136a[] values() {
                return (EnumC0136a[]) $VALUES.clone();
            }
        }

        public a() {
            this(0);
        }

        public a(int i10) {
            this.f13731a = EnumC0136a.NotInitialized;
            this.f13732b = false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p173i1.x f13733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f13734b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p173i1.x f13735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f13736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13737c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13738a;
    }
}
