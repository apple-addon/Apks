package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2911i implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2910h f31561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f31562b;

    /* JADX INFO: renamed from: androidx.lifecycle.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31563a;

        static {
            int[] iArr = new int[AbstractC2922u.a.values().length];
            try {
                iArr[AbstractC2922u.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC2922u.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC2922u.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC2922u.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC2922u.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC2922u.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC2922u.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f31563a = iArr;
        }
    }

    public C2911i(InterfaceC2910h defaultLifecycleObserver, A a10) {
        kotlin.jvm.internal.l.g(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f31561a = defaultLifecycleObserver;
        this.f31562b = a10;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        int i10 = a.f31563a[aVar.ordinal()];
        InterfaceC2910h interfaceC2910h = this.f31561a;
        switch (i10) {
            case 1:
                interfaceC2910h.onCreate(c10);
                break;
            case 2:
                interfaceC2910h.onStart(c10);
                break;
            case 3:
                interfaceC2910h.onResume(c10);
                break;
            case 4:
                interfaceC2910h.onPause(c10);
                break;
            case 5:
                interfaceC2910h.onStop(c10);
                break;
            case 6:
                interfaceC2910h.onDestroy(c10);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new p020ai.n();
        }
        A a10 = this.f31562b;
        if (a10 != null) {
            a10.i(c10, aVar);
        }
    }
}
