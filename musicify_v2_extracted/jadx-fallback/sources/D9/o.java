package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Dh.e, C3.C1004w.a, J4.i4.f, androidx.appcompat.widget.SearchView.l, C3.InterfaceC0997o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2823b;

    public /* synthetic */ o(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2822a = r2
            r0.f2823b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f2822a
            switch(r0) {
                case 0: goto L47;
                case 5: goto L37;
                default: goto L5;
            }
        L5:
            w4.c r7 = (p450w4.c) r7
            java.lang.Object r6 = r6.f2823b
            w4.k r6 = (p450w4.k) r6
            r6.getClass()
            w4.k$a r0 = new w4.k$a
            long r1 = r7.f80211b
            Uf.E<B3.a> r3 = r7.f80210a
            long r4 = r7.f80212c
            byte[] r3 = p450w4.b.a(r3, r4)
            r0.<init>(r1, r3)
            java.util.ArrayList r1 = r6.f80220c
            r1.add(r0)
            long r1 = r6.f80227j
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L33
            long r3 = r7.f80213d
            int r7 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r7 < 0) goto L36
        L33:
            r6.f(r0)
        L36:
            return
        L37:
            com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7
            java.lang.Object r6 = r6.f2823b
            com.apple.android.music.settings.fragment.e r6 = (com.apple.android.music.settings.fragment.e) r6
            Ka.c r0 = r6.f49185g
            r1 = 2
            r0.t(r7, r1)
            r6.u1()
            return
        L47:
            com.apple.android.medialibrary.results.c r7 = (com.apple.android.medialibrary.results.c) r7
            java.lang.Object r6 = r6.f2823b
            D9.p r6 = (D9.p) r6
            com.apple.android.music.model.BaseContentItem r7 = r6.f2829h
            r7.getTitle()
            r7.getId()
            r6.c()
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r2, J4.C1452q2.e r3, int r4) {
            r1 = this;
            Zf.o r0 = Zf.o.f28426b
            boolean r0 = r2.p()
            if (r0 == 0) goto L9
            goto L1b
        L9:
            J4.n4 r0 = r2.f8095t
            java.lang.Object r1 = r1.f2823b
            J4.i4$b r1 = (J4.i4.b) r1
            r1.a(r0, r3)
            J4.v4 r1 = new J4.v4
            r0 = 0
            r1.<init>(r0)
            J4.i4.Q3(r2, r3, r4, r1)
        L1b:
            Zf.o r1 = Zf.o.f28426b
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f2822a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 1: goto L13;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f2823b
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            z3.f r1 = r1.f8812q
            r2.onAudioAttributesChanged(r1)
            return
        L13:
            java.lang.Object r1 = r1.f2823b
            z3.f r1 = (p509z3.C7043f) r1
            r2.onAudioAttributesChanged(r1)
            return
    }
}
