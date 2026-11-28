package com.apple.android.music.navigation.deeplink;

import ai.C8541r;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9187u;
import com.apple.android.music.utils.C15540a;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p087E.C0911a;
import p149Gj.C1732w;
import p292Nj.C4101g;
import p994zb.C25784l;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13397e {

    /* JADX INFO: renamed from: a */
    public static final C13397e f46855a = new C13397e();

    /* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46856a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f46857b;

        static {
            int[] iArr = new int[EnumC13417y.values().length];
            try {
                iArr[EnumC13417y.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13417y.APP_ACTIVITY_LEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13417y.COMMERCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46856a = iArr;
            int[] iArr2 = new int[EnumC13393a.values().length];
            try {
                iArr2[EnumC13393a.Subscribe.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC13393a.StudentSubscriptionOffers.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC13393a.Redeem.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC13393a.FamilyInvite.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC13393a.SonosAuth.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC13393a.CIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC13393a.EditAddress.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            f46857b = iArr2;
        }
    }

    static {
        C19965G.f64588a.mo26494b(C13397e.class).mo26515i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Comparable m16990a(C13397e c13397e, Uri uri, AbstractC18775c abstractC18775c) {
        C13398f c13398f;
        Uri uri2;
        c13397e.getClass();
        if (abstractC18775c instanceof C13398f) {
            c13398f = (C13398f) abstractC18775c;
            int i10 = c13398f.f46861d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c13398f.f46861d = i10 - Integer.MIN_VALUE;
            } else {
                c13398f = new C13398f(c13397e, abstractC18775c);
            }
        } else {
            c13398f = new C13398f(c13397e, abstractC18775c);
        }
        Object objM19387c = c13398f.f46859b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c13398f.f46861d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19387c);
                C15540a c15540aM19388a = C15540a.a.m19388a();
                String string = uri.toString();
                C19981l.m26524f(string, "toString(...)");
                c13398f.f46858a = uri;
                c13398f.f46861d = 1;
                objM19387c = c15540aM19388a.m19387c(string, c13398f);
                if (objM19387c == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uri = c13398f.f46858a;
                C8541r.m11034b(objM19387c);
            }
            String str = (String) objM19387c;
            return (str == null || (uri2 = Uri.parse(str)) == null) ? uri : uri2;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            Objects.toString(uri);
            return uri;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Comparable m16991b(C13397e c13397e, Uri uri, ActivityC9033t activityC9033t, AbstractC18775c abstractC18775c) {
        C13400h c13400h;
        Uri uri2;
        c13397e.getClass();
        if (abstractC18775c instanceof C13400h) {
            c13400h = (C13400h) abstractC18775c;
            int i10 = c13400h.f46873f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c13400h.f46873f = i10 - Integer.MIN_VALUE;
            } else {
                c13400h = new C13400h(c13397e, abstractC18775c);
            }
        } else {
            c13400h = new C13400h(c13397e, abstractC18775c);
        }
        Object objM32201a = c13400h.f46871d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c13400h.f46873f;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM32201a);
                if (!C19981l.m26521c(uri.getHost(), "itun.es")) {
                    C13391I.f46834a.getClass();
                    String strM16988d = C13391I.m16988d(uri);
                    if (strM16988d == null || !C1732w.m2973E(strM16988d, "/WebObjects/MZContentLink.woa/wa/link", false)) {
                        return uri;
                    }
                }
                C0767v.m1394e();
                c13400h.f46868a = c13397e;
                c13400h.f46869b = uri;
                c13400h.f46870c = activityC9033t;
                c13400h.f46873f = 1;
                objM32201a = C25784l.m32201a(uri, c13400h);
                if (objM32201a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                activityC9033t = c13400h.f46870c;
                uri = c13400h.f46869b;
                c13397e = c13400h.f46868a;
                C8541r.m11034b(objM32201a);
            }
            uri2 = (Uri) objM32201a;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            uri2 = null;
        }
        c13397e.getClass();
        if (!activityC9033t.f63366a.f31896d.m12827a(AbstractC9187u.b.STARTED)) {
            Objects.toString(uri);
            return null;
        }
        if (uri2 != null) {
            return uri2;
        }
        Objects.toString(uri);
        m16993d(uri, activityC9033t);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m16992c(Uri uri, ActivityC9033t activityC9033t, Bundle bundle, int i10) {
        boolean z10 = (i10 & 4) == 0;
        Bundle bundle2 = (i10 & 8) != 0 ? null : bundle;
        C19981l.m26525g(uri, "uri");
        C4101g.m6221c(C0911a.m1575g(activityC9033t), null, null, new C13399g(uri, activityC9033t, z10, bundle2, null), 3);
    }

    /* JADX INFO: renamed from: d */
    public static void m16993d(Uri uri, ActivityC9033t activity) {
        C19981l.m26525g(uri, "uri");
        C19981l.m26525g(activity, "activity");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.addCategory("android.intent.category.BROWSABLE");
            intent2.setData(Uri.parse(uri.getScheme() + ":"));
            intent.setSelector(intent2);
            activity.startActivity(intent);
        } catch (Exception unused) {
            uri.toString();
        }
    }
}
