package p064Ck;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;
import p437V.InterfaceC6904E;
import p437V.InterfaceC6942n;

/* JADX INFO: renamed from: Ck.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0679a0 implements InterfaceC0702m<InterfaceC6942n> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC6904E f2296a;

    public C0679a0(InterfaceC6904E interfaceC6904E) {
        this.f2296a = interfaceC6904E;
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: a */
    public final EnumC4150D0 mo1266a() {
        return this.f2296a.mo9280a();
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: b */
    public final boolean mo1267b() {
        return this.f2296a.mo9281b();
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: c */
    public final long mo1268c() {
        return this.f2296a.mo9282c();
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: d */
    public final int mo1269d() {
        return this.f2296a.mo9283d();
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: h */
    public final ArrayList mo1270h() {
        List<InterfaceC6942n> listMo9285h = this.f2296a.mo9285h();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listMo9285h, 10));
        Iterator<T> it = listMo9285h.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0677Z((InterfaceC6942n) it.next()));
        }
        return arrayList;
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: i */
    public final List<InterfaceC0700l<InterfaceC6942n>> mo1271i(C0678a padding) {
        C19981l.m26525g(padding, "padding");
        return InterfaceC0702m.a.m1285a(this, C0680b.a.m1275a(mo1266a(), padding, mo1267b()));
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: j */
    public final C0715s0 mo1272j(C0680b c0680b) {
        return InterfaceC0702m.a.m1287c(this, c0680b);
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: k */
    public final int mo1273k() {
        return InterfaceC0702m.a.m1286b(this);
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: l */
    public final C0715s0 mo1274l(C0678a padding) {
        C19981l.m26525g(padding, "padding");
        return mo1272j(C0680b.a.m1275a(mo1266a(), padding, mo1267b()));
    }
}
