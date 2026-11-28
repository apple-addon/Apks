package p341Q5;

import android.net.ConnectivityManager;
import com.apple.android.music.library3.C12947Q0;
import kotlin.jvm.internal.C19981l;
import p258M5.C3626e;
import p355Qj.C4854b;
import p362R5.InterfaceC5026f;
import p424U5.C6665z;

/* JADX INFO: renamed from: Q5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4732e implements InterfaceC5026f {

    /* JADX INFO: renamed from: a */
    public final ConnectivityManager f15866a;

    public C4732e(ConnectivityManager connectivityManager) {
        this.f15866a = connectivityManager;
    }

    @Override // p362R5.InterfaceC5026f
    /* JADX INFO: renamed from: a */
    public final boolean mo7024a(C6665z workSpec) {
        C19981l.m26525g(workSpec, "workSpec");
        return workSpec.f22461j.f12408b.f34621a != null;
    }

    @Override // p362R5.InterfaceC5026f
    /* JADX INFO: renamed from: b */
    public final C4854b mo7025b(C3626e constraints) {
        C19981l.m26525g(constraints, "constraints");
        return C12947Q0.m16678h(new C4731d(constraints, this, null));
    }
}
