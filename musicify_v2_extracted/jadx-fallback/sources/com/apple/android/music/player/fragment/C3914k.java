package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3914k extends androidx.databinding.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.widget.ImageView f46795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.widget.ImageView f46796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f46797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46798d;

    public C3914k(com.apple.android.music.player.fragment.AbstractC3918m r1, android.widget.ImageView r2, android.widget.ImageView r3, android.view.View r4) {
            r0 = this;
            r0.f46798d = r1
            r0.f46795a = r2
            r0.f46796b = r3
            r0.f46797c = r4
            r0.<init>()
            return
    }

    @Override // androidx.databinding.h.a
    public final void a(int r4, androidx.databinding.h r5) {
            r3 = this;
            r5 = 36
            if (r4 == r5) goto Ld
            r5 = 328(0x148, float:4.6E-43)
            if (r4 == r5) goto Ld
            r5 = 329(0x149, float:4.61E-43)
            if (r4 == r5) goto Ld
            return
        Ld:
            com.apple.android.music.player.fragment.m r4 = r3.f46798d
            com.apple.android.music.player.Y0 r5 = r4.f46817b
            boolean r0 = r5.f46295M
            android.widget.ImageView r1 = r3.f46795a
            android.view.View r2 = r3.f46797c
            android.widget.ImageView r3 = r3.f46796b
            if (r0 != 0) goto L32
            boolean r0 = r5.f46314x
            if (r0 != 0) goto L32
            int r5 = r5.f46293H
            if (r5 == 0) goto L24
            goto L32
        L24:
            r4 = 4
            r3.setVisibility(r4)
            r2.setVisibility(r4)
            r3 = 2131232784(0x7f080810, float:1.8081687E38)
            r1.setImageResource(r3)
            return
        L32:
            r5 = 2131232785(0x7f080811, float:1.808169E38)
            r1.setImageResource(r5)
            r5 = 0
            r3.setVisibility(r5)
            r2.setVisibility(r5)
            com.apple.android.music.player.Y0 r4 = r4.f46817b
            boolean r5 = r4.f46295M
            if (r5 == 0) goto L4c
            r4 = 2131232240(0x7f0805f0, float:1.8080584E38)
            r3.setImageResource(r4)
            return
        L4c:
            boolean r5 = r4.f46314x
            r0 = 2131232286(0x7f08061e, float:1.8080677E38)
            if (r5 == 0) goto L5b
            int r1 = r4.f46293H
            if (r1 != 0) goto L5b
            r3.setImageResource(r0)
            return
        L5b:
            r1 = 2131232283(0x7f08061b, float:1.808067E38)
            if (r5 != 0) goto L6c
            int r4 = r4.f46293H
            r5 = 2
            if (r4 != r5) goto L68
            r1 = 2131232281(0x7f080619, float:1.8080667E38)
        L68:
            r3.setImageResource(r1)
            return
        L6c:
            int r4 = r4.f46293H
            r5 = 1
            if (r4 != r5) goto L72
            r0 = r1
        L72:
            r3.setImageResource(r0)
            return
    }
}
