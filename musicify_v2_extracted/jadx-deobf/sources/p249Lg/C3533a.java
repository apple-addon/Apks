package p249Lg;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: Lg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3533a {

    /* JADX INFO: renamed from: a */
    public int f11870a;

    /* JADX INFO: renamed from: b */
    public InterfaceC3536d.a f11871b;

    /* JADX INFO: renamed from: Lg.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC3536d {

        /* JADX INFO: renamed from: a */
        public final int f11872a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC3536d.a f11873b;

        public a(int i10, InterfaceC3536d.a aVar) {
            this.f11872a = i10;
            this.f11873b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public final Class<? extends Annotation> annotationType() {
            return InterfaceC3536d.class;
        }

        @Override // java.lang.annotation.Annotation
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InterfaceC3536d)) {
                return false;
            }
            a aVar = (a) ((InterfaceC3536d) obj);
            return this.f11872a == aVar.f11872a && this.f11873b.equals(aVar.f11873b);
        }

        @Override // java.lang.annotation.Annotation
        public final int hashCode() {
            return (14552422 ^ this.f11872a) + (this.f11873b.hashCode() ^ 2041407134);
        }

        @Override // java.lang.annotation.Annotation
        public final String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f11872a + "intEncoding=" + this.f11873b + ')';
        }
    }

    /* JADX INFO: renamed from: b */
    public static C3533a m5461b() {
        C3533a c3533a = new C3533a();
        c3533a.f11871b = InterfaceC3536d.a.DEFAULT;
        return c3533a;
    }

    /* JADX INFO: renamed from: a */
    public final a m5462a() {
        return new a(this.f11870a, this.f11871b);
    }
}
