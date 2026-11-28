package p177I6;

import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11510K;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.connect.activity.UserFollowViewModel;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.model.ServerException;
import com.apple.android.music.utils.C15597y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p098Ea.C1053l;
import p1000zh.AbstractC25927m;
import p118F9.C1369o;
import p136G6.InterfaceC1572k;
import p188Ih.C2412j;
import p196J4.C2694e1;
import p196J4.InterfaceC2770r;
import p579c8.C10150a;
import p579c8.C10151b;
import p969y6.C25288b;

/* JADX INFO: renamed from: I6.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2307t implements InterfaceC1572k, C2694e1.c, InterfaceC0875g, InterfaceC0873e, InterfaceC10423g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7419a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7420b;

    public /* synthetic */ C2307t(Object obj, int i10) {
        this.f7419a = i10;
        this.f7420b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f7419a) {
            case 3:
                ((UserFollowViewModel) this.f7420b).lambda$loadDataFromServer$0((Throwable) obj);
                break;
            default:
                Throwable th2 = (Throwable) obj;
                boolean z10 = th2 instanceof ServerException;
                C15597y c15597y = (C15597y) this.f7420b;
                if (!z10) {
                    c15597y.m19490d(C15597y.c.STATUS_UNKNOWN);
                } else {
                    int errorCode = ((ServerException) th2).getErrorCode();
                    if (-50000 == errorCode && c15597y.f52854i == 0) {
                        c15597y.m19489c();
                        c15597y.f52854i++;
                    } else {
                        c15597y.m19491e(C15597y.c.STATUS_UNKNOWN, errorCode != 0 ? String.valueOf(errorCode) : "");
                    }
                }
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        List<C11510K> list = (List) obj;
        final EnumC11551N enumC11551N = (EnumC11551N) this.f7420b;
        enumC11551N.getClass();
        HashMap map = new HashMap();
        for (C11510K c11510k : list) {
            if (!map.containsKey(Integer.valueOf(c11510k.f41675c))) {
                map.put(Integer.valueOf(c11510k.f41675c), new ArrayList());
            }
            ((List) map.get(Integer.valueOf(c11510k.f41675c))).add(c11510k);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(map.size());
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            final ArrayList arrayList = new ArrayList();
            final List list2 = (List) entry.getValue();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(C1369o.m2311h(iIntValue, ((C11510K) it.next()).f41673a));
            }
            list.size();
            map.size();
            final boolean zM2323t = C1369o.m2323t();
            InterfaceC0873e interfaceC0873e = new InterfaceC0873e() { // from class: com.apple.android.music.common.L
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj2) {
                    List list3 = list2;
                    ArrayList arrayList2 = arrayList;
                    EnumC11551N.m15820n(enumC11551N, list3, zM2323t, arrayList2, countDownLatch, (Map) obj2);
                }
            };
            AbstractC25927m abstractC25927mM15828z = EnumC11551N.m15828z(arrayList, ((C11510K) list2.get(0)).f41677e);
            C11497D0 c11497d0 = new C11497D0();
            c11497d0.f41620a = new C1053l(arrayList, 1, countDownLatch);
            abstractC25927mM15828z.m32295j(interfaceC0873e, c11497d0.m15767a());
        }
        try {
            countDownLatch.await(10L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
        return new C2412j(list);
    }

    @Override // p136G6.InterfaceC1572k
    /* JADX INFO: renamed from: b */
    public void mo1781b(UpdateLibraryEvent updateLibraryEvent) {
        C2308u c2308u = (C2308u) this.f7420b;
        c2308u.getClass();
        double d10 = ((C25288b) updateLibraryEvent).f86766d;
        c2308u.m3643x(updateLibraryEvent);
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        ListenNowEpoxyController.buildCircleCoverShelf$lambda$87$lambda$84$lambda$75((C10151b) this.f7420b, (C10150a) abstractC10469w, (AbsolutePeekCarousel) obj);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4428e0(((C2694e1) this.f7420b).f8594c, i10);
    }
}
