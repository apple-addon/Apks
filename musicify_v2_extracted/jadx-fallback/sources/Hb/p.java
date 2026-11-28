package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final java.lang.Object a(p457wb.f r10, byte[] r11, p150gi.c r12) throws p400tb.g {
            boolean r0 = r12 instanceof Hb.o
            if (r0 == 0) goto L13
            r0 = r12
            Hb.o r0 = (Hb.o) r0
            int r1 = r0.f6208c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6208c = r1
            goto L18
        L13:
            Hb.o r0 = new Hb.o
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f6207b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f6208c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus$Companion r10 = r0.f6206a
            p020ai.r.b(r12)
            goto Lf9
        L2a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L32:
            p020ai.r.b(r12)
            wb.f r12 = p457wb.f.f82253V1
            if (r10 != r12) goto L3c
            java.lang.String r2 = "md-finish-provisioning"
            goto L3e
        L3c:
            java.lang.String r2 = "amd-finish-provisioning"
        L3e:
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus$Companion r4 = com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus.Companion
            tb.c$a r5 = new tb.c$a
            r5.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r5.e(r6)
            r5.f76189a = r2
            r2 = 0
            r5.f76192d = r2
            Hb.n r2 = new Hb.n
            r2.<init>()
            r5.f76196h = r2
            java.lang.String r2 = "Content-Type"
            java.lang.String r6 = "application/x-apple-plist"
            r5.c(r2, r6)
            if (r10 != r12) goto L64
            long r6 = J3.F.b()
            goto L77
        L64:
            wb.f r2 = p457wb.f.f82254V3
            if (r10 != r2) goto L70
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r2 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r2.getClass()
            long r6 = com.apple.android.music.foothill.javanative.ADIInterface.f43119g
            goto L77
        L70:
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r2 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r2.getClass()
            long r6 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f
        L77:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r8 = r11.length
            if (r8 != 0) goto L80
            goto L90
        L80:
            byte[] r11 = com.apple.android.music.storeapi.bplist.e.b(r11)
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b
            r8.<init>(r11, r9)
            java.lang.String r11 = "clientData"
            r2.put(r11, r8)
        L90:
            P8.a r11 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r11 = r11.a()
            java.lang.String r11 = r11.a()
            int r8 = r11.length()
            if (r8 <= 0) goto La3
            goto La4
        La3:
            r11 = 0
        La4:
            if (r11 == 0) goto Lab
            java.lang.String r8 = "guid"
            r2.put(r8, r11)
        Lab:
            if (r10 != r12) goto Ld6
            java.lang.Long r10 = java.lang.Long.valueOf(r6)
            java.lang.String r11 = "dsID"
            r2.put(r11, r10)
            lb.b r10 = D1.v.e()
            lb.b$b r10 = r10.h()
            com.apple.android.music.foothill.impl.e r10 = r10.f64311b
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r11 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r11.getClass()
            long r11 = com.apple.android.music.foothill.javanative.ADIInterface.f43121i
            int r11 = (int) r11
            byte[] r10 = r10.g(r11, r6)
            if (r10 == 0) goto Ld6
            int r11 = r10.length
            if (r11 <= 0) goto Ld6
            java.lang.String r11 = "kbsync"
            r2.put(r11, r10)
        Ld6:
            com.apple.android.music.storeapi.bplist.a r10 = new com.apple.android.music.storeapi.bplist.a
            r10.<init>()
            r10.a(r2)
            java.lang.String r10 = com.apple.android.music.storeapi.bplist.i.a(r10)
            kotlin.jvm.internal.l.d(r10)
            java.nio.charset.Charset r11 = Gj.C1150b.f5517b
            java.lang.String r12 = "getBytes(...)"
            tb.b r10 = G4.C1135c.d(r10, r11, r12, r5)
            r0.f6206a = r4
            r0.f6208c = r3
            java.lang.Object r12 = p400tb.c.a(r10, r0)
            if (r12 != r1) goto Lf8
            return r1
        Lf8:
            r10 = r4
        Lf9:
            tb.f r12 = (p400tb.f) r12
            H1.n.i(r12)
            com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus r10 = r10.toMachineDataProvisioningStatus(r12)
            return r10
    }
}
