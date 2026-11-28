package p782nj;

/* JADX INFO: renamed from: nj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20888c {

    /* JADX INFO: renamed from: nj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC20888c {

        /* JADX INFO: renamed from: a */
        public static final a f67757a = new a();

        /* JADX INFO: renamed from: b */
        public static final int f67758b;

        static {
            C20889d.a aVar = C20889d.f67760c;
            aVar.getClass();
            int i10 = C20889d.f67768k;
            aVar.getClass();
            int i11 = C20889d.f67766i;
            aVar.getClass();
            f67758b = (~(C20889d.f67767j | i11)) & i10;
        }

        @Override // p782nj.AbstractC20888c
        /* JADX INFO: renamed from: a */
        public final int mo27459a() {
            return f67758b;
        }
    }

    /* JADX INFO: renamed from: nj.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC20888c {

        /* JADX INFO: renamed from: a */
        public static final b f67759a = new b();

        @Override // p782nj.AbstractC20888c
        /* JADX INFO: renamed from: a */
        public final int mo27459a() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo27459a();

    public final String toString() {
        return getClass().getSimpleName();
    }
}
