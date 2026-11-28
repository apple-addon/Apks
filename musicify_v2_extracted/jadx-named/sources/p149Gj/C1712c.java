package p149Gj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p128Fj.InterfaceC1460i;
import p803oi.InterfaceC21237p;
import p819pi.InterfaceC21665a;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: Gj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1712c implements InterfaceC1460i<C23535f> {

    /* JADX INFO: renamed from: a */
    public final CharSequence f5566a;

    /* JADX INFO: renamed from: b */
    public final int f5567b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21237p<CharSequence, Integer, Pair<Integer, Integer>> f5568c;

    /* JADX INFO: renamed from: Gj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<C23535f>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public int f5569a = -1;

        /* JADX INFO: renamed from: b */
        public int f5570b;

        /* JADX INFO: renamed from: c */
        public int f5571c;

        /* JADX INFO: renamed from: d */
        public C23535f f5572d;

        /* JADX INFO: renamed from: e */
        public int f5573e;

        public a() {
            C1712c.this.getClass();
            int iM29860h = C23539j.m29860h(0, 0, C1712c.this.f5566a.length());
            this.f5570b = iM29860h;
            this.f5571c = iM29860h;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0079  */
        /* JADX INFO: renamed from: a */
        public final void m2909a() {
            Pair<Integer, Integer> pairInvoke;
            int i10 = this.f5571c;
            if (i10 < 0) {
                this.f5569a = 0;
                this.f5572d = null;
                return;
            }
            C1712c c1712c = C1712c.this;
            int i11 = c1712c.f5567b;
            if (i11 > 0) {
                int i12 = this.f5573e + 1;
                this.f5573e = i12;
                if (i12 >= i11) {
                    this.f5572d = new C23535f(this.f5570b, C1708A.m2854K(c1712c.f5566a), 1);
                    this.f5571c = -1;
                } else if (i10 > c1712c.f5566a.length() && (pairInvoke = c1712c.f5568c.invoke(c1712c.f5566a, Integer.valueOf(this.f5571c))) != null) {
                    int iIntValue = pairInvoke.component1().intValue();
                    int iIntValue2 = pairInvoke.component2().intValue();
                    this.f5572d = C23539j.m29866n(this.f5570b, iIntValue);
                    int i13 = iIntValue + iIntValue2;
                    this.f5570b = i13;
                    this.f5571c = i13 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f5572d = new C23535f(this.f5570b, C1708A.m2854K(c1712c.f5566a), 1);
                    this.f5571c = -1;
                }
            } else if (i10 > c1712c.f5566a.length()) {
                this.f5572d = new C23535f(this.f5570b, C1708A.m2854K(c1712c.f5566a), 1);
                this.f5571c = -1;
            } else {
                int iIntValue3 = pairInvoke.component1().intValue();
                int iIntValue4 = pairInvoke.component2().intValue();
                this.f5572d = C23539j.m29866n(this.f5570b, iIntValue3);
                int i14 = iIntValue3 + iIntValue4;
                this.f5570b = i14;
                this.f5571c = i14 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f5569a = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f5569a == -1) {
                m2909a();
            }
            return this.f5569a == 1;
        }

        @Override // java.util.Iterator
        public final C23535f next() {
            if (this.f5569a == -1) {
                m2909a();
            }
            if (this.f5569a == 0) {
                throw new NoSuchElementException();
            }
            C23535f c23535f = this.f5572d;
            C19981l.m26523e(c23535f, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f5572d = null;
            this.f5569a = -1;
            return c23535f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1712c(CharSequence input, int i10, InterfaceC21237p interfaceC21237p) {
        C19981l.m26525g(input, "input");
        this.f5566a = input;
        this.f5567b = i10;
        this.f5568c = interfaceC21237p;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<C23535f> iterator() {
        return new a();
    }
}
