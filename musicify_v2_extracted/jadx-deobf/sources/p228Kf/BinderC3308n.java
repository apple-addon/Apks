package p228Kf;

import android.app.Activity;
import java.util.Objects;
import p248Lf.AbstractBinderC3530a;
import p267Me.C3708d;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Kf.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC3308n extends AbstractBinderC3530a {

    /* JADX INFO: renamed from: f */
    public final C3708d f11116f;

    /* JADX INFO: renamed from: g */
    public final C7202l f11117g;

    /* JADX INFO: renamed from: h */
    public final Activity f11118h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C3310p f11119i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC3308n(C3310p c3310p, C7202l c7202l, Activity activity) {
        super("com.google.android.play.agesignals.protocol.IAgeSignalsAccessCallback");
        Objects.requireNonNull(c3310p);
        this.f11119i = c3310p;
        this.f11116f = new C3708d("OnAgeSignalsAccessCallback");
        this.f11117g = c7202l;
        this.f11118h = activity;
    }
}
