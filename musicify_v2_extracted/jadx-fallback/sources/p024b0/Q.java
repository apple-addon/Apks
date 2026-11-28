package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34345c;

    public /* synthetic */ Q(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f34343a = r2
            r0.f34344b = r1
            r0.f34345c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            java.lang.Object r0 = r6.f34345c
            java.lang.Object r1 = r6.f34344b
            int r6 = r6.f34343a
            switch(r6) {
                case 0: goto L25;
                case 1: goto L12;
                default: goto L9;
            }
        L9:
            oi.l r1 = (p308oi.l) r1
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            kotlin.Unit r6 = com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.b(r1, r0)
            return r6
        L12:
            int r6 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            com.apple.android.music.library2.LibraryViewModel r6 = r1.getLibraryViewModel()
            java.util.List r0 = (java.util.List) r0
            r6.commitChangesToLibrarySections(r0)
            r1.f()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L25:
            b0.T1 r1 = (p024b0.T1) r1
            if (r1 == 0) goto L54
            M0.q<oi.l<b0.h1, kotlin.Unit>> r6 = r1.f34378c
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L34
            z1.c r6 = r1.f34377b
            goto L50
        L34:
            b0.h1 r2 = new b0.h1
            z1.c r3 = r1.f34377b
            r2.<init>(r3)
            int r3 = r6.size()
            r4 = 0
        L40:
            if (r4 >= r3) goto L4e
            java.lang.Object r5 = r6.get(r4)
            oi.l r5 = (p308oi.l) r5
            r5.invoke(r2)
            int r4 = r4 + 1
            goto L40
        L4e:
            z1.c r6 = r2.f34526b
        L50:
            r1.f34377b = r6
            if (r6 != 0) goto L57
        L54:
            r6 = r0
            z1.c r6 = (p507z1.C7015c) r6
        L57:
            return r6
    }
}
