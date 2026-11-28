package p312Oi;

import dj.C18167f;
import java.util.Map;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p040Bi.C0428s;
import p067D1.C0767v;
import p168Hi.C1983G;
import p354Qi.C4819i;
import p435Ui.InterfaceC6840a;
import p699ij.AbstractC19227g;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Oi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4530k extends C4522c {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f15371h = {C19965G.f64588a.mo26499g(new C19993x(C4530k.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g */
    public final InterfaceC23366i f15372g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4530k(InterfaceC6840a annotation, C4819i c10) {
        super(c10, annotation, C0428s.a.f1534w);
        C19981l.m26525g(annotation, "annotation");
        C19981l.m26525g(c10, "c");
        C23360c c23360c = c10.f16106a.f16071a;
        C1983G c1983g = new C1983G(this, 1);
        c23360c.getClass();
        this.f15372g = new C23360c.h(c23360c, c1983g);
    }

    @Override // p312Oi.C4522c, p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: a */
    public final Map<C18167f, AbstractC19227g<?>> mo2472a() {
        return (Map) C0767v.m1395f(this.f15372g, f15371h[0]);
    }
}
