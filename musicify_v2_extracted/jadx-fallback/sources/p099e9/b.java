package p099e9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends p099e9.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f57185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f57188e;

    public b(boolean r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f57188e = r0
            r1.f57185b = r2
            return
    }

    public final boolean P(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            boolean r0 = r4.f57188e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L16
            boolean r0 = r5 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r0 == 0) goto L16
            r0 = r5
            com.apple.android.music.model.BasePlaybackItem r0 = (com.apple.android.music.model.BasePlaybackItem) r0
            int r0 = r0.getPlaybackEndpointType()
            r3 = 2
            if (r0 != r3) goto L16
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            boolean r4 = r4.f57185b
            if (r4 == 0) goto L29
            boolean r4 = r5.isDownloaded()
            if (r4 != 0) goto L29
            int r4 = r5.getContentType()
            r5 = 26
            if (r4 != r5) goto L2b
        L29:
            if (r0 == 0) goto L2c
        L2b:
            return r2
        L2c:
            return r1
    }

    @Override // p099e9.a, p338q8.W2, p338q8.InterfaceC6171w0
    public final void a(int r7, android.view.View r8, com.apple.android.music.model.CollectionItemView r9) {
            r6 = this;
            r0 = 8
            if (r7 != 0) goto L11
            int r1 = r8.getId()
            r2 = 2131363980(0x7f0a088c, float:1.8347784E38)
            if (r1 == r2) goto L11
            r8.setVisibility(r0)
            return
        L11:
            boolean r1 = r6.f57186c
            r2 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r3 = 2131364605(0x7f0a0afd, float:1.8349052E38)
            r4 = 0
            if (r1 == 0) goto L33
            r5 = 1
            if (r7 != r5) goto L33
            int r6 = r8.getId()
            if (r6 != r2) goto L29
            r8.setVisibility(r0)
            return
        L29:
            int r6 = r8.getId()
            if (r6 != r3) goto L4b
            r8.setVisibility(r4)
            return
        L33:
            if (r1 == 0) goto L4c
            r1 = 3
            if (r7 != r1) goto L4c
            int r6 = r8.getId()
            if (r6 != r2) goto L42
            r8.setVisibility(r0)
            return
        L42:
            int r6 = r8.getId()
            if (r6 != r3) goto L4b
            r8.setVisibility(r4)
        L4b:
            return
        L4c:
            if (r9 == 0) goto L84
            int r1 = r9.getContentType()
            r2 = 17
            if (r1 != r2) goto L70
            int r1 = r8.getId()
            if (r1 != r3) goto L70
            java.lang.String r6 = "recent_playlist_header"
            java.lang.String r7 = r9.getLabel()
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L6c
            r8.setVisibility(r4)
            return
        L6c:
            r8.setVisibility(r0)
            return
        L70:
            int r0 = r9.getContentType()
            if (r0 == r2) goto L80
            int r0 = r8.getVisibility()
            if (r0 == 0) goto L80
            r8.setVisibility(r4)
            return
        L80:
            super.a(r7, r8, r9)
            return
        L84:
            super.a(r7, r8, r9)
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void m(android.widget.TextView r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            boolean r3 = r1.P(r3)
            if (r3 == 0) goto L1d
            int r3 = r1.f57187d
            if (r3 != 0) goto L17
            int r3 = r2.getCurrentTextColor()
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r0
            r0 = 2130706432(0x7f000000, float:1.7014118E38)
            r3 = r3 | r0
            r1.f57187d = r3
        L17:
            int r1 = r1.f57187d
            r2.setTextColor(r1)
            return
        L1d:
            android.content.Context r1 = r2.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2131100716(0x7f06042c, float:1.7813821E38)
            int r1 = r1.getColor(r3)
            r2.setTextColor(r1)
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void s(android.widget.TextView r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            boolean r3 = r1.P(r3)
            if (r3 == 0) goto L1d
            int r3 = r1.f57187d
            if (r3 != 0) goto L17
            int r3 = r2.getCurrentTextColor()
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r0
            r0 = 2130706432(0x7f000000, float:1.7014118E38)
            r3 = r3 | r0
            r1.f57187d = r3
        L17:
            int r1 = r1.f57187d
            r2.setTextColor(r1)
            return
        L1d:
            android.content.Context r1 = r2.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r1 = r1.getColor(r3)
            r2.setTextColor(r1)
            return
    }
}
