package p348qj;

import Bi.s;
import Ei.InterfaceC1072e;
import Ki.n;
import java.util.Set;
import kotlin.jvm.internal.l;
import p087dj.b;
import p087dj.c;
import p408tj.h;

/* JADX INFO: renamed from: qj.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6247j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<b> f74435c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6249l f74436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f74437b;

    /* JADX INFO: renamed from: qj.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f74438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C6245h f74439b;

        public a(b classId, C6245h c6245h) {
            l.g(classId, "classId");
            this.f74438a = classId;
            this.f74439b = c6245h;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return l.c(this.f74438a, ((a) obj).f74438a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f74438a.hashCode();
        }
    }

    static {
        c cVarG = s.a.f1523c.g();
        f74435c = G.b.m(new b(cVarG.b(), cVarG.f56897a.f()));
    }

    public C6247j(C6249l components) {
        l.g(components, "components");
        this.f74436a = components;
        this.f74437b = components.f74441a.f(new n(this, 3));
    }

    public final InterfaceC1072e a(b classId, C6245h c6245h) {
        l.g(classId, "classId");
        return (InterfaceC1072e) this.f74437b.invoke(new a(classId, c6245h));
    }
}
