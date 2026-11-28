package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements Dh.c<com.apple.android.mediaservices.utils.b<java.io.File>, com.apple.android.mediaservices.utils.b<java.io.File>, com.apple.android.mediaservices.utils.b<android.content.Intent>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f51253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f51254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f51256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.p0 f51257e;

    public e1(android.content.Context r1, com.apple.android.music.common.views.p0 r2, com.apple.android.music.model.CollectionItemView r3, com.apple.android.music.model.CollectionItemView r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.f51253a = r1
            r0.f51254b = r3
            r0.f51255c = r5
            r0.f51256d = r4
            r0.f51257e = r2
            return
    }

    @Override // Dh.c
    public final com.apple.android.mediaservices.utils.b<android.content.Intent> apply(com.apple.android.mediaservices.utils.b<java.io.File> r20, com.apple.android.mediaservices.utils.b<java.io.File> r21) throws java.lang.Throwable {
            r19 = this;
            r0 = r19
            r1 = r20
            com.apple.android.mediaservices.utils.b r1 = (com.apple.android.mediaservices.utils.b) r1
            r2 = r21
            com.apple.android.mediaservices.utils.b r2 = (com.apple.android.mediaservices.utils.b) r2
            boolean r3 = r1.b()
            if (r3 != 0) goto L201
            com.apple.android.music.model.CollectionItemView r3 = r0.f51254b
            java.lang.String r4 = r3.getId()
            java.lang.String r5 = "instagram"
            boolean r6 = r5.equals(r4)
            android.content.Context r7 = r0.f51253a
            java.lang.String r8 = "com.snapchat.android"
            java.lang.String r9 = "com.whatsapp"
            java.lang.String r10 = "whatsapp_status"
            r11 = 1
            java.lang.String r12 = "facebook"
            if (r6 == 0) goto L31
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r6 = "com.instagram.share.ADD_TO_STORY"
            r4.<init>(r6)
            goto La5
        L31:
            boolean r6 = r12.equals(r4)
            if (r6 == 0) goto L4e
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r6 = "com.facebook.stories.ADD_TO_STORY"
            r4.<init>(r6)
            r6 = 2132018523(0x7f14055b, float:1.9675355E38)
            java.lang.String r6 = r7.getString(r6)
            java.lang.String r13 = "com.facebook.platform.extra.APPLICATION_ID"
            r4.putExtra(r13, r6)
            r4.setFlags(r11)
            goto La5
        L4e:
            boolean r4 = r10.equals(r4)
            if (r4 == 0) goto L7e
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            java.lang.String r6 = "android.intent.action.VIEW"
            r4.setAction(r6)
            java.lang.String r6 = "https://wa.me/status"
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r4.setData(r6)
            java.lang.String r6 = "source_app_package_name"
            java.lang.String r13 = r7.getPackageName()
            r4.putExtra(r6, r13)
            r4.setPackage(r9)
            java.lang.String r6 = "share_type"
            java.lang.String r13 = "SHARE_TO_STATUS"
            r4.putExtra(r6, r13)
            r4.setFlags(r11)
            goto La5
        L7e:
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            java.lang.String r6 = "android.intent.action.SEND"
            r4.setAction(r6)
            r6 = 2132019821(0x7f140a6d, float:1.9677988E38)
            java.lang.String r6 = r7.getString(r6)
            java.lang.String r13 = "CLIENT_ID"
            r4.putExtra(r13, r6)
            r4.setPackage(r8)
            java.lang.String r6 = "snapchat://creativekit/preview/1"
            android.net.Uri r6 = android.net.Uri.parse(r6)
            java.lang.String r13 = "image/*"
            r4.setDataAndType(r6, r13)
            r4.setFlags(r11)
        La5:
            boolean r6 = r2.b()
            java.lang.String r13 = "&ls"
            java.lang.String r14 = "com.instagram.android"
            com.apple.android.music.model.CollectionItemView r15 = r0.f51256d
            java.lang.String r11 = r0.f51255c
            r16 = r1
            java.lang.String r1 = "snapchat"
            r21 = r2
            java.lang.String r2 = ".provider"
            if (r6 != 0) goto L13b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            android.content.Context r17 = r7.getApplicationContext()
            r18 = r11
            java.lang.String r11 = r17.getPackageName()
            r6.append(r11)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            java.lang.Object r11 = r21.a()
            java.io.File r11 = (java.io.File) r11
            android.net.Uri r6 = androidx.core.content.FileProvider.d(r7, r11, r6)
            java.lang.String r11 = r3.getId()
            boolean r17 = r5.equals(r11)
            if (r17 != 0) goto Lee
            boolean r17 = r12.equals(r11)
            if (r17 == 0) goto Lf2
        Lee:
            r21 = r15
            r11 = 1
            goto L128
        Lf2:
            boolean r17 = r1.equals(r11)
            r21 = r15
            java.lang.String r15 = "android.intent.extra.STREAM"
            if (r17 == 0) goto L11a
            r4.putExtra(r15, r6)
            r11 = 1
            r7.grantUriPermission(r8, r6, r11)
            if (r18 == 0) goto L108
            r11 = r18
            goto L114
        L108:
            java.lang.String r11 = r21.getUrl()
            java.lang.String r11 = com.apple.android.music.utils.f1.a(r11, r3)
            java.lang.String r11 = r11.concat(r13)
        L114:
            java.lang.String r15 = "attachmentUrl"
            r4.putExtra(r15, r11)
            goto L133
        L11a:
            boolean r11 = r10.equals(r11)
            if (r11 == 0) goto L133
            r4.putExtra(r15, r6)
            r11 = 1
            r7.grantUriPermission(r9, r6, r11)
            goto L133
        L128:
            r4.setFlags(r11)
            java.lang.String r15 = "image/png"
            r4.setDataAndType(r6, r15)
            r7.grantUriPermission(r14, r6, r11)
        L133:
            int r11 = com.apple.android.music.utils.f1.f51264a
            if (r6 == 0) goto L141
            r6.toString()
            goto L141
        L13b:
            r18 = r11
            r21 = r15
            int r6 = com.apple.android.music.utils.f1.f51264a
        L141:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            android.content.Context r11 = r7.getApplicationContext()
            java.lang.String r11 = r11.getPackageName()
            r6.append(r11)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            java.lang.Object r6 = r16.a()
            java.io.File r6 = (java.io.File) r6
            android.net.Uri r2 = androidx.core.content.FileProvider.d(r7, r6, r2)
            java.lang.String r6 = r3.getId()
            com.apple.android.music.common.views.p0 r0 = r0.f51257e
            java.util.Objects.toString(r2)
            boolean r5 = r5.equals(r6)
            java.lang.String r11 = "content_url"
            java.lang.String r15 = "interactive_asset_uri"
            if (r5 == 0) goto L198
            r4.putExtra(r15, r2)
            r0 = 1
            r7.grantUriPermission(r14, r2, r0)
            if (r18 == 0) goto L181
            r0 = r18
            goto L18d
        L181:
            java.lang.String r0 = r21.getUrl()
            java.lang.String r0 = com.apple.android.music.utils.f1.a(r0, r3)
            java.lang.String r0 = r0.concat(r13)
        L18d:
            r4.putExtra(r11, r0)
            java.lang.String r0 = "source_application"
            java.lang.String r1 = "com.apple.android.music"
            r4.putExtra(r0, r1)
            goto L204
        L198:
            boolean r5 = r12.equals(r6)
            if (r5 == 0) goto L1bc
            r4.putExtra(r15, r2)
            java.lang.String r0 = "com.facebook.katana"
            r1 = 1
            r7.grantUriPermission(r0, r2, r1)
            if (r18 == 0) goto L1ac
            r0 = r18
            goto L1b8
        L1ac:
            java.lang.String r0 = r21.getUrl()
            java.lang.String r0 = com.apple.android.music.utils.f1.a(r0, r3)
            java.lang.String r0 = r0.concat(r13)
        L1b8:
            r4.putExtra(r11, r0)
            goto L204
        L1bc:
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L1f1
            r11 = 1
            r7.grantUriPermission(r8, r2, r11)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r3 = "uri"
            r1.put(r3, r2)     // Catch: org.json.JSONException -> L1ec
            java.lang.String r2 = "width"
            int r3 = r0.getWidth()     // Catch: org.json.JSONException -> L1ec
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L1ec
            java.lang.String r2 = "height"
            int r0 = r0.getHeight()     // Catch: org.json.JSONException -> L1ec
            r1.put(r2, r0)     // Catch: org.json.JSONException -> L1ec
            java.lang.String r0 = "sticker"
            java.lang.String r1 = r1.toString()     // Catch: org.json.JSONException -> L1ec
            r4.putExtra(r0, r1)     // Catch: org.json.JSONException -> L1ec
            goto L204
        L1ec:
            r0 = move-exception
            r0.printStackTrace()
            goto L204
        L1f1:
            boolean r0 = r10.equals(r6)
            if (r0 == 0) goto L204
            java.lang.String r0 = "foreground_media"
            r4.putExtra(r0, r2)
            r11 = 1
            r7.grantUriPermission(r9, r2, r11)
            goto L204
        L201:
            int r0 = com.apple.android.music.utils.f1.f51264a
            r4 = 0
        L204:
            com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
            r0.<init>(r4)
            return r0
    }
}
