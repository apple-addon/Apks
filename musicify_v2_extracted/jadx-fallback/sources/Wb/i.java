package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f24903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24908g;

    public /* synthetic */ i(O0.i r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, int r6, int r7) {
            r0 = this;
            r0.f24902a = r7
            r0.f24903b = r1
            r0.f24905d = r2
            r0.f24906e = r3
            r0.f24907f = r4
            r0.f24908g = r5
            r0.f24904c = r6
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f24902a
            switch(r0) {
                case 0: goto L31;
                default: goto L5;
            }
        L5:
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r9 = r8.f24904c
            r9 = r9 | 1
            int r7 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r9 = r8.f24907f
            r4 = r9
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r9 = r8.f24908g
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
            O0.i r1 = r8.f24903b
            java.lang.Object r9 = r8.f24905d
            r2 = r9
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.lang.Object r8 = r8.f24906e
            r3 = r8
            q7.j r3 = (p337q7.j) r3
            p493y7.O.a(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L31:
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r9 = r8.f24904c
            r9 = r9 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r9 = r8.f24907f
            r3 = r9
            Wb.A r3 = (Wb.A) r3
            java.lang.Object r9 = r8.f24908g
            r4 = r9
            oi.l r4 = (p308oi.l) r4
            O0.i r0 = r8.f24903b
            java.lang.Object r9 = r8.f24905d
            r1 = r9
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r8 = r8.f24906e
            r2 = r8
            java.util.List r2 = (java.util.List) r2
            Wb.r.c(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
