package androidx.car.app.utils;

import J4.T2;
import J4.U2;
import J4.Z1;
import Od.l;
import android.graphics.Rect;
import android.os.RemoteException;
import android.util.Log;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.ISurfaceCallback;
import androidx.car.app.q;
import androidx.car.app.r;
import androidx.car.app.w;
import androidx.lifecycle.AbstractC2922u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteUtils {

    /* JADX INFO: compiled from: MusicApp */
    public static class SurfaceCallbackStub extends ISurfaceCallback.Stub {
        private final AbstractC2922u mLifecycle;
        private final w mSurfaceCallback;

        public SurfaceCallbackStub(AbstractC2922u abstractC2922u, w wVar) {
            this.mLifecycle = abstractC2922u;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onClick$7(float f10, float f11) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onFling$5(float f10, float f11) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onScale$6(float f10, float f11, float f12) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onScroll$4(float f10, float f11) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onStableAreaChanged$2(Rect rect) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSurfaceAvailable$0(A.a aVar) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSurfaceDestroyed$3(A.a aVar) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onVisibleAreaChanged$1(Rect rect) throws A.f {
            throw null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onClick(final float f10, final float f11) throws RemoteException {
            j.b(new U2(this.mLifecycle, new a() { // from class: androidx.car.app.utils.c
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29942a.lambda$onClick$7(f10, f11);
                }
            }, "onClick"));
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onFling(final float f10, final float f11) {
            j.b(new U2(this.mLifecycle, new a() { // from class: androidx.car.app.utils.g
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29952a.lambda$onFling$5(f10, f11);
                }
            }, "onFling"));
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScale(final float f10, final float f11, final float f12) {
            j.b(new U2(this.mLifecycle, new a() { // from class: androidx.car.app.utils.h
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29955a.lambda$onScale$6(f10, f11, f12);
                }
            }, "onScale"));
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScroll(final float f10, final float f11) {
            j.b(new U2(this.mLifecycle, new a() { // from class: androidx.car.app.utils.f
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29949a.lambda$onScroll$4(f10, f11);
                }
            }, "onScroll"));
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onStableAreaChanged(final Rect rect, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.c(this.mLifecycle, iOnDoneCallback, "onStableAreaChanged", new a() { // from class: androidx.car.app.utils.i
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29959a.lambda$onStableAreaChanged$2(rect);
                }
            });
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceAvailable(final A.a aVar, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.c(this.mLifecycle, iOnDoneCallback, "onSurfaceAvailable", new a() { // from class: androidx.car.app.utils.e
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29947a.lambda$onSurfaceAvailable$0(aVar);
                }
            });
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceDestroyed(final A.a aVar, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.c(this.mLifecycle, iOnDoneCallback, "onSurfaceDestroyed", new a() { // from class: androidx.car.app.utils.b
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29940a.lambda$onSurfaceDestroyed$3(aVar);
                }
            });
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onVisibleAreaChanged(final Rect rect, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.c(this.mLifecycle, iOnDoneCallback, "onVisibleAreaChanged", new a() { // from class: androidx.car.app.utils.d
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29945a.lambda$onVisibleAreaChanged$1(rect);
                }
            });
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        Object a() throws A.f;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<ReturnT> {
        ReturnT call() throws RemoteException;
    }

    public static IOnDoneCallback a() {
        return new IOnDoneCallback.Stub(null) { // from class: androidx.car.app.utils.RemoteUtils.1
            final /* synthetic */ r val$callback;

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(A.a aVar) {
                throw null;
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(A.a aVar) {
                throw null;
            }
        };
    }

    public static void b(IOnDoneCallback iOnDoneCallback, String str, a aVar) {
        j.b(new Z1(iOnDoneCallback, str, aVar));
    }

    public static void c(final AbstractC2922u abstractC2922u, final IOnDoneCallback iOnDoneCallback, final String str, final a aVar) {
        j.b(new Runnable() { // from class: androidx.car.app.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                RemoteUtils.a aVar2 = aVar;
                AbstractC2922u abstractC2922u2 = abstractC2922u;
                IOnDoneCallback iOnDoneCallback2 = iOnDoneCallback;
                if (abstractC2922u2 != null && abstractC2922u2.b().a(AbstractC2922u.b.CREATED)) {
                    RemoteUtils.b(iOnDoneCallback2, str2, aVar2);
                    return;
                }
                RemoteUtils.e(iOnDoneCallback2, new IllegalStateException("Lifecycle is not at least created when dispatching " + aVar2), str2);
            }
        });
    }

    public static void d(String str, b<?> bVar) {
        try {
            try {
                Log.isLoggable("CarApp", 3);
                bVar.call();
            } catch (SecurityException e10) {
                throw e10;
            } catch (RuntimeException e11) {
                throw new q(F9.j.c("Remote ", str, " call failed"), e11);
            }
        } catch (RemoteException unused) {
        }
    }

    public static void e(IOnDoneCallback iOnDoneCallback, Exception exc, String str) {
        d(str.concat(" onFailure"), new T2(iOnDoneCallback, exc, str));
    }

    public static void f(IOnDoneCallback iOnDoneCallback, String str, Object obj) {
        d(str.concat(" onSuccess"), new l(iOnDoneCallback, obj, str));
    }
}
