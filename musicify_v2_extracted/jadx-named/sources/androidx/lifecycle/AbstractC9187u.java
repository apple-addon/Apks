package androidx.lifecycle;

import ai.C8537n;
import com.apple.android.music.library3.C12947Q0;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p084Di.C0896s;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: androidx.lifecycle.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9187u {

    /* JADX INFO: renamed from: a */
    public final C0896s f32057a = new C0896s();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.lifecycle.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final C26097a Companion;
        public static final a ON_ANY;
        public static final a ON_CREATE;
        public static final a ON_DESTROY;
        public static final a ON_PAUSE;
        public static final a ON_RESUME;
        public static final a ON_START;
        public static final a ON_STOP;

        /* JADX INFO: renamed from: androidx.lifecycle.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26097a {

            /* JADX INFO: renamed from: androidx.lifecycle.u$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final /* synthetic */ class C26098a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f32058a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.CREATED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.STARTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.RESUMED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.DESTROYED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[b.INITIALIZED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    f32058a = iArr;
                }
            }

            /* JADX INFO: renamed from: a */
            public static a m12824a(b state) {
                C19981l.m26525g(state, "state");
                int i10 = C26098a.f32058a[state.ordinal()];
                if (i10 == 1) {
                    return a.ON_DESTROY;
                }
                if (i10 == 2) {
                    return a.ON_STOP;
                }
                if (i10 != 3) {
                    return null;
                }
                return a.ON_PAUSE;
            }

            /* JADX INFO: renamed from: b */
            public static a m12825b(b state) {
                C19981l.m26525g(state, "state");
                int i10 = C26098a.f32058a[state.ordinal()];
                if (i10 == 1) {
                    return a.ON_START;
                }
                if (i10 == 2) {
                    return a.ON_RESUME;
                }
                if (i10 != 5) {
                    return null;
                }
                return a.ON_CREATE;
            }

            /* JADX INFO: renamed from: c */
            public static a m12826c(b state) {
                C19981l.m26525g(state, "state");
                int i10 = C26098a.f32058a[state.ordinal()];
                if (i10 == 1) {
                    return a.ON_CREATE;
                }
                if (i10 == 2) {
                    return a.ON_START;
                }
                if (i10 != 3) {
                    return null;
                }
                return a.ON_RESUME;
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.u$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f32059a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.ON_RESUME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[a.ON_DESTROY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f32059a = iArr;
            }
        }

        static {
            a aVar = new a("ON_CREATE", 0);
            ON_CREATE = aVar;
            a aVar2 = new a("ON_START", 1);
            ON_START = aVar2;
            a aVar3 = new a("ON_RESUME", 2);
            ON_RESUME = aVar3;
            a aVar4 = new a("ON_PAUSE", 3);
            ON_PAUSE = aVar4;
            a aVar5 = new a("ON_STOP", 4);
            ON_STOP = aVar5;
            a aVar6 = new a("ON_DESTROY", 5);
            ON_DESTROY = aVar6;
            a aVar7 = new a("ON_ANY", 6);
            ON_ANY = aVar7;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
            Companion = new C26097a();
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

        /* JADX INFO: renamed from: a */
        public final b m12823a() {
            switch (b.f32059a[ordinal()]) {
                case 1:
                case 2:
                    return b.CREATED;
                case 3:
                case 4:
                    return b.STARTED;
                case 5:
                    return b.RESUMED;
                case 6:
                    return b.DESTROYED;
                case 7:
                    throw new IllegalArgumentException(this + " has no target state");
                default:
                    throw new C8537n();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.lifecycle.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b CREATED;
        public static final b DESTROYED;
        public static final b INITIALIZED;
        public static final b RESUMED;
        public static final b STARTED;

        static {
            b bVar = new b("DESTROYED", 0);
            DESTROYED = bVar;
            b bVar2 = new b("INITIALIZED", 1);
            INITIALIZED = bVar2;
            b bVar3 = new b("CREATED", 2);
            CREATED = bVar3;
            b bVar4 = new b("STARTED", 3);
            STARTED = bVar4;
            b bVar5 = new b("RESUMED", 4);
            RESUMED = bVar5;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
            $VALUES = bVarArr;
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

        /* JADX INFO: renamed from: a */
        public final boolean m12827a(b state) {
            C19981l.m26525g(state, "state");
            return compareTo(state) >= 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo12769a(InterfaceC9130B interfaceC9130B);

    /* JADX INFO: renamed from: b */
    public abstract b mo12770b();

    /* JADX INFO: renamed from: c */
    public C4875l0 mo12771c() {
        final C4901y0 c4901y0M7132a = C4903z0.m7132a(mo12770b());
        mo12769a(new InterfaceC9129A() { // from class: androidx.lifecycle.t
            @Override // androidx.lifecycle.InterfaceC9129A
            /* JADX INFO: renamed from: i */
            public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                c4901y0M7132a.setValue(aVar.m12823a());
            }
        });
        return C12947Q0.m16676f(c4901y0M7132a);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo12772d(InterfaceC9130B interfaceC9130B);
}
