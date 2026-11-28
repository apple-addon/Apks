package p244lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.apple.android.music.common.C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int b(int r3) {
            r2 = this;
            r2 = 316(0x13c, float:4.43E-43)
            if (r3 == r2) goto L53
            r2 = 322(0x142, float:4.51E-43)
            if (r3 == r2) goto L4f
            r2 = 332(0x14c, float:4.65E-43)
            r0 = 2131559332(0x7f0d03a4, float:1.8744005E38)
            if (r3 == r2) goto L4e
            r2 = 345(0x159, float:4.83E-43)
            r1 = 2131560302(0x7f0d076e, float:1.8745972E38)
            if (r3 == r2) goto L4d
            r2 = 385(0x181, float:5.4E-43)
            if (r3 == r2) goto L4d
            r2 = 387(0x183, float:5.42E-43)
            if (r3 == r2) goto L49
            r2 = 391(0x187, float:5.48E-43)
            if (r3 == r2) goto L4f
            r2 = 402(0x192, float:5.63E-43)
            if (r3 == r2) goto L45
            r2 = 407(0x197, float:5.7E-43)
            if (r3 == r2) goto L41
            r2 = 2131560293(0x7f0d0765, float:1.8745954E38)
            switch(r3) {
                case 326: goto L3d;
                case 327: goto L3c;
                case 328: goto L4e;
                default: goto L30;
            }
        L30:
            switch(r3) {
                case 9000: goto L39;
                case 9001: goto L38;
                case 9002: goto L37;
                default: goto L33;
            }
        L33:
            r2 = 2131558932(0x7f0d0214, float:1.8743194E38)
            return r2
        L37:
            return r0
        L38:
            return r2
        L39:
            r2 = 2131560294(0x7f0d0766, float:1.8745956E38)
        L3c:
            return r2
        L3d:
            r2 = 2131560298(0x7f0d076a, float:1.8745964E38)
            return r2
        L41:
            r2 = 2131559593(0x7f0d04a9, float:1.8744534E38)
            return r2
        L45:
            r2 = 2131559330(0x7f0d03a2, float:1.8744E38)
            return r2
        L49:
            r2 = 2131560301(0x7f0d076d, float:1.874597E38)
            return r2
        L4d:
            return r1
        L4e:
            return r0
        L4f:
            r2 = 2131559387(0x7f0d03db, float:1.8744117E38)
            return r2
        L53:
            r2 = 2131560236(0x7f0d072c, float:1.8745839E38)
            return r2
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r5, com.apple.android.music.model.CollectionItemView r6) {
            r4 = this;
            boolean r4 = r6 instanceof com.apple.android.music.model.PageModule
            r5 = 0
            if (r4 == 0) goto L93
            com.apple.android.music.model.PageModule r6 = (com.apple.android.music.model.PageModule) r6
            int r4 = r6.getKind()
            r0 = 326(0x146, float:4.57E-43)
            r1 = 9
            r2 = 9001(0x2329, float:1.2613E-41)
            if (r4 == r0) goto L45
            r0 = 327(0x147, float:4.58E-43)
            if (r4 == r0) goto L45
            r0 = 388(0x184, float:5.44E-43)
            if (r4 == r0) goto L21
            r0 = 401(0x191, float:5.62E-43)
            if (r4 == r0) goto L45
            goto L92
        L21:
            java.util.List r0 = r6.getContentItems()
            int r0 = r0.size()
            if (r0 == 0) goto L44
            java.util.List r0 = r6.getContentItems()
            java.lang.Object r5 = r0.get(r5)
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            int r5 = r5.getContentType()
            if (r5 != r1) goto L44
            com.apple.android.music.model.PageModule$DisplayType r5 = r6.getDisplayType()
            com.apple.android.music.model.PageModule$DisplayType r6 = com.apple.android.music.model.PageModule.DisplayType.COMPACT
            if (r5 != r6) goto L44
            goto L92
        L44:
            return r2
        L45:
            java.util.List r0 = r6.getContentItems()
            int r0 = r0.size()
            if (r0 == 0) goto L92
            java.util.List r0 = r6.getContentItems()
            java.lang.Object r0 = r0.get(r5)
            if (r0 == 0) goto L92
            java.util.List r0 = r6.getContentItems()
            java.lang.Object r5 = r0.get(r5)
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            int r5 = r5.getContentType()
            com.apple.android.music.model.PageModule$DisplayType r0 = r6.getDisplayType()
            com.apple.android.music.model.PageModule$DisplayType r3 = com.apple.android.music.model.PageModule.DisplayType.EXPANDED
            if (r0 != r3) goto L78
            r0 = 3
            if (r5 == r0) goto L75
            r0 = 4
            if (r5 != r0) goto L78
        L75:
            r4 = 9000(0x2328, float:1.2612E-41)
            return r4
        L78:
            if (r5 != r1) goto L81
            com.apple.android.music.model.PageModule$DisplayType r6 = r6.getDisplayType()
            if (r6 != r3) goto L81
            return r2
        L81:
            r6 = 6
            if (r5 == r6) goto L90
            r6 = 11
            if (r5 == r6) goto L90
            r6 = 12
            if (r5 == r6) goto L90
            r6 = 10
            if (r5 != r6) goto L92
        L90:
            r4 = 9002(0x232a, float:1.2614E-41)
        L92:
            return r4
        L93:
            return r5
    }
}
