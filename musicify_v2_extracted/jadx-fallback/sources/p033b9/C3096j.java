package p033b9;

/* JADX INFO: renamed from: b9.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3096j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f35532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35533c;

    public /* synthetic */ C3096j(com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r2, p506z0.InterfaceC7000t0 r3) {
            r1 = this;
            r0 = 0
            r1.f35531a = r0
            r1.<init>()
            r1.f35533c = r2
            r1.f35532b = r3
            return
    }

    public /* synthetic */ C3096j(p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3) {
            r1 = this;
            r0 = 1
            r1.f35531a = r0
            r1.<init>()
            r1.f35532b = r2
            r1.f35533c = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            java.lang.Object r0 = r2.f35533c
            z0.t0 r1 = r2.f35532b
            int r2 = r2.f35531a
            switch(r2) {
                case 0: goto L3d;
                default: goto L9;
            }
        L9:
            java.lang.Object r2 = r1.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L37
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r2 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r2
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING
            if (r2 == r1) goto L35
            java.lang.Object r2 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r2
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED
            if (r2 == r1) goto L35
            java.lang.Object r2 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r2
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r2 != r0) goto L37
        L35:
            r2 = 1
            goto L38
        L37:
            r2 = 0
        L38:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L3d:
            int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment.f43321f
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r0 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment) r0
            r0.z1(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
