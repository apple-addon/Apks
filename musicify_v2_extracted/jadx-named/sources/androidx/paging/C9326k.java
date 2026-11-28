package androidx.paging;

import ai.C8541r;
import bi.C10049A;
import bi.C10076o;
import bi.C10077p;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p402T4.C6343s;
import p402T4.C6345t;
import p537Zj.C8348c;
import p537Zj.C8349d;

/* JADX INFO: renamed from: androidx.paging.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9326k<T> {

    /* JADX INFO: renamed from: a */
    public final C9328l<T> f33276a = new C9328l<>();

    /* JADX INFO: renamed from: b */
    public final C8348c f33277b = C8349d.m10877a();

    /* JADX INFO: renamed from: c */
    public int f33278c = -1;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Serializable m13212a(AbstractC18775c abstractC18775c) {
        C6343s c6343s;
        C8348c c8348c;
        if (abstractC18775c instanceof C6343s) {
            c6343s = (C6343s) abstractC18775c;
            int i10 = c6343s.f21336e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6343s.f21336e = i10 - Integer.MIN_VALUE;
            } else {
                c6343s = new C6343s(this, abstractC18775c);
            }
        } else {
            c6343s = new C6343s(this, abstractC18775c);
        }
        Object obj = c6343s.f21334c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6343s.f21336e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c6343s.f21332a = this;
            c8348c = this.f33277b;
            c6343s.f21333b = c8348c;
            c6343s.f21336e = 1;
            if (c8348c.mo10873a(c6343s) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8348c c8348c2 = c6343s.f21333b;
            C9326k<T> c9326k = c6343s.f21332a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            this = c9326k;
        }
        try {
            List<AbstractC9281C<T>> listM13215b = this.f33276a.m13215b();
            int size = (this.f33278c - listM13215b.size()) + 1;
            List<AbstractC9281C<T>> list = listM13215b;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            int i12 = 0;
            for (T t9 : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                arrayList.add(new C10049A(i12 + size, (AbstractC9281C) t9));
                i12 = i13;
            }
            c8348c.mo10874b(null);
            return arrayList;
        } catch (Throwable th2) {
            c8348c.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m13213b(C10049A c10049a, AbstractC18775c abstractC18775c) {
        C6345t c6345t;
        C8348c c8348c;
        if (abstractC18775c instanceof C6345t) {
            c6345t = (C6345t) abstractC18775c;
            int i10 = c6345t.f21348f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6345t.f21348f = i10 - Integer.MIN_VALUE;
            } else {
                c6345t = new C6345t(this, abstractC18775c);
            }
        } else {
            c6345t = new C6345t(this, abstractC18775c);
        }
        Object obj = c6345t.f21346d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6345t.f21348f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c6345t.f21343a = this;
            c6345t.f21344b = c10049a;
            c8348c = this.f33277b;
            c6345t.f21345c = c8348c;
            c6345t.f21348f = 1;
            if (c8348c.mo10873a(c6345t) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8348c c8348c2 = c6345t.f21345c;
            c10049a = c6345t.f21344b;
            C9326k<T> c9326k = c6345t.f21343a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            this = c9326k;
        }
        try {
            this.f33278c = c10049a.f36769a;
            this.f33276a.m13214a((AbstractC9281C) c10049a.f36770b);
            Unit unit = Unit.f64582a;
            return Unit.f64582a;
        } finally {
            c8348c.mo10874b(null);
        }
    }
}
