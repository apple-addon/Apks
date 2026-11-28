package p343Q7;

import ai.C8541r;
import android.content.Context;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11562Q0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0139e;
import p067D1.C0767v;
import p087E.C0911a;
import p149Gj.C1725p;
import p196J4.RunnableC2552C2;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p347Qb.C4777a;
import p347Qb.C4779c;
import p364R7.C5034a;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;
import p712ja.C19418a1;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Q7.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4755n {

    /* JADX INFO: renamed from: a */
    public static final a f15926a = new a();

    /* JADX INFO: renamed from: b */
    public static final InappPayload f15927b;

    /* JADX INFO: renamed from: Q7.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m7035a(C5034a c5034a, Context context) {
            if (c5034a != null) {
                InappNotificationsDB.getInstance(context).updateCurrentUsage(c5034a.mo7341j(), c5034a.getViewCount());
            }
        }

        /* JADX INFO: renamed from: c */
        public static void m7036c(BannerTargetLocation targetLoc, C5034a c5034a, InterfaceC21222a interfaceC21222a, InterfaceC9131C interfaceC9131C, Context context) {
            C19981l.m26525g(targetLoc, "targetLoc");
            C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new C4753l(c5034a, interfaceC21222a, targetLoc, null), 3).mo6129G(new C4751j(c5034a, 0, context));
        }

        /* JADX INFO: renamed from: d */
        public static C0139e m7037d(BannerTargetLocation targetLoc, MutableLiveData bannerLiveData) {
            C19981l.m26525g(targetLoc, "targetLoc");
            C19981l.m26525g(bannerLiveData, "bannerLiveData");
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a();
            C11562Q0 c11562q0 = new C11562Q0();
            C4063L0 c4063l0M2943c = C1725p.m2943c();
            C7858c c7858c = C4087Y.f13770a;
            C6877d c6877dM6142a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b));
            C4101g.m6221c(c6877dM6142a, null, null, new C4754m(targetLoc, c11562q0, bannerLiveData, null), 3);
            return new C0139e(new RunnableC2552C2(c6877dM6142a, 1));
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0027 A[RETURN] */
        /* JADX INFO: renamed from: e */
        public static BaseCollectionItemView m7038e(C12174w0 c12174w0) {
            BaseCollectionItemView baseCollectionItemView;
            C5034a c5034a = c12174w0 instanceof C5034a ? (C5034a) c12174w0 : null;
            if (c5034a != null) {
                if (c5034a.getItemCount() > 0) {
                    a aVar = C4755n.f15926a;
                    CollectionItemView itemAtIndex = c5034a.getItemAtIndex(0);
                    if (itemAtIndex instanceof BaseCollectionItemView) {
                        baseCollectionItemView = (BaseCollectionItemView) itemAtIndex;
                    }
                    if (baseCollectionItemView != null) {
                        return baseCollectionItemView;
                    }
                } else {
                    a aVar2 = C4755n.f15926a;
                }
                baseCollectionItemView = null;
                if (baseCollectionItemView != null) {
                    return baseCollectionItemView;
                }
            }
            a aVar3 = C4755n.f15926a;
            return null;
        }

        /* JADX INFO: renamed from: f */
        public static void m7039f(C5034a c5034a, int i10) {
            try {
                if (c5034a.getItemCount() <= 0) {
                    a aVar = C4755n.f15926a;
                    return;
                }
                CollectionItemView itemAtIndex = c5034a.getItemAtIndex(0);
                if (i10 != 0 || itemAtIndex.getContentType() != 40) {
                    a aVar2 = C4755n.f15926a;
                    return;
                }
                InappPayload inappPayload = itemAtIndex instanceof InappPayload ? (InappPayload) itemAtIndex : null;
                if (inappPayload == null) {
                    a aVar3 = C4755n.f15926a;
                    itemAtIndex.toString();
                    return;
                }
                a aVar4 = C4755n.f15926a;
                BannerTargetLocation bannerTarget = inappPayload.getBannerTarget();
                inappPayload.getTitle();
                Objects.toString(bannerTarget);
                inappPayload.incrementViewCount();
            } catch (Exception unused) {
                a aVar5 = C4755n.f15926a;
            }
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:43:0x00df  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
        
            if (r6 == r7) goto L39;
         */
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object m7040b(AbstractC18775c abstractC18775c) {
            C4752k c4752k;
            String string;
            String string2;
            if (abstractC18775c instanceof C4752k) {
                c4752k = (C4752k) abstractC18775c;
                int i10 = c4752k.f15914d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c4752k.f15914d = i10 - Integer.MIN_VALUE;
                } else {
                    c4752k = new C4752k(this, abstractC18775c);
                }
            } else {
                c4752k = new C4752k(this, abstractC18775c);
            }
            Object objM6224f = c4752k.f15912b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c4752k.f15914d;
            if (i11 == 0) {
                C8541r.m11034b(objM6224f);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                AppleMusicApplication.C10541a.m15193a();
                if (C0767v.m1394e().m26791a().isLoggedIn()) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7056j()) {
                        a aVar = C4755n.f15926a;
                        return null;
                    }
                }
                C4777a c4777a = C4777a.f15977a;
                c4752k.f15914d = 1;
                c4777a.getClass();
                C7858c c7858c = C4087Y.f13770a;
                objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4779c("FUSE.UpsellBanner.Subscribe.Long", null), c4752k);
                if (objM6224f != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                C8541r.m11034b(objM6224f);
            } else {
                if (i11 == 2) {
                    string2 = c4752k.f15911a;
                    C8541r.m11034b(objM6224f);
                    if (((Boolean) objM6224f).booleanValue()) {
                        string = string2;
                    } else {
                        C19418a1 c19418a1 = C19418a1.f62237a;
                        c4752k.f15911a = null;
                        c4752k.f15914d = 3;
                        c19418a1.getClass();
                        objM6224f = C19418a1.m25769j().m25681f(C19418a1.f62254r, c4752k);
                    }
                    a aVar2 = C4755n.f15926a;
                    return string;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6224f);
            }
            string = (String) objM6224f;
            if (string == null) {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                string = AppleMusicApplication.C10541a.m15193a().getString(R.string.default_welcome_button_notrial);
            }
            a aVar3 = C4755n.f15926a;
            return string;
            string = (String) objM6224f;
            if (string != null && string.length() == 0) {
                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                string2 = AppleMusicApplication.C10541a.m15193a().getString(R.string.default_welcome_button);
                C19418a1 c19418a2 = C19418a1.f62237a;
                c4752k.f15911a = string2;
                c4752k.f15914d = 2;
                c19418a2.getClass();
                objM6224f = C19418a1.m25769j().m25680e(C19418a1.f62257u, Boolean.TRUE, c4752k);
                if (objM6224f != enumC18475a) {
                    if (((Boolean) objM6224f).booleanValue()) {
                        C19418a1 c19418a3 = C19418a1.f62237a;
                        c4752k.f15911a = null;
                        c4752k.f15914d = 3;
                        c19418a3.getClass();
                        objM6224f = C19418a1.m25769j().m25681f(C19418a1.f62254r, c4752k);
                    } else {
                        string = string2;
                    }
                }
                return enumC18475a;
            }
            a aVar4 = C4755n.f15926a;
            return string;
        }
    }

    /* JADX INFO: renamed from: Q7.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Throwable {
    }

    static {
        InappPayload inappPayload = new InappPayload();
        inappPayload.setId("ERROR_PAYLOAD");
        f15927b = inappPayload;
    }
}
