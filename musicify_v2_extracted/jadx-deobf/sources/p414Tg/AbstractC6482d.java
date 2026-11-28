package p414Tg;

import com.google.auto.value.AutoValue;

/* JADX INFO: renamed from: Tg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class AbstractC6482d {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Tg.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a BAD_CONFIG;

        /* JADX INFO: renamed from: OK */
        public static final a f21798OK;

        static {
            a aVar = new a("OK", 0);
            f21798OK = aVar;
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

    /* JADX INFO: renamed from: a */
    public abstract AbstractC6484f mo8706a();

    /* JADX INFO: renamed from: b */
    public abstract String mo8707b();

    /* JADX INFO: renamed from: c */
    public abstract String mo8708c();

    /* JADX INFO: renamed from: d */
    public abstract a mo8709d();

    /* JADX INFO: renamed from: e */
    public abstract String mo8710e();
}
