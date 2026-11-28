package p358R1;

import android.view.View;
import p294O0.InterfaceC4280i;
import p786o1.C21008k;

/* JADX INFO: renamed from: R1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4931j {
    /* JADX INFO: renamed from: a */
    public static final View m7175a(InterfaceC4280i.c cVar) {
        C4940s c4940s = C21008k.m27770g(cVar.f14549a).f68138M;
        View interopView = c4940s != null ? c4940s.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }
}
