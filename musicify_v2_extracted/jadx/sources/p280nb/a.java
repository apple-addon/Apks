package p280nb;

import Ei.L;
import Nj.C1709l;
import Vi.E;
import android.os.Bundle;
import com.apple.android.music.library3.T0;
import com.apple.android.music.library3.W;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import p308oi.l;
import p496yb.c;
import p496yb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f65803a = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: nb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0778a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0778a[] $VALUES;
        public static final EnumC0778a Authenticating;
        public static final EnumC0778a Completed;
        public static final EnumC0778a NotStarted;

        static {
            EnumC0778a enumC0778a = new EnumC0778a("NotStarted", 0);
            NotStarted = enumC0778a;
            EnumC0778a enumC0778a2 = new EnumC0778a("Authenticating", 1);
            Authenticating = enumC0778a2;
            EnumC0778a enumC0778a3 = new EnumC0778a("Completed", 2);
            Completed = enumC0778a3;
            EnumC0778a[] enumC0778aArr = {enumC0778a, enumC0778a2, enumC0778a3};
            $VALUES = enumC0778aArr;
            $ENTRIES = C4609h0.e(enumC0778aArr);
        }

        public EnumC0778a() {
            throw null;
        }

        public static EnumC0778a valueOf(String str) {
            return (EnumC0778a) Enum.valueOf(EnumC0778a.class, str);
        }

        public static EnumC0778a[] values() {
            return (EnumC0778a[]) $VALUES.clone();
        }
    }

    public abstract String a(String str);

    public abstract void b(EnumC0778a enumC0778a);

    public abstract void c(p496yb.a aVar, Bundle bundle, T0 t9);

    public abstract void d(c cVar, l<? super d, Unit> lVar);

    public abstract Object e(p150gi.c cVar);

    public final Object f(p496yb.a aVar, Bundle bundle, p150gi.c cVar) {
        C1709l c1709l = new C1709l(1, W.c(cVar));
        c1709l.s();
        c1709l.u(new L(c1709l, 2));
        c(aVar, bundle, new T0(c1709l, 1));
        Object objR = c1709l.r();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    public final Object g(c cVar, p150gi.c cVar2) throws Throwable {
        C1709l c1709l = new C1709l(1, W.c(cVar2));
        c1709l.s();
        c1709l.u(b.f65804a);
        d(cVar, new E(c1709l, 1));
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }
}
