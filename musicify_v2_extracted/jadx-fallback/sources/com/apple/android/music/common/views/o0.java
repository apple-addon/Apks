package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class o0 extends com.apple.android.music.common.views.p0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f42621h = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f42622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.Bitmap f42623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f42624g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Dh.g<java.lang.Boolean, com.apple.android.mediaservices.utils.b<java.io.File>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f42625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.o0 f42626b;

        public a(com.apple.android.music.common.views.o0 r1, android.content.Context r2) {
                r0 = this;
                r0.<init>()
                r0.f42626b = r1
                r0.f42625a = r2
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final com.apple.android.mediaservices.utils.b<java.io.File> mo3apply(java.lang.Boolean r19) throws java.lang.Throwable {
                r18 = this;
                r0 = r18
                r1 = r19
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                int r2 = com.apple.android.music.common.views.o0.f42621h
                com.apple.android.music.common.views.o0 r2 = r0.f42626b
                boolean r3 = r2.f42622e
                boolean r1 = r1.booleanValue()
                r3 = 0
                if (r1 != 0) goto L19
                com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
                r0.<init>(r3)
                return r0
            L19:
                android.content.Context r9 = r0.f42625a
                int r0 = com.apple.android.music.utils.f1.f51264a
                android.content.res.Resources r0 = r9.getResources()
                android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                int r0 = r0.widthPixels
                com.apple.android.music.model.CollectionItemView r1 = r2.f42624g
                if (r1 == 0) goto L68
                java.lang.String r1 = r1.getId()
                java.lang.String r4 = "instagram"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L68
                r1 = 720(0x2d0, float:1.009E-42)
                if (r0 <= r1) goto L5e
                int r1 = r0 * 18
                float r1 = (float) r1
                r4 = 1091567616(0x41100000, float:9.0)
                float r1 = r1 / r4
                int r1 = java.lang.Math.round(r1)
                android.content.res.Resources r5 = r9.getResources()
                android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
                int r5 = r5.heightPixels
                if (r1 <= r5) goto L65
                int r1 = r0 * 16
                float r1 = (float) r1
                float r1 = r1 / r4
                int r1 = java.lang.Math.round(r1)
                int r1 = java.lang.Math.min(r5, r1)
                goto L65
            L5e:
                r0 = 1280(0x500, float:1.794E-42)
                r17 = r1
                r1 = r0
                r0 = r17
            L65:
                r5 = r0
                r6 = r1
                goto L73
            L68:
                android.content.res.Resources r1 = r9.getResources()
                android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
                int r1 = r1.heightPixels
                goto L65
            L73:
                boolean r0 = r2.f42622e
                if (r0 == 0) goto L7d
                com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
                r0.<init>(r3)
                return r0
            L7d:
                android.graphics.Bitmap r0 = r2.f42623f
                float r1 = com.apple.android.music.player.LyricsBackgroundLayerView.f46044b0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r4 = 24
                float r4 = (float) r4
                r7 = 1148846080(0x447a0000, float:1000.0)
                float r10 = r7 / r4
                android.content.res.Resources r4 = r9.getResources()
                r7 = 2131166494(0x7f07051e, float:1.7947235E38)
                float r4 = r4.getDimension(r7)
                r7 = 1073741824(0x40000000, float:2.0)
                float r4 = r4 / r7
                int r4 = java.lang.Math.round(r4)
                com.google.android.renderscript.Toolkit r7 = com.google.android.renderscript.Toolkit.f55374a
                java.lang.String r7 = "inputBitmap"
                kotlin.jvm.internal.l.g(r0, r7)
                android.graphics.Bitmap r4 = com.google.android.renderscript.Toolkit.b(r0, r4, r4)
                r4.getWidth()
                r4.getHeight()
                r7 = 0
            Lb2:
                r11 = 1
                int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                if (r0 >= 0) goto Ldb
                android.graphics.Bitmap r0 = com.apple.android.music.player.LyricsBackgroundLayerView.b(r4, r5, r6, r7, r9)
                r1.add(r0)
                int r0 = java.lang.Math.round(r10)
                long r11 = (long) r0
                long r7 = r7 + r11
                long r11 = android.os.Debug.getNativeHeapSize()
                long r13 = android.os.Debug.getNativeHeapFreeSize()
                long r13 = r11 - r13
                r15 = 100
                long r13 = r13 * r15
                float r0 = (float) r13
                float r11 = (float) r11
                float r0 = r0 / r11
                r11 = 1120272384(0x42c60000, float:99.0)
                int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
                if (r0 <= 0) goto Lb2
            Ldb:
                int r0 = com.apple.android.music.common.views.o0.f42621h
                android.util.DisplayMetrics r0 = com.apple.android.music.utils.f1.g()
                int r0 = r0.densityDpi
                boolean r0 = r1.isEmpty()
                if (r0 == 0) goto Lef
                com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
                r0.<init>(r3)
                return r0
            Lef:
                java.io.File r0 = r9.getExternalFilesDir(r3)
                java.io.File r4 = new java.io.File
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r0 = r0.getAbsolutePath()
                r5.append(r0)
                java.lang.String r0 = "/"
                r5.append(r0)
                java.lang.String r0 = r2.getBitmapName()
                r5.append(r0)
                java.lang.String r0 = r5.toString()
                r4.<init>(r0)
                r4.getAbsolutePath()
                boolean r0 = r2.f42622e
                if (r0 == 0) goto L121
                com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
                r0.<init>(r3)
                return r0
            L121:
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L146 java.io.FileNotFoundException -> L148
                r2.<init>(r4)     // Catch: java.lang.Throwable -> L146 java.io.FileNotFoundException -> L148
                r0 = 0
                java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L143 java.io.FileNotFoundException -> L149
                android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: java.lang.Throwable -> L143 java.io.FileNotFoundException -> L149
                android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L143 java.io.FileNotFoundException -> L149
                r5 = 100
                r0.compress(r1, r5, r2)     // Catch: java.lang.Throwable -> L143 java.io.FileNotFoundException -> L149
                r2.flush()     // Catch: java.lang.Throwable -> L143 java.io.FileNotFoundException -> L149
                r2.close()     // Catch: java.lang.Throwable -> L143 java.io.FileNotFoundException -> L149
                com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b     // Catch: java.lang.Throwable -> L143 java.io.FileNotFoundException -> L149
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L143 java.io.FileNotFoundException -> L149
                r2.close()
                return r0
            L143:
                r0 = move-exception
                r3 = r2
                goto L154
            L146:
                r0 = move-exception
                goto L154
            L148:
                r2 = r3
            L149:
                com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b     // Catch: java.lang.Throwable -> L143
                r0.<init>(r3)     // Catch: java.lang.Throwable -> L143
                if (r2 == 0) goto L153
                r2.close()
            L153:
                return r0
            L154:
                if (r3 == 0) goto L159
                r3.close()
            L159:
                throw r0
        }
    }

    public o0(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // com.apple.android.music.common.views.p0, com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void d(android.graphics.Bitmap r1) {
            r0 = this;
            r0.f42623f = r1
            super.d(r1)
            return
    }

    @Override // com.apple.android.music.common.views.p0
    public java.lang.String getBitmapName() {
            r0 = this;
            java.lang.String r0 = "stickerBackground.png"
            return r0
    }

    @Override // com.apple.android.music.common.views.p0
    public int getLayoutRes() {
            r0 = this;
            r0 = 2131559370(0x7f0d03ca, float:1.8744082E38)
            return r0
    }

    public void setSharePlatform(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.f42624g = r1
            return
    }
}
