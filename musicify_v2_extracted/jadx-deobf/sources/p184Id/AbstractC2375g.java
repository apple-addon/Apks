package p184Id;

import com.google.auto.value.AutoValue;

/* JADX INFO: renamed from: Id.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AbstractC2375g {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Id.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a FATAL_ERROR;
        public static final a INVALID_PAYLOAD;

        /* JADX INFO: renamed from: OK */
        public static final a f7683OK;
        public static final a TRANSIENT_ERROR;

        static {
            a aVar = new a("OK", 0);
            f7683OK = aVar;
            a aVar2 = new a("TRANSIENT_ERROR", 1);
            TRANSIENT_ERROR = aVar2;
            a aVar3 = new a("FATAL_ERROR", 2);
            FATAL_ERROR = aVar3;
            a aVar4 = new a("INVALID_PAYLOAD", 3);
            INVALID_PAYLOAD = aVar4;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4};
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
    public abstract long mo3738a();

    /* JADX INFO: renamed from: b */
    public abstract a mo3739b();
}
