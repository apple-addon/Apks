package p291o1;

import p020ai.n;
import p381sa.d;

/* JADX INFO: renamed from: o1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5579o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f66788a = new d(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f66789b = new d(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f66790c = new d(3);

    /* JADX INFO: renamed from: o1.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66791a;

        static {
            int[] iArr = new int[EnumC5589y.values().length];
            try {
                iArr[EnumC5589y.LookaheadMeasurement.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5589y.LookaheadPlacement.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5589y.Measurement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC5589y.Placement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f66791a = iArr;
        }
    }

    public final void a(E e10, EnumC5589y enumC5589y) {
        int i10 = a.f66791a[enumC5589y.ordinal()];
        d dVar = this.f66788a;
        d dVar2 = this.f66790c;
        if (i10 == 1) {
            dVar.a(e10);
            dVar2.a(e10);
            return;
        }
        d dVar3 = this.f66789b;
        if (i10 == 2) {
            dVar3.a(e10);
            dVar2.a(e10);
            return;
        }
        if (i10 == 3) {
            if (e10.f66495j != null) {
                dVar2.a(e10);
                return;
            } else {
                dVar.a(e10);
                return;
            }
        }
        if (i10 != 4) {
            throw new n();
        }
        if (e10.f66495j != null) {
            dVar2.a(e10);
        } else {
            dVar3.a(e10);
        }
    }

    public final boolean b(E e10) {
        return !(e10.f66495j == null) && (((H0) this.f66788a.f75504b).contains(e10) || ((H0) this.f66789b.f75504b).contains(e10));
    }

    public final boolean c() {
        return !(((H0) this.f66788a.f75504b).isEmpty() && ((H0) this.f66790c.f75504b).isEmpty() && ((H0) this.f66789b.f75504b).isEmpty());
    }
}
