package p426uj;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayDeque;
import kotlin.jvm.internal.l;
import p484xj.f;
import vj.e;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f77022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vj.b f77023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f77024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f77025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f77026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayDeque<p484xj.g> f77027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Dj.e f77028h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a CHECK_ONLY_LOWER;
        public static final a CHECK_SUBTYPE_AND_LOWER;
        public static final a SKIP_LOWER;

        static {
            a aVar = new a("CHECK_ONLY_LOWER", 0);
            CHECK_ONLY_LOWER = aVar;
            a aVar2 = new a("CHECK_SUBTYPE_AND_LOWER", 1);
            CHECK_SUBTYPE_AND_LOWER = aVar2;
            a aVar3 = new a("SKIP_LOWER", 2);
            SKIP_LOWER = aVar3;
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
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class a extends b {
        }

        /* JADX INFO: renamed from: uj.X$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0841b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0841b f77029a = new C0841b();

            @Override // uj.X.b
            public final p484xj.g a(X state, f type) {
                l.g(state, "state");
                l.g(type, "type");
                return state.f77023c.s(type);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f77030a = new c();

            @Override // uj.X.b
            public final p484xj.g a(X state, f type) {
                l.g(state, "state");
                l.g(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f77031a = new d();

            @Override // uj.X.b
            public final p484xj.g a(X state, f type) {
                l.g(state, "state");
                l.g(type, "type");
                return state.f77023c.U(type);
            }
        }

        public abstract p484xj.g a(X x10, f fVar);
    }

    public X(boolean z10, boolean z11, vj.b typeSystemContext, e kotlinTypePreparator, g kotlinTypeRefiner) {
        l.g(typeSystemContext, "typeSystemContext");
        l.g(kotlinTypePreparator, "kotlinTypePreparator");
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f77021a = z10;
        this.f77022b = z11;
        this.f77023c = typeSystemContext;
        this.f77024d = kotlinTypePreparator;
        this.f77025e = kotlinTypeRefiner;
    }

    public final void a() {
        ArrayDeque<p484xj.g> arrayDeque = this.f77027g;
        l.d(arrayDeque);
        arrayDeque.clear();
        Dj.e eVar = this.f77028h;
        l.d(eVar);
        eVar.clear();
    }

    public final void b() {
        if (this.f77027g == null) {
            this.f77027g = new ArrayDeque<>(4);
        }
        if (this.f77028h == null) {
            this.f77028h = new Dj.e();
        }
    }

    public final f c(f type) {
        l.g(type, "type");
        return this.f77024d.h1(type);
    }
}
