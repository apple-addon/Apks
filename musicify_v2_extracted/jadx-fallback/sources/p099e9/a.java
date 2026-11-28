package p099e9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a extends p338q8.W2 {
    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public void a(int r6, android.view.View r7, com.apple.android.music.model.CollectionItemView r8) {
            r5 = this;
            int r0 = r7.getId()
            r1 = 2131363408(0x7f0a0650, float:1.8346624E38)
            r2 = 0
            r3 = 1
            r4 = 8
            if (r0 != r1) goto L1b
            if (r6 == r3) goto L17
            r5 = 2
            if (r6 != r5) goto L13
            goto L17
        L13:
            r7.setVisibility(r2)
            return
        L17:
            r7.setVisibility(r4)
            return
        L1b:
            int r0 = r7.getId()
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            if (r0 != r1) goto L2e
            if (r6 != r3) goto L2a
            r7.setVisibility(r4)
            return
        L2a:
            r7.setVisibility(r2)
            return
        L2e:
            if (r8 == 0) goto L3b
            int r0 = r8.getContentType()
            r1 = 6
            if (r0 != r1) goto L3b
            r7.setVisibility(r4)
            return
        L3b:
            if (r8 == 0) goto L40
            super.a(r6, r7, r8)
        L40:
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void i(android.widget.TextView r3, com.apple.android.music.model.CollectionItemView r4, boolean r5) {
            r2 = this;
            if (r4 == 0) goto L21
            int r0 = r4.getContentType()
            r1 = 1
            if (r0 != r1) goto L21
            r2 = 0
            r3.setVisibility(r2)
            com.apple.android.music.model.Song r4 = (com.apple.android.music.model.Song) r4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            long r4 = r4.getPlaybackDuration()
            int r4 = (int) r4
            java.lang.String r2 = Bj.a.d(r4, r2)
            r3.setText(r2)
            return
        L21:
            super.i(r3, r4, r5)
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void u(android.view.View r8, float r9, float r10, com.apple.android.music.model.CollectionItemView r11, int r12) {
            r7 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r0 = r0.getDimension(r1)
            int r0 = (int) r0
            int r1 = r8.getId()
            r2 = 2131362210(0x7f0a01a2, float:1.8344194E38)
            if (r1 != r2) goto L35
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = com.apple.android.music.utils.f1.j(r1)
            if (r1 == 0) goto L35
            int r7 = r8.getPaddingStart()
            int r9 = r8.getPaddingTop()
            int r10 = r8.getPaddingBottom()
            r8.setPaddingRelative(r7, r9, r0, r10)
            return
        L35:
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            super.u(r2, r3, r4, r5, r6)
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void x(android.view.View r1) {
            r0 = this;
            android.content.Context r0 = r1.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L10
            r0 = 8
            r1.setVisibility(r0)
            return
        L10:
            r0 = 0
            r1.setVisibility(r0)
            return
    }
}
