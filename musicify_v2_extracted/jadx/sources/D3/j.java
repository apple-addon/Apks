package D3;

import C3.K;
import C3.d0;
import F3.m;
import com.google.android.exoplayer2.C;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<K> f2646b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque<a> f2647c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PriorityQueue<a> f2648d = new PriorityQueue<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2649e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f2650f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f2652b = C.TIME_UNSET;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f2651a = new ArrayList();

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            return Long.compare(this.f2652b, aVar.f2652b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void b(long j10, K k10);
    }

    public j(b bVar) {
        this.f2645a = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r9 < r1.f2652b) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r9, C3.K r11) {
        /*
            r8 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 == 0) goto L9a
            int r1 = r8.f2649e
            if (r1 == 0) goto L9a
            java.util.PriorityQueue<D3.j$a> r2 = r8.f2648d
            r3 = -1
            if (r1 == r3) goto L29
            int r1 = r2.size()
            int r4 = r8.f2649e
            if (r1 < r4) goto L29
            java.lang.Object r1 = r2.peek()
            D3.j$a r1 = (D3.j.a) r1
            int r4 = C3.d0.f1720a
            long r4 = r1.f2652b
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 >= 0) goto L29
            goto L9a
        L29:
            java.util.ArrayDeque<C3.K> r1 = r8.f2646b
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L37
            C3.K r1 = new C3.K
            r1.<init>()
            goto L3d
        L37:
            java.lang.Object r1 = r1.pop()
            C3.K r1 = (C3.K) r1
        L3d:
            int r4 = r11.a()
            r1.K(r4)
            byte[] r4 = r11.f1638a
            int r11 = r11.f1639b
            byte[] r5 = r1.f1638a
            int r6 = r1.a()
            r7 = 0
            java.lang.System.arraycopy(r4, r11, r5, r7, r6)
            D3.j$a r11 = r8.f2650f
            if (r11 == 0) goto L62
            long r4 = r11.f2652b
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 != 0) goto L62
            java.util.ArrayList r8 = r11.f2651a
            r8.add(r1)
            return
        L62:
            java.util.ArrayDeque<D3.j$a> r11 = r8.f2647c
            boolean r4 = r11.isEmpty()
            if (r4 == 0) goto L70
            D3.j$a r11 = new D3.j$a
            r11.<init>()
            goto L76
        L70:
            java.lang.Object r11 = r11.pop()
            D3.j$a r11 = (D3.j.a) r11
        L76:
            r11.getClass()
            if (r0 == 0) goto L7c
            r7 = 1
        L7c:
            F3.m.n(r7)
            java.util.ArrayList r0 = r11.f2651a
            boolean r4 = r0.isEmpty()
            F3.m.y(r4)
            r11.f2652b = r9
            r0.add(r1)
            r2.add(r11)
            r8.f2650f = r11
            int r9 = r8.f2649e
            if (r9 == r3) goto L99
            r8.b(r9)
        L99:
            return
        L9a:
            D3.j$b r8 = r8.f2645a
            r8.b(r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D3.j.a(long, C3.K):void");
    }

    public final void b(int i10) {
        ArrayList arrayList;
        while (true) {
            PriorityQueue<a> priorityQueue = this.f2648d;
            if (priorityQueue.size() <= i10) {
                return;
            }
            a aVarPoll = priorityQueue.poll();
            int i11 = d0.f1720a;
            int i12 = 0;
            while (true) {
                int size = aVarPoll.f2651a.size();
                arrayList = aVarPoll.f2651a;
                if (i12 >= size) {
                    break;
                }
                this.f2645a.b(aVarPoll.f2652b, (K) arrayList.get(i12));
                this.f2646b.push((K) arrayList.get(i12));
                i12++;
            }
            arrayList.clear();
            a aVar = this.f2650f;
            if (aVar != null && aVar.f2652b == aVarPoll.f2652b) {
                this.f2650f = null;
            }
            this.f2647c.push(aVarPoll);
        }
    }

    public final void c(int i10) {
        m.y(i10 >= 0);
        this.f2649e = i10;
        b(i10);
    }
}
