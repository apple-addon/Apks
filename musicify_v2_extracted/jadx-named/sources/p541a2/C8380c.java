package p541a2;

import p519Z1.C8042a;
import p519Z1.C8045d;
import p519Z1.C8047f;
import p573c2.C10107a;
import p573c2.C10116j;

/* JADX INFO: renamed from: a2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8380c extends C8045d {

    /* JADX INFO: renamed from: n0 */
    public C8047f.c f29090n0;

    /* JADX INFO: renamed from: o0 */
    public int f29091o0;

    /* JADX INFO: renamed from: p0 */
    public C10107a f29092p0;

    /* JADX INFO: renamed from: a2.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29093a;

        static {
            int[] iArr = new int[C8047f.c.values().length];
            f29093a = iArr;
            try {
                iArr[C8047f.c.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29093a[C8047f.c.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29093a[C8047f.c.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29093a[C8047f.c.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29093a[C8047f.c.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29093a[C8047f.c.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C8380c(C8047f c8047f) {
        super(c8047f, C8047f.d.BARRIER);
    }

    @Override // p519Z1.C8045d, p519Z1.C8042a, p519Z1.InterfaceC8046e
    public final void apply() {
        mo10594s();
        int i10 = a.f29093a[this.f29090n0.ordinal()];
        int i11 = 3;
        if (i10 == 3 || i10 == 4) {
            i11 = 1;
        } else if (i10 == 5) {
            i11 = 2;
        } else if (i10 != 6) {
            i11 = 0;
        }
        C10107a c10107a = this.f29092p0;
        c10107a.f36937x0 = i11;
        c10107a.f36939z0 = this.f29091o0;
    }

    @Override // p519Z1.C8042a
    /* JADX INFO: renamed from: k */
    public final C8042a mo10575k(int i10) {
        this.f29091o0 = i10;
        return this;
    }

    @Override // p519Z1.C8042a
    /* JADX INFO: renamed from: l */
    public final C8042a mo10576l(Float f10) {
        this.f29091o0 = this.f27983k0.mo8847c(f10);
        return this;
    }

    @Override // p519Z1.C8045d
    /* JADX INFO: renamed from: s */
    public final C10116j mo10594s() {
        if (this.f29092p0 == null) {
            this.f29092p0 = new C10107a();
        }
        return this.f29092p0;
    }
}
