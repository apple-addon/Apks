package Kf;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends Lf.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Me.d f10995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ve.l f10996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f10997h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Ve.l lVar) {
        super("com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
        Objects.requireNonNull(pVar);
        this.f10997h = pVar;
        this.f10995f = new Me.d("OnCheckAgeSignalsCallback");
        this.f10996g = lVar;
    }
}
