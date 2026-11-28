package p002A1;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p869s7.C23116x;
import p906v1.C23626d;
import p906v1.C23629g;

/* JADX INFO: renamed from: A1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0032m {

    /* JADX INFO: renamed from: a */
    public int f102a;

    /* JADX INFO: renamed from: b */
    public float f103b;

    /* JADX INFO: renamed from: c */
    public final Object f104c;

    public C0032m(int i10, C23626d c23626d) {
        this.f102a = i10;
        this.f104c = c23626d;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX INFO: renamed from: a */
    public float m109a(boolean z10, boolean z11, boolean z12, int i10) {
        boolean z13;
        int i11 = 1;
        C0017D c0017d = (C0017D) this.f104c;
        if (z10) {
            int iM29406d = C23116x.m29406d(c0017d.f84f, i10, z10);
            int lineStart = c0017d.f84f.getLineStart(iM29406d);
            int iM63f = c0017d.m63f(iM29406d);
            if (i10 == lineStart || i10 == iM63f) {
                z13 = true;
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
        }
        int i12 = i10 * 4;
        if (!z12) {
            i11 = z13 ? 2 : 3;
        } else if (z13) {
            i11 = 0;
        }
        int i13 = i12 + i11;
        if (this.f102a == i13) {
            return this.f103b;
        }
        float fM65h = z12 ? c0017d.m65h(i10, z10) : c0017d.m66i(i10, z10);
        if (z11) {
            this.f102a = i13;
            this.f103b = fM65h;
        }
        return fM65h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public Object m110b(float f10, AbstractC18775c abstractC18775c) {
        C23629g c23629g;
        if (abstractC18775c instanceof C23629g) {
            c23629g = (C23629g) abstractC18775c;
            int i10 = c23629g.f78933c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23629g.f78933c = i10 - Integer.MIN_VALUE;
            } else {
                c23629g = new C23629g(this, abstractC18775c);
            }
        } else {
            c23629g = new C23629g(this, abstractC18775c);
        }
        Object objInvoke = c23629g.f78931a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23629g.f78933c;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            Float f11 = new Float(f10);
            c23629g.f78933c = 1;
            objInvoke = ((C23626d) this.f104c).invoke(f11, c23629g);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objInvoke);
        }
        this.f103b += ((Number) objInvoke).floatValue();
        return Unit.f64582a;
    }

    public C0032m(C0017D c0017d) {
        this.f104c = c0017d;
        this.f102a = -1;
    }
}
