package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f10847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f10848c;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends l {
        @Override // Kc.l
        public final boolean a() {
            return true;
        }

        @Override // Kc.l
        public final boolean b() {
            return true;
        }

        @Override // Kc.l
        public final boolean c(Ic.a aVar) {
            return aVar == Ic.a.REMOTE;
        }

        @Override // Kc.l
        public final boolean d(boolean z10, Ic.a aVar, Ic.c cVar) {
            return (aVar == Ic.a.RESOURCE_DISK_CACHE || aVar == Ic.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends l {
        @Override // Kc.l
        public final boolean a() {
            return false;
        }

        @Override // Kc.l
        public final boolean b() {
            return false;
        }

        @Override // Kc.l
        public final boolean c(Ic.a aVar) {
            return false;
        }

        @Override // Kc.l
        public final boolean d(boolean z10, Ic.a aVar, Ic.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends l {
        @Override // Kc.l
        public final boolean a() {
            return true;
        }

        @Override // Kc.l
        public final boolean b() {
            return false;
        }

        @Override // Kc.l
        public final boolean c(Ic.a aVar) {
            return (aVar == Ic.a.DATA_DISK_CACHE || aVar == Ic.a.MEMORY_CACHE) ? false : true;
        }

        @Override // Kc.l
        public final boolean d(boolean z10, Ic.a aVar, Ic.c cVar) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends l {
        @Override // Kc.l
        public final boolean a() {
            return false;
        }

        @Override // Kc.l
        public final boolean b() {
            return true;
        }

        @Override // Kc.l
        public final boolean c(Ic.a aVar) {
            return false;
        }

        @Override // Kc.l
        public final boolean d(boolean z10, Ic.a aVar, Ic.c cVar) {
            return (aVar == Ic.a.RESOURCE_DISK_CACHE || aVar == Ic.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends l {
        @Override // Kc.l
        public final boolean a() {
            return true;
        }

        @Override // Kc.l
        public final boolean b() {
            return true;
        }

        @Override // Kc.l
        public final boolean c(Ic.a aVar) {
            return aVar == Ic.a.REMOTE;
        }

        @Override // Kc.l
        public final boolean d(boolean z10, Ic.a aVar, Ic.c cVar) {
            return ((z10 && aVar == Ic.a.DATA_DISK_CACHE) || aVar == Ic.a.LOCAL) && cVar == Ic.c.TRANSFORMED;
        }
    }

    static {
        new a();
        f10846a = new b();
        f10847b = new c();
        new d();
        f10848c = new e();
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(Ic.a aVar);

    public abstract boolean d(boolean z10, Ic.a aVar, Ic.c cVar);
}
