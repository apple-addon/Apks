package p804oj;

import p019Aj.AbstractC0144C;
import p106Ei.InterfaceC1130a;
import p168Hi.AbstractC2028t;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: oj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21247c extends AbstractC0144C {

    /* JADX INFO: renamed from: c */
    public final AbstractC2028t f69105c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21247c(InterfaceC1130a interfaceC1130a, AbstractC23607z abstractC23607z, InterfaceC21250f interfaceC21250f) {
        super(abstractC23607z, interfaceC21250f);
        if (abstractC23607z == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.f69105c = (AbstractC2028t) interfaceC1130a;
    }

    public final String toString() {
        return getType() + ": Ext {" + this.f69105c + "}";
    }
}
