package com.apple.android.music.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.R;
import com.apple.android.music.common.views.C12152p0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import java.io.File;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p083Dh.InterfaceC0871c;

/* JADX INFO: renamed from: com.apple.android.music.utils.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15554e1 implements InterfaceC0871c<C10530b<File>, C10530b<File>, C10530b<Intent>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f52634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CollectionItemView f52635b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f52636c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ CollectionItemView f52637d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C12152p0 f52638e;

    public C15554e1(Context context, C12152p0 c12152p0, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, String str) {
        this.f52634a = context;
        this.f52635b = collectionItemView;
        this.f52636c = str;
        this.f52637d = collectionItemView2;
        this.f52638e = c12152p0;
    }

    @Override // p083Dh.InterfaceC0871c
    public final C10530b<Intent> apply(C10530b<File> c10530b, C10530b<File> c10530b2) throws Throwable {
        Intent intent;
        String str;
        CollectionItemView collectionItemView;
        C10530b<File> c10530b3 = c10530b;
        C10530b<File> c10530b4 = c10530b2;
        if (c10530b3.m15175b()) {
            int i10 = C15557f1.f52645a;
            intent = null;
        } else {
            CollectionItemView collectionItemView2 = this.f52635b;
            String id2 = collectionItemView2.getId();
            boolean zEquals = "instagram".equals(id2);
            Context context = this.f52634a;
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
            boolean zM15175b = c10530b4.m15175b();
            CollectionItemView collectionItemView3 = this.f52637d;
            String str2 = this.f52636c;
            if (zM15175b) {
                str = str2;
                collectionItemView = collectionItemView3;
                int i11 = C15557f1.f52645a;
            } else {
                StringBuilder sb2 = new StringBuilder();
                str = str2;
                sb2.append(context.getApplicationContext().getPackageName());
                sb2.append(".provider");
                Uri uriM11633d = FileProvider.m11633d(context, c10530b4.m15174a(), sb2.toString());
                String id3 = collectionItemView2.getId();
                if ("instagram".equals(id3) || "facebook".equals(id3)) {
                    collectionItemView = collectionItemView3;
                    intent.setFlags(1);
                    intent.setDataAndType(uriM11633d, "image/png");
                    context.grantUriPermission("com.instagram.android", uriM11633d, 1);
                } else {
                    collectionItemView = collectionItemView3;
                    if ("snapchat".equals(id3)) {
                        intent.putExtra("android.intent.extra.STREAM", uriM11633d);
                        context.grantUriPermission("com.snapchat.android", uriM11633d, 1);
                        intent.putExtra("attachmentUrl", str != null ? str : C15557f1.m19397a(collectionItemView.getUrl(), collectionItemView2).concat("&ls"));
                    } else if ("whatsapp_status".equals(id3)) {
                        intent.putExtra("android.intent.extra.STREAM", uriM11633d);
                        context.grantUriPermission("com.whatsapp", uriM11633d, 1);
                    }
                }
                int i12 = C15557f1.f52645a;
                if (uriM11633d != null) {
                    uriM11633d.toString();
                }
            }
            Uri uriM11633d2 = FileProvider.m11633d(context, c10530b3.m15174a(), context.getApplicationContext().getPackageName() + ".provider");
            String id4 = collectionItemView2.getId();
            C12152p0 c12152p0 = this.f52638e;
            Objects.toString(uriM11633d2);
            if ("instagram".equals(id4)) {
                intent.putExtra("interactive_asset_uri", uriM11633d2);
                context.grantUriPermission("com.instagram.android", uriM11633d2, 1);
                intent.putExtra("content_url", str != null ? str : C15557f1.m19397a(collectionItemView.getUrl(), collectionItemView2).concat("&ls"));
                intent.putExtra("source_application", AppPermissionsTypeAdapter.VOICE_SEARCH_APP);
            } else if ("facebook".equals(id4)) {
                intent.putExtra("interactive_asset_uri", uriM11633d2);
                context.grantUriPermission("com.facebook.katana", uriM11633d2, 1);
                intent.putExtra("content_url", str != null ? str : C15557f1.m19397a(collectionItemView.getUrl(), collectionItemView2).concat("&ls"));
            } else if ("snapchat".equals(id4)) {
                context.grantUriPermission("com.snapchat.android", uriM11633d2, 1);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("uri", uriM11633d2);
                    jSONObject.put("width", c12152p0.getWidth());
                    jSONObject.put("height", c12152p0.getHeight());
                    intent.putExtra("sticker", jSONObject.toString());
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            } else if ("whatsapp_status".equals(id4)) {
                intent.putExtra("foreground_media", uriM11633d2);
                context.grantUriPermission("com.whatsapp", uriM11633d2, 1);
            }
        }
        return new C10530b<>(intent);
    }
}
