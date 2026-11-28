package p028b4;

import C3.C1005x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35056f;

    public d(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f35051a = i10;
        this.f35052b = i11;
        this.f35053c = i12;
        this.f35054d = i13;
        this.f35055e = i14;
        this.f35056f = i15;
    }

    public final int a() {
        int i10 = this.f35051a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        C1005x.g("Found unsupported streamType fourCC: " + Integer.toHexString(i10));
        return -1;
    }

    @Override // p028b4.a
    public final int getType() {
        return 1752331379;
    }
}
