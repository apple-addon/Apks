package p293O;

import kotlin.jvm.internal.C19981l;
import p984z0.C25512C0;
import p984z0.C25641z0;

/* JADX INFO: renamed from: O.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4236o implements InterfaceC4197b {

    /* JADX INFO: renamed from: a */
    public Object f14320a;

    /* JADX INFO: renamed from: b */
    public Object f14321b;

    /* JADX INFO: renamed from: c */
    public float f14322c = Float.NaN;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4239p<Object> f14323d;

    public C4236o(C4239p<Object> c4239p) {
        this.f14323d = c4239p;
    }

    @Override // p293O.InterfaceC4197b
    /* JADX INFO: renamed from: a */
    public final void mo6370a(float f10, float f11) {
        C4239p<Object> c4239p = this.f14323d;
        float fMo31756a = c4239p.f14348j.mo31756a();
        C25641z0 c25641z0 = c4239p.f14348j;
        c25641z0.mo31896o(f10);
        c4239p.f14349k.mo31896o(f11);
        if (Float.isNaN(fMo31756a)) {
            return;
        }
        boolean z10 = f10 >= fMo31756a;
        InterfaceC4190Y<Object> interfaceC4190YM6414c = c4239p.m6414c();
        C25512C0 c25512c0 = c4239p.f14345g;
        if (c25641z0.mo31756a() == interfaceC4190YM6414c.mo6361c(c25512c0.getValue())) {
            Object objMo6359a = c4239p.m6414c().mo6359a(c25641z0.mo31756a() + (z10 ? 1.0f : -1.0f), z10);
            if (objMo6359a == null) {
                objMo6359a = c25512c0.getValue();
            }
            if (z10) {
                this.f14320a = c25512c0.getValue();
                this.f14321b = objMo6359a;
            } else {
                this.f14320a = objMo6359a;
                this.f14321b = c25512c0.getValue();
            }
        } else {
            Object objMo6359a2 = c4239p.m6414c().mo6359a(c25641z0.mo31756a(), false);
            if (objMo6359a2 == null) {
                objMo6359a2 = c25512c0.getValue();
            }
            Object objMo6359a3 = c4239p.m6414c().mo6359a(c25641z0.mo31756a(), true);
            if (objMo6359a3 == null) {
                objMo6359a3 = c25512c0.getValue();
            }
            this.f14320a = objMo6359a2;
            this.f14321b = objMo6359a3;
        }
        InterfaceC4190Y<Object> interfaceC4190YM6414c2 = c4239p.m6414c();
        Object obj = this.f14320a;
        C19981l.m26522d(obj);
        float fMo6361c = interfaceC4190YM6414c2.mo6361c(obj);
        InterfaceC4190Y<Object> interfaceC4190YM6414c3 = c4239p.m6414c();
        Object obj2 = this.f14321b;
        C19981l.m26522d(obj2);
        this.f14322c = Math.abs(fMo6361c - interfaceC4190YM6414c3.mo6361c(obj2));
        if (Math.abs(c25641z0.mo31756a() - c4239p.m6414c().mo6361c(c25512c0.getValue())) >= this.f14322c / 2.0f) {
            Object value = z10 ? this.f14321b : this.f14320a;
            if (value == null) {
                value = c25512c0.getValue();
            }
            if (c4239p.f14339a.invoke(value).booleanValue()) {
                c25512c0.setValue(value);
            }
        }
    }
}
