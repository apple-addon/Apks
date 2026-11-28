package p283ne;

/* JADX INFO: renamed from: ne.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5546v extends p283ne.AbstractDialogInterfaceOnClickListenerC5548x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Intent f66048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.api.GoogleApiActivity f66049b;

    public C5546v(android.content.Intent r1, com.google.android.gms.common.api.GoogleApiActivity r2) {
            r0 = this;
            r0.<init>()
            r0.f66048a = r1
            r0.f66049b = r2
            return
    }

    @Override // p283ne.AbstractDialogInterfaceOnClickListenerC5548x
    public final void a() {
            r2 = this;
            android.content.Intent r0 = r2.f66048a
            if (r0 == 0) goto La
            com.google.android.gms.common.api.GoogleApiActivity r2 = r2.f66049b
            r1 = 2
            r2.startActivityForResult(r0, r1)
        La:
            return
    }
}
