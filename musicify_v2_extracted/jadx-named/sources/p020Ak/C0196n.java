package p020Ak;

import p721jk.C19575D;

/* JADX INFO: renamed from: Ak.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0196n extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final int f645a;

    public C0196n(C0176E<?> c0176e) {
        StringBuilder sb2 = new StringBuilder("HTTP ");
        C19575D c19575d = c0176e.f599a;
        int i10 = c19575d.f62885d;
        sb2.append(i10);
        sb2.append(" ");
        sb2.append(c19575d.f62884c);
        super(sb2.toString());
        this.f645a = i10;
    }
}
