package fj;

import kotlin.jvm.internal.C19981l;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1157n0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: fj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18496n {

    /* JADX INFO: renamed from: a */
    public static final C18499q f59737a;

    /* JADX INFO: renamed from: b */
    public static final C18499q f59738b;

    /* JADX INFO: renamed from: c */
    public static final C18499q f59739c;

    /* JADX INFO: renamed from: fj.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: fj.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26218a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f59740a;

            static {
                int[] iArr = new int[EnumC1140f.values().length];
                try {
                    iArr[EnumC1140f.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1140f.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1140f.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC1140f.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC1140f.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC1140f.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f59740a = iArr;
            }
        }

        /* JADX INFO: renamed from: a */
        public static C18499q m24632a(InterfaceC21233l changeOptions) {
            C19981l.m26525g(changeOptions, "changeOptions");
            C18505w c18505w = new C18505w();
            changeOptions.invoke(c18505w);
            c18505w.f59779a = true;
            return new C18499q(c18505w);
        }
    }

    /* JADX INFO: renamed from: fj.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: fj.n$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f59741a = new a();

            @Override // fj.AbstractC18496n.b
            /* JADX INFO: renamed from: a */
            public final void mo24633a(StringBuilder builder) {
                C19981l.m26525g(builder, "builder");
                builder.append("(");
            }

            @Override // fj.AbstractC18496n.b
            /* JADX INFO: renamed from: b */
            public final void mo24634b(InterfaceC1157n0 interfaceC1157n0, int i10, int i11, StringBuilder builder) {
                C19981l.m26525g(builder, "builder");
                if (i10 != i11 - 1) {
                    builder.append(", ");
                }
            }

            @Override // fj.AbstractC18496n.b
            /* JADX INFO: renamed from: c */
            public final void mo24635c(InterfaceC1157n0 parameter, StringBuilder builder) {
                C19981l.m26525g(parameter, "parameter");
                C19981l.m26525g(builder, "builder");
            }

            @Override // fj.AbstractC18496n.b
            /* JADX INFO: renamed from: d */
            public final void mo24636d(StringBuilder builder) {
                C19981l.m26525g(builder, "builder");
                builder.append(")");
            }
        }

        /* JADX INFO: renamed from: a */
        void mo24633a(StringBuilder sb2);

        /* JADX INFO: renamed from: b */
        void mo24634b(InterfaceC1157n0 interfaceC1157n0, int i10, int i11, StringBuilder sb2);

        /* JADX INFO: renamed from: c */
        void mo24635c(InterfaceC1157n0 interfaceC1157n0, StringBuilder sb2);

        /* JADX INFO: renamed from: d */
        void mo24636d(StringBuilder sb2);
    }

    static {
        a.m24632a(C18485c.f59726a);
        a.m24632a(C18487e.f59728a);
        a.m24632a(C18488f.f59729a);
        a.m24632a(C18489g.f59730a);
        a.m24632a(C18490h.f59731a);
        a.m24632a(C18491i.f59732a);
        f59737a = a.m24632a(C18492j.f59733a);
        a.m24632a(C18493k.f59734a);
        f59738b = a.m24632a(C18494l.f59735a);
        f59739c = a.m24632a(C18495m.f59736a);
        a.m24632a(C18486d.f59727a);
    }
}
