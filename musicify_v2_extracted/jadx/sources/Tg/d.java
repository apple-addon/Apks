package Tg;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class d {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a BAD_CONFIG;
        public static final a OK;

        static {
            a aVar = new a("OK", 0);
            OK = aVar;
            a aVar2 = new a("BAD_CONFIG", 1);
            BAD_CONFIG = aVar2;
            $VALUES = new a[]{aVar, aVar2};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public abstract f a();

    public abstract String b();

    public abstract String c();

    public abstract a d();

    public abstract String e();
}
