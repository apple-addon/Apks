package Oi;

import Ei.InterfaceC1069b;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.Unit;
import p082de.AbstractC4927f;
import p348qj.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f15158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f15159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f15160d;

    /* JADX INFO: renamed from: Oi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0159a implements p308oi.l<InterfaceC1069b, Unit> {
        public C0159a() {
        }

        @Override // p308oi.l
        public final Unit invoke(InterfaceC1069b interfaceC1069b) {
            InterfaceC1069b interfaceC1069b2 = interfaceC1069b;
            if (interfaceC1069b2 == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
            }
            a.this.f15158b.a(interfaceC1069b2);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r rVar, LinkedHashSet linkedHashSet, boolean z10) {
        super(17);
        this.f15158b = rVar;
        this.f15159c = linkedHashSet;
        this.f15160d = z10;
    }

    public static /* synthetic */ void h1(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "fromSuper";
        } else if (i10 == 2) {
            objArr[0] = "fromCurrent";
        } else if (i10 == 3) {
            objArr[0] = "member";
        } else if (i10 != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "conflict";
        } else if (i10 == 3 || i10 == 4) {
            objArr[2] = "setOverriddenDescriptors";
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
        p151gj.l.r(interfaceC1069b, new C0159a());
        this.f15159c.add(interfaceC1069b);
    }

    @Override // p082de.AbstractC4927f
    public final void G0(InterfaceC1069b interfaceC1069b, InterfaceC1069b interfaceC1069b2) {
        if (interfaceC1069b2 != null) {
            return;
        }
        h1(2);
        throw null;
    }

    @Override // p082de.AbstractC4927f
    public final void c1(InterfaceC1069b interfaceC1069b, Collection<? extends InterfaceC1069b> collection) {
        if (interfaceC1069b == null) {
            h1(3);
            throw null;
        }
        if (!this.f15160d || interfaceC1069b.getKind() == InterfaceC1069b.a.FAKE_OVERRIDE) {
            interfaceC1069b.C0(collection);
        }
    }
}
