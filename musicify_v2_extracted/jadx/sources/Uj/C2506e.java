package Uj;

import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;

/* JADX INFO: renamed from: Uj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2506e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collection<Nj.D> f22924a;

    static {
        try {
            f22924a = Fj.t.M(Fj.p.t(Arrays.asList(new Oj.b()).iterator()));
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
