package Re;

import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f17201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f17202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f17203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f17204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f17205k;

    public C(String str, String str2, long j10) {
        this(str, str2, 0L, 0L, 0L, j10, 0L, null, null, null, null);
    }

    public final C a(long j10) {
        return new C(this.f17195a, this.f17196b, this.f17197c, this.f17198d, this.f17199e, j10, this.f17201g, this.f17202h, this.f17203i, this.f17204j, this.f17205k);
    }

    public final C b(Long l, Long l10, Boolean bool) {
        return new C(this.f17195a, this.f17196b, this.f17197c, this.f17198d, this.f17199e, this.f17200f, this.f17201g, this.f17202h, l, l10, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public C(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l, Long l10, Long l11, Boolean bool) {
        C5538m.e(str);
        C5538m.e(str2);
        C5538m.b(j10 >= 0);
        C5538m.b(j11 >= 0);
        C5538m.b(j12 >= 0);
        C5538m.b(j14 >= 0);
        this.f17195a = str;
        this.f17196b = str2;
        this.f17197c = j10;
        this.f17198d = j11;
        this.f17199e = j12;
        this.f17200f = j13;
        this.f17201g = j14;
        this.f17202h = l;
        this.f17203i = l10;
        this.f17204j = l11;
        this.f17205k = bool;
    }
}
