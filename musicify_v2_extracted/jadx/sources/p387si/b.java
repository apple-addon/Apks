package p387si;

import java.util.Random;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p387si.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f75701c = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        public final Random initialValue() {
            return new Random();
        }
    }

    @Override // p387si.a
    public final Random d() {
        Random random = this.f75701c.get();
        l.f(random, "get(...)");
        return random;
    }
}
