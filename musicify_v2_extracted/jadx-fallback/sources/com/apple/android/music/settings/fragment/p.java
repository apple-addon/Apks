package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends com.apple.android.music.commerce.fragments.C3368b.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.settings.fragment.p.a f49209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.content.Context f49210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f49211i;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void b(android.view.View r1, boolean r2);
    }

    public p(android.content.Context r2, com.apple.android.music.settings.fragment.p.a r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f49211i = r0
            r1.f49209g = r3
            r1.f49210h = r2
            ja.E0 r2 = p202ja.L0.a()
            O2.e$a<java.lang.String> r3 = p202ja.L0.f60511e
            java.lang.String r0 = "-1"
            java.lang.Object r2 = r2.d(r3, r0)
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r0.equals(r2)
            r2 = r2 ^ 1
            r1.f49211i = r2
            return
    }

    @Override // com.apple.android.music.commerce.fragments.C3368b.c
    public final com.apple.android.music.commerce.fragments.C3368b a() {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.content.Context r1 = r5.f49210h
            r2 = 2132018469(0x7f140525, float:1.9675246E38)
            java.lang.String r2 = r1.getString(r2)
            boolean r3 = r5.f49211i
            if (r3 == 0) goto L1a
            r3 = 2132019512(0x7f140938, float:1.967736E38)
            java.lang.String r1 = r1.getString(r3)
            goto L21
        L1a:
            r3 = 2132018468(0x7f140524, float:1.9675244E38)
            java.lang.String r1 = r1.getString(r3)
        L21:
            com.apple.android.music.commerce.fragments.b$d r3 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.settings.fragment.n r4 = new com.apple.android.music.settings.fragment.n
            r4.<init>(r5)
            r3.<init>(r2, r4)
            r0.add(r3)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.settings.fragment.o r3 = new com.apple.android.music.settings.fragment.o
            r3.<init>(r5)
            r2.<init>(r1, r3)
            r0.add(r2)
            r5.f40225c = r0
            com.apple.android.music.commerce.fragments.b r5 = com.apple.android.music.commerce.fragments.C3368b.e1(r5)
            return r5
    }
}
