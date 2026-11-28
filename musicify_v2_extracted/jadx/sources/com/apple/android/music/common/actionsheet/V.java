package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements Z6.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList<a> f40896b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f40897a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f40898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f40899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f40900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f40901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f40902e;

        public a(long j10, String str, String str2, String pkgName, String str3) {
            kotlin.jvm.internal.l.g(pkgName, "pkgName");
            this.f40898a = j10;
            this.f40899b = str;
            this.f40900c = pkgName;
            this.f40901d = str2;
            this.f40902e = str3;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
            return 0;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            return this.f40900c;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final long getFileSize() {
            return this.f40898a;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final Drawable getIconDrawable() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            try {
                PackageManager packageManager = contextA.getPackageManager();
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.f40900c, 128);
                kotlin.jvm.internal.l.f(applicationInfo, "getApplicationInfo(...)");
                Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                kotlin.jvm.internal.l.f(resourcesForApplication, "getResourcesForApplication(...)");
                int i10 = applicationInfo.icon;
                if (i10 != 0) {
                    Drawable drawableForDensity = resourcesForApplication.getDrawableForDensity(i10, contextA.getResources().getDisplayMetrics().densityDpi);
                    int dimensionPixelSize = contextA.getResources().getDimensionPixelSize(R.dimen.app_icon_size);
                    return new BitmapDrawable(resourcesForApplication, drawableForDensity != null ? p292o2.b.a(drawableForDensity, dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888) : null);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            return null;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getId() {
            return this.f40899b;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            return this.f40901d;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getUrl() {
            return "sharePlatform://refAppDetails?" + this.f40902e;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isImpressionEnabled() {
            return true;
        }

        public final boolean k(PackageManager packageManager) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(this.f40900c, 0);
                ApplicationInfo applicationInfo = packageInfo != null ? packageInfo.applicationInfo : null;
                if (packageInfo != null) {
                    ApplicationInfo applicationInfo2 = packageInfo.applicationInfo;
                }
                Objects.toString(applicationInfo);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }
    }

    static {
        String str;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        ArrayList<a> arrayListP = p042bi.o.p(new a(0L, "messages", J3.r.e(R.string.platform_android_messages_app, "getString(...)"), "com.google.android.apps.messaging", "incomingRefApp=com.google.android.apps.messaging"), new a(0L, "whatsapp", J3.r.e(R.string.platform_whatsapp, "getString(...)"), "com.whatsapp", "incomingRefApp=com.whatsapp"), new a(0L, "whatsapp_status", J3.r.e(R.string.platform_whatsapp_stories, "getString(...)"), "com.whatsapp", "incomingRefApp=com.whatsapp"), new a(15000L, "instagram", J3.r.e(R.string.platform_instagram, "getString(...)"), "com.instagram.android", "app=music&itscg=50400&itsct=sharing_ig"), new a(20000L, "facebook", J3.r.e(R.string.platform_fb, "getString(...)"), "com.facebook.katana", "app=music&itscg=50400&itsct=sharing_fb"), new a(11000L, "snapchat", J3.r.e(R.string.platform_snapchat, "getString(...)"), "com.snapchat.android", "app=music&itscg=50400&itsct=sharing_sc"));
        f40896b = arrayListP;
        a aVar = arrayListP.get(0);
        PackageManager packageManager = AppleMusicApplication.a.c().getPackageManager();
        kotlin.jvm.internal.l.f(packageManager, "getPackageManager(...)");
        if (aVar.k(packageManager) || (str = com.apple.android.music.utils.G.f51104a) == null) {
            return;
        }
        arrayListP.add(new a(0L, "default.sms", J3.r.e(R.string.platform_sms, "getString(...)"), str, "incomingRefApp=com.google.android.apps.messaging"));
    }

    public V(Context context, String str, HashSet hashSet) {
        ArrayList arrayList = new ArrayList();
        this.f40897a = arrayList;
        if (context != null) {
            if (str != null) {
                String SHARE_SHEET_TITLE_ID = com.apple.android.music.utils.G.f51105b;
                kotlin.jvm.internal.l.f(SHARE_SHEET_TITLE_ID, "SHARE_SHEET_TITLE_ID");
                arrayList.add(new W(str, SHARE_SHEET_TITLE_ID));
            }
            PackageManager packageManager = context.getPackageManager();
            kotlin.jvm.internal.l.f(packageManager, "getPackageManager(...)");
            for (a aVar : f40896b) {
                String str2 = aVar.f40900c;
                if (aVar.k(packageManager) && (hashSet == null || hashSet.contains(aVar.f40900c))) {
                    if (aVar.f40899b.equals("facebook")) {
                        Intent intent = new Intent("com.facebook.stories.ADD_TO_STORY");
                        intent.putExtra("com.facebook.platform.extra.APPLICATION_ID", context.getString(R.string.fb_share_appId));
                        intent.putExtra("interactive_asset_uri", "content://com.apple.android.music.provider/external_files/Android/data/com.apple.android.music/files/dummy.png");
                        intent.setType("image/png");
                        context.grantUriPermission("com.facebook.katana", Uri.parse("content://com.apple.android.music.provider/external_files/Android/data/com.apple.android.music/files/dummy.png"), 1);
                        Objects.toString(intent.resolveActivity(packageManager));
                        if (intent.resolveActivity(packageManager) != null) {
                            this.f40897a.add(aVar);
                        }
                    } else {
                        this.f40897a.add(aVar);
                    }
                }
            }
            if (hashSet == null || hashSet.contains("com.apple.android.music.link.copy")) {
                ArrayList arrayList2 = this.f40897a;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                arrayList2.add(new W(J3.r.e(R.string.copy_link, "getString(...)"), "copyLink"));
            }
            if (hashSet == null || hashSet.contains("com.apple.android.music.link.basic")) {
                ArrayList arrayList3 = this.f40897a;
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                arrayList3.add(new W(J3.r.e(R.string.more_options, "getString(...)"), "moreOptions"));
            }
            if (hashSet == null || !hashSet.contains("com.apple.android.music.report.concern")) {
                return;
            }
            ArrayList arrayList4 = this.f40897a;
            AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
            arrayList4.add(new W(J3.r.e(R.string.report_concern_activity_action_bar_title, "getString(...)"), "reportConcern"));
        }
    }

    @Override // Z6.f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return (CollectionItemView) this.f40897a.get(i10);
    }

    @Override // Z6.f
    public final int getItemCount() {
        return this.f40897a.size();
    }

    @Override // Z6.f
    public final int getItemPosition(CollectionItemView collectionItemView) {
        ArrayList arrayList = this.f40897a;
        kotlin.jvm.internal.l.g(arrayList, "<this>");
        return arrayList.indexOf(collectionItemView);
    }

    @Override // Z6.f
    public final boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // Z6.f
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final CollectionItemView m17clone() {
        return (CollectionItemView) this.f40897a.get(0);
    }

    @Override // Z6.f
    public final void addObserver(Z6.f.a aVar) {
    }

    @Override // Z6.f
    public final void removeItemAt(int i10) {
    }

    @Override // Z6.f
    public final void removeObserver(Z6.f.a aVar) {
    }
}
