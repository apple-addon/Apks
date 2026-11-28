package p838qj;

import dj.C18163b;
import dj.C18164c;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1133b0;
import p476Wi.C7502p;
import p515Yi.C7997b;
import p552aj.C8551b;
import p552aj.C8556g;
import p552aj.InterfaceC8552c;

/* JADX INFO: renamed from: qj.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22837H {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8552c f76106a;

    /* JADX INFO: renamed from: b */
    public final C8556g f76107b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1133b0 f76108c;

    /* JADX INFO: renamed from: qj.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC22837H {

        /* JADX INFO: renamed from: d */
        public final C7997b f76109d;

        /* JADX INFO: renamed from: e */
        public final a f76110e;

        /* JADX INFO: renamed from: f */
        public final C18163b f76111f;

        /* JADX INFO: renamed from: g */
        public final C7997b.c f76112g;

        /* JADX INFO: renamed from: h */
        public final boolean f76113h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7997b classProto, InterfaceC8552c nameResolver, C8556g c8556g, InterfaceC1133b0 interfaceC1133b0, a aVar) {
            super(nameResolver, c8556g, interfaceC1133b0);
            C19981l.m26525g(classProto, "classProto");
            C19981l.m26525g(nameResolver, "nameResolver");
            this.f76109d = classProto;
            this.f76110e = aVar;
            this.f76111f = C22835F.m29143a(nameResolver, classProto.f27425e);
            C7997b.c cVar = (C7997b.c) C8551b.f29569f.m11038c(classProto.f27423d);
            this.f76112g = cVar == null ? C7997b.c.CLASS : cVar;
            this.f76113h = C8551b.f29570g.m11037c(classProto.f27423d).booleanValue();
            C8551b.f29571h.getClass();
        }

        @Override // p838qj.AbstractC22837H
        /* JADX INFO: renamed from: a */
        public final C18164c mo29145a() {
            return this.f76111f.m24160a();
        }
    }

    /* JADX INFO: renamed from: qj.H$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC22837H {

        /* JADX INFO: renamed from: d */
        public final C18164c f76114d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C18164c fqName, InterfaceC8552c nameResolver, C8556g c8556g, C7502p c7502p) {
            super(nameResolver, c8556g, c7502p);
            C19981l.m26525g(fqName, "fqName");
            C19981l.m26525g(nameResolver, "nameResolver");
            this.f76114d = fqName;
        }

        @Override // p838qj.AbstractC22837H
        /* JADX INFO: renamed from: a */
        public final C18164c mo29145a() {
            return this.f76114d;
        }
    }

    public AbstractC22837H(InterfaceC8552c interfaceC8552c, C8556g c8556g, InterfaceC1133b0 interfaceC1133b0) {
        this.f76106a = interfaceC8552c;
        this.f76107b = c8556g;
        this.f76108c = interfaceC1133b0;
    }

    /* JADX INFO: renamed from: a */
    public abstract C18164c mo29145a();

    public final String toString() {
        return getClass().getSimpleName() + ": " + mo29145a();
    }
}
