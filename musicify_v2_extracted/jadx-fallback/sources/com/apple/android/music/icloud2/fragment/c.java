package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment f43448b;

    public c(com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f43447a = r2
            r0.f43448b = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            S.A r1 = (S.A) r1
            r13 = r19
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            r2 = r20
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$PreferenceCard"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L28
            boolean r1 = r13.j()
            if (r1 != 0) goto L24
            goto L28
        L24:
            r13.I()
            goto L8d
        L28:
            int r1 = com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment.f43321f
            z0.t0<java.lang.String> r1 = r0.f43447a
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r3 = 224971134(0xd68c97e, float:7.1733057E-31)
            r13.P(r3)
            boolean r3 = r13.O(r1)
            java.lang.Object r4 = r13.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L46
            if (r4 != r5) goto L4f
        L46:
            Z.k r4 = new Z.k
            r3 = 2
            r4.<init>(r1, r3)
            r13.t(r4)
        L4f:
            r3 = r4
            oi.l r3 = (p308oi.l) r3
            r13.J()
            r4 = 224979109(0xd68e8a5, float:7.1770555E-31)
            r13.P(r4)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r0 = r0.f43448b
            boolean r4 = r13.O(r0)
            boolean r6 = r13.O(r1)
            r4 = r4 | r6
            java.lang.Object r6 = r13.A()
            if (r4 != 0) goto L6e
            if (r6 != r5) goto L76
        L6e:
            b9.j r6 = new b9.j
            r6.<init>(r0, r1)
            r13.t(r6)
        L76:
            r11 = r6
            oi.a r11 = (p308oi.a) r11
            r13.J()
            H0.h r12 = p033b9.C.f35404a
            r15 = 6
            r16 = 124(0x7c, float:1.74E-43)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 7
            r14 = 113246208(0x6c00000, float:7.2222373E-35)
            p011a9.s.c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L8d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
