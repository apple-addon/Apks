package Ak;

/* JADX INFO: renamed from: Ak.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0949c {

    /* JADX INFO: renamed from: Ak.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.TargetApi(24)
    public static final class a extends Ak.C0949c {
        @Override // Ak.C0949c
        public final java.util.List<? extends Ak.InterfaceC0951e.a> a(java.util.concurrent.Executor r3) {
                r2 = this;
                Ak.g r2 = new Ak.g
                r2.<init>()
                Ak.l r0 = new Ak.l
                r0.<init>(r3)
                r3 = 2
                Ak.e$a[] r3 = new Ak.InterfaceC0951e.a[r3]
                r1 = 0
                r3[r1] = r2
                r2 = 1
                r3[r2] = r0
                java.util.List r2 = java.util.Arrays.asList(r3)
                return r2
        }

        @Override // Ak.C0949c
        public final java.util.List<? extends Ak.InterfaceC0954h.a> b() {
                r0 = this;
                Ak.w r0 = new Ak.w
                r0.<init>()
                java.util.List r0 = java.util.Collections.singletonList(r0)
                return r0
        }
    }

    public java.util.List<? extends Ak.InterfaceC0951e.a> a(java.util.concurrent.Executor r1) {
            r0 = this;
            Ak.l r0 = new Ak.l
            r0.<init>(r1)
            java.util.List r0 = java.util.Collections.singletonList(r0)
            return r0
    }

    public java.util.List<? extends Ak.InterfaceC0954h.a> b() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }
}
