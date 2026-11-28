package p509z3;

import C3.d0;
import F3.m;
import java.util.Objects;

/* JADX INFO: renamed from: z3.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7052o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C7052o f86807e = new a(0).a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f86808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f86809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f86810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f86811i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f86815d;

    /* JADX INFO: renamed from: z3.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f86816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f86817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f86818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f86819d;

        public a(int i10) {
            this.f86816a = i10;
        }

        public final C7052o a() {
            m.n(this.f86817b <= this.f86818c);
            return new C7052o(this);
        }
    }

    static {
        int i10 = d0.f1720a;
        f86808f = Integer.toString(0, 36);
        f86809g = Integer.toString(1, 36);
        f86810h = Integer.toString(2, 36);
        f86811i = Integer.toString(3, 36);
    }

    public C7052o(a aVar) {
        this.f86812a = aVar.f86816a;
        this.f86813b = aVar.f86817b;
        this.f86814c = aVar.f86818c;
        this.f86815d = aVar.f86819d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7052o)) {
            return false;
        }
        C7052o c7052o = (C7052o) obj;
        return this.f86812a == c7052o.f86812a && this.f86813b == c7052o.f86813b && this.f86814c == c7052o.f86814c && Objects.equals(this.f86815d, c7052o.f86815d);
    }

    public final int hashCode() {
        int i10 = (((((527 + this.f86812a) * 31) + this.f86813b) * 31) + this.f86814c) * 31;
        String str = this.f86815d;
        return i10 + (str == null ? 0 : str.hashCode());
    }
}
