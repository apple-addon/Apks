package p422U3;

import java.util.Objects;
import p112F3.C1255m;
import p174I3.C2251w0;
import p987z3.C25716Q;

/* JADX INFO: renamed from: U3.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6606w {

    /* JADX INFO: renamed from: a */
    public final int f22334a;

    /* JADX INFO: renamed from: b */
    public final C2251w0[] f22335b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6600q[] f22336c;

    /* JADX INFO: renamed from: d */
    public final C25716Q f22337d;

    /* JADX INFO: renamed from: e */
    public final AbstractC6603t.a f22338e;

    public C6606w(C2251w0[] c2251w0Arr, InterfaceC6600q[] interfaceC6600qArr, C25716Q c25716q, AbstractC6603t.a aVar) {
        C1255m.m2200n(c2251w0Arr.length == interfaceC6600qArr.length);
        this.f22335b = c2251w0Arr;
        this.f22336c = (InterfaceC6600q[]) interfaceC6600qArr.clone();
        this.f22337d = c25716q;
        this.f22338e = aVar;
        this.f22334a = c2251w0Arr.length;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8958a(C6606w c6606w, int i10) {
        return c6606w != null && Objects.equals(this.f22335b[i10], c6606w.f22335b[i10]) && Objects.equals(this.f22336c[i10], c6606w.f22336c[i10]);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8959b(int i10) {
        return this.f22335b[i10] != null;
    }
}
