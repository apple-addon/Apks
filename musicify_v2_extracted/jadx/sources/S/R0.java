package S;

import J3.C1358q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18659a = b.f18664a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements R0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f18660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f18661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f18662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f18663e;

        public a() {
            float f10 = 0;
            float f11 = 0;
            float f12 = 0;
            float f13 = 0;
            this.f18660b = f10;
            this.f18661c = f11;
            this.f18662d = f12;
            this.f18663e = f13;
            if (!((f10 >= 0.0f) & (f11 >= 0.0f) & (f12 >= 0.0f)) || !(f13 >= 0.0f)) {
                T.a.a("Padding must be non-negative");
            }
        }

        @Override // S.R0
        public final float a() {
            return this.f18663e;
        }

        @Override // S.R0
        public final float b(O1.n nVar) {
            return this.f18662d;
        }

        @Override // S.R0
        public final float c(O1.n nVar) {
            return this.f18660b;
        }

        @Override // S.R0
        public final float d() {
            return this.f18661c;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return O1.f.e(this.f18660b, aVar.f18660b) && O1.f.e(this.f18661c, aVar.f18661c) && O1.f.e(this.f18662d, aVar.f18662d) && O1.f.e(this.f18663e, aVar.f18663e);
        }

        public final int hashCode() {
            return Float.hashCode(this.f18663e) + F9.g.b(this.f18662d, F9.g.b(this.f18661c, Float.hashCode(this.f18660b) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PaddingValues.Absolute(left=");
            C1358q.e(this.f18660b, ", top=", sb2);
            C1358q.e(this.f18661c, ", right=", sb2);
            C1358q.e(this.f18662d, ", bottom=", sb2);
            sb2.append((Object) O1.f.g(this.f18663e));
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f18664a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f18665b = new a();
    }

    float a();

    float b(O1.n nVar);

    float c(O1.n nVar);

    float d();
}
