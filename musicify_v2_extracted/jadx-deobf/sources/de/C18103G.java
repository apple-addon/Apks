package de;

import java.util.Objects;
import java.util.TimerTask;

/* JADX INFO: renamed from: de.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18103G extends TimerTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18104H f58258a;

    public C18103G(C18104H c18104h) {
        Objects.requireNonNull(c18104h);
        this.f58258a = c18104h;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        C18104H c18104h = this.f58258a;
        C18127h c18127h = c18104h.f58263e;
        c18127h.m24125C(c18104h.f58259a);
        c18127h.f58341b.postDelayed(this, c18104h.f58260b);
    }
}
