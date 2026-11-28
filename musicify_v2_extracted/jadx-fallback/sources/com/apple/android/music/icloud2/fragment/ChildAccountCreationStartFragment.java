package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationStartFragment;", "Lb9/b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationStartFragment extends p033b9.AbstractC3088b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43359e = 0;

    public ChildAccountCreationStartFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p033b9.AbstractC3088b, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            if (r3 != 0) goto La
            com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r2.t1()
            r1 = 0
            r0.setChildAccountToCreate(r1)
        La:
            super.onCreate(r3)
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r0 = -308748762(0xffffffffed98de26, float:-5.9137853E27)
            r10.P(r0)
            r0 = 2132018085(0x7f1403a5, float:1.9674467E38)
            java.lang.String r1 = O1.q.s(r10, r0)
            r0 = 2132019079(0x7f140787, float:1.9676483E38)
            java.lang.String r0 = O1.q.s(r10, r0)
            r2 = 2057047974(0x7a9c0fa6, float:4.0515785E35)
            r10.P(r2)
            r2 = r11 & 14
            r2 = r2 ^ 6
            r3 = 1
            r4 = 4
            if (r2 <= r4) goto L28
            boolean r2 = r10.O(r9)
            if (r2 != 0) goto L2c
        L28:
            r11 = r11 & 6
            if (r11 != r4) goto L2e
        L2c:
            r11 = r3
            goto L2f
        L2e:
            r11 = 0
        L2f:
            java.lang.Object r2 = r10.A()
            if (r11 != 0) goto L39
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r11) goto L42
        L39:
            Aa.f r2 = new Aa.f
            r11 = 3
            r2.<init>(r9, r11)
            r10.t(r2)
        L42:
            oi.a r2 = (p308oi.a) r2
            r10.J()
            a9.i r4 = new a9.i
            r4.<init>(r0, r3, r2)
            H0.h r5 = p033b9.D.f35406a
            r2 = 0
            r3 = 0
            r7 = 196608(0x30000, float:2.75506E-40)
            r8 = 22
            r6 = r10
            p011a9.m.a(r1, r2, r3, r4, r5, r6, r7, r8)
            r6.J()
            return
    }
}
