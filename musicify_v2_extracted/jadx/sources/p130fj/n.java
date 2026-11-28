package p130fj;

import Ei.EnumC1073f;
import Ei.n0;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f58189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f58190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f58191c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: fj.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0687a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58192a;

            static {
                int[] iArr = new int[EnumC1073f.values().length];
                try {
                    iArr[EnumC1073f.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1073f.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1073f.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC1073f.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC1073f.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC1073f.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f58192a = iArr;
            }
        }

        public static q a(l changeOptions) {
            kotlin.jvm.internal.l.g(changeOptions, "changeOptions");
            w wVar = new w();
            changeOptions.invoke(wVar);
            wVar.f58231a = true;
            return new q(wVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f58193a = new a();

            @Override // fj.n.b
            public final void a(StringBuilder builder) {
                kotlin.jvm.internal.l.g(builder, "builder");
                builder.append("(");
            }

            @Override // fj.n.b
            public final void b(n0 n0Var, int i10, int i11, StringBuilder builder) {
                kotlin.jvm.internal.l.g(builder, "builder");
                if (i10 != i11 - 1) {
                    builder.append(", ");
                }
            }

            @Override // fj.n.b
            public final void c(n0 parameter, StringBuilder builder) {
                kotlin.jvm.internal.l.g(parameter, "parameter");
                kotlin.jvm.internal.l.g(builder, "builder");
            }

            @Override // fj.n.b
            public final void d(StringBuilder builder) {
                kotlin.jvm.internal.l.g(builder, "builder");
                builder.append(")");
            }
        }

        void a(StringBuilder sb2);

        void b(n0 n0Var, int i10, int i11, StringBuilder sb2);

        void c(n0 n0Var, StringBuilder sb2);

        void d(StringBuilder sb2);
    }

    static {
        a.a(C4954c.f58178a);
        a.a(e.f58180a);
        a.a(f.f58181a);
        a.a(g.f58182a);
        a.a(h.f58183a);
        a.a(i.f58184a);
        f58189a = a.a(j.f58185a);
        a.a(k.f58186a);
        f58190b = a.a(l.f58187a);
        f58191c = a.a(m.f58188a);
        a.a(d.f58179a);
    }
}
