package com.apple.android.music.common;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.firebase.messaging.Constants;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E0 f40437a = new E0();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f7, code lost:
    
        if (r7.equals("default.sms") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0100, code lost:
    
        if (r7.equals("messages") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0103, code lost:
    
        if (r6 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0106, code lost:
    
        r7 = new android.content.Intent("android.intent.action.SEND");
        r7.putExtra("android.intent.extra.STREAM", r6);
        r7.addFlags(1);
        r7.setType("image/*");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0114, code lost:
    
        return r7;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent a(com.apple.android.music.common.E0 r6, java.lang.String r7, android.app.Activity r8, java.io.File r9) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.E0.a(com.apple.android.music.common.E0, java.lang.String, android.app.Activity, java.io.File):android.content.Intent");
    }

    public static void b(Context context, String url, String str) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(url, "url");
        if (url.length() == 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AppleHeaderName.ContentTypePlainText);
        intent.putExtra("android.intent.extra.TEXT", url);
        intent.putExtra("sms_body", url);
        intent.setClipData(ClipData.newPlainText(Constants.ScionAnalytics.PARAM_LABEL, url));
        String string = context.getResources().getString(R.string.share);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        Intent intentCreateChooser = Intent.createChooser(intent, string);
        intentCreateChooser.addFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intentCreateChooser);
            if (str == null) {
                str = "share";
            }
            com.apple.android.music.metrics.b.L(context, str);
        }
    }
}
