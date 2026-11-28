package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f66097a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f66098b;

        static {
            d.a aVar = d.f66100c;
            aVar.getClass();
            int i10 = d.f66108k;
            aVar.getClass();
            int i11 = d.f66106i;
            aVar.getClass();
            f66098b = (~(d.f66107j | i11)) & i10;
        }

        @Override // p288nj.c
        public final int a() {
            return f66098b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f66099a = new b();

        @Override // p288nj.c
        public final int a() {
            return 0;
        }
    }

    public abstract int a();

    public final String toString() {
        return getClass().getSimpleName();
    }
}
