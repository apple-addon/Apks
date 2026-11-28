package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements s8.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction f2821a;

    public n(com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r1) {
            r0 = this;
            r0.<init>()
            r0.f2821a = r1
            return
    }

    @Override // s8.j.b
    public final void a() {
            r6 = this;
            r0 = 0
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r6 = r6.f2821a
            java.lang.String r1 = r6.f45407h
            int r2 = r6.f45409j
            boolean r3 = r6.f45408i
            r4 = 0
            M6.d r4 = F9.o.k(r1, r2, r3, r4)
            boolean r5 = r6.f2805a     // Catch: java.lang.NumberFormatException -> L16
            if (r5 != 0) goto L18
            r6.p(r4, r0)     // Catch: java.lang.NumberFormatException -> L16
            return
        L16:
            r0 = move-exception
            goto L30
        L18:
            boolean r5 = F9.o.u(r2)     // Catch: java.lang.NumberFormatException -> L16
            if (r5 == 0) goto L56
            zh.m r1 = F9.o.d(r2, r1, r3)     // Catch: java.lang.NumberFormatException -> L16
            D9.j r2 = new D9.j     // Catch: java.lang.NumberFormatException -> L16
            r2.<init>(r6, r4)     // Catch: java.lang.NumberFormatException -> L16
            D9.k r3 = new D9.k     // Catch: java.lang.NumberFormatException -> L16
            r3.<init>(r6, r0)     // Catch: java.lang.NumberFormatException -> L16
            r1.j(r2, r3)     // Catch: java.lang.NumberFormatException -> L16
            return
        L30:
            r6.a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RemoveOfflineAvailableMLAction2 There was an exception while trying to clear the item downloaded state  of an entity with type "
            r1.<init>(r2)
            com.apple.android.music.model.BaseContentItem r2 = r6.f45406g
            int r3 = r2.getContentType()
            r1.append(r3)
            java.lang.String r3 = " and exception is "
            r1.append(r3)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r6.q(r2, r0)
        L56:
            return
    }

    @Override // s8.j.b
    public final void b() {
            r0 = this;
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r0 = r0.f2821a
            r0.a()
            return
    }
}
