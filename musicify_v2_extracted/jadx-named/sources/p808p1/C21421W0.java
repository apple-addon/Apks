package p808p1;

import java.util.ArrayList;
import p786o1.InterfaceC21023r0;
import p921w1.C24273n;

/* JADX INFO: renamed from: p1.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21421W0 implements InterfaceC21023r0 {

    /* JADX INFO: renamed from: a */
    public final int f69547a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f69548b;

    /* JADX INFO: renamed from: c */
    public Float f69549c = null;

    /* JADX INFO: renamed from: d */
    public Float f69550d = null;

    /* JADX INFO: renamed from: e */
    public C24273n f69551e = null;

    /* JADX INFO: renamed from: f */
    public C24273n f69552f = null;

    public C21421W0(int i10, ArrayList arrayList) {
        this.f69547a = i10;
        this.f69548b = arrayList;
    }

    @Override // p786o1.InterfaceC21023r0
    /* JADX INFO: renamed from: Z0 */
    public final boolean mo7156Z0() {
        return this.f69548b.contains(this);
    }
}
