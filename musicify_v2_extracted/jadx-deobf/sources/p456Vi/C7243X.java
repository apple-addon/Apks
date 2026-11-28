package p456Vi;

import dj.C18164c;
import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p084Di.C0880c;
import p106Ei.InterfaceC1144h;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23594o0;

/* JADX INFO: renamed from: Vi.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7243X implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C7243X f24600a = new C7243X();

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC1144h interfaceC1144hMo1235d = ((AbstractC23594o0) obj).mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d == null) {
            return Boolean.FALSE;
        }
        C18167f name = interfaceC1144hMo1235d.getName();
        C18164c c18164c = C0880c.f2908f;
        return Boolean.valueOf(C19981l.m26521c(name, c18164c.f58406a.m24177f()) && C19981l.m26521c(C19955d.m26449c(interfaceC1144hMo1235d), c18164c));
    }
}
