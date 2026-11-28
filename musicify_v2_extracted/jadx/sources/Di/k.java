package Di;

import Hi.N;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Bi.m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f2934h = {G.f62970a.g(new kotlin.jvm.internal.x(k.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f2935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p408tj.i f2936g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a FALLBACK;
        public static final a FROM_CLASS_LOADER;
        public static final a FROM_DEPENDENCIES;

        static {
            a aVar = new a("FROM_DEPENDENCIES", 0);
            FROM_DEPENDENCIES = aVar;
            a aVar2 = new a("FROM_CLASS_LOADER", 1);
            FROM_CLASS_LOADER = aVar2;
            a aVar3 = new a("FALLBACK", 2);
            FALLBACK = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final N f2937a;

        public b(N n10) {
            this.f2937a = n10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2938a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2938a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p408tj.c cVar, a kind) {
        super(cVar);
        kotlin.jvm.internal.l.g(kind, "kind");
        this.f2936g = new tj.c.h(cVar, new h(this, cVar));
        int i10 = c.f2938a[kind.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                c(false);
            } else {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                c(true);
            }
        }
    }

    public final t L() {
        return (t) D1.v.f(this.f2936g, f2934h[0]);
    }

    @Override // Bi.m
    public final Gi.a d() {
        return L();
    }

    @Override // Bi.m
    public final Iterable m() {
        Iterable<Gi.b> iterableM = super.m();
        p408tj.c cVar = this.f1464d;
        N nL = l();
        kotlin.jvm.internal.l.f(nL, "getBuiltInsModule(...)");
        return p042bi.v.t0(iterableM, new g(cVar, nL));
    }

    @Override // Bi.m
    public final Gi.c q() {
        return L();
    }
}
