package Ji;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p348qj.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f9417b = new i();

    @Override // p348qj.r
    public final void a(InterfaceC1069b descriptor) {
        l.g(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }

    @Override // p348qj.r
    public final void b(InterfaceC1072e descriptor, ArrayList arrayList) {
        l.g(descriptor, "descriptor");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + arrayList);
    }
}
