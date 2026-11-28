package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f51139a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.HashSet f51140b = null;

    static {
            java.lang.String r0 = "studentVerified"
            java.lang.String r0 = r0.toLowerCase()
            com.apple.android.music.utils.J0.f51139a = r0
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String r11 = "strict-transport-security"
            java.lang.String r12 = "vary"
            java.lang.String r1 = "age"
            java.lang.String r2 = "cache-control"
            java.lang.String r3 = "cdnuuid"
            java.lang.String r4 = "content-encoding"
            java.lang.String r5 = "content-length"
            java.lang.String r6 = "content-type"
            java.lang.String r7 = "date"
            java.lang.String r8 = "etag"
            java.lang.String r9 = "last-modified"
            java.lang.String r10 = "server"
            java.lang.String r13 = "via"
            java.lang.String r14 = "x-cache"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            com.apple.android.music.utils.J0.f51140b = r0
            return
    }

    public J0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.util.HashMap a(com.apple.android.music.storeapi.modelprivate.Response r5) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.apple.android.music.storeapi.modelprivate.Headers r5 = r5.getHeaders()
            java.util.Iterator r5 = r5.iterator()
        Ld:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L41
            java.lang.Object r1 = r5.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r1.getSecond()
            if (r3 == 0) goto L2e
            java.lang.Object r1 = r1.getSecond()
            java.lang.String r1 = r1.toString()
            goto L2f
        L2e:
            r1 = 0
        L2f:
            if (r1 == 0) goto Ld
            java.util.HashSet r3 = com.apple.android.music.utils.J0.f51140b
            java.lang.String r4 = r2.toLowerCase()
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto Ld
            r0.put(r2, r1)
            goto Ld
        L41:
            r0.toString()
            return r0
    }

    public static int b(java.lang.String r1) {
            java.lang.String r0 = "goslo"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc
            r1 = 2131363341(0x7f0a060d, float:1.8346488E38)
            goto L68
        Lc:
            java.lang.String r0 = "subscriptionoffers"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L18
            r1 = 2131363937(0x7f0a0861, float:1.8347697E38)
            goto L68
        L18:
            java.lang.String r0 = "subscribe"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            java.lang.String r0 = "student"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            java.lang.String r0 = "studentsubscriptionoffers"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            java.lang.String r0 = "upsell"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            java.lang.String r0 = "contextualUpsell"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            java.lang.String r0 = "sonosauth"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            java.lang.String r0 = "studentreverification"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            java.lang.String r0 = com.apple.android.music.utils.J0.f51139a
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L65
            java.lang.String r0 = "sdk_upsell"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L61
            goto L65
        L61:
            r1 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            goto L68
        L65:
            r1 = 2131363340(0x7f0a060c, float:1.8346486E38)
        L68:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r0.getResourceName(r1)
            return r1
    }

    public static android.os.Bundle c(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "splash"
            java.lang.String r2 = "upsell"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2c
            java.lang.String r1 = "startEnterTransition"
            r3 = 2130772051(0x7f010053, float:1.714721E38)
            r0.putInt(r1, r3)
            java.lang.String r1 = "startExitTransition"
            r3 = 2130771982(0x7f01000e, float:1.714707E38)
            r0.putInt(r1, r3)
            java.lang.String r1 = "finishEnterTransition"
            r0.putInt(r1, r3)
            java.lang.String r1 = "finishExitTransition"
            r3 = 2130772047(0x7f01004f, float:1.7147201E38)
            r0.putInt(r1, r3)
        L2c:
            if (r4 == 0) goto L34
            java.lang.String r5 = "bag_key"
            r0.putString(r5, r4)
            goto L3b
        L34:
            if (r5 == 0) goto L3b
            java.lang.String r1 = "url"
            r0.putString(r1, r5)
        L3b:
            java.lang.String r5 = "page_context"
            r0.putString(r5, r2)
            java.lang.String r5 = "page_type"
            r0.putString(r5, r4)
            java.lang.String r4 = "current_tab"
            r0.putString(r4, r6)
            java.lang.String r4 = "platform_data"
            r5 = 0
            r0.putString(r4, r5)
            return r0
    }

    public static android.content.Intent d(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.util.HashMap r10) {
            if (r7 != 0) goto L4
            java.lang.String r7 = "splash"
        L4:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r10 == 0) goto L4b
            java.lang.String r1 = "reason"
            boolean r2 = r10.containsKey(r1)
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r10.remove(r1)
            java.lang.String r2 = (java.lang.String) r2
            r0.putString(r1, r2)
        L1c:
            boolean r1 = r10.isEmpty()
            if (r1 != 0) goto L4b
            java.util.Set r1 = r10.keySet()
            java.util.Iterator r1 = r1.iterator()
        L2a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L46
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r10.get(r2)     // Catch: java.io.UnsupportedEncodingException -> L2a
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.io.UnsupportedEncodingException -> L2a
            java.lang.String r4 = "UTF-8"
            java.lang.String r3 = java.net.URLEncoder.encode(r3, r4)     // Catch: java.io.UnsupportedEncodingException -> L2a
            r10.put(r2, r3)     // Catch: java.io.UnsupportedEncodingException -> L2a
            goto L2a
        L46:
            java.lang.String r1 = "request_params"
            r0.putSerializable(r1, r10)
        L4b:
            if (r5 == 0) goto L53
            java.lang.String r6 = "bag_key"
            r0.putString(r6, r5)
            goto L5a
        L53:
            if (r6 == 0) goto L5a
            java.lang.String r10 = "url"
            r0.putString(r10, r6)
        L5a:
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            java.lang.String r10 = "page_context"
            r0.putString(r10, r7)
            java.lang.String r7 = "page_type"
            r0.putString(r7, r5)
            java.lang.String r5 = "current_tab"
            r0.putString(r5, r9)
            java.lang.String r5 = "platform_data"
            r0.putString(r5, r8)
            java.lang.String r5 = "is_store_page_intent"
            r7 = 1
            r0.putBoolean(r5, r7)
            r6.putExtras(r0)
            return r6
    }

    public static android.content.Intent e(android.app.Activity r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.util.HashMap<java.lang.String, java.lang.String> r11) {
            java.lang.String r0 = "sonosauth"
            boolean r1 = r7.equalsIgnoreCase(r0)
            if (r1 == 0) goto L1a
            android.content.Intent r7 = new android.content.Intent
            java.lang.Class<com.apple.android.music.commerce.activities.SonosStorePageFragment> r8 = com.apple.android.music.commerce.activities.SonosStorePageFragment.class
            r7.<init>(r6, r8)
            java.lang.String r6 = "bag_key"
            r7.putExtra(r6, r0)
            java.lang.String r6 = "request_params"
            r7.putExtra(r6, r11)
            return r7
        L1a:
            r1 = 0
            r0 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            android.content.Intent r6 = d(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static android.os.Bundle f(java.lang.String r2, java.lang.String r3) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "url"
            r0.putString(r1, r2)
            java.lang.String r2 = "page_context"
            java.lang.String r1 = "upsell"
            r0.putString(r2, r1)
            java.lang.String r2 = "current_tab"
            r0.putString(r2, r3)
            java.lang.String r2 = "is_store_page_intent"
            r3 = 1
            r0.putBoolean(r2, r3)
            return r0
    }

    public static java.lang.String g(java.lang.String r3, java.util.HashMap r4) {
            android.net.Uri r3 = android.net.Uri.parse(r3)
            android.net.Uri$Builder r3 = r3.buildUpon()
            if (r4 == 0) goto L2e
            int r0 = r4.size()
            if (r0 <= 0) goto L2e
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r4.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            r3.appendQueryParameter(r1, r2)
            goto L18
        L2e:
            android.net.Uri r3 = r3.build()
            java.lang.String r3 = r3.toString()
            return r3
    }

    public static boolean h(android.content.Context r0, java.lang.String r1) {
            boolean r0 = com.apple.android.music.utils.C4153i.v(r0)
            if (r0 == 0) goto Le
            boolean r0 = i(r1)
            if (r0 == 0) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    public static boolean i(java.lang.String r1) {
            if (r1 == 0) goto L72
            java.lang.String r0 = "subscribe"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            java.lang.String r0 = "subscriptionoffers"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            java.lang.String r0 = "contextualUpsell"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L25
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = com.apple.android.music.utils.C4184y.d.c()
            if (r0 == 0) goto L70
        L25:
            java.lang.String r0 = "upsell"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L38
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = com.apple.android.music.utils.C4184y.d.c()
            if (r0 == 0) goto L70
        L38:
            java.lang.String r0 = "student"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            java.lang.String r0 = "studentreverification"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            java.lang.String r0 = com.apple.android.music.utils.J0.f51139a
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L70
            java.lang.String r0 = "goslo"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            java.lang.String r0 = "studentsubscriptionoffers"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            java.lang.String r0 = "sdk_upsell"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            java.lang.String r0 = "sonosauth"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L72
        L70:
            r1 = 1
            return r1
        L72:
            r1 = 0
            return r1
    }
}
