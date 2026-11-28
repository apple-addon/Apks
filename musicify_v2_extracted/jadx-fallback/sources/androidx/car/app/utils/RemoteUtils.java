package androidx.car.app.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteUtils {


    /* JADX INFO: compiled from: MusicApp */
    public static class SurfaceCallbackStub extends androidx.car.app.ISurfaceCallback.Stub {
        private final androidx.lifecycle.AbstractC2922u mLifecycle;
        private final androidx.car.app.w mSurfaceCallback;

        public SurfaceCallbackStub(androidx.lifecycle.AbstractC2922u r1, androidx.car.app.w r2) {
                r0 = this;
                r0.<init>()
                r0.mLifecycle = r1
                return
        }

        public static /* synthetic */ java.lang.Object A(androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub r0, float r1, float r2) {
                java.lang.Object r0 = r0.lambda$onClick$7(r1, r2)
                return r0
        }

        public static /* synthetic */ java.lang.Object M3(androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub r0, float r1, float r2) {
                java.lang.Object r0 = r0.lambda$onScroll$4(r1, r2)
                return r0
        }

        public static /* synthetic */ java.lang.Object N3(androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub r0, float r1, float r2) {
                java.lang.Object r0 = r0.lambda$onFling$5(r1, r2)
                return r0
        }

        public static /* synthetic */ java.lang.Object O3(androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub r0, float r1, float r2, float r3) {
                java.lang.Object r0 = r0.lambda$onScale$6(r1, r2, r3)
                return r0
        }

        public static /* synthetic */ java.lang.Object P3(androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub r0, A.a r1) {
                java.lang.Object r0 = r0.lambda$onSurfaceAvailable$0(r1)
                return r0
        }

        public static /* synthetic */ java.lang.Object Q3(androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub r0, android.graphics.Rect r1) {
                java.lang.Object r0 = r0.lambda$onVisibleAreaChanged$1(r1)
                return r0
        }

        public static /* synthetic */ java.lang.Object j1(androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub r0, A.a r1) {
                java.lang.Object r0 = r0.lambda$onSurfaceDestroyed$3(r1)
                return r0
        }

        private /* synthetic */ java.lang.Object lambda$onClick$7(float r1, float r2) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onFling$5(float r1, float r2) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onScale$6(float r1, float r2, float r3) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onScroll$4(float r1, float r2) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onStableAreaChanged$2(android.graphics.Rect r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onSurfaceAvailable$0(A.a r1) throws A.f {
                r0 = this;
                java.lang.Object r0 = r1.a()
                androidx.car.app.SurfaceContainer r0 = (androidx.car.app.SurfaceContainer) r0
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onSurfaceDestroyed$3(A.a r1) throws A.f {
                r0 = this;
                java.lang.Object r0 = r1.a()
                androidx.car.app.SurfaceContainer r0 = (androidx.car.app.SurfaceContainer) r0
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onVisibleAreaChanged$1(android.graphics.Rect r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub r0, android.graphics.Rect r1) {
                java.lang.Object r0 = r0.lambda$onStableAreaChanged$2(r1)
                return r0
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onClick(float r3, float r4) throws android.os.RemoteException {
                r2 = this;
                androidx.lifecycle.u r0 = r2.mLifecycle
                androidx.car.app.utils.c r1 = new androidx.car.app.utils.c
                r1.<init>(r2, r3, r4)
                J4.U2 r2 = new J4.U2
                java.lang.String r3 = "onClick"
                r2.<init>(r0, r1, r3)
                androidx.car.app.utils.j.b(r2)
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onFling(float r3, float r4) {
                r2 = this;
                androidx.lifecycle.u r0 = r2.mLifecycle
                androidx.car.app.utils.g r1 = new androidx.car.app.utils.g
                r1.<init>(r2, r3, r4)
                J4.U2 r2 = new J4.U2
                java.lang.String r3 = "onFling"
                r2.<init>(r0, r1, r3)
                androidx.car.app.utils.j.b(r2)
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScale(float r3, float r4, float r5) {
                r2 = this;
                androidx.lifecycle.u r0 = r2.mLifecycle
                androidx.car.app.utils.h r1 = new androidx.car.app.utils.h
                r1.<init>(r2, r3, r4, r5)
                J4.U2 r2 = new J4.U2
                java.lang.String r3 = "onScale"
                r2.<init>(r0, r1, r3)
                androidx.car.app.utils.j.b(r2)
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScroll(float r3, float r4) {
                r2 = this;
                androidx.lifecycle.u r0 = r2.mLifecycle
                androidx.car.app.utils.f r1 = new androidx.car.app.utils.f
                r1.<init>(r2, r3, r4)
                J4.U2 r2 = new J4.U2
                java.lang.String r3 = "onScroll"
                r2.<init>(r0, r1, r3)
                androidx.car.app.utils.j.b(r2)
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onStableAreaChanged(android.graphics.Rect r3, androidx.car.app.IOnDoneCallback r4) {
                r2 = this;
                androidx.lifecycle.u r0 = r2.mLifecycle
                androidx.car.app.utils.i r1 = new androidx.car.app.utils.i
                r1.<init>(r2, r3)
                java.lang.String r2 = "onStableAreaChanged"
                androidx.car.app.utils.RemoteUtils.c(r0, r4, r2, r1)
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceAvailable(A.a r3, androidx.car.app.IOnDoneCallback r4) {
                r2 = this;
                androidx.lifecycle.u r0 = r2.mLifecycle
                androidx.car.app.utils.e r1 = new androidx.car.app.utils.e
                r1.<init>(r2, r3)
                java.lang.String r2 = "onSurfaceAvailable"
                androidx.car.app.utils.RemoteUtils.c(r0, r4, r2, r1)
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceDestroyed(A.a r3, androidx.car.app.IOnDoneCallback r4) {
                r2 = this;
                androidx.lifecycle.u r0 = r2.mLifecycle
                androidx.car.app.utils.b r1 = new androidx.car.app.utils.b
                r1.<init>(r2, r3)
                java.lang.String r2 = "onSurfaceDestroyed"
                androidx.car.app.utils.RemoteUtils.c(r0, r4, r2, r1)
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onVisibleAreaChanged(android.graphics.Rect r3, androidx.car.app.IOnDoneCallback r4) {
                r2 = this;
                androidx.lifecycle.u r0 = r2.mLifecycle
                androidx.car.app.utils.d r1 = new androidx.car.app.utils.d
                r1.<init>(r2, r3)
                java.lang.String r2 = "onVisibleAreaChanged"
                androidx.car.app.utils.RemoteUtils.c(r0, r4, r2, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        java.lang.Object a() throws A.f;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<ReturnT> {
        ReturnT call() throws android.os.RemoteException;
    }

    public static androidx.car.app.IOnDoneCallback a() {
            androidx.car.app.utils.RemoteUtils$1 r0 = new androidx.car.app.utils.RemoteUtils$1
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    public static void b(androidx.car.app.IOnDoneCallback r1, java.lang.String r2, androidx.car.app.utils.RemoteUtils.a r3) {
            J4.Z1 r0 = new J4.Z1
            r0.<init>(r1, r2, r3)
            androidx.car.app.utils.j.b(r0)
            return
    }

    public static void c(androidx.lifecycle.AbstractC2922u r1, androidx.car.app.IOnDoneCallback r2, java.lang.String r3, androidx.car.app.utils.RemoteUtils.a r4) {
            androidx.car.app.utils.a r0 = new androidx.car.app.utils.a
            r0.<init>(r1, r2, r3, r4)
            androidx.car.app.utils.j.b(r0)
            return
    }

    public static void d(java.lang.String r3, androidx.car.app.utils.RemoteUtils.b<?> r4) {
            java.lang.String r0 = "CarApp"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.RuntimeException -> La java.lang.SecurityException -> L19 android.os.RemoteException -> L1b
            r4.call()     // Catch: java.lang.RuntimeException -> La java.lang.SecurityException -> L19 android.os.RemoteException -> L1b
            return
        La:
            r4 = move-exception
            androidx.car.app.q r0 = new androidx.car.app.q     // Catch: android.os.RemoteException -> L1b
            java.lang.String r1 = "Remote "
            java.lang.String r2 = " call failed"
            java.lang.String r3 = F9.j.c(r1, r3, r2)     // Catch: android.os.RemoteException -> L1b
            r0.<init>(r3, r4)     // Catch: android.os.RemoteException -> L1b
            throw r0     // Catch: android.os.RemoteException -> L1b
        L19:
            r3 = move-exception
            throw r3     // Catch: android.os.RemoteException -> L1b
        L1b:
            return
    }

    public static void e(androidx.car.app.IOnDoneCallback r2, java.lang.Exception r3, java.lang.String r4) {
            java.lang.String r0 = " onFailure"
            java.lang.String r0 = r4.concat(r0)
            J4.T2 r1 = new J4.T2
            r1.<init>(r2, r3, r4)
            d(r0, r1)
            return
    }

    public static void f(androidx.car.app.IOnDoneCallback r2, java.lang.String r3, java.lang.Object r4) {
            java.lang.String r0 = " onSuccess"
            java.lang.String r0 = r3.concat(r0)
            Od.l r1 = new Od.l
            r1.<init>(r2, r4, r3)
            d(r0, r1)
            return
    }
}
