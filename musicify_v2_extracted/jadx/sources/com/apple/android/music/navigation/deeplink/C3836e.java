package com.apple.android.music.navigation.deeplink;

import Nj.C1699g;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.utils.C4137a;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3836e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3836e f45607a = new C3836e();

    /* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f45609b;

        static {
            int[] iArr = new int[y.values().length];
            try {
                iArr[y.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.APP_ACTIVITY_LEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y.COMMERCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f45608a = iArr;
            int[] iArr2 = new int[EnumC3832a.values().length];
            try {
                iArr2[EnumC3832a.Subscribe.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC3832a.StudentSubscriptionOffers.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC3832a.Redeem.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC3832a.FamilyInvite.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC3832a.SonosAuth.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC3832a.CIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC3832a.EditAddress.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            f45609b = iArr2;
        }
    }

    static {
        kotlin.jvm.internal.G.f62970a.b(C3836e.class).i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Comparable a(C3836e c3836e, Uri uri, p150gi.c cVar) {
        C3837f c3837f;
        Uri uri2;
        c3836e.getClass();
        if (cVar instanceof C3837f) {
            c3837f = (C3837f) cVar;
            int i10 = c3837f.f45613d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3837f.f45613d = i10 - Integer.MIN_VALUE;
            } else {
                c3837f = new C3837f(c3836e, cVar);
            }
        } else {
            c3837f = new C3837f(c3836e, cVar);
        }
        Object objC = c3837f.f45611b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c3837f.f45613d;
        try {
            if (i11 == 0) {
                p020ai.r.b(objC);
                C4137a c4137aA = C4137a.C0614a.a();
                String string = uri.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                c3837f.f45610a = uri;
                c3837f.f45613d = 1;
                objC = c4137aA.c(string, c3837f);
                if (objC == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uri = c3837f.f45610a;
                p020ai.r.b(objC);
            }
            String str = (String) objC;
            return (str == null || (uri2 = Uri.parse(str)) == null) ? uri : uri2;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            Objects.toString(uri);
            return uri;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Comparable b(C3836e c3836e, Uri uri, ActivityC2871t activityC2871t, p150gi.c cVar) {
        C3839h c3839h;
        Uri uri2;
        c3836e.getClass();
        if (cVar instanceof C3839h) {
            c3839h = (C3839h) cVar;
            int i10 = c3839h.f45625f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3839h.f45625f = i10 - Integer.MIN_VALUE;
            } else {
                c3839h = new C3839h(c3836e, cVar);
            }
        } else {
            c3839h = new C3839h(c3836e, cVar);
        }
        Object objA = c3839h.f45623d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c3839h.f45625f;
        try {
            if (i11 == 0) {
                p020ai.r.b(objA);
                if (!kotlin.jvm.internal.l.c(uri.getHost(), "itun.es")) {
                    I.f45586a.getClass();
                    String strD = I.d(uri);
                    if (strD == null || !Gj.w.E(strD, "/WebObjects/MZContentLink.woa/wa/link", false)) {
                        return uri;
                    }
                }
                D1.v.e();
                c3839h.f45620a = c3836e;
                c3839h.f45621b = uri;
                c3839h.f45622c = activityC2871t;
                c3839h.f45625f = 1;
                objA = p516zb.l.a(uri, c3839h);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                activityC2871t = c3839h.f45622c;
                uri = c3839h.f45621b;
                c3836e = c3839h.f45620a;
                p020ai.r.b(objA);
            }
            uri2 = (Uri) objA;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            uri2 = null;
        }
        c3836e.getClass();
        if (!activityC2871t.f61764a.f31431d.a(AbstractC2922u.b.STARTED)) {
            Objects.toString(uri);
            return null;
        }
        if (uri2 != null) {
            return uri2;
        }
        Objects.toString(uri);
        d(uri, activityC2871t);
        return null;
    }

    public static void c(Uri uri, ActivityC2871t activityC2871t, Bundle bundle, int i10) {
        boolean z10 = (i10 & 4) == 0;
        Bundle bundle2 = (i10 & 8) != 0 ? null : bundle;
        kotlin.jvm.internal.l.g(uri, "uri");
        C1699g.c(E.a.g(activityC2871t), null, null, new C3838g(uri, activityC2871t, z10, bundle2, null), 3);
    }

    public static void d(Uri uri, ActivityC2871t activity) {
        kotlin.jvm.internal.l.g(uri, "uri");
        kotlin.jvm.internal.l.g(activity, "activity");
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
