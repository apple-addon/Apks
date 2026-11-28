package mh;

import com.apple.android.music.library3.C12942O;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0103i;
import p419U0.C6546f;
import p438V0.AbstractC6983b0;
import p438V0.InterfaceC6963I;
import p478X0.InterfaceC7566c;
import p498Y0.C7880e;
import p786o1.C21004i;
import p808p1.C21471o0;

/* JADX INFO: renamed from: mh.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20665F implements InterfaceC20682a {

    /* JADX INFO: renamed from: a */
    public final C20692k f67137a;

    /* JADX INFO: renamed from: b */
    public AbstractC6983b0 f67138b;

    public C20665F(C20692k node) {
        C19981l.m26525g(node, "node");
        this.f67137a = node;
    }

    @Override // mh.InterfaceC20682a
    /* JADX INFO: renamed from: a */
    public final void mo27223a(InterfaceC7566c interfaceC7566c) {
        C12942O c12942o = new C12942O(this);
        C20692k c20692k = this.f67137a;
        float fM27255a = C20694m.m27255a(c20692k);
        boolean zM27263i = C20694m.m27263i(c20692k);
        InterfaceC6963I interfaceC6963I = (InterfaceC6963I) C21004i.m27763a(c20692k, C21471o0.f69650g);
        C7880e c7880eM27233a = C20685d.m27233a(interfaceC7566c, c20692k, fM27255a, c20692k.f67230a0, c20692k.f67231b0);
        if (c7880eM27233a != null) {
            c7880eM27233a.m10328i(zM27263i);
            C20685d.m27234b(interfaceC7566c, c20692k.f67231b0 ^ (-9223372034707292160L), C6546f.m8837f(interfaceC7566c.mo10050c(), fM27255a), zM27263i, new C0103i(c12942o, 5, c7880eM27233a));
            interfaceC6963I.mo8264a(c7880eM27233a);
        }
    }

    @Override // mh.InterfaceC20682a
    /* JADX INFO: renamed from: b */
    public final void mo27224b() {
    }
}
