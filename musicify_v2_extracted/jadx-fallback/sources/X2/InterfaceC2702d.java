package X2;

/* JADX INFO: renamed from: X2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2702d extends X2.s.b {

    /* JADX INFO: renamed from: X2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements X2.InterfaceC2702d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p254m3.d f25507a;

        public a(p254m3.d r1) {
                r0 = this;
                r0.<init>()
                r0.f25507a = r1
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BackgroundModifier(colorProvider="
                r0.<init>(r1)
                m3.d r2 = r2.f25507a
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: X2.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements X2.InterfaceC2702d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X2.E f25508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final X2.C2704f f25510c;

        public b(X2.E r1, int r2, X2.C2704f r3) {
                r0 = this;
                r0.<init>()
                r0.f25508a = r1
                r0.f25509b = r2
                r0.f25510c = r3
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BackgroundModifier(colorFilter="
                r0.<init>(r1)
                X2.f r1 = r2.f25510c
                r0.append(r1)
                java.lang.String r1 = ", imageProvider="
                r0.append(r1)
                X2.E r1 = r2.f25508a
                r0.append(r1)
                java.lang.String r1 = ", contentScale="
                r0.append(r1)
                int r2 = r2.f25509b
                java.lang.String r2 = p135g3.m.a(r2)
                r0.append(r2)
                java.lang.String r2 = ", alpha=null)"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
