package p507z1;

/* JADX INFO: renamed from: z1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7013a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p507z1.O f86335a;

    public /* synthetic */ C7013a(p507z1.O r1) {
            r0 = this;
            r0.<init>()
            r0.f86335a = r1
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            android.graphics.RectF r1 = (android.graphics.RectF) r1
            android.graphics.RectF r2 = (android.graphics.RectF) r2
            U0.d r1 = com.apple.android.music.library3.librarypin.q.s(r1)
            U0.d r2 = com.apple.android.music.library3.librarypin.q.s(r2)
            z1.O r0 = r0.f86335a
            boolean r0 = r0.a(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
