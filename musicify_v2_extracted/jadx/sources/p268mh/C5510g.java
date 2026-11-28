package p268mh;

import C4.f;
import U0.c;
import Y0.e;
import android.view.WindowId;
import java.util.LinkedHashSet;
import p506z0.C0;
import p506z0.C7012z0;

/* JADX INFO: renamed from: mh.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5510g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WindowId f65557d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f65560g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f65554a = f.h(new c(9205357640488583168L));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f65555b = f.h(new U0.f(9205357640488583168L));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C7012z0 f65556c = new C7012z0(0.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f65558e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f65559f = f.h(null);

    /* JADX WARN: Multi-variable type inference failed */
    public final e a() {
        return (e) this.f65559f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b() {
        return ((c) this.f65554a.getValue()).f21743a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HazeArea(");
        sb2.append("positionOnScreen=" + c.h(b()) + ", ");
        sb2.append("size=" + U0.f.g(((U0.f) this.f65555b.getValue()).f21757a) + ", ");
        sb2.append("zIndex=" + this.f65556c.a() + ", ");
        sb2.append("contentLayer=" + a() + ", ");
        sb2.append("contentDrawing=" + this.f65560g);
        sb2.append(")");
        return sb2.toString();
    }
}
