package Kf;

import android.app.Activity;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends Lf.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Me.d f10991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ve.l f10992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Activity f10993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f10994i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Ve.l lVar, Activity activity) {
        super("com.google.android.play.agesignals.protocol.IAgeSignalsAccessCallback");
        Objects.requireNonNull(pVar);
        this.f10994i = pVar;
        this.f10991f = new Me.d("OnAgeSignalsAccessCallback");
        this.f10992g = lVar;
        this.f10993h = activity;
    }
}
