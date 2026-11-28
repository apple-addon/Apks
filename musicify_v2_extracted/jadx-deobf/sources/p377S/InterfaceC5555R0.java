package p377S;

import p118F9.C1361g;
import p195J3.C2519q;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p397T.C6218a;

/* JADX INFO: renamed from: S.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5555R0 {

    /* JADX INFO: renamed from: a */
    public static final b f18900a = b.f18905a;

    /* JADX INFO: renamed from: S.R0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5555R0 {

        /* JADX INFO: renamed from: b */
        public final float f18901b;

        /* JADX INFO: renamed from: c */
        public final float f18902c;

        /* JADX INFO: renamed from: d */
        public final float f18903d;

        /* JADX INFO: renamed from: e */
        public final float f18904e;

        public a() {
            float f10 = 0;
            float f11 = 0;
            float f12 = 0;
            float f13 = 0;
            this.f18901b = f10;
            this.f18902c = f11;
            this.f18903d = f12;
            this.f18904e = f13;
            if (!((f10 >= 0.0f) & (f11 >= 0.0f) & (f12 >= 0.0f)) || !(f13 >= 0.0f)) {
                C6218a.m8500a("Padding must be non-negative");
            }
        }

        @Override // p377S.InterfaceC5555R0
        /* JADX INFO: renamed from: a */
        public final float mo8153a() {
            return this.f18904e;
        }

        @Override // p377S.InterfaceC5555R0
        /* JADX INFO: renamed from: b */
        public final float mo8154b(EnumC4300n enumC4300n) {
            return this.f18903d;
        }

        @Override // p377S.InterfaceC5555R0
        /* JADX INFO: renamed from: c */
        public final float mo8155c(EnumC4300n enumC4300n) {
            return this.f18901b;
        }

        @Override // p377S.InterfaceC5555R0
        /* JADX INFO: renamed from: d */
        public final float mo8156d() {
            return this.f18902c;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C4292f.m6472e(this.f18901b, aVar.f18901b) && C4292f.m6472e(this.f18902c, aVar.f18902c) && C4292f.m6472e(this.f18903d, aVar.f18903d) && C4292f.m6472e(this.f18904e, aVar.f18904e);
        }

        public final int hashCode() {
            return Float.hashCode(this.f18904e) + C1361g.m2290b(this.f18903d, C1361g.m2290b(this.f18902c, Float.hashCode(this.f18901b) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PaddingValues.Absolute(left=");
            C2519q.m4022e(this.f18901b, ", top=", sb2);
            C2519q.m4022e(this.f18902c, ", right=", sb2);
            C2519q.m4022e(this.f18903d, ", bottom=", sb2);
            sb2.append((Object) C4292f.m6473g(this.f18904e));
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: S.R0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ b f18905a = new b();

        /* JADX INFO: renamed from: b */
        public static final a f18906b = new a();
    }

    /* JADX INFO: renamed from: a */
    float mo8153a();

    /* JADX INFO: renamed from: b */
    float mo8154b(EnumC4300n enumC4300n);

    /* JADX INFO: renamed from: c */
    float mo8155c(EnumC4300n enumC4300n);

    /* JADX INFO: renamed from: d */
    float mo8156d();
}
