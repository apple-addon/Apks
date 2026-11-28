package p069D3;

import com.google.android.exoplayer2.C16311C;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;
import p047C3.C0497K;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: D3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0782j {

    /* JADX INFO: renamed from: a */
    public final b f2647a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<C0497K> f2648b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    public final ArrayDeque<a> f2649c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final PriorityQueue<a> f2650d = new PriorityQueue<>();

    /* JADX INFO: renamed from: e */
    public int f2651e = -1;

    /* JADX INFO: renamed from: f */
    public a f2652f;

    /* JADX INFO: renamed from: D3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: b */
        public long f2654b = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: a */
        public final ArrayList f2653a = new ArrayList();

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            return Long.compare(this.f2654b, aVar.f2654b);
        }
    }

    /* JADX INFO: renamed from: D3.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo828b(long j10, C0497K c0497k);
    }

    public C0782j(b bVar) {
        this.f2647a = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r9 < r1.f2654b) goto L34;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1434a(long j10, C0497K c0497k) {
        int i10;
        if (j10 != C16311C.TIME_UNSET && (i10 = this.f2651e) != 0) {
            PriorityQueue<a> priorityQueue = this.f2650d;
            if (i10 != -1 && priorityQueue.size() >= this.f2651e) {
                a aVarPeek = priorityQueue.peek();
                int i11 = C0519d0.f1713a;
            }
            ArrayDeque<C0497K> arrayDeque = this.f2648b;
            C0497K c0497k2 = arrayDeque.isEmpty() ? new C0497K() : arrayDeque.pop();
            c0497k2.m880K(c0497k.m885a());
            System.arraycopy(c0497k.f1631a, c0497k.f1632b, c0497k2.f1631a, 0, c0497k2.m885a());
            a aVar = this.f2652f;
            if (aVar != null && j10 == aVar.f2654b) {
                aVar.f2653a.add(c0497k2);
                return;
            }
            ArrayDeque<a> arrayDeque2 = this.f2649c;
            a aVar2 = arrayDeque2.isEmpty() ? new a() : arrayDeque2.pop();
            aVar2.getClass();
            C1255m.m2200n(j10 != C16311C.TIME_UNSET);
            ArrayList arrayList = aVar2.f2653a;
            C1255m.m2211y(arrayList.isEmpty());
            aVar2.f2654b = j10;
            arrayList.add(c0497k2);
            priorityQueue.add(aVar2);
            this.f2652f = aVar2;
            int i12 = this.f2651e;
            if (i12 != -1) {
                m1435b(i12);
                return;
            }
            return;
        }
        this.f2647a.mo828b(j10, c0497k);
    }

    /* JADX INFO: renamed from: b */
    public final void m1435b(int i10) {
        ArrayList arrayList;
        while (true) {
            PriorityQueue<a> priorityQueue = this.f2650d;
            if (priorityQueue.size() <= i10) {
                return;
            }
            a aVarPoll = priorityQueue.poll();
            int i11 = C0519d0.f1713a;
            int i12 = 0;
            while (true) {
                int size = aVarPoll.f2653a.size();
                arrayList = aVarPoll.f2653a;
                if (i12 >= size) {
                    break;
                }
                this.f2647a.mo828b(aVarPoll.f2654b, (C0497K) arrayList.get(i12));
                this.f2648b.push((C0497K) arrayList.get(i12));
                i12++;
            }
            arrayList.clear();
            a aVar = this.f2652f;
            if (aVar != null && aVar.f2654b == aVarPoll.f2654b) {
                this.f2652f = null;
            }
            this.f2649c.push(aVarPoll);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1436c(int i10) {
        C1255m.m2211y(i10 >= 0);
        this.f2651e = i10;
        m1435b(i10);
    }
}
