package p073D7;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D7.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0809o {

    /* JADX INFO: renamed from: a */
    public static final b f2723a = b.f2725a;

    /* JADX INFO: renamed from: D7.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0809o {

        /* JADX INFO: renamed from: b */
        public final InterfaceC0803i f2724b;

        public a(InterfaceC0803i download) {
            C19981l.m26525g(download, "download");
            this.f2724b = download;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f2724b, ((a) obj).f2724b);
        }

        public final int hashCode() {
            return this.f2724b.hashCode();
        }

        public final String toString() {
            return "Added(download=" + this.f2724b + ")";
        }
    }

    /* JADX INFO: renamed from: D7.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ b f2725a = new b();

        /* JADX INFO: renamed from: b */
        public static final a f2726b = new a(InterfaceC0803i.c.f2701a);

        /* JADX INFO: renamed from: c */
        public static final a f2727c = new a(InterfaceC0803i.f.f2704a);

        /* JADX INFO: renamed from: d */
        public static final a f2728d = new a(InterfaceC0803i.b.f2700a);

        /* JADX INFO: renamed from: e */
        public static final a f2729e = new a(InterfaceC0803i.e.f2703a);

        /* JADX INFO: renamed from: f */
        public static final a f2730f = new a(InterfaceC0803i.a.f2699a);

        /* JADX INFO: renamed from: g */
        public static final a f2731g = new a(InterfaceC0803i.d.f2702a);
    }

    /* JADX INFO: renamed from: D7.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC0809o {

        /* JADX INFO: renamed from: b */
        public static final c f2732b = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return -588222378;
        }

        public final String toString() {
            return "NotInLibrary";
        }
    }
}
