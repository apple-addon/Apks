package p609e;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.internal.C19981l;
import p150H.C1803f0;
import p498Y0.C7877b;

/* JADX INFO: renamed from: e.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18215z implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1803f0 f58572a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7877b f58573b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18210u f58574c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C18211v f58575d;

    public C18215z(C1803f0 c1803f0, C7877b c7877b, C18210u c18210u, C18211v c18211v) {
        this.f58572a = c1803f0;
        this.f58573b = c7877b;
        this.f58574c = c18210u;
        this.f58575d = c18211v;
    }

    public final void onBackCancelled() {
        this.f58575d.invoke();
    }

    public final void onBackInvoked() {
        this.f58574c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
        this.f58573b.invoke(new C18191b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
        this.f58572a.invoke(new C18191b(backEvent));
    }
}
