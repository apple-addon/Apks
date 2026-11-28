package p523zi;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j implements h<Method> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f87562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Type> f87563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f87564c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends j implements g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f87565d;

        public a(Method method, Object obj) {
            super(method, x.f36258a);
            this.f87565d = obj;
        }

        @Override // p523zi.h
        public final Object call(Object[] args) {
            l.g(args, "args");
            h.a.a(this, args);
            return this.f87562a.invoke(this.f87565d, Arrays.copyOf(args, args.length));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends j {
        @Override // p523zi.h
        public final Object call(Object[] args) {
            l.g(args, "args");
            h.a.a(this, args);
            Object obj = args[0];
            Object[] objArrN = args.length <= 1 ? new Object[0] : C5335f0.n(args, 1, args.length);
            return this.f87562a.invoke(obj, Arrays.copyOf(objArrN, objArrN.length));
        }
    }

    public j(Method method, List list) {
        this.f87562a = method;
        this.f87563b = list;
        Class<?> returnType = method.getReturnType();
        l.f(returnType, "getReturnType(...)");
        this.f87564c = returnType;
    }

    @Override // p523zi.h
    public final /* bridge */ /* synthetic */ Member a() {
        return null;
    }

    @Override // p523zi.h
    public final List<Type> b() {
        return this.f87563b;
    }

    @Override // p523zi.h
    public final boolean c() {
        return false;
    }

    @Override // p523zi.h
    public final Type getReturnType() {
        return this.f87564c;
    }
}
