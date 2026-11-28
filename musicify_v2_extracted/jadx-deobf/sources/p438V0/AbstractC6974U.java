package p438V0;

import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p419U0.C6544d;
import p419U0.C6545e;

/* JADX INFO: renamed from: V0.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6974U {

    /* JADX INFO: renamed from: V0.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6974U {

        /* JADX INFO: renamed from: a */
        public final C7000k f23505a;

        public a(C7000k c7000k) {
            this.f23505a = c7000k;
        }

        @Override // p438V0.AbstractC6974U
        /* JADX INFO: renamed from: a */
        public final C6544d mo9369a() {
            return this.f23505a.m9442a();
        }
    }

    /* JADX INFO: renamed from: V0.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC6974U {

        /* JADX INFO: renamed from: a */
        public final C6544d f23506a;

        public b(C6544d c6544d) {
            this.f23506a = c6544d;
        }

        @Override // p438V0.AbstractC6974U
        /* JADX INFO: renamed from: a */
        public final C6544d mo9369a() {
            return this.f23506a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return C19981l.m26521c(this.f23506a, ((b) obj).f23506a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f23506a.hashCode();
        }
    }

    /* JADX INFO: renamed from: V0.U$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC6974U {

        /* JADX INFO: renamed from: a */
        public final C6545e f23507a;

        /* JADX INFO: renamed from: b */
        public final C7000k f23508b;

        public c(C6545e c6545e) {
            C7000k c7000kM9449a;
            this.f23507a = c6545e;
            if (C1118N.m1833f(c6545e)) {
                c7000kM9449a = null;
            } else {
                c7000kM9449a = C7004m.m9449a();
                c7000kM9449a.mo9386A(c6545e, InterfaceC6977X.a.CounterClockwise);
            }
            this.f23508b = c7000kM9449a;
        }

        @Override // p438V0.AbstractC6974U
        /* JADX INFO: renamed from: a */
        public final C6544d mo9369a() {
            C6545e c6545e = this.f23507a;
            return new C6544d(c6545e.f22025a, c6545e.f22026b, c6545e.f22027c, c6545e.f22028d);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return C19981l.m26521c(this.f23507a, ((c) obj).f23507a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f23507a.hashCode();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract C6544d mo9369a();
}
