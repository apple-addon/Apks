package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements p308oi.r<Ck.InterfaceC1032q, java.lang.Boolean, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.model.LibrarySections f44530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.model.LibraryState f44531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.C3282g f44532c;

    public W0(com.apple.android.music.library.model.LibrarySections r1, com.apple.android.music.library.model.LibraryState r2, com.apple.android.music.collection.mediaapi.fragment.C3282g r3) {
            r0 = this;
            r0.<init>()
            r0.f44530a = r1
            r0.f44531b = r2
            r0.f44532c = r3
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(Ck.InterfaceC1032q r7, java.lang.Boolean r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r6 = this;
            r0 = r7
            Ck.q r0 = (Ck.InterfaceC1032q) r0
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.getClass()
            r4 = r9
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r10 = (java.lang.Number) r10
            int r7 = r10.intValue()
            java.lang.String r8 = "$this$ReorderableItem"
            kotlin.jvm.internal.l.g(r0, r8)
            r8 = r7 & 6
            if (r8 != 0) goto L24
            boolean r8 = r4.O(r0)
            if (r8 == 0) goto L22
            r8 = 4
            goto L23
        L22:
            r8 = 2
        L23:
            r7 = r7 | r8
        L24:
            r8 = r7 & 131(0x83, float:1.84E-43)
            r9 = 130(0x82, float:1.82E-43)
            if (r8 != r9) goto L35
            boolean r8 = r4.j()
            if (r8 != 0) goto L31
            goto L35
        L31:
            r4.I()
            goto L67
        L35:
            r8 = 179295239(0xaafd407, float:1.6931643E-32)
            r4.P(r8)
            com.apple.android.music.collection.mediaapi.fragment.g r8 = r6.f44532c
            boolean r9 = r4.O(r8)
            com.apple.android.music.library.model.LibrarySections r1 = r6.f44530a
            boolean r10 = r4.O(r1)
            r9 = r9 | r10
            java.lang.Object r10 = r4.A()
            if (r9 != 0) goto L52
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r9) goto L5a
        L52:
            com.apple.android.music.library3.V0 r10 = new com.apple.android.music.library3.V0
            r10.<init>(r8, r1)
            r4.t(r10)
        L5a:
            r3 = r10
            oi.a r3 = (p308oi.a) r3
            r4.J()
            r5 = r7 & 14
            com.apple.android.music.library.model.LibraryState r2 = r6.f44531b
            com.apple.android.music.library3.C3716v0.f(r0, r1, r2, r3, r4, r5)
        L67:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
