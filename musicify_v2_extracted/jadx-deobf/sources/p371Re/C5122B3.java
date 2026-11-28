package p371Re;

import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC17181j0;

/* JADX INFO: renamed from: Re.B3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5122B3 extends AbstractC5297j0 {

    /* JADX INFO: renamed from: c */
    public HandlerC17181j0 f17409c;

    /* JADX INFO: renamed from: d */
    public boolean f17410d;

    /* JADX INFO: renamed from: e */
    public final C5162J3 f17411e;

    /* JADX INFO: renamed from: f */
    public final C5152H3 f17412f;

    /* JADX INFO: renamed from: g */
    public final C5127C3 f17413g;

    public C5122B3(C5198R0 c5198r0) {
        super(c5198r0);
        this.f17410d = true;
        this.f17411e = new C5162J3(this);
        this.f17412f = new C5152H3(this);
        this.f17413g = new C5127C3(this);
    }

    @Override // p371Re.AbstractC5297j0
    /* JADX INFO: renamed from: m */
    public final boolean mo7418m() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m7419p() {
        mo7517g();
        if (this.f17409c == null) {
            this.f17409c = new HandlerC17181j0(Looper.getMainLooper());
        }
    }
}
