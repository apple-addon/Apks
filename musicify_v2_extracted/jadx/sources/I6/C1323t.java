package I6;

import J4.C1391e1;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.connect.activity.UserFollowViewModel;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.model.ServerException;
import com.apple.android.music.utils.C4184y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: I6.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1323t implements G6.k, C1391e1.c, Dh.g, Dh.e, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7344b;

    public /* synthetic */ C1323t(Object obj, int i10) {
        this.f7343a = i10;
        this.f7344b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f7343a) {
            case 3:
                ((UserFollowViewModel) this.f7344b).lambda$loadDataFromServer$0((Throwable) obj);
                break;
            default:
                Throwable th2 = (Throwable) obj;
                boolean z10 = th2 instanceof ServerException;
                C4184y c4184y = (C4184y) this.f7344b;
                if (!z10) {
                    c4184y.d(C4184y.c.STATUS_UNKNOWN);
                } else {
                    int errorCode = ((ServerException) th2).getErrorCode();
                    if (-50000 == errorCode && c4184y.f51471i == 0) {
                        c4184y.c();
                        c4184y.f51471i++;
                    } else {
                        c4184y.e(C4184y.c.STATUS_UNKNOWN, errorCode != 0 ? String.valueOf(errorCode) : "");
                    }
                }
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        List<com.apple.android.music.common.K> list = (List) obj;
        final com.apple.android.music.common.N n10 = (com.apple.android.music.common.N) this.f7344b;
        n10.getClass();
        HashMap map = new HashMap();
        for (com.apple.android.music.common.K k10 : list) {
            if (!map.containsKey(Integer.valueOf(k10.f40489c))) {
                map.put(Integer.valueOf(k10.f40489c), new ArrayList());
            }
            ((List) map.get(Integer.valueOf(k10.f40489c))).add(k10);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(map.size());
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            final ArrayList arrayList = new ArrayList();
            final List list2 = (List) entry.getValue();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(F9.o.h(iIntValue, ((com.apple.android.music.common.K) it.next()).f40487a));
            }
            list.size();
            map.size();
            final boolean zT = F9.o.t();
            Dh.e eVar = new Dh.e() { // from class: com.apple.android.music.common.L
                @Override // Dh.e
                public final void accept(Object obj2) {
                    List list3 = list2;
                    ArrayList arrayList2 = arrayList;
                    N.n(n10, list3, zT, arrayList2, countDownLatch, (Map) obj2);
                }
            };
            p522zh.m mVarZ = com.apple.android.music.common.N.z(arrayList, ((com.apple.android.music.common.K) list2.get(0)).f40491e);
            D0 d10 = new D0();
            d10.f40435a = new Ea.l(arrayList, 1, countDownLatch);
            mVarZ.j(eVar, d10.a());
        }
        try {
            countDownLatch.await(10L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
        return new Ih.j(list);
    }

    @Override // G6.k
    public void b(UpdateLibraryEvent updateLibraryEvent) {
        C1324u c1324u = (C1324u) this.f7344b;
        c1324u.getClass();
        double d10 = ((p492y6.b) updateLibraryEvent).f84880d;
        c1324u.x(updateLibraryEvent);
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        ListenNowEpoxyController.buildCircleCoverShelf$lambda$87$lambda$84$lambda$75((p054c8.b) this.f7344b, (p054c8.a) abstractC3245w, (AbsolutePeekCarousel) obj);
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.e0(((C1391e1) this.f7344b).f8499c, i10);
    }
}
