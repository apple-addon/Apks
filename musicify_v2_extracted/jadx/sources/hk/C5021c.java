package hk;

import p082de.AbstractC4927f;

/* JADX INFO: renamed from: hk.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5021c extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC5023e f59337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f59338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p088dk.e f59339d;

    public C5021c(AbstractC5023e abstractC5023e, String str, p088dk.e eVar) {
        super(16);
        this.f59337b = abstractC5023e;
        this.f59338c = str;
        this.f59339d = eVar;
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void D0(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.f59337b.F(new gk.t(value, false, this.f59339d), this.f59338c);
    }

    @Override // ek.c, ek.a, ek.d
    public final AbstractC4927f a() {
        return this.f59337b.f59343b.f58901b;
    }
}
