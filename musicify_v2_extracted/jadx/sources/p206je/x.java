package p206je;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x extends u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final WeakReference f61175i = new WeakReference(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f61176h;

    public x(byte[] bArr) {
        super(bArr);
        this.f61176h = f61175i;
    }

    @Override // p206je.u
    public final byte[] A() {
        byte[] bArrM3;
        synchronized (this) {
            try {
                bArrM3 = (byte[]) this.f61176h.get();
                if (bArrM3 == null) {
                    bArrM3 = M3();
                    this.f61176h = new WeakReference(bArrM3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrM3;
    }

    public abstract byte[] M3();
}
