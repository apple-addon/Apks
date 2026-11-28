package p456Vi;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p127Fi.InterfaceC1436b;
import p291Ni.C4016c;
import p291Ni.EnumC4015b;
import p333Pi.InterfaceC4674g;
import p354Qi.C4819i;
import p375Ri.C5466i;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;
import p960xj.InterfaceC25195f;

/* JADX INFO: renamed from: Vi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7246a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final C7247a0 f24608a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7252d.a f24609b;

    public C7246a(C7247a0 c7247a0, AbstractC7252d.a aVar) {
        this.f24608a = c7247a0;
        this.f24609b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[LOOP:0: B:23:0x0063->B:36:?, LOOP_END, SYNTHETIC] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object extractNullability) {
        InterfaceC25195f interfaceC25195f;
        boolean z10;
        C4016c c4016cM9710e;
        InterfaceC1436b interfaceC1436bM6095c;
        boolean z11;
        ArrayList arrayListMo6093a;
        Iterator it;
        C19981l.m26525g(extractNullability, "$this$extractNullability");
        AbstractC7252d.a aVar = this.f24609b;
        C7247a0 c7247a0 = this.f24608a;
        InterfaceC1436b annotation = (InterfaceC1436b) extractNullability;
        if ((annotation instanceof InterfaceC4674g) && ((InterfaceC4674g) annotation).mo6846b()) {
            z10 = true;
        } else {
            boolean z12 = annotation instanceof C5466i;
            C4819i c4819i = c7247a0.f24612c;
            if (z12) {
                c4819i.f16106a.f16090t.getClass();
                if (!((C5466i) annotation).f18634h) {
                    if (c7247a0.f24613d != EnumC4015b.TYPE_PARAMETER_BOUNDS) {
                        interfaceC25195f = aVar.f24621a;
                        if (interfaceC25195f != null && AbstractC0422m.m760G((AbstractC23607z) interfaceC25195f)) {
                            c4016cM9710e = c7247a0.m9710e();
                            c4016cM9710e.getClass();
                            C19981l.m26525g(annotation, "annotation");
                            interfaceC1436bM6095c = c4016cM9710e.m6095c(annotation, C0428s.a.f1531t);
                            z11 = false;
                            if (interfaceC1436bM6095c != null) {
                                arrayListMo6093a = c4016cM9710e.mo6093a(interfaceC1436bM6095c, false);
                                if (!arrayListMo6093a.isEmpty()) {
                                    it = arrayListMo6093a.iterator();
                                    while (it.hasNext()) {
                                        if (C19981l.m26521c((String) it.next(), "TYPE")) {
                                            z11 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (z11) {
                                c4819i.f16106a.f16090t.getClass();
                            }
                        }
                        z10 = false;
                    }
                }
                z10 = true;
            } else {
                interfaceC25195f = aVar.f24621a;
                if (interfaceC25195f != null) {
                    c4016cM9710e = c7247a0.m9710e();
                    c4016cM9710e.getClass();
                    C19981l.m26525g(annotation, "annotation");
                    interfaceC1436bM6095c = c4016cM9710e.m6095c(annotation, C0428s.a.f1531t);
                    z11 = false;
                    if (interfaceC1436bM6095c != null) {
                        arrayListMo6093a = c4016cM9710e.mo6093a(interfaceC1436bM6095c, false);
                        if (!arrayListMo6093a.isEmpty()) {
                            it = arrayListMo6093a.iterator();
                            while (it.hasNext()) {
                                if (C19981l.m26521c((String) it.next(), "TYPE")) {
                                    z11 = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (z11) {
                        c4819i.f16106a.f16090t.getClass();
                        z10 = true;
                    }
                }
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
