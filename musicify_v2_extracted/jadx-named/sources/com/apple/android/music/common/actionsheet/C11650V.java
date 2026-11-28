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
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15495G;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p195J3.C2521r;
import p524Z6.InterfaceC8239f;
import p787o2.C21041b;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11650V implements InterfaceC8239f {

    /* JADX INFO: renamed from: b */
    public static final ArrayList<a> f42087b;

    /* JADX INFO: renamed from: a */
    public final ArrayList f42088a;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends BaseCollectionItemView {

        /* JADX INFO: renamed from: a */
        public final long f42089a;

        /* JADX INFO: renamed from: b */
        public final String f42090b;

        /* JADX INFO: renamed from: c */
        public final String f42091c;

        /* JADX INFO: renamed from: d */
        public final String f42092d;

        /* JADX INFO: renamed from: e */
        public final String f42093e;

        public a(long j10, String str, String str2, String pkgName, String str3) {
            C19981l.m26525g(pkgName, "pkgName");
            this.f42089a = j10;
            this.f42090b = str;
            this.f42091c = pkgName;
            this.f42092d = str2;
            this.f42093e = str3;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
            return 0;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            return this.f42091c;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final long getFileSize() {
            return this.f42089a;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final Drawable getIconDrawable() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            try {
                PackageManager packageManager = contextM15193a.getPackageManager();
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.f42091c, 128);
                C19981l.m26524f(applicationInfo, "getApplicationInfo(...)");
                Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                C19981l.m26524f(resourcesForApplication, "getResourcesForApplication(...)");
                int i10 = applicationInfo.icon;
                if (i10 != 0) {
                    Drawable drawableForDensity = resourcesForApplication.getDrawableForDensity(i10, contextM15193a.getResources().getDisplayMetrics().densityDpi);
                    int dimensionPixelSize = contextM15193a.getResources().getDimensionPixelSize(R.dimen.app_icon_size);
                    return new BitmapDrawable(resourcesForApplication, drawableForDensity != null ? C21041b.m27805a(drawableForDensity, dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888) : null);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            return null;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getId() {
            return this.f42090b;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            return this.f42092d;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getUrl() {
            return "sharePlatform://refAppDetails?" + this.f42093e;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isImpressionEnabled() {
            return true;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m15905k(PackageManager packageManager) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(this.f42091c, 0);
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        ArrayList<a> arrayListM14386p = C10076o.m14386p(new a(0L, "messages", C2521r.m4026e(R.string.platform_android_messages_app, "getString(...)"), "com.google.android.apps.messaging", "incomingRefApp=com.google.android.apps.messaging"), new a(0L, "whatsapp", C2521r.m4026e(R.string.platform_whatsapp, "getString(...)"), "com.whatsapp", "incomingRefApp=com.whatsapp"), new a(0L, "whatsapp_status", C2521r.m4026e(R.string.platform_whatsapp_stories, "getString(...)"), "com.whatsapp", "incomingRefApp=com.whatsapp"), new a(15000L, "instagram", C2521r.m4026e(R.string.platform_instagram, "getString(...)"), "com.instagram.android", "app=music&itscg=50400&itsct=sharing_ig"), new a(20000L, "facebook", C2521r.m4026e(R.string.platform_fb, "getString(...)"), "com.facebook.katana", "app=music&itscg=50400&itsct=sharing_fb"), new a(11000L, "snapchat", C2521r.m4026e(R.string.platform_snapchat, "getString(...)"), "com.snapchat.android", "app=music&itscg=50400&itsct=sharing_sc"));
        f42087b = arrayListM14386p;
        a aVar = arrayListM14386p.get(0);
        PackageManager packageManager = AppleMusicApplication.C10541a.m15195c().getPackageManager();
        C19981l.m26524f(packageManager, "getPackageManager(...)");
        if (aVar.m15905k(packageManager) || (str = C15495G.f52482a) == null) {
            return;
        }
        arrayListM14386p.add(new a(0L, "default.sms", C2521r.m4026e(R.string.platform_sms, "getString(...)"), str, "incomingRefApp=com.google.android.apps.messaging"));
    }

    public C11650V(Context context, String str, HashSet hashSet) {
        ArrayList arrayList = new ArrayList();
        this.f42088a = arrayList;
        if (context != null) {
            if (str != null) {
                String SHARE_SHEET_TITLE_ID = C15495G.f52483b;
                C19981l.m26524f(SHARE_SHEET_TITLE_ID, "SHARE_SHEET_TITLE_ID");
                arrayList.add(new C11651W(str, SHARE_SHEET_TITLE_ID));
            }
            PackageManager packageManager = context.getPackageManager();
            C19981l.m26524f(packageManager, "getPackageManager(...)");
            for (a aVar : f42087b) {
                String str2 = aVar.f42091c;
                if (aVar.m15905k(packageManager) && (hashSet == null || hashSet.contains(aVar.f42091c))) {
                    if (aVar.f42090b.equals("facebook")) {
                        Intent intent = new Intent("com.facebook.stories.ADD_TO_STORY");
                        intent.putExtra("com.facebook.platform.extra.APPLICATION_ID", context.getString(R.string.fb_share_appId));
                        intent.putExtra("interactive_asset_uri", "content://com.apple.android.music.provider/external_files/Android/data/com.apple.android.music/files/dummy.png");
                        intent.setType("image/png");
                        context.grantUriPermission("com.facebook.katana", Uri.parse("content://com.apple.android.music.provider/external_files/Android/data/com.apple.android.music/files/dummy.png"), 1);
                        Objects.toString(intent.resolveActivity(packageManager));
                        if (intent.resolveActivity(packageManager) != null) {
                            this.f42088a.add(aVar);
                        }
                    } else {
                        this.f42088a.add(aVar);
                    }
                }
            }
            if (hashSet == null || hashSet.contains("com.apple.android.music.link.copy")) {
                ArrayList arrayList2 = this.f42088a;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                arrayList2.add(new C11651W(C2521r.m4026e(R.string.copy_link, "getString(...)"), "copyLink"));
            }
            if (hashSet == null || hashSet.contains("com.apple.android.music.link.basic")) {
                ArrayList arrayList3 = this.f42088a;
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                arrayList3.add(new C11651W(C2521r.m4026e(R.string.more_options, "getString(...)"), "moreOptions"));
            }
            if (hashSet == null || !hashSet.contains("com.apple.android.music.report.concern")) {
                return;
            }
            ArrayList arrayList4 = this.f42088a;
            AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
            arrayList4.add(new C11651W(C2521r.m4026e(R.string.report_concern_activity_action_bar_title, "getString(...)"), "reportConcern"));
        }
    }

    @Override // p524Z6.InterfaceC8239f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return (CollectionItemView) this.f42088a.get(i10);
    }

    @Override // p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f42088a.size();
    }

    @Override // p524Z6.InterfaceC8239f
    public final int getItemPosition(CollectionItemView collectionItemView) {
        ArrayList arrayList = this.f42088a;
        C19981l.m26525g(arrayList, "<this>");
        return arrayList.indexOf(collectionItemView);
    }

    @Override // p524Z6.InterfaceC8239f
    public final boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // p524Z6.InterfaceC8239f
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final CollectionItemView m32322clone() {
        return (CollectionItemView) this.f42088a.get(0);
    }

    @Override // p524Z6.InterfaceC8239f
    public final void addObserver(InterfaceC8239f.a aVar) {
    }

    @Override // p524Z6.InterfaceC8239f
    public final void removeItemAt(int i10) {
    }

    @Override // p524Z6.InterfaceC8239f
    public final void removeObserver(InterfaceC8239f.a aVar) {
    }
}
