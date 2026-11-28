package p348qj;

import Ei.b0;
import Wi.p;
import kotlin.jvm.internal.l;
import p021aj.c;
import p021aj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f74392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f74393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f74394c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends H {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Yi.b f74395d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final a f74396e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p087dj.b f74397f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Yi.b.c f74398g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f74399h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Yi.b classProto, c nameResolver, g gVar, b0 b0Var, a aVar) {
            super(nameResolver, gVar, b0Var);
            l.g(classProto, "classProto");
            l.g(nameResolver, "nameResolver");
            this.f74395d = classProto;
            this.f74396e = aVar;
            this.f74397f = F.a(nameResolver, classProto.f27056e);
            Yi.b.c cVar = (Yi.b.c) p021aj.b.f29155f.c(classProto.f27054d);
            this.f74398g = cVar == null ? Yi.b.c.CLASS : cVar;
            this.f74399h = p021aj.b.f29156g.c(classProto.f27054d).booleanValue();
            p021aj.b.f29157h.getClass();
        }

        @Override // p348qj.H
        public final p087dj.c a() {
            return this.f74397f.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends H {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p087dj.c f74400d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p087dj.c fqName, c nameResolver, g gVar, p pVar) {
            super(nameResolver, gVar, pVar);
            l.g(fqName, "fqName");
            l.g(nameResolver, "nameResolver");
            this.f74400d = fqName;
        }

        @Override // p348qj.H
        public final p087dj.c a() {
            return this.f74400d;
        }
    }

    public H(c cVar, g gVar, b0 b0Var) {
        this.f74392a = cVar;
        this.f74393b = gVar;
        this.f74394c = b0Var;
    }

    public abstract p087dj.c a();

    public final String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
