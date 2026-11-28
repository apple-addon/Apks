package Lg;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d.a f11735b;

    /* JADX INFO: renamed from: Lg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0103a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d.a f11737b;

        public C0103a(int i10, d.a aVar) {
            this.f11736a = i10;
            this.f11737b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public final Class<? extends Annotation> annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            C0103a c0103a = (C0103a) ((d) obj);
            return this.f11736a == c0103a.f11736a && this.f11737b.equals(c0103a.f11737b);
        }

        @Override // java.lang.annotation.Annotation
        public final int hashCode() {
            return (14552422 ^ this.f11736a) + (this.f11737b.hashCode() ^ 2041407134);
        }

        @Override // java.lang.annotation.Annotation
        public final String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f11736a + "intEncoding=" + this.f11737b + ')';
        }
    }

    public static a b() {
        a aVar = new a();
        aVar.f11735b = d.a.DEFAULT;
        return aVar;
    }

    public final C0103a a() {
        return new C0103a(this.f11734a, this.f11735b);
    }
}
