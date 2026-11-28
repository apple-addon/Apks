package sj;

import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1133b0;
import p168Hi.C2034z;
import p515Yi.C8001f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: sj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23220k implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final C23219j.c f77486a;

    /* JADX INFO: renamed from: b */
    public final C23219j f77487b;

    public C23220k(C23219j.c cVar, C23219j c23219j) {
        this.f77486a = cVar;
        this.f77487b = c23219j;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C18167f name = (C18167f) obj;
        C19981l.m26525g(name, "name");
        C23219j.c cVar = this.f77486a;
        C8001f c8001f = (C8001f) cVar.f77482a.get(name);
        if (c8001f == null) {
            return null;
        }
        C23219j c23219j = this.f77487b;
        return C2034z.m3361U(c23219j.f77474x.f76176a.f76155a, c23219j, name, cVar.f77484c, new C23210a(c23219j.f77474x.f76176a.f76155a, new C23221l(c23219j, c8001f)), InterfaceC1133b0.f3439a);
    }
}
