package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.common.E0 f40437a = null;

    static {
            com.apple.android.music.common.E0 r0 = new com.apple.android.music.common.E0
            r0.<init>()
            com.apple.android.music.common.E0.f40437a = r0
            return
    }

    public static android.content.Intent a(com.apple.android.music.common.E0 r6, java.lang.String r7, android.app.Activity r8, java.io.File r9) {
            r6.getClass()
            java.lang.String r6 = r8.getPackageName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            java.lang.String r6 = ".provider"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            android.net.Uri r6 = androidx.core.content.FileProvider.d(r8, r9, r6)
            int r9 = r7.hashCode()
            r0 = 0
            java.lang.String r1 = "com.whatsapp"
            java.lang.String r2 = "android.intent.action.SEND"
            java.lang.String r3 = "android.intent.extra.STREAM"
            java.lang.String r4 = "image/*"
            r5 = 1
            switch(r9) {
                case -1837180097: goto L115;
                case -462094004: goto Lfa;
                case -438078420: goto Lf1;
                case 28903346: goto Lcb;
                case 284397090: goto L79;
                case 497130182: goto L4f;
                case 1934780818: goto L2f;
                default: goto L2d;
            }
        L2d:
            goto L11d
        L2f:
            java.lang.String r8 = "whatsapp"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L39
            goto L11d
        L39:
            if (r6 != 0) goto L3d
            goto L123
        L3d:
            android.content.Intent r7 = new android.content.Intent
            r7.<init>(r2)
            r7.setPackage(r1)
            r7.setType(r4)
            r7.putExtra(r3, r6)
            r7.setFlags(r5)
            return r7
        L4f:
            java.lang.String r9 = "facebook"
            boolean r7 = r7.equals(r9)
            if (r7 != 0) goto L59
            goto L11d
        L59:
            android.content.Intent r7 = new android.content.Intent
            java.lang.String r9 = "com.facebook.stories.ADD_TO_STORY"
            r7.<init>(r9)
            r9 = 2132018523(0x7f14055b, float:1.9675355E38)
            java.lang.String r8 = r8.getString(r9)
            java.lang.String r9 = "com.facebook.platform.extra.APPLICATION_ID"
            r7.putExtra(r9, r8)
            if (r6 == 0) goto L123
            r7.setDataAndType(r6, r4)
            android.content.Intent r6 = r7.setFlags(r5)
            kotlin.jvm.internal.l.d(r6)
            return r7
        L79:
            java.lang.String r9 = "snapchat"
            boolean r7 = r7.equals(r9)
            if (r7 != 0) goto L83
            goto L11d
        L83:
            android.content.Intent r7 = new android.content.Intent
            r7.<init>()
            r7.setAction(r2)
            java.lang.String r9 = "com.snapchat.android"
            r7.setPackage(r9)
            r9 = 2132019821(0x7f140a6d, float:1.9677988E38)
            java.lang.String r9 = r8.getString(r9)
            java.lang.String r1 = "CLIENT_ID"
            r7.putExtra(r1, r9)
            java.lang.String r9 = "snapchat://creativekit/preview"
            android.net.Uri r9 = android.net.Uri.parse(r9)
            r7.setDataAndType(r9, r4)
            r9 = 335544320(0x14000000, float:6.4623485E-27)
            r7.setFlags(r9)
            android.content.Intent r9 = new android.content.Intent
            r9.<init>()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto Lb8
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lba
        Lb8:
            r1 = 1073741824(0x40000000, float:2.0)
        Lba:
            r2 = 100
            android.app.PendingIntent r8 = android.app.PendingIntent.getActivity(r8, r2, r9, r1)
            java.lang.String r9 = "RESULT_INTENT"
            r7.putExtra(r9, r8)
            if (r6 == 0) goto L123
            r7.putExtra(r3, r6)
            return r7
        Lcb:
            java.lang.String r9 = "instagram"
            boolean r7 = r7.equals(r9)
            if (r7 != 0) goto Ld4
            goto L11d
        Ld4:
            android.content.Intent r7 = new android.content.Intent
            java.lang.String r9 = "com.instagram.share.ADD_TO_STORY"
            r7.<init>(r9)
            java.lang.String r8 = r8.getPackageName()
            java.lang.String r9 = "source_application"
            r7.putExtra(r9, r8)
            if (r6 == 0) goto L123
            r7.setDataAndType(r6, r4)
            android.content.Intent r6 = r7.setFlags(r5)
            kotlin.jvm.internal.l.d(r6)
            return r7
        Lf1:
            java.lang.String r8 = "default.sms"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L103
            goto L11d
        Lfa:
            java.lang.String r8 = "messages"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L103
            goto L11d
        L103:
            if (r6 != 0) goto L106
            goto L123
        L106:
            android.content.Intent r7 = new android.content.Intent
            r7.<init>(r2)
            r7.putExtra(r3, r6)
            r7.addFlags(r5)
            r7.setType(r4)
            return r7
        L115:
            java.lang.String r9 = "whatsapp_status"
            boolean r7 = r7.equals(r9)
            if (r7 != 0) goto L121
        L11d:
            C3.C0993k.e()
            return r0
        L121:
            if (r6 != 0) goto L124
        L123:
            return r0
        L124:
            android.content.Intent r7 = new android.content.Intent
            java.lang.String r9 = "android.intent.action.VIEW"
            r7.<init>(r9)
            java.lang.String r9 = "https://wa.me/status"
            android.net.Uri r9 = android.net.Uri.parse(r9)
            r7.setData(r9)
            java.lang.String r9 = r8.getPackageName()
            java.lang.String r0 = "source_app_package_name"
            r7.putExtra(r0, r9)
            r7.setPackage(r1)
            java.lang.String r9 = "share_type"
            java.lang.String r0 = "SHARE_TO_STATUS"
            r7.putExtra(r9, r0)
            r7.setFlags(r5)
            if (r6 == 0) goto L152
            r7.putExtra(r3, r6)
            r8.grantUriPermission(r1, r6, r5)
        L152:
            return r7
    }

    public static void b(android.content.Context r2, java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.length()
            if (r0 != 0) goto L11
            goto L5d
        L11:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.SEND"
            r0.<init>(r1)
            java.lang.String r1 = "text/plain"
            r0.setType(r1)
            java.lang.String r1 = "android.intent.extra.TEXT"
            r0.putExtra(r1, r3)
            java.lang.String r1 = "sms_body"
            r0.putExtra(r1, r3)
            java.lang.String r1 = "label"
            android.content.ClipData r3 = android.content.ClipData.newPlainText(r1, r3)
            r0.setClipData(r3)
            android.content.res.Resources r3 = r2.getResources()
            r1 = 2132019620(0x7f1409a4, float:1.967758E38)
            java.lang.String r3 = r3.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            android.content.Intent r3 = android.content.Intent.createChooser(r0, r3)
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r3.addFlags(r1)
            android.content.pm.PackageManager r1 = r2.getPackageManager()
            android.content.ComponentName r0 = r0.resolveActivity(r1)
            if (r0 == 0) goto L5d
            r2.startActivity(r3)
            if (r4 != 0) goto L5a
            java.lang.String r4 = "share"
        L5a:
            com.apple.android.music.metrics.b.L(r2, r4)
        L5d:
            return
    }
}
