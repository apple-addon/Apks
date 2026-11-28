package p375Ri;

import bi.C10083v;
import dj.C18164c;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6846g;
import p435Ui.InterfaceC6848i;
import p435Ui.InterfaceC6849j;
import p435Ui.InterfaceC6856q;
import p435Ui.InterfaceC6862w;
import p435Ui.InterfaceC6865z;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ri.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5458a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final C5459b f18605a;

    public C5458a(C5459b c5459b) {
        this.f18605a = c5459b;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10;
        boolean zIsEmpty;
        C18164c c18164cMo5245c;
        InterfaceC6856q m10 = (InterfaceC6856q) obj;
        C19981l.m26525g(m10, "m");
        boolean z11 = false;
        if (this.f18605a.f18607b.invoke(m10).booleanValue()) {
            if (m10.mo5223i().f11386a.isInterface()) {
                String strM24185e = m10.getName().m24185e();
                int iHashCode = strM24185e.hashCode();
                if (iHashCode != -1776922004) {
                    if (iHashCode != -1295482945) {
                        if (iHashCode == 147696667 && strM24185e.equals("hashCode")) {
                            zIsEmpty = ((ArrayList) m10.mo5226g()).isEmpty();
                        }
                    } else if (strM24185e.equals("equals")) {
                        InterfaceC6865z interfaceC6865z = (InterfaceC6865z) C10083v.m14415B0(m10.mo5226g());
                        InterfaceC6862w type = interfaceC6865z != null ? interfaceC6865z.getType() : null;
                        InterfaceC6849j interfaceC6849j = type instanceof InterfaceC6849j ? (InterfaceC6849j) type : null;
                        if (interfaceC6849j != null) {
                            InterfaceC6848i interfaceC6848iMo5259a = interfaceC6849j.mo5259a();
                            if ((interfaceC6848iMo5259a instanceof InterfaceC6846g) && (c18164cMo5245c = ((InterfaceC6846g) interfaceC6848iMo5259a).mo5245c()) != null && C19981l.m26521c(c18164cMo5245c.f58406a.f58409a, "java.lang.Object")) {
                                zIsEmpty = true;
                            }
                        }
                    }
                    zIsEmpty = false;
                } else if (strM24185e.equals("toString")) {
                    zIsEmpty = ((ArrayList) m10.mo5226g()).isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if (zIsEmpty) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }
}
