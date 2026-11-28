package p309oj;

import Aj.C;
import Ei.InterfaceC1068a;
import Hi.AbstractC1220t;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC1220t f67427c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(InterfaceC1068a interfaceC1068a, AbstractC6333z abstractC6333z, f fVar) {
        super(abstractC6333z, fVar);
        if (abstractC6333z == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.f67427c = (AbstractC1220t) interfaceC1068a;
    }

    public final String toString() {
        return getType() + ": Ext {" + this.f67427c + "}";
    }
}
