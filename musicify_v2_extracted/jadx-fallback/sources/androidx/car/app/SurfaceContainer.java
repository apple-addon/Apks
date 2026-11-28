package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SurfaceContainer {
    private final int mDpi;
    private final int mHeight;
    private final android.view.Surface mSurface;
    private final int mWidth;

    private SurfaceContainer() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mSurface = r0
            r0 = 0
            r1.mWidth = r0
            r1.mHeight = r0
            r1.mDpi = r0
            return
    }

    public SurfaceContainer(android.view.Surface r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.mSurface = r1
            r0.mWidth = r2
            r0.mHeight = r3
            r0.mDpi = r4
            return
    }

    public int getDpi() {
            r0 = this;
            int r0 = r0.mDpi
            return r0
    }

    public int getHeight() {
            r0 = this;
            int r0 = r0.mHeight
            return r0
    }

    public android.view.Surface getSurface() {
            r0 = this;
            android.view.Surface r0 = r0.mSurface
            return r0
    }

    public int getWidth() {
            r0 = this;
            int r0 = r0.mWidth
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            android.view.Surface r1 = r2.mSurface
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            int r1 = r2.mWidth
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            int r1 = r2.mHeight
            r0.append(r1)
            java.lang.String r1 = ", dpi: "
            r0.append(r1)
            int r2 = r2.mDpi
            java.lang.String r1 = "]"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
