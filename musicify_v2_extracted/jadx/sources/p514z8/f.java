package p514z8;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface f {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EnumC0920a f87271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final H8.b f87272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f87273c;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: z8.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC0920a {
            private static final /* synthetic */ p169hi.a $ENTRIES;
            private static final /* synthetic */ EnumC0920a[] $VALUES;
            public static final EnumC0920a PROGRESS_EVENT;
            public static final EnumC0920a STATE_CHANGE_EVENT;

            static {
                EnumC0920a enumC0920a = new EnumC0920a("STATE_CHANGE_EVENT", 0);
                STATE_CHANGE_EVENT = enumC0920a;
                EnumC0920a enumC0920a2 = new EnumC0920a("PROGRESS_EVENT", 1);
                PROGRESS_EVENT = enumC0920a2;
                EnumC0920a[] enumC0920aArr = {enumC0920a, enumC0920a2};
                $VALUES = enumC0920aArr;
                $ENTRIES = C4609h0.e(enumC0920aArr);
            }

            public EnumC0920a() {
                throw null;
            }

            public static EnumC0920a valueOf(String str) {
                return (EnumC0920a) Enum.valueOf(EnumC0920a.class, str);
            }

            public static EnumC0920a[] values() {
                return (EnumC0920a[]) $VALUES.clone();
            }
        }

        public a(EnumC0920a type, H8.b bVar, String str) {
            l.g(type, "type");
            this.f87271a = type;
            this.f87272b = bVar;
            this.f87273c = str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f87274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f87275e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final double f87276f;

        public b(String str, H8.b bVar, long j10, long j11) {
            super(a.EnumC0920a.PROGRESS_EVENT, bVar, str);
            this.f87274d = j10;
            this.f87275e = j11;
            this.f87276f = (j10 * 1.0d) / j11;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c CANCELLED;
        public static final c COMPLETED;
        public static final c DOWNLOADING;
        public static final c ERROR;
        public static final c IDLE;
        public static final c PAUSED;

        static {
            c cVar = new c("IDLE", 0);
            IDLE = cVar;
            c cVar2 = new c("DOWNLOADING", 1);
            DOWNLOADING = cVar2;
            c cVar3 = new c("COMPLETED", 2);
            COMPLETED = cVar3;
            c cVar4 = new c("CANCELLED", 3);
            CANCELLED = cVar4;
            c cVar5 = new c("ERROR", 4);
            ERROR = cVar5;
            c cVar6 = new c("PAUSED", 5);
            PAUSED = cVar6;
            c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f87277d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, H8.b bVar, c prevState, c currentState) {
            super(a.EnumC0920a.STATE_CHANGE_EVENT, bVar, str);
            l.g(prevState, "prevState");
            l.g(currentState, "currentState");
            this.f87277d = currentState;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e ARTWORK;
        public static final e ASSET;

        static {
            e eVar = new e("ARTWORK", 0);
            ARTWORK = eVar;
            e eVar2 = new e("ASSET", 1);
            ASSET = eVar2;
            e[] eVarArr = {eVar, eVar2};
            $VALUES = eVarArr;
            $ENTRIES = C4609h0.e(eVarArr);
        }

        public e() {
            throw null;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    void a(c cVar);

    H8.b b();

    void cancel();

    long d();

    long e();

    void f();

    String h();

    Xh.c i();

    String id();

    void pause();

    void run();

    c state();

    e type();
}
