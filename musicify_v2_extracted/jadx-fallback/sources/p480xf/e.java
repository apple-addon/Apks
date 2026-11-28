package p480xf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p426uj.AbstractC6315g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f83843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.text.TextPaint f83844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p426uj.AbstractC6315g f83845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p480xf.d f83846d;

    public e(p480xf.d r1, android.content.Context r2, android.text.TextPaint r3, p426uj.AbstractC6315g r4) {
            r0 = this;
            r0.<init>()
            r0.f83846d = r1
            r0.f83843a = r2
            r0.f83844b = r3
            r0.f83845c = r4
            return
    }

    @Override // p426uj.AbstractC6315g
    public final void a(int r1) {
            r0 = this;
            uj.g r0 = r0.f83845c
            r0.a(r1)
            return
    }

    @Override // p426uj.AbstractC6315g
    public final void b(android.graphics.Typeface r4, boolean r5) {
            r3 = this;
            android.text.TextPaint r0 = r3.f83844b
            xf.d r1 = r3.f83846d
            android.content.Context r2 = r3.f83843a
            r1.g(r2, r0, r4)
            uj.g r3 = r3.f83845c
            r3.b(r4, r5)
            return
    }
}
