package p1001zi;

import bi.C10085x;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;

/* JADX INFO: renamed from: zi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25941j implements InterfaceC25939h<Method> {

    /* JADX INFO: renamed from: a */
    public final Method f89513a;

    /* JADX INFO: renamed from: b */
    public final List<Type> f89514b;

    /* JADX INFO: renamed from: c */
    public final Class f89515c;

    /* JADX INFO: renamed from: zi.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25941j implements InterfaceC25938g {

        /* JADX INFO: renamed from: d */
        public final Object f89516d;

        public a(Method method, Object obj) {
            super(method, C10085x.f36819a);
            this.f89516d = obj;
        }

        @Override // p1001zi.InterfaceC25939h
        public final Object call(Object[] args) {
            C19981l.m26525g(args, "args");
            InterfaceC25939h.a.m32301a(this, args);
            return this.f89513a.invoke(this.f89516d, Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: renamed from: zi.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC25941j {
        @Override // p1001zi.InterfaceC25939h
        public final Object call(Object[] args) {
            C19981l.m26525g(args, "args");
            InterfaceC25939h.a.m32301a(this, args);
            Object obj = args[0];
            Object[] objArrM26732n = args.length <= 1 ? new Object[0] : C20236f0.m26732n(args, 1, args.length);
            return this.f89513a.invoke(obj, Arrays.copyOf(objArrM26732n, objArrM26732n.length));
        }
    }

    public AbstractC25941j(Method method, List list) {
        this.f89513a = method;
        this.f89514b = list;
        Class<?> returnType = method.getReturnType();
        C19981l.m26524f(returnType, "getReturnType(...)");
        this.f89515c = returnType;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Member mo32297a() {
        return null;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: b */
    public final List<Type> mo32298b() {
        return this.f89514b;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: c */
    public final boolean mo32299c() {
        return false;
    }

    @Override // p1001zi.InterfaceC25939h
    public final Type getReturnType() {
        return this.f89515c;
    }
}
