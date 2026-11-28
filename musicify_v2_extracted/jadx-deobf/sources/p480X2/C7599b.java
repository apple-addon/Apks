package p480X2;

import bi.C10083v;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p806p.AbstractC21289b;

/* JADX INFO: renamed from: X2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7599b extends AbstractC21289b {

    /* JADX INFO: renamed from: d */
    public final int f25851d;

    public C7599b(AbstractC7613p abstractC7613p) {
        super(abstractC7613p);
        this.f25851d = abstractC7613p.f25874a;
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: c */
    public final void mo10096c(int i10, int i11, int i12) {
        ArrayList arrayListM10101p = m10101p();
        int i13 = i10 > i11 ? i11 : i11 - i12;
        if (i12 != 1) {
            List listSubList = arrayListM10101p.subList(i10, i12 + i10);
            ArrayList arrayListM14428O0 = C10083v.m14428O0(listSubList);
            listSubList.clear();
            arrayListM10101p.addAll(i13, arrayListM14428O0);
            return;
        }
        if (i10 == i11 + 1 || i10 == i11 - 1) {
            arrayListM10101p.set(i10, arrayListM10101p.set(i11, arrayListM10101p.get(i10)));
        } else {
            arrayListM10101p.add(i13, arrayListM10101p.remove(i10));
        }
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: d */
    public final void mo10097d(int i10, int i11) {
        ArrayList arrayListM10101p = m10101p();
        if (i11 == 1) {
            arrayListM10101p.remove(i10);
        } else {
            arrayListM10101p.subList(i10, i11 + i10).clear();
        }
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: e */
    public final void mo10098e(int i10, Object obj) {
        InterfaceC7608k interfaceC7608k = (InterfaceC7608k) obj;
        Object obj2 = this.f69155c;
        C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        int i11 = ((AbstractC7613p) obj2).f25874a;
        if (i11 > 0) {
            if (interfaceC7608k instanceof AbstractC7613p) {
                AbstractC7613p abstractC7613p = (AbstractC7613p) interfaceC7608k;
                abstractC7613p.f25874a = abstractC7613p.f25875b ? this.f25851d : i11 - 1;
            }
            m10101p().add(i10, interfaceC7608k);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Too many embedded views for the current surface. The maximum depth is: ");
        Object obj3 = this.f69153a;
        C19981l.m26523e(obj3, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        sb2.append(((AbstractC7613p) obj3).f25874a);
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: i */
    public final /* bridge */ /* synthetic */ void mo10099i(int i10, Object obj) {
    }

    @Override // p806p.AbstractC21289b
    /* JADX INFO: renamed from: o */
    public final void mo10100o() {
        Object obj = this.f69153a;
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        ((AbstractC7613p) obj).f25876c.clear();
    }

    /* JADX INFO: renamed from: p */
    public final ArrayList m10101p() {
        InterfaceC7608k interfaceC7608k = (InterfaceC7608k) this.f69155c;
        if (interfaceC7608k instanceof AbstractC7613p) {
            return ((AbstractC7613p) interfaceC7608k).f25876c;
        }
        throw new IllegalStateException("Current node cannot accept children");
    }
}
