package p312Oi;

import dj.C18167f;
import java.util.Map;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p040Bi.C0428s;
import p067D1.C0767v;
import p354Qi.C4819i;
import p435Ui.InterfaceC6840a;
import p699ij.AbstractC19227g;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Oi.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4532m extends C4522c {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f15375h = {C19965G.f64588a.mo26499g(new C19993x(C4532m.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g */
    public final InterfaceC23366i f15376g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4532m(InterfaceC6840a annotation, C4819i c10) {
        super(c10, annotation, C0428s.a.f1531t);
        C19981l.m26525g(annotation, "annotation");
        C19981l.m26525g(c10, "c");
        C23360c c23360c = c10.f16106a.f16071a;
        C4531l c4531l = new C4531l(this, 0);
        c23360c.getClass();
        this.f15376g = new C23360c.h(c23360c, c4531l);
    }

    @Override // p312Oi.C4522c, p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: a */
    public final Map<C18167f, AbstractC19227g<Object>> mo2472a() {
        return (Map) C0767v.m1395f(this.f15376g, f15375h[0]);
    }
}
