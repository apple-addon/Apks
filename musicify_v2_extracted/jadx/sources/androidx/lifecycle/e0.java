package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f31550b = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p413u3.d f31551a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static e0 a(g0 owner, c factory, int i10) {
            if ((i10 & 2) != 0) {
                kotlin.jvm.internal.l.g(owner, "owner");
                factory = owner instanceof InterfaceC2919q ? ((InterfaceC2919q) owner).getDefaultViewModelProviderFactory() : p413u3.b.f76408a;
            }
            kotlin.jvm.internal.l.g(owner, "owner");
            p374s3.a extras = owner instanceof InterfaceC2919q ? ((InterfaceC2919q) owner).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
            kotlin.jvm.internal.l.g(owner, "owner");
            kotlin.jvm.internal.l.g(factory, "factory");
            kotlin.jvm.internal.l.g(extras, "extras");
            return new e0(owner.getViewModelStore(), factory, extras);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        default <T extends b0> T a(Class<T> cls) {
            throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        }

        default b0 b(Class cls, p374s3.d dVar) {
            return a(cls);
        }

        default b0 c(p445vi.d modelClass, p374s3.d dVar) {
            kotlin.jvm.internal.l.g(modelClass, "modelClass");
            return b(p287ni.a.h(modelClass), dVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static d f31555a;

        @Override // androidx.lifecycle.e0.c
        public <T extends b0> T a(Class<T> cls) {
            return (T) Mf.e.e(cls);
        }

        @Override // androidx.lifecycle.e0.c
        public b0 b(Class cls, p374s3.d dVar) {
            return a(cls);
        }

        @Override // androidx.lifecycle.e0.c
        public final b0 c(p445vi.d modelClass, p374s3.d dVar) {
            kotlin.jvm.internal.l.g(modelClass, "modelClass");
            return b(p287ni.a.h(modelClass), dVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements s3.a.b<String> {
    }

    public e0(f0 store, c factory, p374s3.a defaultCreationExtras) {
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        this.f31551a = new p413u3.d(store, factory, defaultCreationExtras);
    }

    public final <T extends b0> T a(Class<T> cls) {
        return (T) b(p287ni.a.k(cls));
    }

    public final <T extends b0> T b(p445vi.d<T> modelClass) {
        kotlin.jvm.internal.l.g(modelClass, "modelClass");
        String strH = modelClass.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) this.f31551a.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), modelClass);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static a f31552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0365a f31553d = new C0365a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Application f31554b;

        /* JADX INFO: renamed from: androidx.lifecycle.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0365a implements s3.a.b<Application> {
        }

        public a(Application application, int i10) {
            this.f31554b = application;
        }

        @Override // androidx.lifecycle.e0.d, androidx.lifecycle.e0.c
        public <T extends b0> T a(Class<T> cls) {
            Application application = this.f31554b;
            if (application != null) {
                return (T) d(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.e0.d, androidx.lifecycle.e0.c
        public final b0 b(Class cls, p374s3.d dVar) {
            if (this.f31554b != null) {
                return a(cls);
            }
            Application application = (Application) dVar.f75176a.get(f31553d);
            if (application != null) {
                return d(cls, application);
            }
            if (AndroidViewModel.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return Mf.e.e(cls);
        }

        public final <T extends b0> T d(Class<T> cls, Application application) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return (T) Mf.e.e(cls);
            }
            try {
                T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                kotlin.jvm.internal.l.d(tNewInstance);
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "), e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "), e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "), e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "), e13);
            }
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            kotlin.jvm.internal.l.g(application, "application");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(g0 owner) {
        c defaultViewModelProviderFactory;
        p374s3.a defaultViewModelCreationExtras;
        kotlin.jvm.internal.l.g(owner, "owner");
        f0 viewModelStore = owner.getViewModelStore();
        boolean z10 = owner instanceof InterfaceC2919q;
        if (z10) {
            defaultViewModelProviderFactory = ((InterfaceC2919q) owner).getDefaultViewModelProviderFactory();
        } else {
            defaultViewModelProviderFactory = p413u3.b.f76408a;
        }
        if (z10) {
            defaultViewModelCreationExtras = ((InterfaceC2919q) owner).getDefaultViewModelCreationExtras();
        } else {
            defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
        }
        this(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        public void d(b0 b0Var) {
        }
    }
}
