package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p037bd.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p015ad.h f40459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String[] f40460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.CustomImageView f40461c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.apple.android.music.common.views.InterfaceC3539f0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f40462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f40463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f40464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.H f40465d;

        public a(com.apple.android.music.common.H r1, java.util.ArrayList r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f40465d = r1
                r0.f40462a = r2
                r0.f40463b = r3
                r0.f40464c = r4
                return
        }

        @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
        public final void c() {
                r1 = this;
                com.apple.android.music.common.H r1 = r1.f40465d
                com.apple.android.music.common.CustomImageView r1 = r1.f40461c
                r0 = 0
                r1.setExtraImageLoadCallback(r0)
                return
        }

        @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
        public final void d(android.graphics.Bitmap r7) {
                r6 = this;
                com.apple.android.music.common.H r0 = r6.f40465d
                com.apple.android.music.common.CustomImageView r1 = r0.f40461c
                r2 = 0
                r1.setExtraImageLoadCallback(r2)
                com.apple.android.music.common.CustomImageView r1 = r0.f40461c
                android.content.Context r1 = r1.getContext()
                com.bumptech.glide.c r1 = com.bumptech.glide.c.a(r1)
                Lc.b r1 = r1.f52344a
                Rc.e r7 = Rc.C1885e.d(r1, r7)
                java.util.ArrayList r1 = r6.f40462a
                java.util.Iterator r1 = r1.iterator()
            L1e:
                boolean r2 = r1.hasNext()
                com.apple.android.music.common.CustomImageView r3 = r0.f40461c
                if (r2 == 0) goto L39
                java.lang.Object r2 = r1.next()
                Rc.f r2 = (Rc.f) r2
                android.content.Context r3 = r3.getContext()
                int r4 = r6.f40463b
                int r5 = r6.f40464c
                Kc.v r7 = r2.a(r3, r7, r4, r5)
                goto L1e
            L39:
                java.lang.Object r6 = r7.get()
                android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
                r3.setImageBitmap(r6)
                return
        }

        @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
        public final void invalidate(int r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }
    }

    public H(com.apple.android.music.common.CustomImageView r1, p015ad.h r2, java.lang.String[] r3) {
            r0 = this;
            r0.<init>()
            r0.f40461c = r1
            r0.f40459a = r2
            r0.f40460b = r3
            return
    }

    @Override // p037bd.h
    public final void c(int r5, int r6) {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            ad.h r1 = r4.f40459a
            ed.b r1 = r1.f29006y
            java.util.Collection r1 = r1.values()
            F.a$e r1 = (F.C1093a.e) r1
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L29
            java.lang.Object r2 = r1.next()
            Ic.m r2 = (Ic.m) r2
            boolean r3 = r2 instanceof Rc.f
            if (r3 == 0) goto L13
            Rc.f r2 = (Rc.f) r2
            r0.add(r2)
            goto L13
        L29:
            boolean r1 = r0.isEmpty()
            com.apple.android.music.common.CustomImageView r2 = r4.f40461c
            if (r1 != 0) goto L39
            com.apple.android.music.common.H$a r1 = new com.apple.android.music.common.H$a
            r1.<init>(r4, r0, r5, r6)
            r2.setExtraImageLoadCallback(r1)
        L39:
            com.apple.android.music.common.views.f0 r0 = r2.getFourUpLayer()
            java.lang.String[] r4 = r4.f40460b
            r0.b(r2, r5, r6, r4)
            return
    }
}
