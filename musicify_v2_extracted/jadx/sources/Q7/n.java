package Q7;

import Gj.p;
import J4.C2;
import Nj.C1699g;
import Nj.H;
import Nj.L0;
import Nj.Y;
import Uj.C2505d;
import android.content.Context;
import androidx.lifecycle.C;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.Q0;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15730a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final InappPayload f15731b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(R7.a aVar, Context context) {
            if (aVar != null) {
                InappNotificationsDB.getInstance(context).updateCurrentUsage(aVar.j(), aVar.getViewCount());
            }
        }

        public static void c(BannerTargetLocation targetLoc, R7.a aVar, p308oi.a aVar2, C c10, Context context) {
            kotlin.jvm.internal.l.g(targetLoc, "targetLoc");
            C1699g.c(E.a.g(c10), null, null, new l(aVar, aVar2, targetLoc, null), 3).G(new j(aVar, 0, context));
        }

        public static Ah.e d(BannerTargetLocation targetLoc, MutableLiveData bannerLiveData) {
            kotlin.jvm.internal.l.g(targetLoc, "targetLoc");
            kotlin.jvm.internal.l.g(bannerLiveData, "bannerLiveData");
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a();
            Q0 q2 = new Q0();
            L0 l0C = p.c();
            Xj.c cVar = Y.f13596a;
            C2505d c2505dA = H.a(ei.e.a.C0675a.c(l0C, Xj.b.f26480b));
            C1699g.c(c2505dA, null, null, new m(targetLoc, q2, bannerLiveData, null), 3);
            return new Ah.e(new C2(c2505dA, 1));
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0027 A[RETURN] */
        public static BaseCollectionItemView e(w0 w0Var) {
            BaseCollectionItemView baseCollectionItemView;
            R7.a aVar = w0Var instanceof R7.a ? (R7.a) w0Var : null;
            if (aVar != null) {
                if (aVar.getItemCount() > 0) {
                    a aVar2 = n.f15730a;
                    CollectionItemView itemAtIndex = aVar.getItemAtIndex(0);
                    if (itemAtIndex instanceof BaseCollectionItemView) {
                        baseCollectionItemView = (BaseCollectionItemView) itemAtIndex;
                    }
                    if (baseCollectionItemView != null) {
                        return baseCollectionItemView;
                    }
                } else {
                    a aVar3 = n.f15730a;
                }
                baseCollectionItemView = null;
                if (baseCollectionItemView != null) {
                    return baseCollectionItemView;
                }
            }
            a aVar4 = n.f15730a;
            return null;
        }

        public static void f(R7.a aVar, int i10) {
            try {
                if (aVar.getItemCount() <= 0) {
                    a aVar2 = n.f15730a;
                    return;
                }
                CollectionItemView itemAtIndex = aVar.getItemAtIndex(0);
                if (i10 != 0 || itemAtIndex.getContentType() != 40) {
                    a aVar3 = n.f15730a;
                    return;
                }
                InappPayload inappPayload = itemAtIndex instanceof InappPayload ? (InappPayload) itemAtIndex : null;
                if (inappPayload == null) {
                    a aVar4 = n.f15730a;
                    itemAtIndex.toString();
                    return;
                }
                a aVar5 = n.f15730a;
                BannerTargetLocation bannerTarget = inappPayload.getBannerTarget();
                inappPayload.getTitle();
                Objects.toString(bannerTarget);
                inappPayload.incrementViewCount();
            } catch (Exception unused) {
                a aVar6 = n.f15730a;
            }
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:43:0x00df  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
        
            if (r6 == r7) goto L39;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object b(p150gi.c r7) {
            /*
                Method dump skipped, instruction units count: 227
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Q7.n.a.b(gi.c):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Throwable {
    }

    static {
        InappPayload inappPayload = new InappPayload();
        inappPayload.setId("ERROR_PAYLOAD");
        f15731b = inappPayload;
    }
}
