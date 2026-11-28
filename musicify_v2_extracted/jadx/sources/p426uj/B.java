package p426uj;

import Ei.InterfaceC1075h;
import java.util.List;
import p308oi.l;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f76994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f76995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p288nj.l f76996c;

    public B(List list, p288nj.l lVar, W w, Y y10, boolean z10) {
        this.f76994a = y10;
        this.f76995b = list;
        this.f76996c = lVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        g kotlinTypeRefiner = (g) obj;
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC1075h interfaceC1075hD = this.f76994a.d();
        if (interfaceC1075hD != null) {
            kotlinTypeRefiner.f(interfaceC1075hD);
        }
        return null;
    }
}
