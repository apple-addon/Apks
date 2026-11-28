package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p163Hd.C1938a;
import p268Mf.C3725e;
import p865s3.AbstractC23015a;
import p865s3.C23018d;
import p890u3.C23409b;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.lifecycle.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9165e0 {

    /* JADX INFO: renamed from: b */
    public static final f f32015b = new f();

    /* JADX INFO: renamed from: a */
    public final C23411d f32016a;

    /* JADX INFO: renamed from: androidx.lifecycle.e0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static C9165e0 m12815a(InterfaceC9169g0 owner, c factory, int i10) {
            if ((i10 & 2) != 0) {
                C19981l.m26525g(owner, "owner");
                factory = owner instanceof InterfaceC9183q ? ((InterfaceC9183q) owner).getDefaultViewModelProviderFactory() : C23409b.f78154a;
            }
            C19981l.m26525g(owner, "owner");
            AbstractC23015a extras = owner instanceof InterfaceC9183q ? ((InterfaceC9183q) owner).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
            C19981l.m26525g(owner, "owner");
            C19981l.m26525g(factory, "factory");
            C19981l.m26525g(extras, "extras");
            return new C9165e0(owner.getViewModelStore(), factory, extras);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.e0$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        default <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        }

        /* JADX INFO: renamed from: b */
        default AbstractC9159b0 mo12802b(Class cls, C23018d c23018d) {
            return mo12234a(cls);
        }

        /* JADX INFO: renamed from: c */
        default AbstractC9159b0 mo12800c(InterfaceC23815d modelClass, C23018d c23018d) {
            C19981l.m26525g(modelClass, "modelClass");
            return mo12802b(C20883a.m27451h(modelClass), c23018d);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.e0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements c {

        /* JADX INFO: renamed from: a */
        public static d f32020a;

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return (T) C3725e.m5744e(cls);
        }

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: b */
        public AbstractC9159b0 mo12802b(Class cls, C23018d c23018d) {
            return mo12234a(cls);
        }

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: c */
        public final AbstractC9159b0 mo12800c(InterfaceC23815d modelClass, C23018d c23018d) {
            C19981l.m26525g(modelClass, "modelClass");
            return mo12802b(C20883a.m27451h(modelClass), c23018d);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.e0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements AbstractC23015a.b<String> {
    }

    public C9165e0(C9167f0 store, c factory, AbstractC23015a defaultCreationExtras) {
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        this.f32016a = new C23411d(store, factory, defaultCreationExtras);
    }

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC9159b0> T m12812a(Class<T> cls) {
        return (T) m12813b(C20883a.m27454k(cls));
    }

    /* JADX INFO: renamed from: b */
    public final <T extends AbstractC9159b0> T m12813b(InterfaceC23815d<T> modelClass) {
        C19981l.m26525g(modelClass, "modelClass");
        String strMo26514h = modelClass.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) this.f32016a.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), modelClass);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {

        /* JADX INFO: renamed from: c */
        public static a f32017c;

        /* JADX INFO: renamed from: d */
        public static final C26095a f32018d = new C26095a();

        /* JADX INFO: renamed from: b */
        public final Application f32019b;

        /* JADX INFO: renamed from: androidx.lifecycle.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26095a implements AbstractC23015a.b<Application> {
        }

        public a(Application application, int i10) {
            this.f32019b = application;
        }

        @Override // androidx.lifecycle.C9165e0.d, androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            Application application = this.f32019b;
            if (application != null) {
                return (T) m12814d(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.C9165e0.d, androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: b */
        public final AbstractC9159b0 mo12802b(Class cls, C23018d c23018d) {
            if (this.f32019b != null) {
                return mo12234a(cls);
            }
            Application application = (Application) c23018d.f76902a.get(f32018d);
            if (application != null) {
                return m12814d(cls, application);
            }
            if (AndroidViewModel.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return C3725e.m5744e(cls);
        }

        /* JADX INFO: renamed from: d */
        public final <T extends AbstractC9159b0> T m12814d(Class<T> cls, Application application) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return (T) C3725e.m5744e(cls);
            }
            try {
                T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                C19981l.m26522d(tNewInstance);
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e13);
            }
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            C19981l.m26525g(application, "application");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C9165e0(InterfaceC9169g0 owner) {
        c defaultViewModelProviderFactory;
        AbstractC23015a defaultViewModelCreationExtras;
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        boolean z10 = owner instanceof InterfaceC9183q;
        if (z10) {
            defaultViewModelProviderFactory = ((InterfaceC9183q) owner).getDefaultViewModelProviderFactory();
        } else {
            defaultViewModelProviderFactory = C23409b.f78154a;
        }
        if (z10) {
            defaultViewModelCreationExtras = ((InterfaceC9183q) owner).getDefaultViewModelCreationExtras();
        } else {
            defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
        }
        this(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.e0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        /* JADX INFO: renamed from: d */
        public void mo12803d(AbstractC9159b0 abstractC9159b0) {
        }
    }
}
