package p446w0;

import C4.f;
import F9.j;
import Nj.C1709l;
import Zj.c;
import Zj.d;
import kotlin.jvm.internal.l;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f78731a = d.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f78732b = f.h(null);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements N4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC6441k5 f78733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1709l f78734b;

        public a(InterfaceC6441k5 interfaceC6441k5, C1709l c1709l) {
            this.f78733a = interfaceC6441k5;
            this.f78734b = c1709l;
        }

        @Override // p446w0.N4
        public final InterfaceC6441k5 a() {
            return this.f78733a;
        }

        @Override // p446w0.N4
        public final void b() {
            C1709l c1709l = this.f78734b;
            if (c1709l.isActive()) {
                c1709l.resumeWith(EnumC6434j5.ActionPerformed);
            }
        }

        @Override // p446w0.N4
        public final void dismiss() {
            C1709l c1709l = this.f78734b;
            if (c1709l.isActive()) {
                c1709l.resumeWith(EnumC6434j5.Dismissed);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f78733a, aVar.f78733a) && this.f78734b.equals(aVar.f78734b);
        }

        public final int hashCode() {
            return this.f78734b.hashCode() + (this.f78733a.hashCode() * 31);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC6441k5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f78735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final O4 f78736b;

        public b(String str, O4 o10) {
            this.f78735a = str;
            this.f78736b = o10;
        }

        @Override // p446w0.InterfaceC6441k5
        public final String a() {
            return null;
        }

        @Override // p446w0.InterfaceC6441k5
        public final boolean b() {
            return false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f78735a.equals(bVar.f78735a) && this.f78736b == bVar.f78736b;
        }

        @Override // p446w0.InterfaceC6441k5
        public final O4 getDuration() {
            return this.f78736b;
        }

        @Override // p446w0.InterfaceC6441k5
        public final String getMessage() {
            return this.f78735a;
        }

        public final int hashCode() {
            return this.f78736b.hashCode() + j.b(this.f78735a.hashCode() * 961, 31, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
    
        if (r9 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [w0.W4] */
    /* JADX WARN: Type inference failed for: r7v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r7v4, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(w0.W4.b r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p446w0.X4
            if (r0 == 0) goto L13
            r0 = r9
            w0.X4 r0 = (p446w0.X4) r0
            int r1 = r0.f78769e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f78769e = r1
            goto L18
        L13:
            w0.X4 r0 = new w0.X4
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f78767c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f78769e
            z0.C0 r3 = r7.f78732b
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L41
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            Zj.a r7 = r0.f78766b
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L74
        L2f:
            r8 = move-exception
            goto L7b
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            Zj.a r7 = r0.f78766b
            w0.k5 r8 = r0.f78765a
            p020ai.r.b(r9)
            goto L53
        L41:
            p020ai.r.b(r9)
            r0.f78765a = r8
            Zj.c r7 = r7.f78731a
            r0.f78766b = r7
            r0.f78769e = r5
            java.lang.Object r9 = r7.a(r0)
            if (r9 != r1) goto L53
            goto L73
        L53:
            r0.f78765a = r8     // Catch: java.lang.Throwable -> L2f
            r0.f78766b = r7     // Catch: java.lang.Throwable -> L2f
            r0.f78769e = r4     // Catch: java.lang.Throwable -> L2f
            Nj.l r9 = new Nj.l     // Catch: java.lang.Throwable -> L2f
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> L2f
            r9.<init>(r5, r0)     // Catch: java.lang.Throwable -> L2f
            r9.s()     // Catch: java.lang.Throwable -> L2f
            w0.W4$a r0 = new w0.W4$a     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r8, r9)     // Catch: java.lang.Throwable -> L2f
            r3.setValue(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r9 = r9.r()     // Catch: java.lang.Throwable -> L2f
            if (r9 != r1) goto L74
        L73:
            return r1
        L74:
            r3.setValue(r6)     // Catch: java.lang.Throwable -> L7f
            r7.b(r6)
            return r9
        L7b:
            r3.setValue(r6)     // Catch: java.lang.Throwable -> L7f
            throw r8     // Catch: java.lang.Throwable -> L7f
        L7f:
            r8 = move-exception
            r7.b(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p446w0.W4.a(w0.W4$b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
