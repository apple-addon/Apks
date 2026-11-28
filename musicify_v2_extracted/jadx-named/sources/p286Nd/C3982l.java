package p286Nd;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import p101Ed.C1061c;
import p163Hd.AbstractC1955r;
import p163Hd.C1947j;
import p163Hd.C1949l;
import p163Hd.C1952o;
import p184Id.AbstractC2375g;
import p184Id.C2369a;
import p184Id.C2370b;
import p184Id.InterfaceC2373e;
import p184Id.InterfaceC2381m;
import p196J4.C2560E0;
import p196J4.C2574H;
import p196J4.C2575H0;
import p196J4.C2742m1;
import p226Kd.C3286a;
import p246Ld.C3502a;
import p249Lg.C3540h;
import p307Od.AbstractC4475f;
import p307Od.InterfaceC4472c;
import p307Od.InterfaceC4473d;
import p328Pd.InterfaceC4612b;
import p349Qd.InterfaceC4786a;

/* JADX INFO: renamed from: Nd.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3982l {

    /* JADX INFO: renamed from: a */
    public final Context f13578a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2373e f13579b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4473d f13580c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC3987q f13581d;

    /* JADX INFO: renamed from: e */
    public final Executor f13582e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC4612b f13583f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC4786a f13584g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC4786a f13585h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC4472c f13586i;

    @Inject
    public C3982l(Context context, InterfaceC2373e interfaceC2373e, InterfaceC4473d interfaceC4473d, InterfaceC3987q interfaceC3987q, Executor executor, InterfaceC4612b interfaceC4612b, InterfaceC4786a interfaceC4786a, InterfaceC4786a interfaceC4786a2, InterfaceC4472c interfaceC4472c) {
        this.f13578a = context;
        this.f13579b = interfaceC2373e;
        this.f13580c = interfaceC4473d;
        this.f13581d = interfaceC3987q;
        this.f13582e = executor;
        this.f13583f = interfaceC4612b;
        this.f13584g = interfaceC4786a;
        this.f13585h = interfaceC4786a2;
        this.f13586i = interfaceC4472c;
    }

    /* JADX INFO: renamed from: a */
    public final void m6068a(final C1949l c1949l, int i10) {
        C2370b c2370bMo2436b;
        InterfaceC2381m interfaceC2381mMo3744v = this.f13579b.mo3744v(c1949l.f6327a);
        new C2370b(AbstractC2375g.a.f7683OK, 0L);
        final long j10 = 0;
        while (true) {
            InterfaceC4612b.a aVar = new InterfaceC4612b.a() { // from class: Nd.h
                @Override // p328Pd.InterfaceC4612b.a
                /* JADX INFO: renamed from: d */
                public final Object mo4207d() {
                    return Boolean.valueOf(this.f13567a.f13580c.mo6811U(c1949l));
                }
            };
            InterfaceC4612b interfaceC4612b = this.f13583f;
            if (!((Boolean) interfaceC4612b.mo6819b(aVar)).booleanValue()) {
                final C3982l c3982l = this;
                final C1949l c1949l2 = c1949l;
                interfaceC4612b.mo6819b(new InterfaceC4612b.a() { // from class: Nd.k
                    @Override // p328Pd.InterfaceC4612b.a
                    /* JADX INFO: renamed from: d */
                    public final Object mo4207d() {
                        C3982l c3982l2 = this.f13575a;
                        c3982l2.f13580c.mo6809H(c3982l2.f13584g.mo501b() + j10, c1949l2);
                        return null;
                    }
                });
                return;
            }
            final Iterable iterable = (Iterable) interfaceC4612b.mo6819b(new C2560E0(this, c1949l));
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (interfaceC2381mMo3744v == null) {
                C3502a.m5440a("Uploader", "Unknown backend for %s, deleting event batch for it...", c1949l);
                c2370bMo2436b = new C2370b(AbstractC2375g.a.FATAL_ERROR, -1L);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC4475f) it.next()).mo6801a());
                }
                if (c1949l.mo3255c() != null) {
                    InterfaceC4472c interfaceC4472c = this.f13586i;
                    Objects.requireNonNull(interfaceC4472c);
                    C3286a c3286a = (C3286a) interfaceC4612b.mo6819b(new C2742m1(interfaceC4472c, 1));
                    C1947j.a aVar2 = new C1947j.a();
                    aVar2.f6317f = new HashMap();
                    aVar2.f6315d = Long.valueOf(this.f13584g.mo501b());
                    aVar2.f6316e = Long.valueOf(this.f13585h.mo501b());
                    aVar2.f6312a = "GDT_CLIENT_METRICS";
                    C1061c c1061c = new C1061c("proto");
                    c3286a.getClass();
                    C3540h c3540h = AbstractC1955r.f6343a;
                    c3540h.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        c3540h.m5471a(c3286a, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    aVar2.f6314c = new C1952o(c1061c, byteArrayOutputStream.toByteArray());
                    arrayList.add(interfaceC2381mMo3744v.mo2435a(aVar2.m3248b()));
                }
                c2370bMo2436b = interfaceC2381mMo3744v.mo2436b(new C2369a(arrayList, c1949l.f6328b));
            }
            AbstractC2375g.a aVar3 = AbstractC2375g.a.TRANSIENT_ERROR;
            AbstractC2375g.a aVar4 = c2370bMo2436b.f7677a;
            if (aVar4 == aVar3) {
                final C3982l c3982l2 = this;
                final C1949l c1949l3 = c1949l;
                interfaceC4612b.mo6819b(new InterfaceC4612b.a() { // from class: Nd.i
                    @Override // p328Pd.InterfaceC4612b.a
                    /* JADX INFO: renamed from: d */
                    public final Object mo4207d() {
                        C3982l c3982l3 = this.f13569a;
                        InterfaceC4473d interfaceC4473d = c3982l3.f13580c;
                        interfaceC4473d.mo6813Y(iterable);
                        interfaceC4473d.mo6809H(c3982l3.f13584g.mo501b() + j10, c1949l3);
                        return null;
                    }
                });
                c3982l2.f13581d.mo6065a(c1949l3, i10 + 1, true);
                return;
            }
            C3982l c3982l3 = this;
            C1949l c1949l4 = c1949l;
            interfaceC4612b.mo6819b(new C3980j(c3982l3, iterable));
            if (aVar4 == AbstractC2375g.a.f7683OK) {
                long jMax = Math.max(j10, c2370bMo2436b.f7678b);
                if (c1949l4.mo3255c() != null) {
                    interfaceC4612b.mo6819b(new C2575H0(c3982l3));
                }
                j10 = jMax;
            } else if (aVar4 == AbstractC2375g.a.INVALID_PAYLOAD) {
                HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strMo3246k = ((AbstractC4475f) it2.next()).mo6801a().mo3246k();
                    if (map.containsKey(strMo3246k)) {
                        map.put(strMo3246k, Integer.valueOf(((Integer) map.get(strMo3246k)).intValue() + 1));
                    } else {
                        map.put(strMo3246k, 1);
                    }
                }
                interfaceC4612b.mo6819b(new C2574H(c3982l3, map));
            }
            this = c3982l3;
            c1949l = c1949l4;
        }
    }
}
