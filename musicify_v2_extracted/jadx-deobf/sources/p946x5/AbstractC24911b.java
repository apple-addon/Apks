package p946x5;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p108F.C1199a;
import p174I3.C2212d;

/* JADX INFO: renamed from: x5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC24911b {

    /* JADX INFO: renamed from: a */
    public final C1199a<String, Method> f84843a;

    /* JADX INFO: renamed from: b */
    public final C1199a<String, Method> f84844b;

    /* JADX INFO: renamed from: c */
    public final C1199a<String, Class> f84845c;

    public AbstractC24911b(C1199a<String, Method> c1199a, C1199a<String, Method> c1199a2, C1199a<String, Class> c1199a3) {
        this.f84843a = c1199a;
        this.f84844b = c1199a2;
        this.f84845c = c1199a3;
    }

    /* JADX INFO: renamed from: a */
    public abstract C24912c mo31081a();

    /* JADX INFO: renamed from: b */
    public final Class m31082b(Class<? extends InterfaceC24913d> cls) throws ClassNotFoundException {
        String name = cls.getName();
        C1199a<String, Class> c1199a = this.f84845c;
        Class cls2 = c1199a.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(C2212d.m3577d(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        c1199a.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: c */
    public final Method m31083c(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        C1199a<String, Method> c1199a = this.f84843a;
        Method method = c1199a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC24911b.class.getClassLoader()).getDeclaredMethod("read", AbstractC24911b.class);
        c1199a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: d */
    public final Method m31084d(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C1199a<String, Method> c1199a = this.f84844b;
        Method method = c1199a.get(name);
        if (method != null) {
            return method;
        }
        Class clsM31082b = m31082b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM31082b.getDeclaredMethod("write", cls, AbstractC24911b.class);
        c1199a.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo31085e();

    /* JADX INFO: renamed from: f */
    public abstract byte[] mo31086f();

    /* JADX INFO: renamed from: g */
    public abstract CharSequence mo31087g();

    /* JADX INFO: renamed from: h */
    public abstract boolean mo31088h(int i10);

    /* JADX INFO: renamed from: i */
    public abstract int mo31089i();

    /* JADX INFO: renamed from: j */
    public final int m31090j(int i10, int i11) {
        return !mo31088h(i11) ? i10 : mo31089i();
    }

    /* JADX INFO: renamed from: k */
    public abstract <T extends Parcelable> T mo31091k();

    /* JADX INFO: renamed from: l */
    public abstract String mo31092l();

    /* JADX INFO: renamed from: m */
    public final <T extends InterfaceC24913d> T m31093m() {
        String strMo31092l = mo31092l();
        if (strMo31092l == null) {
            return null;
        }
        try {
            return (T) m31083c(strMo31092l).invoke(null, mo31081a());
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (e13.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e13.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
        }
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo31094n(int i10);

    /* JADX INFO: renamed from: o */
    public abstract void mo31095o(boolean z10);

    /* JADX INFO: renamed from: p */
    public abstract void mo31096p(byte[] bArr);

    /* JADX INFO: renamed from: q */
    public abstract void mo31097q(CharSequence charSequence);

    /* JADX INFO: renamed from: r */
    public abstract void mo31098r(int i10);

    /* JADX INFO: renamed from: s */
    public final void m31099s(int i10, int i11) {
        mo31094n(i11);
        mo31098r(i10);
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo31100t(Parcelable parcelable);

    /* JADX INFO: renamed from: u */
    public abstract void mo31101u(String str);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public final void m31102v(InterfaceC24913d interfaceC24913d) {
        if (interfaceC24913d == null) {
            mo31101u(null);
            return;
        }
        try {
            mo31101u(m31082b(interfaceC24913d.getClass()).getName());
            C24912c c24912cMo31081a = mo31081a();
            try {
                m31084d(interfaceC24913d.getClass()).invoke(null, interfaceC24913d, c24912cMo31081a);
                c24912cMo31081a.m31103w();
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e12);
            } catch (InvocationTargetException e13) {
                if (!(e13.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e13);
                }
                throw ((RuntimeException) e13.getCause());
            }
        } catch (ClassNotFoundException e14) {
            throw new RuntimeException(interfaceC24913d.getClass().getSimpleName().concat(" does not have a Parcelizer"), e14);
        }
    }
}
