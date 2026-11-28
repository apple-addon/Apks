package Z8;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f28249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pattern f28250b;

    /* JADX INFO: renamed from: Z8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0317a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28251a;

        static {
            int[] iArr = new int[c.values().length];
            f28251a = iArr;
            try {
                iArr[c.ICLOUD_EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28251a[c.ICLOUD_PASSWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b FAILURE_GENERIC;
        public static final b PASSWORD_LENGTH_SHORT;
        public static final b PASSWORD_LOWERCASE_MISSING;
        public static final b PASSWORD_NUMBER_MISSING;
        public static final b PASSWORD_UPPERCASE_MISSING;
        public static final b SUCCESS;

        static {
            b bVar = new b("SUCCESS", 0);
            SUCCESS = bVar;
            b bVar2 = new b("PASSWORD_UPPERCASE_MISSING", 1);
            PASSWORD_UPPERCASE_MISSING = bVar2;
            b bVar3 = new b("PASSWORD_LOWERCASE_MISSING", 2);
            PASSWORD_LOWERCASE_MISSING = bVar3;
            b bVar4 = new b("PASSWORD_LENGTH_SHORT", 3);
            PASSWORD_LENGTH_SHORT = bVar4;
            b bVar5 = new b("PASSWORD_NUMBER_MISSING", 4);
            PASSWORD_NUMBER_MISSING = bVar5;
            b bVar6 = new b("FAILURE_GENERIC", 5);
            FAILURE_GENERIC = bVar6;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c ICLOUD_BIRTHDAY;
        public static final c ICLOUD_EMAIL;
        public static final c ICLOUD_PASSWORD;

        static {
            c cVar = new c("ICLOUD_EMAIL", 0);
            ICLOUD_EMAIL = cVar;
            c cVar2 = new c("ICLOUD_PASSWORD", 1);
            ICLOUD_PASSWORD = cVar2;
            c cVar3 = new c("ICLOUD_BIRTHDAY", 2);
            ICLOUD_BIRTHDAY = cVar3;
            $VALUES = new c[]{cVar, cVar2, cVar3};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    public a(c cVar) {
        this.f28249a = cVar;
        int i10 = C0317a.f28251a[cVar.ordinal()];
        if (i10 == 1) {
            this.f28250b = Pattern.compile("^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        } else {
            if (i10 != 2) {
                return;
            }
            this.f28250b = Pattern.compile("((?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%]).{8,20})");
        }
    }

    public final b a(String str) {
        c cVar = this.f28249a;
        c cVar2 = c.ICLOUD_PASSWORD;
        Pattern pattern = this.f28250b;
        if (cVar != cVar2) {
            return pattern.matcher(str).matches() ? b.SUCCESS : b.FAILURE_GENERIC;
        }
        if (pattern.matcher(str).matches()) {
            return b.SUCCESS;
        }
        if (!Pattern.compile("(.{8,20})").matcher(str).matches()) {
            return b.PASSWORD_LENGTH_SHORT;
        }
        if (!Pattern.compile(".*[A-Z].*").matcher(str).matches()) {
            return b.PASSWORD_UPPERCASE_MISSING;
        }
        if (Pattern.compile(".*[a-z].*").matcher(str).matches()) {
            return Pattern.compile("(.*\\d.*)").matcher(str).matches() ? b.SUCCESS : b.PASSWORD_NUMBER_MISSING;
        }
        return b.PASSWORD_LOWERCASE_MISSING;
    }
}
