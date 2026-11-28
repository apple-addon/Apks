package p288nj;

import Ei.a0;
import Mi.c;
import java.util.Collection;
import java.util.Set;
import p042bi.z;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface l extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f66132a = a.f66133a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f66133a = new a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f66134b = new b();

        @Override // p288nj.m, p288nj.l
        public final Set<f> a() {
            return z.f36260a;
        }

        @Override // p288nj.m, p288nj.l
        public final Set<f> c() {
            return z.f36260a;
        }

        @Override // p288nj.m, p288nj.l
        public final Set<f> e() {
            return z.f36260a;
        }
    }

    Set<f> a();

    Collection b(f fVar, c cVar);

    Set<f> c();

    Set<f> e();

    Collection<? extends a0> f(f fVar, Mi.a aVar);
}
