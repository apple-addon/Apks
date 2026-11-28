package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements Z6.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.ArrayList<com.apple.android.music.common.actionsheet.V.a> f40896b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f40897a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.model.BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f40898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f40899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f40900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f40901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f40902e;

        public a(long r2, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
                r1 = this;
                java.lang.String r0 = "pkgName"
                kotlin.jvm.internal.l.g(r6, r0)
                r1.<init>()
                r1.f40898a = r2
                r1.f40899b = r4
                r1.f40900c = r6
                r1.f40901d = r5
                r1.f40902e = r7
                return
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getDescription() {
                r0 = this;
                java.lang.String r0 = r0.f40900c
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final long getFileSize() {
                r2 = this;
                long r0 = r2.f40898a
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final android.graphics.drawable.Drawable getIconDrawable() {
                r5 = this;
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
                r1 = 0
                android.content.pm.PackageManager r2 = r0.getPackageManager()     // Catch: java.lang.Exception -> L49
                java.lang.String r5 = r5.f40900c     // Catch: java.lang.Exception -> L49
                r3 = 128(0x80, float:1.8E-43)
                android.content.pm.ApplicationInfo r5 = r2.getApplicationInfo(r5, r3)     // Catch: java.lang.Exception -> L49
                java.lang.String r3 = "getApplicationInfo(...)"
                kotlin.jvm.internal.l.f(r5, r3)     // Catch: java.lang.Exception -> L49
                android.content.res.Resources r2 = r2.getResourcesForApplication(r5)     // Catch: java.lang.Exception -> L49
                java.lang.String r3 = "getResourcesForApplication(...)"
                kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Exception -> L49
                int r5 = r5.icon     // Catch: java.lang.Exception -> L49
                if (r5 == 0) goto L53
                android.content.res.Resources r3 = r0.getResources()     // Catch: java.lang.Exception -> L49
                android.util.DisplayMetrics r3 = r3.getDisplayMetrics()     // Catch: java.lang.Exception -> L49
                int r3 = r3.densityDpi     // Catch: java.lang.Exception -> L49
                android.graphics.drawable.Drawable r5 = r2.getDrawableForDensity(r5, r3)     // Catch: java.lang.Exception -> L49
                android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Exception -> L49
                r3 = 2131165278(0x7f07005e, float:1.7944769E38)
                int r0 = r0.getDimensionPixelSize(r3)     // Catch: java.lang.Exception -> L49
                android.graphics.drawable.BitmapDrawable r3 = new android.graphics.drawable.BitmapDrawable     // Catch: java.lang.Exception -> L49
                if (r5 == 0) goto L4b
                android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Exception -> L49
                android.graphics.Bitmap r5 = p292o2.b.a(r5, r0, r0, r4)     // Catch: java.lang.Exception -> L49
                goto L4c
            L49:
                r5 = move-exception
                goto L50
            L4b:
                r5 = r1
            L4c:
                r3.<init>(r2, r5)     // Catch: java.lang.Exception -> L49
                return r3
            L50:
                r5.getMessage()
            L53:
                return r1
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getId() {
                r0 = this;
                java.lang.String r0 = r0.f40899b
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.f40901d
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getUrl() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "sharePlatform://refAppDetails?"
                r0.<init>(r1)
                java.lang.String r2 = r2.f40902e
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isImpressionEnabled() {
                r0 = this;
                r0 = 1
                return r0
        }

        public final boolean k(android.content.pm.PackageManager r2) {
                r1 = this;
                r0 = 0
                java.lang.String r1 = r1.f40900c     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L16
                android.content.pm.PackageInfo r1 = r2.getPackageInfo(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L16
                if (r1 == 0) goto Lc
                android.content.pm.ApplicationInfo r2 = r1.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L16
                goto Ld
            Lc:
                r2 = 0
            Ld:
                if (r1 == 0) goto L11
                android.content.pm.ApplicationInfo r1 = r1.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L16
            L11:
                java.util.Objects.toString(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L16
                r1 = 1
                return r1
            L16:
                return r0
        }
    }

    static {
            com.apple.android.music.common.actionsheet.V$a r0 = new com.apple.android.music.common.actionsheet.V$a
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019142(0x7f1407c6, float:1.967661E38)
            java.lang.String r7 = "getString(...)"
            java.lang.String r4 = J3.r.e(r1, r7)
            java.lang.String r3 = "messages"
            java.lang.String r5 = "com.google.android.apps.messaging"
            java.lang.String r6 = "incomingRefApp=com.google.android.apps.messaging"
            r1 = 0
            r0.<init>(r1, r3, r4, r5, r6)
            com.apple.android.music.common.actionsheet.V$a r1 = new com.apple.android.music.common.actionsheet.V$a
            r2 = 2132019151(0x7f1407cf, float:1.9676629E38)
            java.lang.String r12 = J3.r.e(r2, r7)
            java.lang.String r11 = "whatsapp"
            java.lang.String r13 = "com.whatsapp"
            java.lang.String r14 = "incomingRefApp=com.whatsapp"
            r9 = 0
            r8 = r1
            r8.<init>(r9, r11, r12, r13, r14)
            com.apple.android.music.common.actionsheet.V$a r2 = new com.apple.android.music.common.actionsheet.V$a
            r3 = 2132019152(0x7f1407d0, float:1.967663E38)
            java.lang.String r12 = J3.r.e(r3, r7)
            java.lang.String r11 = "whatsapp_status"
            java.lang.String r13 = "com.whatsapp"
            java.lang.String r14 = "incomingRefApp=com.whatsapp"
            r8 = r2
            r8.<init>(r9, r11, r12, r13, r14)
            com.apple.android.music.common.actionsheet.V$a r3 = new com.apple.android.music.common.actionsheet.V$a
            r4 = 2132019146(0x7f1407ca, float:1.9676619E38)
            java.lang.String r12 = J3.r.e(r4, r7)
            java.lang.String r11 = "instagram"
            java.lang.String r13 = "com.instagram.android"
            java.lang.String r14 = "app=music&itscg=50400&itsct=sharing_ig"
            r9 = 15000(0x3a98, double:7.411E-320)
            r8 = r3
            r8.<init>(r9, r11, r12, r13, r14)
            com.apple.android.music.common.actionsheet.V$a r4 = new com.apple.android.music.common.actionsheet.V$a
            r5 = 2132019143(0x7f1407c7, float:1.9676613E38)
            java.lang.String r12 = J3.r.e(r5, r7)
            java.lang.String r11 = "facebook"
            java.lang.String r13 = "com.facebook.katana"
            java.lang.String r14 = "app=music&itscg=50400&itsct=sharing_fb"
            r9 = 20000(0x4e20, double:9.8813E-320)
            r8 = r4
            r8.<init>(r9, r11, r12, r13, r14)
            com.apple.android.music.common.actionsheet.V$a r5 = new com.apple.android.music.common.actionsheet.V$a
            r6 = 2132019149(0x7f1407cd, float:1.9676625E38)
            java.lang.String r12 = J3.r.e(r6, r7)
            java.lang.String r11 = "snapchat"
            java.lang.String r13 = "com.snapchat.android"
            java.lang.String r14 = "app=music&itscg=50400&itsct=sharing_sc"
            r9 = 11000(0x2af8, double:5.4347E-320)
            r8 = r5
            r8.<init>(r9, r11, r12, r13, r14)
            com.apple.android.music.common.actionsheet.V$a[] r0 = new com.apple.android.music.common.actionsheet.V.a[]{r0, r1, r2, r3, r4, r5}
            java.util.ArrayList r0 = p042bi.o.p(r0)
            com.apple.android.music.common.actionsheet.V.f40896b = r0
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            com.apple.android.music.common.actionsheet.V$a r1 = (com.apple.android.music.common.actionsheet.V.a) r1
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.a.c()
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r3 = "getPackageManager(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            boolean r1 = r1.k(r2)
            if (r1 != 0) goto Lbc
            java.lang.String r13 = com.apple.android.music.utils.G.f51104a
            if (r13 == 0) goto Lbc
            com.apple.android.music.common.actionsheet.V$a r8 = new com.apple.android.music.common.actionsheet.V$a
            r1 = 2132019148(0x7f1407cc, float:1.9676623E38)
            java.lang.String r12 = J3.r.e(r1, r7)
            r9 = 0
            java.lang.String r11 = "default.sms"
            java.lang.String r14 = "incomingRefApp=com.google.android.apps.messaging"
            r8.<init>(r9, r11, r12, r13, r14)
            r0.add(r8)
        Lbc:
            return
    }

    public V(android.content.Context r7, java.lang.String r8, java.util.HashSet r9) {
            r6 = this;
            r6.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.f40897a = r0
            if (r7 == 0) goto Lf8
            if (r8 == 0) goto L1d
            java.lang.String r1 = com.apple.android.music.utils.G.f51105b
            java.lang.String r2 = "SHARE_SHEET_TITLE_ID"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.common.actionsheet.W r2 = new com.apple.android.music.common.actionsheet.W
            r2.<init>(r8, r1)
            r0.add(r2)
        L1d:
            android.content.pm.PackageManager r8 = r7.getPackageManager()
            java.lang.String r0 = "getPackageManager(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            java.util.ArrayList<com.apple.android.music.common.actionsheet.V$a> r0 = com.apple.android.music.common.actionsheet.V.f40896b
            java.util.Iterator r0 = r0.iterator()
        L2c:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L97
            java.lang.Object r1 = r0.next()
            com.apple.android.music.common.actionsheet.V$a r1 = (com.apple.android.music.common.actionsheet.V.a) r1
            java.lang.String r3 = r1.f40900c
            boolean r3 = r1.k(r8)
            if (r3 == 0) goto L2c
            if (r9 == 0) goto L4c
            java.lang.String r3 = r1.f40900c
            boolean r3 = r9.contains(r3)
            if (r3 != 0) goto L4c
            goto L2c
        L4c:
            java.lang.String r3 = "facebook"
            java.lang.String r4 = r1.f40899b
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L91
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "com.facebook.stories.ADD_TO_STORY"
            r3.<init>(r4)
            r4 = 2132018523(0x7f14055b, float:1.9675355E38)
            java.lang.String r4 = r7.getString(r4)
            java.lang.String r5 = "com.facebook.platform.extra.APPLICATION_ID"
            r3.putExtra(r5, r4)
            java.lang.String r4 = "interactive_asset_uri"
            java.lang.String r5 = "content://com.apple.android.music.provider/external_files/Android/data/com.apple.android.music/files/dummy.png"
            r3.putExtra(r4, r5)
            java.lang.String r4 = "image/png"
            r3.setType(r4)
            android.net.Uri r4 = android.net.Uri.parse(r5)
            java.lang.String r5 = "com.facebook.katana"
            r7.grantUriPermission(r5, r4, r2)
            android.content.ComponentName r2 = r3.resolveActivity(r8)
            java.util.Objects.toString(r2)
            android.content.ComponentName r2 = r3.resolveActivity(r8)
            if (r2 == 0) goto L2c
            java.util.ArrayList r2 = r6.f40897a
            r2.add(r1)
            goto L2c
        L91:
            java.util.ArrayList r2 = r6.f40897a
            r2.add(r1)
            goto L2c
        L97:
            java.lang.String r7 = "getString(...)"
            if (r9 == 0) goto La4
            java.lang.String r8 = "com.apple.android.music.link.copy"
            boolean r8 = r9.contains(r8)
            if (r8 != 0) goto La4
            goto Lb9
        La4:
            java.util.ArrayList r8 = r6.f40897a
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            r0 = 2132018081(0x7f1403a1, float:1.9674459E38)
            java.lang.String r0 = J3.r.e(r0, r7)
            com.apple.android.music.common.actionsheet.W r1 = new com.apple.android.music.common.actionsheet.W
            java.lang.String r3 = "copyLink"
            r1.<init>(r0, r3)
            r8.add(r1)
        Lb9:
            if (r9 == 0) goto Lc4
            java.lang.String r8 = "com.apple.android.music.link.basic"
            boolean r8 = r9.contains(r8)
            if (r8 != 0) goto Lc4
            goto Ld9
        Lc4:
            java.util.ArrayList r8 = r6.f40897a
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            r0 = 2132018938(0x7f1406fa, float:1.9676197E38)
            java.lang.String r0 = J3.r.e(r0, r7)
            com.apple.android.music.common.actionsheet.W r1 = new com.apple.android.music.common.actionsheet.W
            java.lang.String r3 = "moreOptions"
            r1.<init>(r0, r3)
            r8.add(r1)
        Ld9:
            if (r9 == 0) goto Lf8
            java.lang.String r8 = "com.apple.android.music.report.concern"
            boolean r8 = r9.contains(r8)
            if (r8 != r2) goto Lf8
            java.util.ArrayList r6 = r6.f40897a
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            r8 = 2132019370(0x7f1408aa, float:1.9677073E38)
            java.lang.String r7 = J3.r.e(r8, r7)
            com.apple.android.music.common.actionsheet.W r8 = new com.apple.android.music.common.actionsheet.W
            java.lang.String r9 = "reportConcern"
            r8.<init>(r7, r9)
            r6.add(r8)
        Lf8:
            return
    }

    @Override // Z6.f
    public final void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // Z6.f
    public final com.apple.android.music.model.CollectionItemView clone() {
            r1 = this;
            java.util.ArrayList r1 = r1.f40897a
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            return r1
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ java.lang.Object m17clone() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            return r0
    }

    @Override // Z6.f
    public final java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f40897a
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            return r0
    }

    @Override // Z6.f
    public final int getItemCount() {
            r0 = this;
            java.util.ArrayList r0 = r0.f40897a
            int r0 = r0.size()
            return r0
    }

    @Override // Z6.f
    public final int getItemPosition(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f40897a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = r1.indexOf(r2)
            return r1
    }

    @Override // Z6.f
    public final boolean isGroupedCollectionItemDataSource() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z6.f
    public final void removeItemAt(int r1) {
            r0 = this;
            return
    }

    @Override // Z6.f
    public final void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }
}
