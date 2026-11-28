package kotlin.jvm.internal;

import vi.InterfaceC23815d;
import vi.InterfaceC23817f;

/* JADX INFO: renamed from: kotlin.jvm.internal.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19993x extends AbstractC19992w {
    public C19993x(InterfaceC23817f interfaceC23817f, String str, String str2) {
        super(AbstractC19972c.NO_RECEIVER, ((InterfaceC19973d) interfaceC23817f).mo26511g(), str, str2, !(interfaceC23817f instanceof InterfaceC23815d) ? 1 : 0);
    }

    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    public C19993x(Class cls, String str, String str2, int i10) {
        super(AbstractC19972c.NO_RECEIVER, cls, str, str2, i10);
    }

    public C19993x(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
