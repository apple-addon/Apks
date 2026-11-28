package je;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: je.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC19534x extends AbstractBinderC19531u {

    /* JADX INFO: renamed from: i */
    public static final WeakReference f62764i = new WeakReference(null);

    /* JADX INFO: renamed from: h */
    public WeakReference f62765h;

    public AbstractBinderC19534x(byte[] bArr) {
        super(bArr);
        this.f62765h = f62764i;
    }

    @Override // je.AbstractBinderC19531u
    /* JADX INFO: renamed from: A */
    public final byte[] mo25899A() {
        byte[] bArrMo25897M3;
        synchronized (this) {
            try {
                bArrMo25897M3 = (byte[]) this.f62765h.get();
                if (bArrMo25897M3 == null) {
                    bArrMo25897M3 = mo25897M3();
                    this.f62765h = new WeakReference(bArrMo25897M3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrMo25897M3;
    }

    /* JADX INFO: renamed from: M3 */
    public abstract byte[] mo25897M3();
}
