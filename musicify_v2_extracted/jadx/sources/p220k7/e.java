package p220k7;

import Gj.A;
import H.C1151a;
import J3.B;
import N8.j;
import N8.q;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ExitEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.metrics.b;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements d {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61883a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.CONTEXTUAL_MENU_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f61883a = iArr;
        }
    }

    @Override // p220k7.d
    public final boolean a() {
        BagConfig bagConfigB = C1151a.b();
        return bagConfigB != null && bagConfigB.getClassicalExperienceEnabled();
    }

    @Override // p220k7.d
    public final void b() {
        C5107c.i();
    }

    @Override // p220k7.d
    public final String c(Album album) {
        Attributes attributes;
        String classicalUrl;
        if (album == null || (attributes = album.getAttributes()) == null || (classicalUrl = attributes.getClassicalUrl()) == null || !a()) {
            return null;
        }
        return classicalUrl;
    }

    @Override // p220k7.d
    public final boolean d() {
        return !C5107c.c();
    }

    @Override // p220k7.d
    public final void e(Context context, String str, c type) {
        String str2;
        ArrayList arrayList;
        String string;
        String str3;
        l.g(context, "context");
        l.g(type, "type");
        String string2 = context.getString(R.string.open_in_apple_classical);
        l.f(string2, "getString(...)");
        int[] iArr = a.f61883a;
        int i10 = iArr[type.ordinal()];
        if (i10 == 1) {
            str2 = null;
        } else {
            if (i10 != 2) {
                throw new n();
            }
            str2 = b.ACTION_CONTEXT_CONTEXTUAL_ACTION;
        }
        int i11 = iArr[type.ordinal()];
        if (i11 == 1) {
            String str4 = f.f61884a;
            ArrayList arrayList2 = new ArrayList();
            HashMap mapB = B.b("id", "OpenInAppleClassical");
            mapB.put("locationType", f.f61885b);
            mapB.put("locationPosition", 0);
            mapB.put("name", string2);
            arrayList2.add(mapB);
            arrayList = arrayList2;
        } else {
            if (i11 != 2) {
                throw new n();
            }
            arrayList = null;
        }
        b.u(context, f.f61885b, f.f61886c, "OpenInAppleClassical", str, arrayList, null, null, str2);
        BagConfig bagConfigB = C1151a.b();
        String classicalExperienceAppBundleId = bagConfigB != null ? bagConfigB.getClassicalExperienceAppBundleId() : null;
        if (classicalExperienceAppBundleId == null || A.Q(classicalExperienceAppBundleId)) {
            classicalExperienceAppBundleId = null;
        }
        if (classicalExperienceAppBundleId == null) {
            classicalExperienceAppBundleId = context.getString(R.string.presto_prod_package_name);
            l.f(classicalExperienceAppBundleId, "getString(...)");
        }
        try {
            context.getPackageManager().getApplicationInfo(classicalExperienceAppBundleId, 0);
            Intent intent = new Intent("android.intent.action.VIEW", str != null ? Uri.parse(str) : null);
            intent.setPackage(classicalExperienceAppBundleId);
            intent.setFlags(268435456);
            try {
                context.startActivity(intent);
                try {
                    Unit unit = Unit.f62964a;
                } catch (ActivityNotFoundException | SecurityException unused) {
                }
                str3 = str;
            } catch (ActivityNotFoundException | SecurityException unused2) {
                str3 = null;
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            String string3 = context.getResources().getString(R.string.play_store_url);
            l.f(string3, "getString(...)");
            Uri.Builder builderAppendQueryParameter = Uri.parse(string3).buildUpon().appendQueryParameter("id", classicalExperienceAppBundleId);
            if (str != null) {
                builderAppendQueryParameter.appendQueryParameter("referrer", "utm_source=".concat(str));
            }
            Uri uriBuild = builderAppendQueryParameter.build();
            Intent intent2 = new Intent("android.intent.action.VIEW", uriBuild);
            intent2.setFlags(268435456);
            try {
                context.startActivity(intent2);
                string = uriBuild.toString();
            } catch (ActivityNotFoundException unused4) {
                Objects.toString(uriBuild);
                string = null;
            }
            uriBuild.toString();
            str3 = string;
        }
        q qVarP = b.p(context);
        if (b.p(qVarP).getF48986g0()) {
            j.c().d(new ExitEvent(qVarP, ExitEvent.ExitType.taskSwitch, str3));
        }
    }
}
