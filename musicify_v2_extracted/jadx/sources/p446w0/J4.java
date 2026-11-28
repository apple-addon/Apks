package p446w0;

import E1.M;
import android.view.KeyEvent;
import kotlin.Unit;
import p133g1.b;
import p133g1.c;
import p308oi.a;
import p308oi.l;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J4 implements l<b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f78305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Float, Unit> f78306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p425ui.b<Float> f78307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f78308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f78309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f78310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f78311g;

    /* JADX WARN: Multi-variable type inference failed */
    public J4(boolean z10, l<? super Float, Unit> lVar, p425ui.b<Float> bVar, int i10, boolean z11, float f10, a<Unit> aVar) {
        this.f78305a = z10;
        this.f78306b = lVar;
        this.f78307c = bVar;
        this.f78308d = i10;
        this.f78309e = z11;
        this.f78310f = f10;
        this.f78311g = aVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p308oi.l
    public final Boolean invoke(b bVar) {
        KeyEvent keyEvent = bVar.f58485a;
        if (!this.f78305a) {
            return Boolean.FALSE;
        }
        l<Float, Unit> lVar = this.f78306b;
        if (lVar == 0) {
            return Boolean.FALSE;
        }
        int iJ = c.j(keyEvent);
        boolean z10 = false;
        if (iJ == 2) {
            p425ui.b<Float> bVar2 = this.f78307c;
            float fAbs = Math.abs(bVar2.f().floatValue() - bVar2.e().floatValue());
            int i10 = this.f78308d;
            int i11 = i10 > 0 ? i10 + 1 : 100;
            float f10 = fAbs / i11;
            int i12 = this.f78309e ? -1 : 1;
            long jB = M.b(keyEvent.getKeyCode());
            boolean zA = p133g1.a.a(jB, p133g1.a.f58464d);
            float f11 = this.f78310f;
            if (zA) {
                lVar.invoke((Float) j.k(Float.valueOf((i12 * f10) + f11), bVar2));
            } else if (p133g1.a.a(jB, p133g1.a.f58465e)) {
                lVar.invoke((Float) j.k(Float.valueOf(f11 - (i12 * f10)), bVar2));
            } else if (p133g1.a.a(jB, p133g1.a.f58467g)) {
                lVar.invoke((Float) j.k(Float.valueOf((i12 * f10) + f11), bVar2));
            } else if (p133g1.a.a(jB, p133g1.a.f58466f)) {
                lVar.invoke((Float) j.k(Float.valueOf(f11 - (i12 * f10)), bVar2));
            } else if (p133g1.a.a(jB, p133g1.a.f58481v)) {
                lVar.invoke(bVar2.e());
            } else if (p133g1.a.a(jB, p133g1.a.w)) {
                lVar.invoke(bVar2.f());
            } else if (p133g1.a.a(jB, p133g1.a.f58457C)) {
                lVar.invoke((Float) j.k(Float.valueOf(f11 - (j.h(i11 / 10, 1, 10) * f10)), bVar2));
            } else if (p133g1.a.a(jB, p133g1.a.f58458D)) {
                lVar.invoke((Float) j.k(Float.valueOf((j.h(i11 / 10, 1, 10) * f10) + f11), bVar2));
            }
            z10 = true;
        } else if (iJ == 1) {
            long jB2 = M.b(keyEvent.getKeyCode());
            if (p133g1.a.a(jB2, p133g1.a.f58464d) || p133g1.a.a(jB2, p133g1.a.f58465e) || p133g1.a.a(jB2, p133g1.a.f58467g) || p133g1.a.a(jB2, p133g1.a.f58466f) || p133g1.a.a(jB2, p133g1.a.f58481v) || p133g1.a.a(jB2, p133g1.a.w) || p133g1.a.a(jB2, p133g1.a.f58457C) || p133g1.a.a(jB2, p133g1.a.f58458D)) {
                a<Unit> aVar = this.f78311g;
                if (aVar != null) {
                    aVar.invoke();
                }
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}
