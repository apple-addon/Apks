package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4121s implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f51014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f51015c;

    public C4121s(android.content.Context r1, java.lang.String r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f51013a = r2
            r0.f51014b = r1
            r0.f51015c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r28, p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
            r27 = this;
            r0 = r27
            r1 = r28
            S.b1 r1 = (S.InterfaceC2050b1) r1
            r2 = r29
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            r3 = r30
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$TextButton"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 17
            r3 = 16
            if (r1 != r3) goto L28
            boolean r1 = r2.j()
            if (r1 != 0) goto L24
            goto L28
        L24:
            r2.I()
            goto L8e
        L28:
            java.lang.String r1 = r0.f51013a
            if (r1 != 0) goto L3a
            android.content.Context r1 = r0.f51014b
            r3 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r1 = r1.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r3)
        L3a:
            boolean r0 = r0.f51015c
            if (r0 == 0) goto L50
            r0 = -896555500(0xffffffffca8fa614, float:-4707082.0)
            r2.P(r0)
            r0 = 2131099839(0x7f0600bf, float:1.7812043E38)
            long r3 = p411u1.a.a(r2, r0)
            r2.J()
        L4e:
            r4 = r3
            goto L64
        L50:
            r0 = -896442908(0xffffffffca915de4, float:-4763378.0)
            r2.P(r0)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r2.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r3 = r0.f35623J
            r2.J()
            goto L4e
        L64:
            K1.h r14 = new K1.h
            r0 = 3
            r14.<init>(r0)
            r25 = 0
            r26 = 261114(0x3fbfa, float:3.65899E-40)
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r23 = r2
            r2 = r1
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L8e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
