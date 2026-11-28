package p414Tg;

import com.google.auto.value.AutoValue;

/* JADX INFO: renamed from: Tg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class AbstractC6484f {

    /* JADX INFO: renamed from: Tg.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @AutoValue.Builder
    public static abstract class a {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Tg.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b AUTH_ERROR;
        public static final b BAD_CONFIG;

        /* JADX INFO: renamed from: OK */
        public static final b f21804OK;

        static {
            b bVar = new b("OK", 0);
            f21804OK = bVar;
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

    /* JADX INFO: renamed from: a */
    public static C6480b.a m8726a() {
        C6480b.a aVar = new C6480b.a();
        aVar.f21791b = 0L;
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public abstract b mo8711b();

    /* JADX INFO: renamed from: c */
    public abstract String mo8712c();

    /* JADX INFO: renamed from: d */
    public abstract long mo8713d();
}
