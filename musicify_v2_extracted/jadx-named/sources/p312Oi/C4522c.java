package p312Oi;

import bi.C10083v;
import bi.C10086y;
import dj.C18164c;
import dj.C18167f;
import java.util.Map;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p067D1.C0767v;
import p106Ei.InterfaceC1133b0;
import p333Pi.InterfaceC4674g;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6841b;
import p699ij.AbstractC19227g;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Oi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4522c implements InterfaceC4674g {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f15353f = {C19965G.f64588a.mo26499g(new C19993x(C4522c.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* JADX INFO: renamed from: a */
    public final C18164c f15354a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1133b0 f15355b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23366i f15356c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6841b f15357d;

    /* JADX INFO: renamed from: e */
    public final boolean f15358e;

    public C4522c(C4819i c10, InterfaceC6840a interfaceC6840a, C18164c fqName) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(fqName, "fqName");
        this.f15354a = fqName;
        C4813c c4813c = c10.f16106a;
        this.f15355b = interfaceC6840a != null ? c4813c.f16080j.m4774a(interfaceC6840a) : InterfaceC1133b0.f3439a;
        C23360c c23360c = c4813c.f16071a;
        C4521b c4521b = new C4521b(c10, this);
        c23360c.getClass();
        this.f15356c = new C23360c.h(c23360c, c4521b);
        this.f15357d = interfaceC6840a != null ? (InterfaceC6841b) C10083v.m14447c0(interfaceC6840a.getArguments()) : null;
        this.f15358e = false;
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: a */
    public Map<C18167f, AbstractC19227g<?>> mo2472a() {
        return C10086y.f36820a;
    }

    @Override // p333Pi.InterfaceC4674g
    /* JADX INFO: renamed from: b */
    public final boolean mo6846b() {
        return this.f15358e;
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: c */
    public final C18164c mo2473c() {
        return this.f15354a;
    }

    @Override // p127Fi.InterfaceC1436b
    public final AbstractC23607z getType() {
        return (AbstractC23547H) C0767v.m1395f(this.f15356c, f15353f[0]);
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo2474h() {
        return this.f15355b;
    }
}
