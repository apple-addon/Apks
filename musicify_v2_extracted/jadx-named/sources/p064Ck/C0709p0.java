package p064Ck;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;
import p418U.InterfaceC6526l;
import p418U.InterfaceC6537w;

/* JADX INFO: renamed from: Ck.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0709p0 implements InterfaceC0702m<InterfaceC6526l> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC6537w f2388a;

    public C0709p0(InterfaceC6537w interfaceC6537w) {
        this.f2388a = interfaceC6537w;
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: a */
    public final EnumC4150D0 mo1266a() {
        return this.f2388a.mo8794a();
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: b */
    public final boolean mo1267b() {
        return this.f2388a.mo8795b();
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: c */
    public final long mo1268c() {
        return this.f2388a.mo8796c();
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: d */
    public final int mo1269d() {
        return this.f2388a.mo8797d();
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: h */
    public final ArrayList mo1270h() {
        InterfaceC6537w interfaceC6537w = this.f2388a;
        List<InterfaceC6526l> listMo8799h = interfaceC6537w.mo8799h();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listMo8799h, 10));
        Iterator<T> it = listMo8799h.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0707o0((InterfaceC6526l) it.next(), interfaceC6537w.mo8794a()));
        }
        return arrayList;
    }

    @Override // p064Ck.InterfaceC0702m
    /* JADX INFO: renamed from: i */
    public final List<InterfaceC0700l<InterfaceC6526l>> mo1271i(C0678a padding) {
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
