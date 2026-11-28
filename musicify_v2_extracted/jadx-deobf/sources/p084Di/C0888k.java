package p084Di;

import ai.C8537n;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p040Bi.AbstractC0422m;
import p067D1.C0767v;
import p148Gi.InterfaceC1704a;
import p148Gi.InterfaceC1705b;
import p148Gi.InterfaceC1706c;
import p168Hi.C1990N;
import p679hi.InterfaceC18961a;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Di.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0888k extends AbstractC0422m {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f2937h = {C19965G.f64588a.mo26499g(new C19993x(C0888k.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    /* JADX INFO: renamed from: f */
    public C0886i f2938f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC23366i f2939g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Di.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: Di.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C1990N f2940a;

        public b(C1990N c1990n) {
            this.f2940a = c1990n;
        }
    }

    /* JADX INFO: renamed from: Di.k$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2941a;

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
            f2941a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0888k(C23360c c23360c, a kind) {
        super(c23360c);
        C19981l.m26525g(kind, "kind");
        this.f2939g = new C23360c.h(c23360c, new C0885h(this, c23360c));
        int i10 = c.f2941a[kind.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                m771c(false);
            } else {
                if (i10 != 3) {
                    throw new C8537n();
                }
                m771c(true);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final C0897t m1544L() {
        return (C0897t) C0767v.m1395f(this.f2939g, f2937h[0]);
    }

    @Override // p040Bi.AbstractC0422m
    /* JADX INFO: renamed from: d */
    public final InterfaceC1704a mo772d() {
        return m1544L();
    }

    @Override // p040Bi.AbstractC0422m
    /* JADX INFO: renamed from: m */
    public final Iterable mo781m() {
        Iterable<InterfaceC1705b> iterableMo781m = super.mo781m();
        C23360c c23360c = this.f1452d;
        C1990N c1990nM780l = m780l();
        C19981l.m26524f(c1990nM780l, "getBuiltInsModule(...)");
        return C10083v.m14464t0(iterableMo781m, new C0884g(c23360c, c1990nM780l));
    }

    @Override // p040Bi.AbstractC0422m
    /* JADX INFO: renamed from: q */
    public final InterfaceC1706c mo785q() {
        return m1544L();
    }
}
