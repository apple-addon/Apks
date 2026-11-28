package com.apple.android.music.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.apple.android.music.R;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.exoplayer2.C16311C;
import com.google.firebase.messaging.Constants;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;

/* JADX INFO: renamed from: com.apple.android.music.common.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11499E0 {

    /* JADX INFO: renamed from: a */
    public static final C11499E0 f41622a = new C11499E0();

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
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent m15770a(C11499E0 c11499e0, String str, Activity activity, File file) {
        c11499e0.getClass();
        Uri uriM11633d = FileProvider.m11633d(activity, file, activity.getPackageName() + ".provider");
        switch (str.hashCode()) {
            case -1837180097:
                if (str.equals("whatsapp_status")) {
                    if (uriM11633d != null) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse("https://wa.me/status"));
                        intent.putExtra("source_app_package_name", activity.getPackageName());
                        intent.setPackage("com.whatsapp");
                        intent.putExtra("share_type", "SHARE_TO_STATUS");
                        intent.setFlags(1);
                        if (uriM11633d != null) {
                            intent.putExtra("android.intent.extra.STREAM", uriM11633d);
                            activity.grantUriPermission("com.whatsapp", uriM11633d, 1);
                        }
                        return intent;
                    }
                    return null;
                }
                C0532k.m1028e();
                return null;
            case -462094004:
                break;
            case -438078420:
                break;
            case 28903346:
                if (str.equals("instagram")) {
                    Intent intent2 = new Intent("com.instagram.share.ADD_TO_STORY");
                    intent2.putExtra("source_application", activity.getPackageName());
                    if (uriM11633d != null) {
                        intent2.setDataAndType(uriM11633d, "image/*");
                        C19981l.m26522d(intent2.setFlags(1));
                        return intent2;
                    }
                    return null;
                }
                C0532k.m1028e();
                return null;
            case 284397090:
                if (str.equals("snapchat")) {
                    Intent intent3 = new Intent();
                    intent3.setAction("android.intent.action.SEND");
                    intent3.setPackage("com.snapchat.android");
                    intent3.putExtra("CLIENT_ID", activity.getString(R.string.snapchat_oauth_clientid_prod));
                    intent3.setDataAndType(Uri.parse("snapchat://creativekit/preview"), "image/*");
                    intent3.setFlags(335544320);
                    intent3.putExtra("RESULT_INTENT", PendingIntent.getActivity(activity, 100, new Intent(), Build.VERSION.SDK_INT >= 31 ? 67108864 : C16311C.BUFFER_FLAG_ENCRYPTED));
                    if (uriM11633d != null) {
                        intent3.putExtra("android.intent.extra.STREAM", uriM11633d);
                        return intent3;
                    }
                    return null;
                }
                C0532k.m1028e();
                return null;
            case 497130182:
                if (str.equals("facebook")) {
                    Intent intent4 = new Intent("com.facebook.stories.ADD_TO_STORY");
                    intent4.putExtra("com.facebook.platform.extra.APPLICATION_ID", activity.getString(R.string.fb_share_appId));
                    if (uriM11633d != null) {
                        intent4.setDataAndType(uriM11633d, "image/*");
                        C19981l.m26522d(intent4.setFlags(1));
                        return intent4;
                    }
                    return null;
                }
                C0532k.m1028e();
                return null;
            case 1934780818:
                if (str.equals("whatsapp")) {
                    if (uriM11633d != null) {
                        Intent intent5 = new Intent("android.intent.action.SEND");
                        intent5.setPackage("com.whatsapp");
                        intent5.setType("image/*");
                        intent5.putExtra("android.intent.extra.STREAM", uriM11633d);
                        intent5.setFlags(1);
                        return intent5;
                    }
                    return null;
                }
                C0532k.m1028e();
                return null;
            default:
                C0532k.m1028e();
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m15771b(Context context, String url, String str) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(url, "url");
        if (url.length() == 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AppleHeaderName.ContentTypePlainText);
        intent.putExtra("android.intent.extra.TEXT", url);
        intent.putExtra("sms_body", url);
        intent.setClipData(ClipData.newPlainText(Constants.ScionAnalytics.PARAM_LABEL, url));
        String string = context.getResources().getString(R.string.share);
        C19981l.m26524f(string, "getString(...)");
        Intent intentCreateChooser = Intent.createChooser(intent, string);
        intentCreateChooser.addFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intentCreateChooser);
            if (str == null) {
                str = "share";
            }
            EnumC13331b.m16905L(context, str);
        }
    }
}
