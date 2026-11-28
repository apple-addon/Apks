package p609e;

import android.window.BackEvent;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;

/* JADX INFO: renamed from: e.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18191b {

    /* JADX INFO: renamed from: a */
    public final float f58500a;

    /* JADX INFO: renamed from: b */
    public final float f58501b;

    /* JADX INFO: renamed from: c */
    public final float f58502c;

    /* JADX INFO: renamed from: d */
    public final int f58503d;

    public C18191b(BackEvent backEvent) {
        C19981l.m26525g(backEvent, "backEvent");
        float fM24210c = C18190a.m24210c(backEvent);
        float fM24211d = C18190a.m24211d(backEvent);
        float fM24208a = C18190a.m24208a(backEvent);
        int iM24209b = C18190a.m24209b(backEvent);
        this.f58500a = fM24210c;
        this.f58501b = fM24211d;
        this.f58502c = fM24208a;
        this.f58503d = iM24209b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat{touchX=");
        sb2.append(this.f58500a);
        sb2.append(", touchY=");
        sb2.append(this.f58501b);
        sb2.append(", progress=");
        sb2.append(this.f58502c);
        sb2.append(", swipeEdge=");
        return C2533x.m4043d(sb2, this.f58503d, '}');
    }
}
