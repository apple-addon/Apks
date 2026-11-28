package p769n0;

import p985z1.C25664W;

/* JADX INFO: renamed from: n0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20717d {

    /* JADX INFO: renamed from: a */
    public final int f67303a;

    /* JADX INFO: renamed from: b */
    public final String f67304b;

    /* JADX INFO: renamed from: c */
    public final String f67305c;

    /* JADX INFO: renamed from: d */
    public final long f67306d;

    /* JADX INFO: renamed from: e */
    public final long f67307e;

    /* JADX INFO: renamed from: f */
    public final long f67308f;

    /* JADX INFO: renamed from: g */
    public final boolean f67309g;

    /* JADX INFO: renamed from: h */
    public final EnumC20715b f67310h;

    public C20717d(int i10, String str, String str2, long j10, long j11, long j12, boolean z10, int i11) {
        j12 = (i11 & 32) != 0 ? System.currentTimeMillis() : j12;
        z10 = (i11 & 64) != 0 ? true : z10;
        this.f67303a = i10;
        this.f67304b = str;
        this.f67305c = str2;
        this.f67306d = j10;
        this.f67307e = j11;
        this.f67308f = j12;
        this.f67309g = z10;
        if (str.length() == 0 && str2.length() == 0) {
            throw new IllegalArgumentException("Either pre or post text must not be empty");
        }
        this.f67310h = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? EnumC20715b.Replace : EnumC20715b.Delete : EnumC20715b.Insert;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC20714a m27279a() {
        if (this.f67310h != EnumC20715b.Delete) {
            return EnumC20714a.NotByUser;
        }
        long j10 = this.f67307e;
        if (!C25664W.m31988d(j10)) {
            return EnumC20714a.NotByUser;
        }
        long j11 = this.f67306d;
        if (C25664W.m31988d(j11)) {
            return ((int) (j11 >> 32)) > ((int) (j10 >> 32)) ? EnumC20714a.Start : EnumC20714a.End;
        }
        return (((int) (j11 >> 32)) == ((int) (j10 >> 32)) && ((int) (j11 >> 32)) == this.f67303a) ? EnumC20714a.Inner : EnumC20714a.NotByUser;
    }
}
