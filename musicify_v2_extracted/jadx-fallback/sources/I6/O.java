package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements G6.k, r2.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7257b;

    public /* synthetic */ O(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f7256a = r1
            r0.f7257b = r2
            r0.<init>()
            return
    }

    @Override // G6.k
    public void b(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r4) {
            r3 = this;
            java.lang.Object r0 = r3.f7256a
            I6.Q r0 = (I6.Q) r0
            Xh.c r1 = r0.f7261i
            boolean r2 = r1.q()
            if (r2 == 0) goto Lf
            r1.c(r4)
        Lf:
            boolean r1 = r4.a()
            if (r1 == 0) goto L3a
            com.apple.android.medialibrary.results.SVMediaError r4 = r4.f37762b
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r4.code()
            java.util.Objects.toString(r1)
            android.content.Context r1 = r0.f7258f
            Q6.c.a.a(r1)
            boolean r1 = r0.o()
            if (r1 == 0) goto L3a
            Ah.b r0 = r0.f7272d
            if (r0 == 0) goto L3a
            boolean r0 = r0.e()
            if (r0 != 0) goto L3a
            java.lang.Object r3 = r3.f7257b
            zh.o r3 = (p522zh.o) r3
            r3.onSuccess(r4)
        L3a:
            return
    }

    @Override // r2.d.a
    public void onCancel() {
            r1 = this;
            java.lang.Object r0 = r1.f7256a
            v5.p r0 = (p433v5.p) r0
            r0.cancel()
            java.lang.Object r1 = r1.f7257b
            C3.e r1 = (C3.RunnableC0987e) r1
            r1.run()
            return
    }
}
