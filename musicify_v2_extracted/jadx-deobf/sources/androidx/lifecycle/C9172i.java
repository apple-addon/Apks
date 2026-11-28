package androidx.lifecycle;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: androidx.lifecycle.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9172i implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9170h f32026a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9129A f32027b;

    /* JADX INFO: renamed from: androidx.lifecycle.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32028a;

        static {
            int[] iArr = new int[AbstractC9187u.a.values().length];
            try {
                iArr[AbstractC9187u.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC9187u.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC9187u.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC9187u.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC9187u.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC9187u.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC9187u.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f32028a = iArr;
        }
    }

    public C9172i(InterfaceC9170h defaultLifecycleObserver, InterfaceC9129A interfaceC9129A) {
        C19981l.m26525g(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f32026a = defaultLifecycleObserver;
        this.f32027b = interfaceC9129A;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        int i10 = a.f32028a[aVar.ordinal()];
        InterfaceC9170h interfaceC9170h = this.f32026a;
        switch (i10) {
            case 1:
                interfaceC9170h.onCreate(interfaceC9131C);
                break;
            case 2:
                interfaceC9170h.onStart(interfaceC9131C);
                break;
            case 3:
                interfaceC9170h.onResume(interfaceC9131C);
                break;
            case 4:
                interfaceC9170h.onPause(interfaceC9131C);
                break;
            case 5:
                interfaceC9170h.onStop(interfaceC9131C);
                break;
            case 6:
                interfaceC9170h.onDestroy(interfaceC9131C);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new C8537n();
        }
        InterfaceC9129A interfaceC9129A = this.f32027b;
        if (interfaceC9129A != null) {
            interfaceC9129A.mo205i(interfaceC9131C, aVar);
        }
    }
}
