package p938wj;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.C23561W;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: wj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24721i extends AbstractC23547H {

    /* JADX INFO: renamed from: b */
    public final InterfaceC23563Y f84195b;

    /* JADX INFO: renamed from: c */
    public final C24719g f84196c;

    /* JADX INFO: renamed from: d */
    public final EnumC24723k f84197d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC23572d0> f84198e;

    /* JADX INFO: renamed from: f */
    public final boolean f84199f;

    /* JADX INFO: renamed from: g */
    public final String[] f84200g;

    /* JADX INFO: renamed from: h */
    public final String f84201h;

    public C24721i(InterfaceC23563Y constructor, C24719g memberScope, EnumC24723k kind, List arguments, boolean z10, String... formatParams) {
        C19981l.m26525g(constructor, "constructor");
        C19981l.m26525g(memberScope, "memberScope");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(arguments, "arguments");
        C19981l.m26525g(formatParams, "formatParams");
        this.f84195b = constructor;
        this.f84196c = memberScope;
        this.f84197d = kind;
        this.f84198e = arguments;
        this.f84199f = z10;
        this.f84200g = formatParams;
        String strM30712a = kind.m30712a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f84201h = String.format(strM30712a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public final boolean mo9719I0() {
        return this.f84199f;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC23607z mo29875R0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: M0 */
    public final AbstractC23594o0 mo29875R0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p903uj.AbstractC23547H, p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: N0 */
    public final AbstractC23594o0 mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return this;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8493L0(boolean z10) {
        String[] strArr = this.f84200g;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new C24721i(this.f84195b, this.f84196c, this.f84197d, this.f84198e, z10, strArr2);
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return this;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public final C23561W mo25156U() {
        C23561W.f78775b.getClass();
        return C23561W.f78776c;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo8499l() {
        return this.f84196c;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: n0 */
    public final InterfaceC23563Y mo25157n0() {
        return this.f84195b;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: y */
    public final List<InterfaceC23572d0> mo25158y() {
        return this.f84198e;
    }
}
