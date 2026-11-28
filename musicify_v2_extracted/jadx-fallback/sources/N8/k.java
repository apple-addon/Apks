package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements Dh.e<com.apple.android.music.model.BaseResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Map f13291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N8.j f13292b;

    public k(N8.j r1, java.lang.String r2, java.util.Map r3) {
            r0 = this;
            r0.<init>()
            r0.f13292b = r1
            r0.f13291a = r3
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.music.model.BaseResponse r2) throws java.lang.Throwable {
            r1 = this;
            com.apple.android.music.model.BaseResponse r2 = (com.apple.android.music.model.BaseResponse) r2
            Hd.b r0 = N8.j.f13269h
            java.util.Map r0 = r1.f13291a
            r0.size()
            boolean r2 = r2.isSuccess()
            if (r2 == 0) goto L22
            N8.j r1 = r1.f13292b     // Catch: java.lang.Exception -> L20
            N8.n r1 = r1.f13278b     // Catch: java.lang.Exception -> L20
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L20
            java.util.Set r0 = r0.keySet()     // Catch: java.lang.Exception -> L20
            r2.<init>(r0)     // Catch: java.lang.Exception -> L20
            r1.a(r2)     // Catch: java.lang.Exception -> L20
            return
        L20:
            Hd.b r1 = N8.j.f13269h
        L22:
            return
    }
}
