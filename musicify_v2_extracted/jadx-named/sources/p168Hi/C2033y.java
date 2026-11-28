package p168Hi;

import de.AbstractC18125f;
import java.util.LinkedHashSet;
import p106Ei.InterfaceC1132b;
import p659gj.C18793l;

/* JADX INFO: renamed from: Hi.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2033y extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LinkedHashSet f6604b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2033y(LinkedHashSet linkedHashSet) {
        super(17);
        this.f6604b = linkedHashSet;
    }

    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ void m3358h1(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "fromSuper";
        } else if (i10 != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: E0 */
    public final void mo3359E0(InterfaceC1132b interfaceC1132b) {
        if (interfaceC1132b == null) {
            m3358h1(0);
            throw null;
        }
        C18793l.m24967r(interfaceC1132b, null);
        this.f6604b.add(interfaceC1132b);
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: G0 */
    public final void mo3360G0(InterfaceC1132b interfaceC1132b, InterfaceC1132b interfaceC1132b2) {
        if (interfaceC1132b2 != null) {
            return;
        }
        m3358h1(2);
        throw null;
    }
}
