package Q5;

import M5.C1645e;
import Qj.C1823b;
import U5.z;
import android.net.ConnectivityManager;
import com.apple.android.music.library3.Q0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements R5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f15670a;

    public e(ConnectivityManager connectivityManager) {
        this.f15670a = connectivityManager;
    }

    @Override // R5.f
    public final boolean a(z workSpec) {
        l.g(workSpec, "workSpec");
        return workSpec.f22178j.f12256b.f34100a != null;
    }

    @Override // R5.f
    public final C1823b b(C1645e constraints) {
        l.g(constraints, "constraints");
        return Q0.h(new d(constraints, this, null));
    }
}
