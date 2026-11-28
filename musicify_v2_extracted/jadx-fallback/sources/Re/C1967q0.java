package Re;

/* JADX INFO: renamed from: Re.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1967q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f18064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f18065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f18066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.os.Bundle f18067d;

    public static Re.C1967q0 b(Re.G r3) {
            Re.q0 r0 = new Re.q0
            java.lang.String r1 = r3.f17259a
            Re.F r2 = r3.f17260b
            android.os.Bundle r2 = r2.b0()
            r0.<init>()
            r0.f18064a = r1
            java.lang.String r1 = r3.f17261c
            r0.f18065b = r1
            r0.f18067d = r2
            long r1 = r3.f17262d
            r0.f18066c = r1
            return r0
    }

    public final Re.G a() {
            r6 = this;
            Re.G r0 = new Re.G
            Re.F r2 = new Re.F
            android.os.Bundle r1 = new android.os.Bundle
            android.os.Bundle r3 = r6.f18067d
            r1.<init>(r3)
            r2.<init>(r1)
            java.lang.String r3 = r6.f18065b
            long r4 = r6.f18066c
            java.lang.String r1 = r6.f18064a
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            android.os.Bundle r0 = r3.f18067d
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "origin="
            r1.<init>(r2)
            java.lang.String r2 = r3.f18065b
            r1.append(r2)
            java.lang.String r2 = ",name="
            r1.append(r2)
            java.lang.String r3 = r3.f18064a
            java.lang.String r2 = ",params="
            java.lang.String r3 = F9.k.c(r1, r3, r2, r0)
            return r3
    }
}
