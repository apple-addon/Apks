package p992z8;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p159H8.C1909b;
import p494Xh.C7847c;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: z8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC25760f {

    /* JADX INFO: renamed from: z8.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final EnumC26309a f89217a;

        /* JADX INFO: renamed from: b */
        public final C1909b f89218b;

        /* JADX INFO: renamed from: c */
        public final String f89219c;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: z8.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC26309a {
            private static final /* synthetic */ InterfaceC18961a $ENTRIES;
            private static final /* synthetic */ EnumC26309a[] $VALUES;
            public static final EnumC26309a PROGRESS_EVENT;
            public static final EnumC26309a STATE_CHANGE_EVENT;

            static {
                EnumC26309a enumC26309a = new EnumC26309a("STATE_CHANGE_EVENT", 0);
                STATE_CHANGE_EVENT = enumC26309a;
                EnumC26309a enumC26309a2 = new EnumC26309a("PROGRESS_EVENT", 1);
                PROGRESS_EVENT = enumC26309a2;
                EnumC26309a[] enumC26309aArr = {enumC26309a, enumC26309a2};
                $VALUES = enumC26309aArr;
                $ENTRIES = C17167h0.m21477e(enumC26309aArr);
            }

            public EnumC26309a() {
                throw null;
            }

            public static EnumC26309a valueOf(String str) {
                return (EnumC26309a) Enum.valueOf(EnumC26309a.class, str);
            }

            public static EnumC26309a[] values() {
                return (EnumC26309a[]) $VALUES.clone();
            }
        }

        public a(EnumC26309a type, C1909b c1909b, String str) {
            C19981l.m26525g(type, "type");
            this.f89217a = type;
            this.f89218b = c1909b;
            this.f89219c = str;
        }
    }

    /* JADX INFO: renamed from: z8.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {

        /* JADX INFO: renamed from: d */
        public final long f89220d;

        /* JADX INFO: renamed from: e */
        public final long f89221e;

        /* JADX INFO: renamed from: f */
        public final double f89222f;

        public b(String str, C1909b c1909b, long j10, long j11) {
            super(a.EnumC26309a.PROGRESS_EVENT, c1909b, str);
            this.f89220d = j10;
            this.f89221e = j11;
            this.f89222f = (j10 * 1.0d) / j11;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: z8.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(cVarArr);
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

    /* JADX INFO: renamed from: z8.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends a {

        /* JADX INFO: renamed from: d */
        public final c f89223d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, C1909b c1909b, c prevState, c currentState) {
            super(a.EnumC26309a.STATE_CHANGE_EVENT, c1909b, str);
            C19981l.m26525g(prevState, "prevState");
            C19981l.m26525g(currentState, "currentState");
            this.f89223d = currentState;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: z8.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(eVarArr);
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

    /* JADX INFO: renamed from: a */
    void mo229a(c cVar);

    /* JADX INFO: renamed from: b */
    C1909b mo230b();

    void cancel();

    /* JADX INFO: renamed from: d */
    long mo232d();

    /* JADX INFO: renamed from: e */
    long mo32182e();

    /* JADX INFO: renamed from: f */
    void mo233f();

    /* JADX INFO: renamed from: h */
    String mo32183h();

    /* JADX INFO: renamed from: i */
    C7847c mo235i();

    /* JADX INFO: renamed from: id */
    String mo236id();

    void pause();

    void run();

    c state();

    e type();
}
