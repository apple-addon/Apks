package Tg;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class f {

    /* JADX INFO: compiled from: MusicApp */
    @AutoValue.Builder
    public static abstract class a {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b AUTH_ERROR;
        public static final b BAD_CONFIG;
        public static final b OK;

        static {
            b bVar = new b("OK", 0);
            OK = bVar;
            b bVar2 = new b("BAD_CONFIG", 1);
            BAD_CONFIG = bVar2;
            b bVar3 = new b("AUTH_ERROR", 2);
            AUTH_ERROR = bVar3;
            $VALUES = new b[]{bVar, bVar2, bVar3};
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

    public static Tg.b.a a() {
        Tg.b.a aVar = new Tg.b.a();
        aVar.f21525b = 0L;
        return aVar;
    }

    public abstract b b();

    public abstract String c();

    public abstract long d();
}
