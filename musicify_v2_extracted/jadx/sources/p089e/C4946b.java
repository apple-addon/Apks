package p089e;

import J3.C1366x;
import android.window.BackEvent;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: e.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4946b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f56988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f56989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f56990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f56991d;

    public C4946b(BackEvent backEvent) {
        l.g(backEvent, "backEvent");
        float fC = C4945a.c(backEvent);
        float fD = C4945a.d(backEvent);
        float fA = C4945a.a(backEvent);
        int iB = C4945a.b(backEvent);
        this.f56988a = fC;
        this.f56989b = fD;
        this.f56990c = fA;
        this.f56991d = iB;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat{touchX=");
        sb2.append(this.f56988a);
        sb2.append(", touchY=");
        sb2.append(this.f56989b);
        sb2.append(", progress=");
        sb2.append(this.f56990c);
        sb2.append(", swipeEdge=");
        return C1366x.d(sb2, this.f56991d, '}');
    }
}
