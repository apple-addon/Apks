package p196J4;

import androidx.media3.exoplayer.C9200c;
import bi.C10076o;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.model.CollectionItemView;
import java.util.LinkedList;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import p047C3.C0519d0;
import p149Gj.C1708A;
import p174I3.C2216f;
import p198J6.C2832b;
import p198J6.C2833c;
import p198J6.C2847q;
import p216K3.C3192q;
import p399T1.C6265c;
import p803oi.InterfaceC21222a;
import p987z3.C25739r;

/* JADX INFO: renamed from: J4.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2606N1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8289a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8290b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8291c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f8292d;

    public /* synthetic */ RunnableC2606N1(Object obj, Object obj2, Object obj3, int i10) {
        this.f8289a = i10;
        this.f8290b = obj;
        this.f8291c = obj2;
        this.f8292d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        Object obj = this.f8290b;
        Object obj2 = this.f8292d;
        Object obj3 = this.f8291c;
        switch (this.f8289a) {
            case 0:
                ServiceC2625R1 serviceC2625R1 = (ServiceC2625R1) obj;
                C2767q2.e eVar = (C2767q2.e) obj3;
                if (serviceC2625R1.f8938l.m4471m(eVar, 50002)) {
                    C2677b2 c2677b2 = serviceC2625R1.f8336x;
                    String str = (String) obj2;
                    c2677b2.f8535H.mo4067q(c2677b2.f8534G, c2677b2.m4235z(eVar), str).mo8594o(new RunnableC2665Z1(c2677b2, eVar, str), new ExecutorC2640U1(c2677b2));
                    return;
                }
                return;
            case 1:
                final C2847q c2847q = (C2847q) obj;
                AbstractC10525l abstractC10525l = (AbstractC10525l) obj3;
                c2847q.f9342l.add(abstractC10525l);
                int itemCount = abstractC10525l.getItemCount();
                final C2832b c2832bM4685a = C2833c.f9289a.m4685a(abstractC10525l, 0, c2847q.f9332b);
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                for (String str2 : c2832bM4685a.f9283a) {
                    if (C1708A.m2860Q(str2)) {
                        throw new RuntimeException("detectDuplicatesQueryResults Store id is cannot be null or blank");
                    }
                    if (c2847q.f9343m.m4687a(str2)) {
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
                        c2847q.f9336f.m4689b(str3, c2832bM4685a.f9287e.m4697a(str3), collectionItemView != null ? collectionItemView.getId() : null, null);
                    }
                    c2847q.m4696e();
                    return;
                }
                final Semaphore semaphore = new Semaphore(0);
                OnDuplicatesDialogEvent onDuplicatesDialogEvent = new OnDuplicatesDialogEvent(linkedList3.size(), itemCount, new OnDuplicatesDialogEvent.InterfaceC10506a() { // from class: J6.h
                    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.InterfaceC10506a
                    /* JADX INFO: renamed from: a */
                    public final void mo3650a(boolean z10) {
                        C2847q c2847q2 = c2847q;
                        c2847q2.getClass();
                        Thread.currentThread().getName();
                        C2832b c2832b = c2832bM4685a;
                        C2848r c2848r = c2832b.f9287e;
                        CollectionItemView collectionItemView2 = collectionItemView;
                        if (z10) {
                            int i10 = 0;
                            for (Object obj4 : c2832b.f9283a) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    C10076o.m14396z();
                                    throw null;
                                }
                                String str4 = (String) obj4;
                                c2847q2.f9336f.m4689b(str4, c2848r.m4697a(str4), collectionItemView2 != null ? collectionItemView2.getId() : null, null);
                                i10 = i11;
                            }
                        } else {
                            for (String str5 : linkedList3) {
                                c2847q2.f9336f.m4689b(str5, c2848r.m4697a(str5), collectionItemView2 != null ? collectionItemView2.getId() : null, null);
                            }
                        }
                        c2847q2.m4696e();
                        semaphore.release();
                    }
                });
                Thread.currentThread().getName();
                c2847q.f9338h.mo1744c(onDuplicatesDialogEvent);
                c2847q.f9341k.postValue(onDuplicatesDialogEvent);
                semaphore.acquire();
                return;
            case 2:
                C3192q c3192q = (C3192q) obj;
                c3192q.getClass();
                int i10 = C0519d0.f1713a;
                C9200c c9200c = C9200c.this;
                c9200c.getClass();
                c9200c.f32213s.mo3916z((C25739r) obj3, (C2216f) obj2);
                return;
            default:
                C6265c.a aVar = (C6265c.a) obj3;
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj2;
                if (((AtomicBoolean) obj).get()) {
                    return;
                }
                try {
                    aVar.m8605a(interfaceC21222a.invoke());
                    return;
                } catch (Throwable th2) {
                    aVar.m8607c(th2);
                    return;
                }
        }
    }
}
