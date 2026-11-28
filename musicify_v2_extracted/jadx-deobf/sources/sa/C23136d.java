package sa;

import android.content.Context;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p205Jd.C2865c;
import p205Jd.InterfaceC2864b;
import p237L3.C3457p;
import p307Od.C4491v;
import p435Ui.InterfaceC6846g;
import p741l1.C20115a;
import p786o1.C20956E;
import p786o1.C20963H0;
import p786o1.C21014n;

/* JADX INFO: renamed from: sa.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23136d implements InterfaceC2864b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77235a;

    /* JADX INFO: renamed from: b */
    public Object f77236b;

    public C23136d(int i10) {
        this.f77235a = i10;
        switch (i10) {
            case 2:
                break;
            case 3:
                this.f77236b = new C20963H0(C21014n.f68460a);
                break;
            default:
                this.f77236b = new ArrayList();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29438a(C20956E c20956e) {
        if (!c20956e.mo27013b()) {
            C20115a.m26657b("DepthSortedSet.add called on an unattached node");
        }
        ((C20963H0) this.f77236b).add(c20956e);
    }

    /* JADX INFO: renamed from: b */
    public Pair m29439b() {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < ((ArrayList) this.f77236b).size()) {
            int i13 = i10 + 1;
            byte bByteValue = ((Number) ((ArrayList) this.f77236b).get(i10)).byteValue();
            i11 |= ((byte) (bByteValue & 127)) << i12;
            if (((byte) (bByteValue & (-128))) != -128) {
                return new Pair(Integer.valueOf(i11), Integer.valueOf(i13));
            }
            i12 += 7;
            if (i12 > 63) {
                throw new RuntimeException("Malformed Protobuf");
            }
            i10 = i13;
        }
        return new Pair(Integer.valueOf(i11), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public boolean m29440c(C20956E c20956e) {
        if (!c20956e.mo27013b()) {
            C20115a.m26657b("DepthSortedSet.remove called on an unattached node");
        }
        return ((C20963H0) this.f77236b).remove(c20956e);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1138e m29441d(InterfaceC6846g interfaceC6846g) {
        C3457p c3457p = (C3457p) this.f77236b;
        if (c3457p != null) {
            return c3457p.m5387a(interfaceC6846g);
        }
        C19981l.m26531m("resolver");
        throw null;
    }

    @Override // p535Zh.InterfaceC8343a
    public Object get() {
        return new C4491v(Integer.valueOf(C4491v.f15237d).intValue(), (Context) ((C2865c) this.f77236b).f9433a, "com.google.android.datatransport.events");
    }

    public String toString() {
        switch (this.f77235a) {
            case 3:
                return ((C20963H0) this.f77236b).toString();
            default:
                return super.toString();
        }
    }

    public C23136d(C2865c c2865c) {
        this.f77235a = 1;
        this.f77236b = c2865c;
    }
}
