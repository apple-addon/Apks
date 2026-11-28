package p258M5;

import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: M5.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3643v {

    /* JADX INFO: renamed from: a */
    public static final a.c f12436a = new a.c();

    /* JADX INFO: renamed from: b */
    public static final a.b f12437b = new a.b();

    /* JADX INFO: renamed from: M5.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: M5.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25984a extends a {

            /* JADX INFO: renamed from: a */
            public final Throwable f12438a;

            public C25984a(Throwable th2) {
                this.f12438a = th2;
            }

            public final String toString() {
                return "FAILURE (" + this.f12438a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: M5.v$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            public final String toString() {
                return "IN_PROGRESS";
            }
        }

        /* JADX INFO: renamed from: M5.v$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {
            public final String toString() {
                return "SUCCESS";
            }
        }
    }

    InterfaceFutureC8297q<a.c> getResult();
}
