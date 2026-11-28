package J4;

import I3.C1285f;
import K3.C1614q;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.model.CollectionItemView;
import java.util.LinkedList;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8199d;

    public /* synthetic */ N1(Object obj, Object obj2, Object obj3, int i10) {
        this.f8196a = i10;
        this.f8197b = obj;
        this.f8198c = obj2;
        this.f8199d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        Object obj = this.f8197b;
        Object obj2 = this.f8199d;
        Object obj3 = this.f8198c;
        switch (this.f8196a) {
            case 0:
                R1 r10 = (R1) obj;
                C1452q2.e eVar = (C1452q2.e) obj3;
                if (r10.l.m(eVar, 50002)) {
                    C1377b2 c1377b2 = r10.f8243x;
                    String str = (String) obj2;
                    c1377b2.f8440H.q(c1377b2.f8439G, c1377b2.z(eVar), str).o(new Z1(c1377b2, eVar, str), new U1(c1377b2));
                    return;
                }
                return;
            case 1:
                final J6.q qVar = (J6.q) obj;
                com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj3;
                qVar.l.add(lVar);
                int itemCount = lVar.getItemCount();
                final J6.b bVarA = J6.c.f9178a.a(lVar, 0, qVar.f9221b);
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                for (String str2 : bVarA.f9172a) {
                    if (Gj.A.Q(str2)) {
                        throw new RuntimeException("detectDuplicatesQueryResults Store id is cannot be null or blank");
                    }
                    if (qVar.f9231m.a(str2)) {
                        linkedList.add(str2);
                    } else {
                        linkedList2.add(str2);
                    }
                }
                linkedList.size();
                linkedList2.size();
                Pair pair = new Pair(Integer.valueOf(linkedList.size()), linkedList2);
                int iIntValue = ((Number) pair.getFirst()).intValue();
                final LinkedList<String> linkedList3 = (LinkedList) pair.getSecond();
                final CollectionItemView collectionItemView = (CollectionItemView) obj2;
                if (iIntValue <= 0) {
                    for (String str3 : linkedList3) {
                        qVar.f9225f.b(str3, bVarA.f9176e.a(str3), collectionItemView != null ? collectionItemView.getId() : null, null);
                    }
                    qVar.e();
                    return;
                }
                final Semaphore semaphore = new Semaphore(0);
                OnDuplicatesDialogEvent onDuplicatesDialogEvent = new OnDuplicatesDialogEvent(linkedList3.size(), itemCount, new OnDuplicatesDialogEvent.a() { // from class: J6.h
                    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
                    public final void a(boolean z10) {
                        q qVar2 = qVar;
                        qVar2.getClass();
                        Thread.currentThread().getName();
                        b bVar = bVarA;
                        r rVar = bVar.f9176e;
                        CollectionItemView collectionItemView2 = collectionItemView;
                        if (z10) {
                            int i10 = 0;
                            for (Object obj4 : bVar.f9172a) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    p042bi.o.z();
                                    throw null;
                                }
                                String str4 = (String) obj4;
                                qVar2.f9225f.b(str4, rVar.a(str4), collectionItemView2 != null ? collectionItemView2.getId() : null, null);
                                i10 = i11;
                            }
                        } else {
                            for (String str5 : linkedList3) {
                                qVar2.f9225f.b(str5, rVar.a(str5), collectionItemView2 != null ? collectionItemView2.getId() : null, null);
                            }
                        }
                        qVar2.e();
                        semaphore.release();
                    }
                });
                Thread.currentThread().getName();
                qVar.f9227h.c(onDuplicatesDialogEvent);
                qVar.f9230k.postValue(onDuplicatesDialogEvent);
                semaphore.acquire();
                return;
            case 2:
                C1614q c1614q = (C1614q) obj;
                c1614q.getClass();
                int i10 = C3.d0.f1720a;
                androidx.media3.exoplayer.c cVar = androidx.media3.exoplayer.c.this;
                cVar.getClass();
                cVar.f31743s.z((p509z3.r) obj3, (C1285f) obj2);
                return;
            default:
                T1.c.a aVar = (T1.c.a) obj3;
                p308oi.a aVar2 = (p308oi.a) obj2;
                if (((AtomicBoolean) obj).get()) {
                    return;
                }
                try {
                    aVar.a(aVar2.invoke());
                    return;
                } catch (Throwable th2) {
                    aVar.c(th2);
                    return;
                }
        }
    }
}
