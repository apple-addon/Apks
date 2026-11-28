package p171i;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.v;
import p042bi.x;
import p152h.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p171i.a<k, Uri> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static String a(f fVar) {
            if (fVar instanceof d) {
                return "image/*";
            }
            if ((fVar instanceof e) || (fVar instanceof C0702c)) {
                return null;
            }
            throw new n();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f59383a = new a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f59384b = 1;

            @Override // i.c.b
            public final int a() {
                return f59384b;
            }
        }

        public abstract int a();
    }

    /* JADX INFO: renamed from: i.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0702c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0702c f59385a = new C0702c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f59386a = new d();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
    }

    @Override // p171i.a
    public final Intent a(Context context, k kVar) {
        k input = kVar;
        l.g(input, "input");
        if (Build.VERSION.SDK_INT >= 33 || SdkExtensions.getExtensionVersion(30) >= 2) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(a.a(input.f58973a));
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", input.f58974b.a());
            return intent;
        }
        if (context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) == null) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(a.a(input.f58973a));
            if (intent2.getType() == null) {
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
        if (resolveInfoResolveActivity == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
        Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(a.a(input.f58973a));
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", input.f58974b.a());
        return intent3;
    }

    @Override // p171i.a
    public final p171i.a.C0701a<Uri> b(Context context, k kVar) {
        k input = kVar;
        l.g(input, "input");
        return null;
    }

    @Override // p171i.a
    public final Uri c(int i10, Intent intent) {
        List arrayList;
        if (i10 != -1) {
            intent = null;
        }
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        if (data != null) {
            return data;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Uri data2 = intent.getData();
        if (data2 != null) {
            linkedHashSet.add(data2);
        }
        ClipData clipData = intent.getClipData();
        if (clipData == null && linkedHashSet.isEmpty()) {
            arrayList = x.f36258a;
        } else {
            if (clipData != null) {
                int itemCount = clipData.getItemCount();
                for (int i11 = 0; i11 < itemCount; i11++) {
                    Uri uri = clipData.getItemAt(i11).getUri();
                    if (uri != null) {
                        linkedHashSet.add(uri);
                    }
                }
            }
            arrayList = new ArrayList(linkedHashSet);
        }
        return (Uri) v.d0(arrayList);
    }
}
