package p562b4;

import p047C3.C0550x;

/* JADX INFO: renamed from: b4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9782d implements InterfaceC9779a {

    /* JADX INFO: renamed from: a */
    public final int f35596a;

    /* JADX INFO: renamed from: b */
    public final int f35597b;

    /* JADX INFO: renamed from: c */
    public final int f35598c;

    /* JADX INFO: renamed from: d */
    public final int f35599d;

    /* JADX INFO: renamed from: e */
    public final int f35600e;

    /* JADX INFO: renamed from: f */
    public final int f35601f;

    public C9782d(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f35596a = i10;
        this.f35597b = i11;
        this.f35598c = i12;
        this.f35599d = i13;
        this.f35600e = i14;
        this.f35601f = i15;
    }

    /* JADX INFO: renamed from: a */
    public final int m14084a() {
        int i10 = this.f35596a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        C0550x.m1062g("Found unsupported streamType fourCC: " + Integer.toHexString(i10));
        return -1;
    }

    @Override // p562b4.InterfaceC9779a
    public final int getType() {
        return 1752331379;
    }
}
