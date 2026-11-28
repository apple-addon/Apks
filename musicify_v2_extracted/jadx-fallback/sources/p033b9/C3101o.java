package p033b9;

/* JADX INFO: renamed from: b9.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3101o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35547a;

    public /* synthetic */ C3101o(int r1) {
            r0 = this;
            r0.f35547a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f35547a
            switch(r0) {
                case 0: goto L25;
                case 1: goto L20;
                case 2: goto L18;
                case 3: goto Ld;
                default: goto L5;
            }
        L5:
            r0 = 2131232650(0x7f08078a, float:1.8081415E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        Ld:
            r0 = 100
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            z0.C0 r0 = C4.f.h(r0)
            return r0
        L18:
            int r0 = com.apple.android.music.concerts.ConcertHubFragment.f42745d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        L20:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.profiles.GenericProfileViewModel.c()
            return r0
        L25:
            int r0 = com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment.f43342f
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            return r0
    }
}
