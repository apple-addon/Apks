package com.apple.android.music.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import java.io.File;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements Dh.c<com.apple.android.mediaservices.utils.b<File>, com.apple.android.mediaservices.utils.b<File>, com.apple.android.mediaservices.utils.b<Intent>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f51253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f51254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f51255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f51256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.p0 f51257e;

    public e1(Context context, com.apple.android.music.common.views.p0 p0Var, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, String str) {
        this.f51253a = context;
        this.f51254b = collectionItemView;
        this.f51255c = str;
        this.f51256d = collectionItemView2;
        this.f51257e = p0Var;
    }

    @Override // Dh.c
    public final com.apple.android.mediaservices.utils.b<Intent> apply(com.apple.android.mediaservices.utils.b<File> bVar, com.apple.android.mediaservices.utils.b<File> bVar2) throws Throwable {
        Intent intent;
        String str;
        CollectionItemView collectionItemView;
        com.apple.android.mediaservices.utils.b<File> bVar3 = bVar;
        com.apple.android.mediaservices.utils.b<File> bVar4 = bVar2;
        if (bVar3.b()) {
            int i10 = f1.f51264a;
            intent = null;
        } else {
            CollectionItemView collectionItemView2 = this.f51254b;
            String id2 = collectionItemView2.getId();
            boolean zEquals = "instagram".equals(id2);
            Context context = this.f51253a;
            if (zEquals) {
                intent = new Intent("com.instagram.share.ADD_TO_STORY");
            } else if ("facebook".equals(id2)) {
                intent = new Intent("com.facebook.stories.ADD_TO_STORY");
                intent.putExtra("com.facebook.platform.extra.APPLICATION_ID", context.getString(R.string.fb_share_appId));
                intent.setFlags(1);
            } else if ("whatsapp_status".equals(id2)) {
                intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse("https://wa.me/status"));
                intent.putExtra("source_app_package_name", context.getPackageName());
                intent.setPackage("com.whatsapp");
                intent.putExtra("share_type", "SHARE_TO_STATUS");
                intent.setFlags(1);
            } else {
                intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("CLIENT_ID", context.getString(R.string.snapchat_oauth_clientid_prod));
                intent.setPackage("com.snapchat.android");
                intent.setDataAndType(Uri.parse("snapchat://creativekit/preview/1"), "image/*");
                intent.setFlags(1);
            }
            boolean zB = bVar4.b();
            CollectionItemView collectionItemView3 = this.f51256d;
            String str2 = this.f51255c;
            if (zB) {
                str = str2;
                collectionItemView = collectionItemView3;
                int i11 = f1.f51264a;
            } else {
                StringBuilder sb2 = new StringBuilder();
                str = str2;
                sb2.append(context.getApplicationContext().getPackageName());
                sb2.append(".provider");
                Uri uriD = FileProvider.d(context, bVar4.a(), sb2.toString());
                String id3 = collectionItemView2.getId();
                if ("instagram".equals(id3) || "facebook".equals(id3)) {
                    collectionItemView = collectionItemView3;
                    intent.setFlags(1);
                    intent.setDataAndType(uriD, "image/png");
                    context.grantUriPermission("com.instagram.android", uriD, 1);
                } else {
                    collectionItemView = collectionItemView3;
                    if ("snapchat".equals(id3)) {
                        intent.putExtra("android.intent.extra.STREAM", uriD);
                        context.grantUriPermission("com.snapchat.android", uriD, 1);
                        intent.putExtra("attachmentUrl", str != null ? str : f1.a(collectionItemView.getUrl(), collectionItemView2).concat("&ls"));
                    } else if ("whatsapp_status".equals(id3)) {
                        intent.putExtra("android.intent.extra.STREAM", uriD);
                        context.grantUriPermission("com.whatsapp", uriD, 1);
                    }
                }
                int i12 = f1.f51264a;
                if (uriD != null) {
                    uriD.toString();
                }
            }
            Uri uriD2 = FileProvider.d(context, bVar3.a(), context.getApplicationContext().getPackageName() + ".provider");
            String id4 = collectionItemView2.getId();
            com.apple.android.music.common.views.p0 p0Var = this.f51257e;
            Objects.toString(uriD2);
            if ("instagram".equals(id4)) {
                intent.putExtra("interactive_asset_uri", uriD2);
                context.grantUriPermission("com.instagram.android", uriD2, 1);
                intent.putExtra("content_url", str != null ? str : f1.a(collectionItemView.getUrl(), collectionItemView2).concat("&ls"));
                intent.putExtra("source_application", AppPermissionsTypeAdapter.VOICE_SEARCH_APP);
            } else if ("facebook".equals(id4)) {
                intent.putExtra("interactive_asset_uri", uriD2);
                context.grantUriPermission("com.facebook.katana", uriD2, 1);
                intent.putExtra("content_url", str != null ? str : f1.a(collectionItemView.getUrl(), collectionItemView2).concat("&ls"));
            } else if ("snapchat".equals(id4)) {
                context.grantUriPermission("com.snapchat.android", uriD2, 1);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("uri", uriD2);
                    jSONObject.put("width", p0Var.getWidth());
                    jSONObject.put("height", p0Var.getHeight());
                    intent.putExtra("sticker", jSONObject.toString());
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            } else if ("whatsapp_status".equals(id4)) {
                intent.putExtra("foreground_media", uriD2);
                context.grantUriPermission("com.whatsapp", uriD2, 1);
            }
        }
        return new com.apple.android.mediaservices.utils.b<>(intent);
    }
}
