package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/d0;", "Lb9/Z;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class d0 extends p033b9.Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f35500d = 0;

    public d0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void x1(p033b9.d0 r15, java.lang.String r16, boolean r17, java.lang.String r18, I.C1263s0 r19, p308oi.l r20, I.C1273x0 r21, int r22) {
            r0 = r22
            r1 = r0 & 32
            if (r1 == 0) goto Le
            Q9.d r1 = new Q9.d
            r2 = 3
            r1.<init>(r2)
            r4 = r1
            goto L10
        Le:
            r4 = r19
        L10:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1c
            Rb.e r0 = new Rb.e
            r1 = 2
            r0.<init>(r1)
            r10 = r0
            goto L1e
        L1c:
            r10 = r21
        L1e:
            r15.getClass()
            java.lang.String r0 = "email"
            r6 = r16
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.ui.modal.V r0 = new com.apple.android.music.ui.modal.V
            r1 = 2132018494(0x7f14053e, float:1.9675296E38)
            java.lang.String r1 = r15.getString(r1)
            r2 = 2132018493(0x7f14053d, float:1.9675294E38)
            java.lang.Object[] r3 = new java.lang.Object[]{r6}
            java.lang.String r2 = r15.getString(r2, r3)
            com.apple.android.music.ui.modal.V$b r11 = new com.apple.android.music.ui.modal.V$b
            r3 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r3 = r15.getString(r3)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            b9.a0 r7 = new b9.a0
            r8 = 0
            r7.<init>(r8, r10)
            r12 = 2
            r11.<init>(r3, r7, r12)
            com.apple.android.music.ui.modal.V$b r13 = new com.apple.android.music.ui.modal.V$b
            r3 = 2132018492(0x7f14053c, float:1.9675292E38)
            java.lang.String r14 = r15.getString(r3)
            kotlin.jvm.internal.l.f(r14, r5)
            b9.b0 r3 = new b9.b0
            r5 = r15
            r7 = r17
            r8 = r18
            r9 = r20
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r13.<init>(r14, r3, r12)
            com.apple.android.music.ui.modal.V$b[] r3 = new com.apple.android.music.ui.modal.V.b[]{r11, r13}
            java.util.List r3 = p042bi.o.t(r3)
            r4 = 0
            r6 = 56
            r16 = r0
            r17 = r1
            r18 = r2
            r19 = r3
            r20 = r4
            r21 = r6
            r16.<init>(r17, r18, r19, r20, r21)
            r15.showAlertDialog(r0)
            return
    }
}
