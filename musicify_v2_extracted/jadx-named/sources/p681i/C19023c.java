package p681i;

import ai.C8537n;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p661h.C18842k;

/* JADX INFO: renamed from: i.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19023c extends AbstractC19021a<C18842k, Uri> {

    /* JADX INFO: renamed from: i.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m25251a(f fVar) {
            if (fVar instanceof d) {
                return "image/*";
            }
            if ((fVar instanceof e) || (fVar instanceof c)) {
                return null;
            }
            throw new C8537n();
        }
    }

    /* JADX INFO: renamed from: i.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: i.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public static final a f60945a = new a();

            /* JADX INFO: renamed from: b */
            public static final int f60946b = 1;

            @Override // p681i.C19023c.b
            /* JADX INFO: renamed from: a */
            public final int mo25252a() {
                return f60946b;
            }
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo25252a();
    }

    /* JADX INFO: renamed from: i.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements f {

        /* JADX INFO: renamed from: a */
        public static final c f60947a = new c();
    }

    /* JADX INFO: renamed from: i.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements f {

        /* JADX INFO: renamed from: a */
        public static final d f60948a = new d();
    }

    /* JADX INFO: renamed from: i.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements f {
    }

    /* JADX INFO: renamed from: i.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f {
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: a */
    public final Intent mo12220a(Context context, C18842k c18842k) {
        C18842k input = c18842k;
        C19981l.m26525g(input, "input");
        if (Build.VERSION.SDK_INT >= 33 || SdkExtensions.getExtensionVersion(30) >= 2) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(a.m25251a(input.f60533a));
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", input.f60534b.mo25252a());
            return intent;
        }
        if (context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) == null) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(a.m25251a(input.f60533a));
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
        intent3.setType(a.m25251a(input.f60533a));
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", input.f60534b.mo25252a());
        return intent3;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: b */
    public final AbstractC19021a.a<Uri> mo25248b(Context context, C18842k c18842k) {
        C18842k input = c18842k;
        C19981l.m26525g(input, "input");
        return null;
    }

    @Override // p681i.AbstractC19021a
    /* JADX INFO: renamed from: c */
    public final Uri mo12221c(int i10, Intent intent) {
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
            arrayList = C10085x.f36819a;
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
        return (Uri) C10083v.m14448d0(arrayList);
    }
}
