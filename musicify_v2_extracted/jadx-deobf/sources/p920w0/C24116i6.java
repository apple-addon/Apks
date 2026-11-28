package p920w0;

import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import p170I.C2096b0;
import p212K.C2974Q0;
import p212K.C2975R0;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p292Nj.C4111l;

/* JADX INFO: renamed from: w0.i6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24116i6 {

    /* JADX INFO: renamed from: a */
    public final C2974Q0 f81065a;

    /* JADX INFO: renamed from: b */
    public final C2096b0<Boolean> f81066b = new C2096b0<>(Boolean.FALSE);

    /* JADX INFO: renamed from: c */
    public C4111l f81067c;

    public C24116i6(C2974Q0 c2974q0) {
        this.f81065a = c2974q0;
    }

    /* JADX INFO: renamed from: a */
    public final void m30379a() {
        this.f81066b.m3477I(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final boolean m30380b() {
        C2096b0<Boolean> c2096b0 = this.f81066b;
        return ((Boolean) c2096b0.f6777b.getValue()).booleanValue() || ((Boolean) c2096b0.f6778c.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final Object m30381c(EnumC2970O0 enumC2970O0, AbstractC18781i abstractC18781i) {
        C24100g6 c24100g6 = new C24100g6(this, new C24108h6(this, null), enumC2970O0, null);
        C2974Q0 c2974q0 = this.f81065a;
        c2974q0.getClass();
        Object objM6146e = C4054H.m6146e(new C2975R0(enumC2970O0, c2974q0, c24100g6, null), abstractC18781i);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }
}
