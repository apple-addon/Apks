package androidx.car.app.utils;

import android.graphics.Rect;
import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.C8790q;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.ISurfaceCallback;
import androidx.car.app.InterfaceC8791r;
import androidx.car.app.InterfaceC8810w;
import androidx.lifecycle.AbstractC9187u;
import p000A.C0000a;
import p000A.C0005f;
import p118F9.C1364j;
import p196J4.C2636T2;
import p196J4.RunnableC2641U2;
import p196J4.RunnableC2665Z1;
import p307Od.C4481l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteUtils {

    /* JADX INFO: compiled from: MusicApp */
    public static class SurfaceCallbackStub extends ISurfaceCallback.Stub {
        private final AbstractC9187u mLifecycle;
        private final InterfaceC8810w mSurfaceCallback;

        public SurfaceCallbackStub(AbstractC9187u abstractC9187u, InterfaceC8810w interfaceC8810w) {
            this.mLifecycle = abstractC9187u;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onClick$7(float f10, float f11) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onFling$5(float f10, float f11) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onScale$6(float f10, float f11, float f12) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onScroll$4(float f10, float f11) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onStableAreaChanged$2(Rect rect) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSurfaceAvailable$0(C0000a c0000a) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSurfaceDestroyed$3(C0000a c0000a) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onVisibleAreaChanged$1(Rect rect) throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onClick(final float f10, final float f11) throws RemoteException {
            C8808j.m11441b(new RunnableC2641U2(this.mLifecycle, new InterfaceC8797a() { // from class: androidx.car.app.utils.c
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30379a.lambda$onClick$7(f10, f11);
                }
            }, "onClick"));
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onFling(final float f10, final float f11) {
            C8808j.m11441b(new RunnableC2641U2(this.mLifecycle, new InterfaceC8797a() { // from class: androidx.car.app.utils.g
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30389a.lambda$onFling$5(f10, f11);
                }
            }, "onFling"));
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScale(final float f10, final float f11, final float f12) {
            C8808j.m11441b(new RunnableC2641U2(this.mLifecycle, new InterfaceC8797a() { // from class: androidx.car.app.utils.h
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30392a.lambda$onScale$6(f10, f11, f12);
                }
            }, "onScale"));
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScroll(final float f10, final float f11) {
            C8808j.m11441b(new RunnableC2641U2(this.mLifecycle, new InterfaceC8797a() { // from class: androidx.car.app.utils.f
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30386a.lambda$onScroll$4(f10, f11);
                }
            }, "onScroll"));
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onStableAreaChanged(final Rect rect, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11428c(this.mLifecycle, iOnDoneCallback, "onStableAreaChanged", new InterfaceC8797a() { // from class: androidx.car.app.utils.i
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30396a.lambda$onStableAreaChanged$2(rect);
                }
            });
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceAvailable(final C0000a c0000a, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11428c(this.mLifecycle, iOnDoneCallback, "onSurfaceAvailable", new InterfaceC8797a() { // from class: androidx.car.app.utils.e
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30384a.lambda$onSurfaceAvailable$0(c0000a);
                }
            });
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceDestroyed(final C0000a c0000a, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11428c(this.mLifecycle, iOnDoneCallback, "onSurfaceDestroyed", new InterfaceC8797a() { // from class: androidx.car.app.utils.b
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30377a.lambda$onSurfaceDestroyed$3(c0000a);
                }
            });
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onVisibleAreaChanged(final Rect rect, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11428c(this.mLifecycle, iOnDoneCallback, "onVisibleAreaChanged", new InterfaceC8797a() { // from class: androidx.car.app.utils.d
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30382a.lambda$onVisibleAreaChanged$1(rect);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.car.app.utils.RemoteUtils$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8797a {
        /* JADX INFO: renamed from: a */
        Object mo3986a() throws C0005f;
    }

    /* JADX INFO: renamed from: androidx.car.app.utils.RemoteUtils$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8798b<ReturnT> {
        ReturnT call() throws RemoteException;
    }

    /* JADX INFO: renamed from: a */
    public static IOnDoneCallback m11426a() {
        return new IOnDoneCallback.Stub(null) { // from class: androidx.car.app.utils.RemoteUtils.1
            final /* synthetic */ InterfaceC8791r val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(C0000a c0000a) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(C0000a c0000a) {
                throw null;
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static void m11427b(IOnDoneCallback iOnDoneCallback, String str, InterfaceC8797a interfaceC8797a) {
        C8808j.m11441b(new RunnableC2665Z1(iOnDoneCallback, str, interfaceC8797a));
    }

    /* JADX INFO: renamed from: c */
    public static void m11428c(final AbstractC9187u abstractC9187u, final IOnDoneCallback iOnDoneCallback, final String str, final InterfaceC8797a interfaceC8797a) {
        C8808j.m11441b(new Runnable() { // from class: androidx.car.app.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                RemoteUtils.InterfaceC8797a interfaceC8797a2 = interfaceC8797a;
                AbstractC9187u abstractC9187u2 = abstractC9187u;
                IOnDoneCallback iOnDoneCallback2 = iOnDoneCallback;
                if (abstractC9187u2 != null && abstractC9187u2.mo12770b().m12827a(AbstractC9187u.b.CREATED)) {
                    RemoteUtils.m11427b(iOnDoneCallback2, str2, interfaceC8797a2);
                    return;
                }
                RemoteUtils.m11430e(iOnDoneCallback2, new IllegalStateException("Lifecycle is not at least created when dispatching " + interfaceC8797a2), str2);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static void m11429d(String str, InterfaceC8798b<?> interfaceC8798b) {
        try {
            try {
                Log.isLoggable("CarApp", 3);
                interfaceC8798b.call();
            } catch (SecurityException e10) {
                throw e10;
            } catch (RuntimeException e11) {
                throw new C8790q(C1364j.m2297c("Remote ", str, " call failed"), e11);
            }
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m11430e(IOnDoneCallback iOnDoneCallback, Exception exc, String str) {
        m11429d(str.concat(" onFailure"), new C2636T2(iOnDoneCallback, exc, str));
    }

    /* JADX INFO: renamed from: f */
    public static void m11431f(IOnDoneCallback iOnDoneCallback, String str, Object obj) {
        m11429d(str.concat(" onSuccess"), new C4481l(iOnDoneCallback, obj, str));
    }
}
