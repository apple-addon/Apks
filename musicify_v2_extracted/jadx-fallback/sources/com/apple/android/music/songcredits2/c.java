package com.apple.android.music.songcredits2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.p<ib.b.c, java.lang.Integer, kotlin.Unit> {
    @Override // p308oi.p
    public final kotlin.Unit invoke(ib.b.c r25, java.lang.Integer r26) {
            r24 = this;
            r0 = r25
            ib.b$c r0 = (ib.b.c) r0
            r1 = r26
            java.lang.Number r1 = (java.lang.Number) r1
            r1.intValue()
            java.lang.String r1 = "p0"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = r24
            java.lang.Object r1 = r1.receiver
            com.apple.android.music.songcredits2.SongCreditsFragment r1 = (com.apple.android.music.songcredits2.SongCreditsFragment) r1
            int r2 = com.apple.android.music.songcredits2.SongCreditsFragment.f50525d
            android.content.Context r2 = r1.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.music.connect.activity.b r3 = new com.apple.android.music.connect.activity.b
            r4 = 1
            r3.<init>(r1, r4)
            com.apple.android.music.ui.modal.Z r5 = new com.apple.android.music.ui.modal.Z
            float r13 = com.apple.android.music.ui.modal.H.f50686g
            r4 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r6 = r2.getColor(r4)
            long r11 = F3.m.c(r6)
            com.apple.android.music.ui.modal.X r6 = new com.apple.android.music.ui.modal.X
            r7 = 2131231955(0x7f0804d3, float:1.8080006E38)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r19 = 0
            r20 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r21 = 1048526(0xfffce, float:1.469298E-39)
            r6.<init>(r7, r8, r9, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            com.apple.android.music.ui.modal.c0 r7 = new com.apple.android.music.ui.modal.c0
            r8 = 2132019254(0x7f140836, float:1.9676838E38)
            java.lang.String r9 = r2.getString(r8)
            int r8 = r2.getColor(r4)
            long r10 = F3.m.c(r8)
            r12 = 0
            r13 = 0
            r8 = 0
            r14 = 121(0x79, float:1.7E-43)
            r7.<init>(r8, r9, r10, r12, r13, r14)
            com.apple.android.music.collection2.fragment.b r9 = new com.apple.android.music.collection2.fragment.b
            r8 = 2
            r9.<init>(r3, r8, r0)
            r10 = 0
            r8 = r7
            r7 = r6
            java.lang.String r6 = "report_concern"
            r5.<init>(r6, r7, r8, r9, r10)
            com.apple.android.music.ui.modal.b1 r6 = new com.apple.android.music.ui.modal.b1
            O0.i$a r3 = O0.i.a.f14365a
            a0.g r7 = p003a0.h.f28635a
            O0.i r12 = Kf.f.f(r3, r7)
            float r15 = com.apple.android.music.ui.modal.H.f50683d
            com.apple.android.music.ui.modal.X r7 = new com.apple.android.music.ui.modal.X
            r21 = 0
            r22 = 0
            r9 = 0
            java.lang.String r10 = r0.f59757d
            r11 = 0
            r13 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 1048533(0xfffd5, float:1.469308E-39)
            r8 = r7
            r8.<init>(r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            com.apple.android.music.ui.modal.c0 r8 = new com.apple.android.music.ui.modal.c0
            int r2 = r2.getColor(r4)
            long r11 = F3.m.c(r2)
            r13 = 0
            r14 = 0
            r9 = 0
            java.lang.String r10 = r0.f59759f
            r15 = 121(0x79, float:1.7E-43)
            r8.<init>(r9, r10, r11, r13, r14, r15)
            r10 = 0
            r11 = 0
            r12 = 28
            r6.<init>(r7, r8, r9, r10, r11, r12)
            ib.a r0 = new ib.a
            java.util.List r7 = Bd.c.l(r5)
            r8 = 0
            r11 = 2
            r9 = r3
            r10 = r6
            r6 = r0
            r6.<init>(r7, r8, r9, r10, r11)
            r1.showModalBottomSheet(r6)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
