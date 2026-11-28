package p730k7;

import ai.C8537n;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ExitEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p150H.C1787a;
import p195J3.C2446B;
import p282N8.C3938j;
import p282N8.InterfaceC3945q;
import p712ja.C19422c;

/* JADX INFO: renamed from: k7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19687e implements InterfaceC19686d {

    /* JADX INFO: renamed from: k7.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f63487a;

        static {
            int[] iArr = new int[EnumC19685c.values().length];
            try {
                iArr[EnumC19685c.BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC19685c.CONTEXTUAL_MENU_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f63487a = iArr;
        }
    }

    @Override // p730k7.InterfaceC19686d
    /* JADX INFO: renamed from: a */
    public final boolean mo26268a() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return bagConfigM3016b != null && bagConfigM3016b.getClassicalExperienceEnabled();
    }

    @Override // p730k7.InterfaceC19686d
    /* JADX INFO: renamed from: b */
    public final void mo26269b() {
        C19422c.m25783i();
    }

    @Override // p730k7.InterfaceC19686d
    /* JADX INFO: renamed from: c */
    public final String mo26270c(Album album) {
        Attributes attributes;
        String classicalUrl;
        if (album == null || (attributes = album.getAttributes()) == null || (classicalUrl = attributes.getClassicalUrl()) == null || !mo26268a()) {
            return null;
        }
        return classicalUrl;
    }

    @Override // p730k7.InterfaceC19686d
    /* JADX INFO: renamed from: d */
    public final boolean mo26271d() {
        return !C19422c.m25777c();
    }

    @Override // p730k7.InterfaceC19686d
    /* JADX INFO: renamed from: e */
    public final void mo26272e(Context context, String str, EnumC19685c type) {
        String str2;
        ArrayList arrayList;
        String string;
        String str3;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(type, "type");
        String string2 = context.getString(R.string.open_in_apple_classical);
        C19981l.m26524f(string2, "getString(...)");
        int[] iArr = a.f63487a;
        int i10 = iArr[type.ordinal()];
        if (i10 == 1) {
            str2 = null;
        } else {
            if (i10 != 2) {
                throw new C8537n();
            }
            str2 = EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION;
        }
        int i11 = iArr[type.ordinal()];
        if (i11 == 1) {
            String str4 = C19688f.f63488a;
            ArrayList arrayList2 = new ArrayList();
            HashMap mapM3848b = C2446B.m3848b("id", "OpenInAppleClassical");
            mapM3848b.put("locationType", C19688f.f63489b);
            mapM3848b.put("locationPosition", 0);
            mapM3848b.put("name", string2);
            arrayList2.add(mapM3848b);
            arrayList = arrayList2;
        } else {
            if (i11 != 2) {
                throw new C8537n();
            }
            arrayList = null;
        }
        EnumC13331b.m16922u(context, C19688f.f63489b, C19688f.f63490c, "OpenInAppleClassical", str, arrayList, null, null, str2);
        BagConfig bagConfigM3016b = C1787a.m3016b();
        String classicalExperienceAppBundleId = bagConfigM3016b != null ? bagConfigM3016b.getClassicalExperienceAppBundleId() : null;
        if (classicalExperienceAppBundleId == null || C1708A.m2860Q(classicalExperienceAppBundleId)) {
            classicalExperienceAppBundleId = null;
        }
        if (classicalExperienceAppBundleId == null) {
            classicalExperienceAppBundleId = context.getString(R.string.presto_prod_package_name);
            C19981l.m26524f(classicalExperienceAppBundleId, "getString(...)");
        }
        try {
            context.getPackageManager().getApplicationInfo(classicalExperienceAppBundleId, 0);
            Intent intent = new Intent("android.intent.action.VIEW", str != null ? Uri.parse(str) : null);
            intent.setPackage(classicalExperienceAppBundleId);
            intent.setFlags(268435456);
            try {
                context.startActivity(intent);
                try {
                    Unit unit = Unit.f64582a;
                } catch (ActivityNotFoundException | SecurityException unused) {
                }
                str3 = str;
            } catch (ActivityNotFoundException | SecurityException unused2) {
                str3 = null;
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            String string3 = context.getResources().getString(R.string.play_store_url);
            C19981l.m26524f(string3, "getString(...)");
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
        InterfaceC3945q interfaceC3945qM16917p = EnumC13331b.m16917p(context);
        if (EnumC13331b.m16917p(interfaceC3945qM16917p).getF50353g0()) {
            C3938j.m6044c().m6046d(new ExitEvent(interfaceC3945qM16917p, ExitEvent.ExitType.taskSwitch, str3));
        }
    }
}
