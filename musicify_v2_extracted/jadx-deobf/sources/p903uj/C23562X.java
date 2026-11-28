package p903uj;

import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayDeque;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0908e;
import p679hi.InterfaceC18961a;
import p918vj.AbstractC23841e;
import p918vj.AbstractC23843g;
import p918vj.InterfaceC23838b;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25196g;

/* JADX INFO: renamed from: uj.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23562X {

    /* JADX INFO: renamed from: a */
    public final boolean f78777a;

    /* JADX INFO: renamed from: b */
    public final boolean f78778b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23838b f78779c;

    /* JADX INFO: renamed from: d */
    public final AbstractC23841e f78780d;

    /* JADX INFO: renamed from: e */
    public final AbstractC23843g f78781e;

    /* JADX INFO: renamed from: f */
    public int f78782f;

    /* JADX INFO: renamed from: g */
    public ArrayDeque<InterfaceC25196g> f78783g;

    /* JADX INFO: renamed from: h */
    public C0908e f78784h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: uj.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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

    /* JADX INFO: renamed from: uj.X$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: uj.X$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static abstract class a extends b {
        }

        /* JADX INFO: renamed from: uj.X$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26273b extends b {

            /* JADX INFO: renamed from: a */
            public static final C26273b f78785a = new C26273b();

            @Override // p903uj.C23562X.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC25196g mo29902a(C23562X state, InterfaceC25195f type) {
                C19981l.m26525g(state, "state");
                C19981l.m26525g(type, "type");
                return state.f78779c.mo25038s(type);
            }
        }

        /* JADX INFO: renamed from: uj.X$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f78786a = new c();

            @Override // p903uj.C23562X.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC25196g mo29902a(C23562X state, InterfaceC25195f type) {
                C19981l.m26525g(state, "state");
                C19981l.m26525g(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: renamed from: uj.X$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends b {

            /* JADX INFO: renamed from: a */
            public static final d f78787a = new d();

            @Override // p903uj.C23562X.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC25196g mo29902a(C23562X state, InterfaceC25195f type) {
                C19981l.m26525g(state, "state");
                C19981l.m26525g(type, "type");
                return state.f78779c.mo24998U(type);
            }
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC25196g mo29902a(C23562X c23562x, InterfaceC25195f interfaceC25195f);
    }

    public C23562X(boolean z10, boolean z11, InterfaceC23838b typeSystemContext, AbstractC23841e kotlinTypePreparator, AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(typeSystemContext, "typeSystemContext");
        C19981l.m26525g(kotlinTypePreparator, "kotlinTypePreparator");
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f78777a = z10;
        this.f78778b = z11;
        this.f78779c = typeSystemContext;
        this.f78780d = kotlinTypePreparator;
        this.f78781e = kotlinTypeRefiner;
    }

    /* JADX INFO: renamed from: a */
    public final void m29899a() {
        ArrayDeque<InterfaceC25196g> arrayDeque = this.f78783g;
        C19981l.m26522d(arrayDeque);
        arrayDeque.clear();
        C0908e c0908e = this.f78784h;
        C19981l.m26522d(c0908e);
        c0908e.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m29900b() {
        if (this.f78783g == null) {
            this.f78783g = new ArrayDeque<>(4);
        }
        if (this.f78784h == null) {
            this.f78784h = new C0908e();
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC25195f m29901c(InterfaceC25195f type) {
        C19981l.m26525g(type, "type");
        return this.f78780d.m30237h1(type);
    }
}
