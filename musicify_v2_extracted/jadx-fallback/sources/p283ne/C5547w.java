package p283ne;

/* JADX INFO: renamed from: ne.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5547w extends p283ne.AbstractDialogInterfaceOnClickListenerC5548x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Intent f66050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f66051b;

    public C5547w(android.content.Intent r1, p245le.InterfaceC5402g r2) {
            r0 = this;
            r0.<init>()
            r0.f66050a = r1
            r0.f66051b = r2
            return
    }

    @Override // p283ne.AbstractDialogInterfaceOnClickListenerC5548x
    public final void a() {
            r2 = this;
            android.content.Intent r0 = r2.f66050a
            if (r0 == 0) goto La
            java.lang.Object r2 = r2.f66051b
            r1 = 2
            r2.startActivityForResult(r0, r1)
        La:
            return
    }
}
