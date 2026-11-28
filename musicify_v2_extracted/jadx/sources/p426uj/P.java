package p426uj;

import Ei.InterfaceC1075h;
import Ei.g0;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77014c;

    public P(ArrayList arrayList) {
        this.f77014c = arrayList;
    }

    @Override // p426uj.a0
    public final d0 g(Y key) {
        l.g(key, "key");
        if (!this.f77014c.contains(key)) {
            return null;
        }
        InterfaceC1075h interfaceC1075hD = key.d();
        l.e(interfaceC1075hD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        return m0.j((g0) interfaceC1075hD);
    }
}
