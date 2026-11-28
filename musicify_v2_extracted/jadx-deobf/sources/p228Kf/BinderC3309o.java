package p228Kf;

import java.util.Objects;
import p248Lf.AbstractBinderC3532c;
import p267Me.C3708d;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Kf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC3309o extends AbstractBinderC3532c {

    /* JADX INFO: renamed from: f */
    public final C3708d f11120f;

    /* JADX INFO: renamed from: g */
    public final C7202l f11121g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C3310p f11122h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC3309o(C3310p c3310p, C7202l c7202l) {
        super("com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
        Objects.requireNonNull(c3310p);
        this.f11122h = c3310p;
        this.f11120f = new C3708d("OnCheckAgeSignalsCallback");
        this.f11121g = c7202l;
    }
}
