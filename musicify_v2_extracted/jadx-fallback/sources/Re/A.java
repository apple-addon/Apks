package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends Re.AbstractC2002x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f17172d;

    @Override // Re.AbstractC2002x1
    public final boolean l() {
            r4 = this;
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MINUTES
            r2 = 15
            int r2 = r0.get(r2)
            r3 = 16
            int r0 = r0.get(r3)
            int r0 = r0 + r2
            long r2 = (long) r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r0 = r1.convert(r2, r0)
            r4.f17171c = r0
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = r0.getLanguage()
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r0 = r0.getCountry()
            java.lang.String r0 = r0.toLowerCase(r2)
            java.lang.String r2 = "-"
            java.lang.String r0 = J3.C1334e.a(r1, r2, r0)
            r4.f17172d = r0
            r4 = 0
            return r4
    }

    public final long m() {
            r2 = this;
            r2.h()
            long r0 = r2.f17171c
            return r0
    }

    public final java.lang.String n() {
            r0 = this;
            r0.h()
            java.lang.String r0 = r0.f17172d
            return r0
    }
}
