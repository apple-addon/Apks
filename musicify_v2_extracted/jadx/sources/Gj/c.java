package Gj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Fj.i<p425ui.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f5520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<CharSequence, Integer, Pair<Integer, Integer>> f5522c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<p425ui.f>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5523a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p425ui.f f5526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5527e;

        public a() {
            c.this.getClass();
            int iH = p425ui.j.h(0, 0, c.this.f5520a.length());
            this.f5524b = iH;
            this.f5525c = iH;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0079  */
        public final void a() {
            Pair<Integer, Integer> pairInvoke;
            int i10 = this.f5525c;
            if (i10 < 0) {
                this.f5523a = 0;
                this.f5526d = null;
                return;
            }
            c cVar = c.this;
            int i11 = cVar.f5521b;
            if (i11 > 0) {
                int i12 = this.f5527e + 1;
                this.f5527e = i12;
                if (i12 >= i11) {
                    this.f5526d = new p425ui.f(this.f5524b, A.K(cVar.f5520a), 1);
                    this.f5525c = -1;
                } else if (i10 > cVar.f5520a.length() && (pairInvoke = cVar.f5522c.invoke(cVar.f5520a, Integer.valueOf(this.f5525c))) != null) {
                    int iIntValue = pairInvoke.component1().intValue();
                    int iIntValue2 = pairInvoke.component2().intValue();
                    this.f5526d = p425ui.j.n(this.f5524b, iIntValue);
                    int i13 = iIntValue + iIntValue2;
                    this.f5524b = i13;
                    this.f5525c = i13 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f5526d = new p425ui.f(this.f5524b, A.K(cVar.f5520a), 1);
                    this.f5525c = -1;
                }
            } else if (i10 > cVar.f5520a.length()) {
                this.f5526d = new p425ui.f(this.f5524b, A.K(cVar.f5520a), 1);
                this.f5525c = -1;
            } else {
                int iIntValue3 = pairInvoke.component1().intValue();
                int iIntValue4 = pairInvoke.component2().intValue();
                this.f5526d = p425ui.j.n(this.f5524b, iIntValue3);
                int i14 = iIntValue3 + iIntValue4;
                this.f5524b = i14;
                this.f5525c = i14 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f5523a = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f5523a == -1) {
                a();
            }
            return this.f5523a == 1;
        }

        @Override // java.util.Iterator
        public final p425ui.f next() {
            if (this.f5523a == -1) {
                a();
            }
            if (this.f5523a == 0) {
                throw new NoSuchElementException();
            }
            p425ui.f fVar = this.f5526d;
            kotlin.jvm.internal.l.e(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f5526d = null;
            this.f5523a = -1;
            return fVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(CharSequence input, int i10, p308oi.p pVar) {
        kotlin.jvm.internal.l.g(input, "input");
        this.f5520a = input;
        this.f5521b = i10;
        this.f5522c = pVar;
    }

    @Override // Fj.i
    public final Iterator<p425ui.f> iterator() {
        return new a();
    }
}
