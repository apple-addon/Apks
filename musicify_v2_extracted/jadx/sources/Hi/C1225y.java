package Hi;

import Ei.InterfaceC1069b;
import java.util.LinkedHashSet;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: Hi.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1225y extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f6540b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1225y(LinkedHashSet linkedHashSet) {
        super(17);
        this.f6540b = linkedHashSet;
    }

    public static /* synthetic */ void h1(int i10) {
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

    @Override // p082de.AbstractC4927f
    public final void E0(InterfaceC1069b interfaceC1069b) {
        if (interfaceC1069b == null) {
            h1(0);
            throw null;
        }
        p151gj.l.r(interfaceC1069b, null);
        this.f6540b.add(interfaceC1069b);
    }

    @Override // p082de.AbstractC4927f
    public final void G0(InterfaceC1069b interfaceC1069b, InterfaceC1069b interfaceC1069b2) {
        if (interfaceC1069b2 != null) {
            return;
        }
        h1(2);
        throw null;
    }
}
