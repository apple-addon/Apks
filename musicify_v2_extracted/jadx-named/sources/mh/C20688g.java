package mh;

import android.view.WindowId;
import java.util.LinkedHashSet;
import p048C4.C0558f;
import p419U0.C6543c;
import p419U0.C6546f;
import p498Y0.C7880e;
import p984z0.C25512C0;
import p984z0.C25641z0;

/* JADX INFO: renamed from: mh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20688g {

    /* JADX INFO: renamed from: d */
    public WindowId f67213d;

    /* JADX INFO: renamed from: g */
    public boolean f67216g;

    /* JADX INFO: renamed from: a */
    public final C25512C0 f67210a = C0558f.m1093h(new C6543c(9205357640488583168L));

    /* JADX INFO: renamed from: b */
    public final C25512C0 f67211b = C0558f.m1093h(new C6546f(9205357640488583168L));

    /* JADX INFO: renamed from: c */
    public final C25641z0 f67212c = new C25641z0(0.0f);

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f67214e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public final C25512C0 f67215f = C0558f.m1093h(null);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final C7880e m27237a() {
        return (C7880e) this.f67215f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final long m27238b() {
        return ((C6543c) this.f67210a.getValue()).f22019a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HazeArea(");
        sb2.append("positionOnScreen=" + C6543c.m8818h(m27238b()) + ", ");
        sb2.append("size=" + C6546f.m8838g(((C6546f) this.f67211b.getValue()).f22033a) + ", ");
        sb2.append("zIndex=" + this.f67212c.mo31756a() + ", ");
        sb2.append("contentLayer=" + m27237a() + ", ");
        sb2.append("contentDrawing=" + this.f67216g);
        sb2.append(")");
        return sb2.toString();
    }
}
