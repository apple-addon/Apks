package Ri;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: Ri.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC2024c {

    /* JADX INFO: renamed from: Ri.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2024c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18373a = new a();

        @Override // Ri.InterfaceC2024c
        public final Set<p087dj.f> a() {
            return p042bi.z.f36260a;
        }

        @Override // Ri.InterfaceC2024c
        public final Set<p087dj.f> b() {
            return p042bi.z.f36260a;
        }

        @Override // Ri.InterfaceC2024c
        public final Set<p087dj.f> c() {
            return p042bi.z.f36260a;
        }

        @Override // Ri.InterfaceC2024c
        public final Ui.n d(p087dj.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return null;
        }

        @Override // Ri.InterfaceC2024c
        public final Collection e(p087dj.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return p042bi.x.f36258a;
        }

        @Override // Ri.InterfaceC2024c
        public final Ui.v f(p087dj.f name) {
            kotlin.jvm.internal.l.g(name, "name");
            return null;
        }
    }

    Set<p087dj.f> a();

    Set<p087dj.f> b();

    Set<p087dj.f> c();

    Ui.n d(p087dj.f fVar);

    Collection<Ui.q> e(p087dj.f fVar);

    Ui.v f(p087dj.f fVar);
}
