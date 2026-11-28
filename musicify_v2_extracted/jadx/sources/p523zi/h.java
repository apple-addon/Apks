package p523zi;

import G8.m;
import Gj.r;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface h<M extends Member> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static <M extends Member> void a(h<? extends M> hVar, Object[] args) {
            l.g(args, "args");
            if (r.f(hVar) == args.length) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("Callable expects ");
            sb2.append(r.f(hVar));
            sb2.append(" arguments, but ");
            throw new IllegalArgumentException(m.b(args.length, " were provided.", sb2));
        }
    }

    M a();

    List<Type> b();

    boolean c();

    Object call(Object[] objArr);

    Type getReturnType();
}
