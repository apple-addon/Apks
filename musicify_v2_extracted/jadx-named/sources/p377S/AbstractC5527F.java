package p377S;

import kotlin.jvm.internal.C19981l;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;

/* JADX INFO: renamed from: S.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5527F {

    /* JADX INFO: renamed from: S.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC5527F {

        /* JADX INFO: renamed from: a */
        public final AbstractC5572a.a f18809a;

        public a(AbstractC5572a.a aVar) {
            this.f18809a = aVar;
        }

        @Override // p377S.AbstractC5527F
        /* JADX INFO: renamed from: a */
        public final int mo8130a(int i10, EnumC4300n enumC4300n, AbstractC20556y0 abstractC20556y0, int i11) {
            int iMo27065h = abstractC20556y0.mo27065h(this.f18809a.f18952a);
            if (iMo27065h == Integer.MIN_VALUE) {
                return 0;
            }
            int i12 = i11 - iMo27065h;
            return enumC4300n == EnumC4300n.Rtl ? (i10 - abstractC20556y0.f66670a) - i12 : i12;
        }

        @Override // p377S.AbstractC5527F
        /* JADX INFO: renamed from: b */
        public final Integer mo8131b(AbstractC20556y0 abstractC20556y0) {
            return Integer.valueOf(abstractC20556y0.mo27065h(this.f18809a.f18952a));
        }
    }

    /* JADX INFO: renamed from: S.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC5527F {

        /* JADX INFO: renamed from: a */
        public final C4276e.a f18810a;

        public b(C4276e.a aVar) {
            this.f18810a = aVar;
        }

        @Override // p377S.AbstractC5527F
        /* JADX INFO: renamed from: a */
        public final int mo8130a(int i10, EnumC4300n enumC4300n, AbstractC20556y0 abstractC20556y0, int i11) {
            return this.f18810a.mo6429a(abstractC20556y0.f66670a, i10, enumC4300n);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f18810a, ((b) obj).f18810a);
        }

        public final int hashCode() {
            return Float.hashCode(this.f18810a.f14539a);
        }

        public final String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.f18810a + ')';
        }
    }

    /* JADX INFO: renamed from: S.F$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC5527F {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4274c.c f18811a;

        public c(InterfaceC4274c.c cVar) {
            this.f18811a = cVar;
        }

        @Override // p377S.AbstractC5527F
        /* JADX INFO: renamed from: a */
        public final int mo8130a(int i10, EnumC4300n enumC4300n, AbstractC20556y0 abstractC20556y0, int i11) {
            return this.f18811a.mo6430a(abstractC20556y0.f66671b, i10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f18811a, ((c) obj).f18811a);
        }

        public final int hashCode() {
            return this.f18811a.hashCode();
        }

        public final String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.f18811a + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo8130a(int i10, EnumC4300n enumC4300n, AbstractC20556y0 abstractC20556y0, int i11);

    /* JADX INFO: renamed from: b */
    public Integer mo8131b(AbstractC20556y0 abstractC20556y0) {
        return null;
    }
}
