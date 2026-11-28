package Re;

import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC4623j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B3 extends AbstractC1932j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HandlerC4623j0 f17190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J3 f17192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H3 f17193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3 f17194g;

    public B3(R0 r10) {
        super(r10);
        this.f17191d = true;
        this.f17192e = new J3(this);
        this.f17193f = new H3(this);
        this.f17194g = new C3(this);
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
        return false;
    }

    public final void p() {
        g();
        if (this.f17190c == null) {
            this.f17190c = new HandlerC4623j0(Looper.getMainLooper());
        }
    }
}
