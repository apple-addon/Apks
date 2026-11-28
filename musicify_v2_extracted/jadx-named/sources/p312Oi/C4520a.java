package p312Oi;

import de.AbstractC18125f;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.Unit;
import p106Ei.InterfaceC1132b;
import p659gj.C18793l;
import p803oi.InterfaceC21233l;
import p838qj.InterfaceC22862r;

/* JADX INFO: renamed from: Oi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4520a extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC22862r f15347b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LinkedHashSet f15348c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f15349d;

    /* JADX INFO: renamed from: Oi.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC21233l<InterfaceC1132b, Unit> {
        public a() {
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC1132b interfaceC1132b) {
            InterfaceC1132b interfaceC1132b2 = interfaceC1132b;
            if (interfaceC1132b2 == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
            }
            C4520a.this.f15347b.mo4772a(interfaceC1132b2);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4520a(InterfaceC22862r interfaceC22862r, LinkedHashSet linkedHashSet, boolean z10) {
        super(17);
        this.f15347b = interfaceC22862r;
        this.f15348c = linkedHashSet;
        this.f15349d = z10;
    }

    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ void m6844h1(int i10) {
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

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: E0 */
    public final void mo3359E0(InterfaceC1132b interfaceC1132b) {
        if (interfaceC1132b == null) {
            m6844h1(0);
            throw null;
        }
        C18793l.m24967r(interfaceC1132b, new a());
        this.f15348c.add(interfaceC1132b);
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: G0 */
    public final void mo3360G0(InterfaceC1132b interfaceC1132b, InterfaceC1132b interfaceC1132b2) {
        if (interfaceC1132b2 != null) {
            return;
        }
        m6844h1(2);
        throw null;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: c1 */
    public final void mo6845c1(InterfaceC1132b interfaceC1132b, Collection<? extends InterfaceC1132b> collection) {
        if (interfaceC1132b == null) {
            m6844h1(3);
            throw null;
        }
        if (!this.f15349d || interfaceC1132b.getKind() == InterfaceC1132b.a.FAKE_OVERRIDE) {
            interfaceC1132b.mo1859C0(collection);
        }
    }
}
