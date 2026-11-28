package p945x4;

import com.google.android.exoplayer2.C16311C;
import java.util.ArrayDeque;
import p047C3.C0519d0;
import p082Dg.C0865i;
import p112F3.C1255m;
import p138G8.C1584e;
import p154H3.C1889e;
import p924w4.AbstractC24307m;
import p924w4.C24304j;
import p924w4.C24306l;
import p924w4.InterfaceC24303i;

/* JADX INFO: renamed from: x4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC24909c implements InterfaceC24303i {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque<a> f84834a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<AbstractC24307m> f84835b;

    /* JADX INFO: renamed from: c */
    public final ArrayDeque<a> f84836c;

    /* JADX INFO: renamed from: d */
    public a f84837d;

    /* JADX INFO: renamed from: e */
    public long f84838e;

    /* JADX INFO: renamed from: f */
    public long f84839f;

    /* JADX INFO: renamed from: g */
    public long f84840g;

    /* JADX INFO: renamed from: x4.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C24306l implements Comparable<a> {

        /* JADX INFO: renamed from: k */
        public long f84841k;

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            if (m3177e(4) != aVar2.m3177e(4)) {
                return m3177e(4) ? 1 : -1;
            }
            long j10 = this.f6120f - aVar2.f6120f;
            if (j10 == 0) {
                j10 = this.f84841k - aVar2.f84841k;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: x4.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC24307m {

        /* JADX INFO: renamed from: f */
        public C1584e f84842f;

        @Override // p154H3.AbstractC1891g
        /* JADX INFO: renamed from: n */
        public final void mo3185n() {
            C1584e c1584e = this.f84842f;
            c1584e.getClass();
            AbstractC24909c abstractC24909c = (AbstractC24909c) c1584e.f5130b;
            abstractC24909c.getClass();
            mo3184g();
            abstractC24909c.f84835b.add(this);
        }
    }

    public AbstractC24909c() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f84834a.add(new a());
        }
        this.f84835b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            ArrayDeque<AbstractC24307m> arrayDeque = this.f84835b;
            C1584e c1584e = new C1584e(this, 5);
            b bVar = new b();
            bVar.f84842f = c1584e;
            arrayDeque.add(bVar);
        }
        this.f84836c = new ArrayDeque<>();
        this.f84840g = C16311C.TIME_UNSET;
    }

    @Override // p154H3.InterfaceC1888d
    /* JADX INFO: renamed from: a */
    public final void mo3178a(long j10) {
        this.f84840g = j10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    @Override // p154H3.InterfaceC1888d
    /* JADX INFO: renamed from: b */
    public final void mo3179b(C24306l c24306l) throws C1889e {
        C1255m.m2200n(c24306l == this.f84837d);
        a aVar = (a) c24306l;
        if (aVar.m3177e(4)) {
            long j10 = this.f84839f;
            this.f84839f = 1 + j10;
            aVar.f84841k = j10;
            this.f84836c.add(aVar);
        } else {
            long j11 = aVar.f6120f;
            if (j11 != Long.MIN_VALUE) {
                long j12 = this.f84840g;
                if (j12 == C16311C.TIME_UNSET || j11 >= j12) {
                    long j13 = this.f84839f;
                    this.f84839f = 1 + j13;
                    aVar.f84841k = j13;
                    this.f84836c.add(aVar);
                } else {
                    aVar.mo3180g();
                    this.f84834a.add(aVar);
                }
            } else {
                long j14 = this.f84839f;
                this.f84839f = 1 + j14;
                aVar.f84841k = j14;
                this.f84836c.add(aVar);
            }
        }
        this.f84837d = null;
    }

    /* JADX INFO: renamed from: c */
    public abstract C0865i mo31058c();

    /* JADX INFO: renamed from: d */
    public abstract void mo31059d(a aVar);

    @Override // p154H3.InterfaceC1888d
    public final C24306l dequeueInputBuffer() throws C1889e {
        C1255m.m2211y(this.f84837d == null);
        ArrayDeque<a> arrayDeque = this.f84834a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        a aVarPollFirst = arrayDeque.pollFirst();
        this.f84837d = aVarPollFirst;
        return aVarPollFirst;
    }

    @Override // p154H3.InterfaceC1888d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC24307m dequeueOutputBuffer() throws C24304j {
        ArrayDeque<AbstractC24307m> arrayDeque = this.f84835b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque<a> arrayDeque2 = this.f84836c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            a aVarPeek = arrayDeque2.peek();
            int i10 = C0519d0.f1713a;
            if (aVarPeek.f6120f > this.f84838e) {
                return null;
            }
            a aVarPoll = arrayDeque2.poll();
            boolean zM3177e = aVarPoll.m3177e(4);
            ArrayDeque<a> arrayDeque3 = this.f84834a;
            if (zM3177e) {
                AbstractC24307m abstractC24307mPollFirst = arrayDeque.pollFirst();
                abstractC24307mPollFirst.m3176a(4);
                aVarPoll.mo3180g();
                arrayDeque3.add(aVarPoll);
                return abstractC24307mPollFirst;
            }
            mo31059d(aVarPoll);
            if (mo31061f()) {
                C0865i c0865iMo31058c = mo31058c();
                AbstractC24307m abstractC24307mPollFirst2 = arrayDeque.pollFirst();
                long j10 = aVarPoll.f6120f;
                abstractC24307mPollFirst2.f6123b = j10;
                abstractC24307mPollFirst2.f82058d = c0865iMo31058c;
                abstractC24307mPollFirst2.f82059e = j10;
                aVarPoll.mo3180g();
                arrayDeque3.add(aVarPoll);
                return abstractC24307mPollFirst2;
            }
            aVarPoll.mo3180g();
            arrayDeque3.add(aVarPoll);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo31061f();

    @Override // p154H3.InterfaceC1888d
    public void flush() {
        ArrayDeque<a> arrayDeque;
        this.f84839f = 0L;
        this.f84838e = 0L;
        while (true) {
            ArrayDeque<a> arrayDeque2 = this.f84836c;
            boolean zIsEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.f84834a;
            if (zIsEmpty) {
                break;
            }
            a aVarPoll = arrayDeque2.poll();
            int i10 = C0519d0.f1713a;
            aVarPoll.mo3180g();
            arrayDeque.add(aVarPoll);
        }
        a aVar = this.f84837d;
        if (aVar != null) {
            aVar.mo3180g();
            arrayDeque.add(aVar);
            this.f84837d = null;
        }
    }

    @Override // p924w4.InterfaceC24303i
    public final void setPositionUs(long j10) {
        this.f84838e = j10;
    }

    @Override // p154H3.InterfaceC1888d
    public void release() {
    }
}
