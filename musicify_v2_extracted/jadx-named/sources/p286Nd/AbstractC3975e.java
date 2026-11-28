package p286Nd;

import com.google.auto.value.AutoValue;
import java.util.Map;
import java.util.Set;
import p101Ed.EnumC1063e;
import p349Qd.InterfaceC4786a;

/* JADX INFO: renamed from: Nd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AbstractC3975e {

    /* JADX INFO: renamed from: Nd.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @AutoValue
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract long mo6062a();

        /* JADX INFO: renamed from: b */
        public abstract Set<b> mo6063b();

        /* JADX INFO: renamed from: c */
        public abstract long mo6064c();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Nd.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b DEVICE_CHARGING;
        public static final b DEVICE_IDLE;
        public static final b NETWORK_UNMETERED;

        static {
            b bVar = new b("NETWORK_UNMETERED", 0);
            NETWORK_UNMETERED = bVar;
            b bVar2 = new b("DEVICE_IDLE", 1);
            DEVICE_IDLE = bVar2;
            b bVar3 = new b("DEVICE_CHARGING", 2);
            DEVICE_CHARGING = bVar3;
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
    public abstract InterfaceC4786a mo6060a();

    /* JADX INFO: renamed from: b */
    public final long m6067b(EnumC1063e enumC1063e, long j10, int i10) {
        long jMo501b = j10 - mo6060a().mo501b();
        a aVar = mo6061c().get(enumC1063e);
        long jMo6062a = aVar.mo6062a();
        int i11 = i10 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i11) * jMo6062a * Math.max(1.0d, Math.log(10000.0d) / Math.log((jMo6062a > 1 ? jMo6062a : 2L) * ((long) i11)))), jMo501b), aVar.mo6064c());
    }

    /* JADX INFO: renamed from: c */
    public abstract Map<EnumC1063e, a> mo6061c();
}
