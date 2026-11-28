package p371Re;

import ne.C20856m;

/* JADX INFO: renamed from: Re.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5123C {

    /* JADX INFO: renamed from: a */
    public final String f17414a;

    /* JADX INFO: renamed from: b */
    public final String f17415b;

    /* JADX INFO: renamed from: c */
    public final long f17416c;

    /* JADX INFO: renamed from: d */
    public final long f17417d;

    /* JADX INFO: renamed from: e */
    public final long f17418e;

    /* JADX INFO: renamed from: f */
    public final long f17419f;

    /* JADX INFO: renamed from: g */
    public final long f17420g;

    /* JADX INFO: renamed from: h */
    public final Long f17421h;

    /* JADX INFO: renamed from: i */
    public final Long f17422i;

    /* JADX INFO: renamed from: j */
    public final Long f17423j;

    /* JADX INFO: renamed from: k */
    public final Boolean f17424k;

    public C5123C(String str, String str2, long j10) {
        this(str, str2, 0L, 0L, 0L, j10, 0L, null, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public final C5123C m7420a(long j10) {
        return new C5123C(this.f17414a, this.f17415b, this.f17416c, this.f17417d, this.f17418e, j10, this.f17420g, this.f17421h, this.f17422i, this.f17423j, this.f17424k);
    }

    /* JADX INFO: renamed from: b */
    public final C5123C m7421b(Long l, Long l10, Boolean bool) {
        return new C5123C(this.f17414a, this.f17415b, this.f17416c, this.f17417d, this.f17418e, this.f17419f, this.f17420g, this.f17421h, l, l10, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public C5123C(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l, Long l10, Long l11, Boolean bool) {
        C20856m.m27424e(str);
        C20856m.m27424e(str2);
        C20856m.m27421b(j10 >= 0);
        C20856m.m27421b(j11 >= 0);
        C20856m.m27421b(j12 >= 0);
        C20856m.m27421b(j14 >= 0);
        this.f17414a = str;
        this.f17415b = str2;
        this.f17416c = j10;
        this.f17417d = j11;
        this.f17418e = j12;
        this.f17419f = j13;
        this.f17420g = j14;
        this.f17421h = l;
        this.f17422i = l10;
        this.f17423j = l11;
        this.f17424k = bool;
    }
}
