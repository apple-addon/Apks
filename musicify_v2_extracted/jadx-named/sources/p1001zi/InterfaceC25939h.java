package p1001zi;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p149Gj.C1727r;

/* JADX INFO: renamed from: zi.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC25939h<M extends Member> {

    /* JADX INFO: renamed from: zi.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <M extends Member> void m32301a(InterfaceC25939h<? extends M> interfaceC25939h, Object[] args) {
            C19981l.m26525g(args, "args");
            if (C1727r.m2956f(interfaceC25939h) == args.length) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("Callable expects ");
            sb2.append(C1727r.m2956f(interfaceC25939h));
            sb2.append(" arguments, but ");
            throw new IllegalArgumentException(C1592m.m2677b(args.length, " were provided.", sb2));
        }
    }

    /* JADX INFO: renamed from: a */
    M mo32297a();

    /* JADX INFO: renamed from: b */
    List<Type> mo32298b();

    /* JADX INFO: renamed from: c */
    boolean mo32299c();

    Object call(Object[] objArr);

    Type getReturnType();
}
