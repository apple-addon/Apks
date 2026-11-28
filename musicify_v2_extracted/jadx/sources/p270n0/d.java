package p270n0;

import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f65650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f65651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f65652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f65653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f65654h;

    public d(int i10, String str, String str2, long j10, long j11, long j12, boolean z10, int i11) {
        j12 = (i11 & 32) != 0 ? System.currentTimeMillis() : j12;
        z10 = (i11 & 64) != 0 ? true : z10;
        this.f65647a = i10;
        this.f65648b = str;
        this.f65649c = str2;
        this.f65650d = j10;
        this.f65651e = j11;
        this.f65652f = j12;
        this.f65653g = z10;
        if (str.length() == 0 && str2.length() == 0) {
            throw new IllegalArgumentException("Either pre or post text must not be empty");
        }
        this.f65654h = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? b.Replace : b.Delete : b.Insert;
    }

    public final a a() {
        if (this.f65654h != b.Delete) {
            return a.NotByUser;
        }
        long j10 = this.f65651e;
        if (!W.d(j10)) {
            return a.NotByUser;
        }
        long j11 = this.f65650d;
        if (W.d(j11)) {
            return ((int) (j11 >> 32)) > ((int) (j10 >> 32)) ? a.Start : a.End;
        }
        return (((int) (j11 >> 32)) == ((int) (j10 >> 32)) && ((int) (j11 >> 32)) == this.f65647a) ? a.Inner : a.NotByUser;
    }
}
