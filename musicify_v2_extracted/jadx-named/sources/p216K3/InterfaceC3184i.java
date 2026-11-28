package p216K3;

import android.media.AudioDeviceInfo;
import java.util.Objects;
import p047C3.C0503Q;
import p987z3.C25727f;
import p987z3.C25739r;

/* JADX INFO: renamed from: K3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3184i {

    /* JADX INFO: renamed from: K3.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Exception {
    }

    /* JADX INFO: renamed from: K3.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C25739r f10470a;

        /* JADX INFO: renamed from: b */
        public final C25727f f10471b;

        /* JADX INFO: renamed from: c */
        public final AudioDeviceInfo f10472c;

        /* JADX INFO: renamed from: d */
        public final boolean f10473d;

        /* JADX INFO: renamed from: e */
        public final int f10474e;

        /* JADX INFO: renamed from: f */
        public final int f10475f;

        /* JADX INFO: renamed from: g */
        public final boolean f10476g;

        /* JADX INFO: renamed from: h */
        public final int f10477h;

        /* JADX INFO: renamed from: K3.i$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final C25739r f10478a;

            /* JADX INFO: renamed from: c */
            public AudioDeviceInfo f10480c;

            /* JADX INFO: renamed from: d */
            public boolean f10481d;

            /* JADX INFO: renamed from: g */
            public boolean f10484g;

            /* JADX INFO: renamed from: b */
            public C25727f f10479b = C25727f.f88664i;

            /* JADX INFO: renamed from: e */
            public int f10482e = 0;

            /* JADX INFO: renamed from: f */
            public int f10483f = -1;

            /* JADX INFO: renamed from: h */
            public int f10485h = -1;

            public a(C25739r c25739r) {
                this.f10478a = c25739r;
            }
        }

        public b(a aVar) {
            this.f10470a = aVar.f10478a;
            this.f10471b = aVar.f10479b;
            this.f10472c = aVar.f10480c;
            this.f10473d = aVar.f10481d;
            this.f10474e = aVar.f10482e;
            this.f10475f = aVar.f10483f;
            this.f10476g = aVar.f10484g;
            this.f10477h = aVar.f10485h;
        }
    }

    /* JADX INFO: renamed from: K3.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final boolean f10486a;

        /* JADX INFO: renamed from: b */
        public final boolean f10487b;

        /* JADX INFO: renamed from: c */
        public final boolean f10488c;

        /* JADX INFO: renamed from: d */
        public final int f10489d;

        /* JADX INFO: renamed from: K3.i$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public boolean f10490a;

            /* JADX INFO: renamed from: b */
            public boolean f10491b;

            /* JADX INFO: renamed from: c */
            public boolean f10492c;

            /* JADX INFO: renamed from: d */
            public int f10493d = 0;

            /* JADX INFO: renamed from: a */
            public final c m5036a() {
                if (this.f10490a || !(this.f10491b || this.f10492c)) {
                    return new c(this);
                }
                throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            }
        }

        static {
            new a().m5036a();
        }

        public c(a aVar) {
            this.f10486a = aVar.f10490a;
            this.f10487b = aVar.f10491b;
            this.f10488c = aVar.f10492c;
            this.f10489d = aVar.f10493d;
        }
    }

    /* JADX INFO: renamed from: K3.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Exception {
    }

    /* JADX INFO: renamed from: K3.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo4953a();
    }

    /* JADX INFO: renamed from: K3.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final int f10494a;

        /* JADX INFO: renamed from: b */
        public final int f10495b;

        /* JADX INFO: renamed from: c */
        public final int f10496c;

        /* JADX INFO: renamed from: d */
        public final boolean f10497d;

        /* JADX INFO: renamed from: e */
        public final boolean f10498e;

        /* JADX INFO: renamed from: f */
        public final int f10499f;

        /* JADX INFO: renamed from: g */
        public final C25727f f10500g;

        /* JADX INFO: renamed from: h */
        public final int f10501h;

        /* JADX INFO: renamed from: i */
        public final int f10502i;

        /* JADX INFO: renamed from: j */
        public final boolean f10503j;

        /* JADX INFO: renamed from: k */
        public final boolean f10504k;

        /* JADX INFO: renamed from: K3.i$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public int f10505a;

            /* JADX INFO: renamed from: b */
            public int f10506b;

            /* JADX INFO: renamed from: c */
            public int f10507c;

            /* JADX INFO: renamed from: d */
            public boolean f10508d;

            /* JADX INFO: renamed from: e */
            public boolean f10509e;

            /* JADX INFO: renamed from: f */
            public int f10510f;

            /* JADX INFO: renamed from: g */
            public C25727f f10511g;

            /* JADX INFO: renamed from: h */
            public int f10512h;

            /* JADX INFO: renamed from: i */
            public int f10513i;

            /* JADX INFO: renamed from: j */
            public boolean f10514j;

            /* JADX INFO: renamed from: k */
            public boolean f10515k;
        }

        public f(a aVar) {
            this.f10494a = aVar.f10505a;
            this.f10495b = aVar.f10506b;
            this.f10496c = aVar.f10507c;
            this.f10497d = aVar.f10508d;
            this.f10498e = aVar.f10509e;
            this.f10499f = aVar.f10510f;
            this.f10500g = aVar.f10511g;
            this.f10501h = aVar.f10512h;
            this.f10502i = aVar.f10513i;
            this.f10503j = aVar.f10514j;
            this.f10504k = aVar.f10515k;
        }

        /* JADX INFO: renamed from: a */
        public final a m5037a() {
            a aVar = new a();
            aVar.f10505a = this.f10494a;
            aVar.f10506b = this.f10495b;
            aVar.f10507c = this.f10496c;
            aVar.f10508d = this.f10497d;
            aVar.f10509e = this.f10498e;
            aVar.f10510f = this.f10499f;
            aVar.f10511g = this.f10500g;
            aVar.f10512h = this.f10501h;
            aVar.f10513i = this.f10502i;
            aVar.f10514j = this.f10503j;
            aVar.f10515k = this.f10504k;
            return aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            return this.f10494a == fVar.f10494a && this.f10495b == fVar.f10495b && this.f10496c == fVar.f10496c && this.f10497d == fVar.f10497d && this.f10498e == fVar.f10498e && this.f10499f == fVar.f10499f && this.f10501h == fVar.f10501h && this.f10502i == fVar.f10502i && this.f10503j == fVar.f10503j && this.f10504k == fVar.f10504k && this.f10500g.equals(fVar.f10500g);
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f10494a), Integer.valueOf(this.f10495b), Integer.valueOf(this.f10496c), Boolean.valueOf(this.f10497d), Boolean.valueOf(this.f10498e), Integer.valueOf(this.f10499f), this.f10500g, Integer.valueOf(this.f10501h), Integer.valueOf(this.f10502i), Boolean.valueOf(this.f10504k), Boolean.valueOf(this.f10503j));
        }
    }

    /* JADX INFO: renamed from: a */
    c mo4937a(b bVar);

    /* JADX INFO: renamed from: b */
    void mo4938b(C3163K c3163k);

    /* JADX INFO: renamed from: c */
    C3199x mo4939c(f fVar) throws d;

    /* JADX INFO: renamed from: d */
    f mo4940d(b bVar) throws a;

    void release();

    /* JADX INFO: renamed from: e */
    default void mo4941e(C0503Q c0503q) {
    }
}
