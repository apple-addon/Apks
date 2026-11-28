package p470x4;

import C3.d0;
import G8.e;
import com.google.android.exoplayer2.C;
import java.util.ArrayDeque;
import p450w4.i;
import p450w4.j;
import p450w4.l;
import p450w4.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<a> f82980a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<m> f82981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque<a> f82982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f82983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f82984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f82985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f82986g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends l implements Comparable<a> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f82987k;

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            if (e(4) != aVar2.e(4)) {
                return e(4) ? 1 : -1;
            }
            long j10 = this.f6070f - aVar2.f6070f;
            if (j10 == 0) {
                j10 = this.f82987k - aVar2.f82987k;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends m {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public e f82988f;

        @Override // H3.g
        public final void n() {
            e eVar = this.f82988f;
            eVar.getClass();
            c cVar = (c) eVar.f5092b;
            cVar.getClass();
            g();
            cVar.f82981b.add(this);
        }
    }

    public c() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f82980a.add(new a());
        }
        this.f82981b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            ArrayDeque<m> arrayDeque = this.f82981b;
            e eVar = new e(this, 5);
            b bVar = new b();
            bVar.f82988f = eVar;
            arrayDeque.add(bVar);
        }
        this.f82982c = new ArrayDeque<>();
        this.f82986g = C.TIME_UNSET;
    }

    @Override // H3.d
    public final void a(long j10) {
        this.f82986g = j10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    @Override // H3.d
    public final void b(l lVar) throws H3.e {
        F3.m.n(lVar == this.f82983d);
        a aVar = (a) lVar;
        if (aVar.e(4)) {
            long j10 = this.f82985f;
            this.f82985f = 1 + j10;
            aVar.f82987k = j10;
            this.f82982c.add(aVar);
        } else {
            long j11 = aVar.f6070f;
            if (j11 != Long.MIN_VALUE) {
                long j12 = this.f82986g;
                if (j12 == C.TIME_UNSET || j11 >= j12) {
                    long j13 = this.f82985f;
                    this.f82985f = 1 + j13;
                    aVar.f82987k = j13;
                    this.f82982c.add(aVar);
                } else {
                    aVar.g();
                    this.f82980a.add(aVar);
                }
            } else {
                long j14 = this.f82985f;
                this.f82985f = 1 + j14;
                aVar.f82987k = j14;
                this.f82982c.add(aVar);
            }
        }
        this.f82983d = null;
    }

    public abstract Dg.i c();

    public abstract void d(a aVar);

    @Override // H3.d
    public final l dequeueInputBuffer() throws H3.e {
        F3.m.y(this.f82983d == null);
        ArrayDeque<a> arrayDeque = this.f82980a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        a aVarPollFirst = arrayDeque.pollFirst();
        this.f82983d = aVarPollFirst;
        return aVarPollFirst;
    }

    @Override // H3.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public m dequeueOutputBuffer() throws j {
        ArrayDeque<m> arrayDeque = this.f82981b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque<a> arrayDeque2 = this.f82982c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            a aVarPeek = arrayDeque2.peek();
            int i10 = d0.f1720a;
            if (aVarPeek.f6070f > this.f82984e) {
                return null;
            }
            a aVarPoll = arrayDeque2.poll();
            boolean zE = aVarPoll.e(4);
            ArrayDeque<a> arrayDeque3 = this.f82980a;
            if (zE) {
                m mVarPollFirst = arrayDeque.pollFirst();
                mVarPollFirst.a(4);
                aVarPoll.g();
                arrayDeque3.add(aVarPoll);
                return mVarPollFirst;
            }
            d(aVarPoll);
            if (f()) {
                Dg.i iVarC = c();
                m mVarPollFirst2 = arrayDeque.pollFirst();
                long j10 = aVarPoll.f6070f;
                mVarPollFirst2.f6073b = j10;
                mVarPollFirst2.f80231d = iVarC;
                mVarPollFirst2.f80232e = j10;
                aVarPoll.g();
                arrayDeque3.add(aVarPoll);
                return mVarPollFirst2;
            }
            aVarPoll.g();
            arrayDeque3.add(aVarPoll);
        }
    }

    public abstract boolean f();

    @Override // H3.d
    public void flush() {
        ArrayDeque<a> arrayDeque;
        this.f82985f = 0L;
        this.f82984e = 0L;
        while (true) {
            ArrayDeque<a> arrayDeque2 = this.f82982c;
            boolean zIsEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.f82980a;
            if (zIsEmpty) {
                break;
            }
            a aVarPoll = arrayDeque2.poll();
            int i10 = d0.f1720a;
            aVarPoll.g();
            arrayDeque.add(aVarPoll);
        }
        a aVar = this.f82983d;
        if (aVar != null) {
            aVar.g();
            arrayDeque.add(aVar);
            this.f82983d = null;
        }
    }

    @Override // p450w4.i
    public final void setPositionUs(long j10) {
        this.f82984e = j10;
    }

    @Override // H3.d
    public void release() {
    }
}
