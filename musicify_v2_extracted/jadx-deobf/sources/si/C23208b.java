package si;

import java.util.Random;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: si.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23208b extends AbstractC23207a {

    /* JADX INFO: renamed from: c */
    public final a f77435c = new a();

    /* JADX INFO: renamed from: si.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        public final Random initialValue() {
            return new Random();
        }
    }

    @Override // si.AbstractC23207a
    /* JADX INFO: renamed from: d */
    public final Random mo29503d() {
        Random random = this.f77435c.get();
        C19981l.m26524f(random, "get(...)");
        return random;
    }
}
