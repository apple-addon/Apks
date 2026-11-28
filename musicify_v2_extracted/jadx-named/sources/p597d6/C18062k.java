package p597d6;

import ai.C8541r;
import android.content.Context;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import p483X5.InterfaceC7664c;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p688i6.C19104i;
import p708j6.C19321g;

/* JADX INFO: renamed from: d6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18062k implements InterfaceC18060i.a {

    /* JADX INFO: renamed from: a */
    public final C19102g f58160a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f58161b;

    /* JADX INFO: renamed from: c */
    public final int f58162c;

    /* JADX INFO: renamed from: d */
    public final C19102g f58163d;

    /* JADX INFO: renamed from: e */
    public final C19321g f58164e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC7664c f58165f;

    /* JADX INFO: renamed from: g */
    public final boolean f58166g;

    public C18062k(C19102g c19102g, ArrayList arrayList, int i10, C19102g c19102g2, C19321g c19321g, InterfaceC7664c interfaceC7664c, boolean z10) {
        this.f58160a = c19102g;
        this.f58161b = arrayList;
        this.f58162c = i10;
        this.f58163d = c19102g2;
        this.f58164e = c19321g;
        this.f58165f = interfaceC7664c;
        this.f58166g = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m24069a(C19102g c19102g, InterfaceC18060i interfaceC18060i) {
        Context context = c19102g.f61153a;
        C19102g c19102g2 = this.f58160a;
        if (context != c19102g2.f61153a) {
            throw new IllegalStateException(("Interceptor '" + interfaceC18060i + "' cannot modify the request's context.").toString());
        }
        if (c19102g.f61154b == C19104i.f61202a) {
            throw new IllegalStateException(("Interceptor '" + interfaceC18060i + "' cannot set the request's data to null.").toString());
        }
        if (c19102g.f61155c != c19102g2.f61155c) {
            throw new IllegalStateException(("Interceptor '" + interfaceC18060i + "' cannot modify the request's target.").toString());
        }
        if (c19102g.f61174v != c19102g2.f61174v) {
            throw new IllegalStateException(("Interceptor '" + interfaceC18060i + "' cannot modify the request's lifecycle.").toString());
        }
        if (c19102g.f61175w == c19102g2.f61175w) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interfaceC18060i + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m24070b(C19102g c19102g, AbstractC18775c abstractC18775c) {
        C18061j c18061j;
        InterfaceC18060i interfaceC18060i;
        if (abstractC18775c instanceof C18061j) {
            c18061j = (C18061j) abstractC18775c;
            int i10 = c18061j.f58159e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18061j.f58159e = i10 - Integer.MIN_VALUE;
            } else {
                c18061j = new C18061j(this, abstractC18775c);
            }
        } else {
            c18061j = new C18061j(this, abstractC18775c);
        }
        Object objMo16013a = c18061j.f58157c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c18061j.f58159e;
        if (i11 == 0) {
            C8541r.m11034b(objMo16013a);
            ArrayList arrayList = this.f58161b;
            int i12 = this.f58162c;
            if (i12 > 0) {
                m24069a(c19102g, (InterfaceC18060i) arrayList.get(i12 - 1));
            }
            interfaceC18060i = (InterfaceC18060i) arrayList.get(i12);
            C18062k c18062k = new C18062k(this.f58160a, arrayList, i12 + 1, c19102g, this.f58164e, this.f58165f, this.f58166g);
            c18061j.f58155a = this;
            c18061j.f58156b = interfaceC18060i;
            c18061j.f58159e = 1;
            objMo16013a = interfaceC18060i.mo16013a(c18062k, c18061j);
            if (objMo16013a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC18060i interfaceC18060i2 = c18061j.f58156b;
            C18062k c18062k2 = c18061j.f58155a;
            C8541r.m11034b(objMo16013a);
            interfaceC18060i = interfaceC18060i2;
            this = c18062k2;
        }
        AbstractC19103h abstractC19103h = (AbstractC19103h) objMo16013a;
        this.m24069a(abstractC19103h.mo25308b(), interfaceC18060i);
        return abstractC19103h;
    }

    @Override // p597d6.InterfaceC18060i.a
    public final C19102g getRequest() {
        return this.f58163d;
    }
}
