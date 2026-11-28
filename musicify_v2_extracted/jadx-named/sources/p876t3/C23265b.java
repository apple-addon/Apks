package p876t3;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import kotlin.jvm.internal.C19981l;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: t3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23265b {
    /* JADX INFO: renamed from: a */
    public static final AbstractC9159b0 m29556a(InterfaceC23815d interfaceC23815d, InterfaceC9169g0 interfaceC9169g0, AbstractC23015a extras, InterfaceC25604n interfaceC25604n) {
        C9165e0 c9165e0M12815a;
        if (interfaceC9169g0 instanceof InterfaceC9183q) {
            C9167f0 store = interfaceC9169g0.getViewModelStore();
            C9165e0.c factory = ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelProviderFactory();
            C19981l.m26525g(store, "store");
            C19981l.m26525g(factory, "factory");
            C19981l.m26525g(extras, "extras");
            c9165e0M12815a = new C9165e0(store, factory, extras);
        } else {
            c9165e0M12815a = C9165e0.b.m12815a(interfaceC9169g0, null, 6);
        }
        return c9165e0M12815a.m12813b(interfaceC23815d);
    }
}
