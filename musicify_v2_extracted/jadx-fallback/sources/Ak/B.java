package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class B {

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.TargetApi(24)
    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public static final class a extends Ak.B {
        @Override // Ak.B
        public final java.lang.Object b(java.lang.reflect.Method r1, java.lang.Object r2, java.lang.Object[] r3) throws java.lang.Throwable {
                r0 = this;
                java.lang.Object r0 = Ak.m.a(r1, r2, r3)
                return r0
        }

        @Override // Ak.B
        public final boolean c(java.lang.reflect.Method r1) {
                r0 = this;
                boolean r0 = r1.isDefault()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public static class b extends Ak.B {
        @Override // Ak.B
        public final java.lang.String a(java.lang.reflect.Method r3, int r4) {
                r2 = this;
                java.lang.reflect.Parameter[] r0 = r3.getParameters()
                r0 = r0[r4]
                boolean r1 = r0.isNamePresent()
                if (r1 == 0) goto L24
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "parameter '"
                r2.<init>(r3)
                java.lang.String r3 = r0.getName()
                r2.append(r3)
                r3 = 39
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                return r2
            L24:
                java.lang.String r2 = super.a(r3, r4)
                return r2
        }

        @Override // Ak.B
        public final java.lang.Object b(java.lang.reflect.Method r1, java.lang.Object r2, java.lang.Object[] r3) throws java.lang.Throwable {
                r0 = this;
                java.lang.Object r0 = Ak.m.a(r1, r2, r3)
                return r0
        }

        @Override // Ak.B
        public final boolean c(java.lang.reflect.Method r1) {
                r0 = this;
                boolean r0 = r1.isDefault()
                return r0
        }
    }

    public java.lang.String a(java.lang.reflect.Method r1, int r2) {
            r0 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "parameter #"
            r0.<init>(r1)
            int r2 = r2 + 1
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public java.lang.Object b(java.lang.reflect.Method r1, java.lang.Object r2, java.lang.Object[] r3) throws java.lang.Throwable {
            r0 = this;
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
    }

    public boolean c(java.lang.reflect.Method r1) {
            r0 = this;
            r0 = 0
            return r0
    }
}
