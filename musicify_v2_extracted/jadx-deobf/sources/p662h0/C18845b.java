package p662h0;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import p064Ck.C0674W;
import p294O0.InterfaceC4280i;
import p591d0.C18029a;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: h0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lh0/b;", "Lo1/Y;", "Lh0/c;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C18845b extends AbstractC20986Y<C18846c> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21237p<C18029a, Context, Unit> f60536a;

    /* JADX WARN: Multi-variable type inference failed */
    public C18845b(InterfaceC21237p<? super C18029a, ? super Context, Unit> interfaceC21237p) {
        this.f60536a = interfaceC21237p;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C18846c c18846c = new C18846c();
        c18846c.f60537Q = this.f60536a;
        C0674W c0674w = new C0674W(c18846c, 5);
        C18844a c18844a = new C18844a();
        c18844a.f60535L = c0674w;
        c18846c.m27774r2(c18844a);
        return c18846c;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C18846c) cVar).f60537Q = this.f60536a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18845b) {
            return this.f60536a == ((C18845b) obj).f60536a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f60536a.hashCode();
    }
}
