package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static M9.i f12343a;

    public static M9.i a() {
            M9.i r0 = M9.i.f12343a
            if (r0 != 0) goto Lb
            M9.i r0 = new M9.i
            r0.<init>()
            M9.i.f12343a = r0
        Lb:
            M9.i r0 = M9.i.f12343a
            return r0
    }

    public static void b(android.content.Context r8, androidx.fragment.app.ComponentCallbacksC2867o r9, android.os.Bundle r10, M9.q r11) {
            com.apple.android.music.common.activity.BaseActivity r0 = D1.v.j(r8)
            r1 = 0
            if (r0 != 0) goto L8
            r0 = r1
        L8:
            if (r0 != 0) goto Lc
            goto Lc0
        Lc:
            androidx.fragment.app.H r0 = r0.M()
            boolean r2 = r0.Q()
            if (r2 == 0) goto L1c
            boolean r2 = r11.f12365a
            if (r2 == 0) goto L1c
            goto Lc0
        L1c:
            com.apple.android.music.common.activity.BaseActivity r8 = D1.v.j(r8)
            if (r8 != 0) goto L23
            r8 = r1
        L23:
            if (r8 != 0) goto L27
            goto Lc0
        L27:
            boolean r2 = r0.Q()
            if (r2 == 0) goto L2f
            goto Lc0
        L2f:
            r9.setArguments(r10)
            java.lang.String r2 = "startEnterTransition"
            int r2 = r10.getInt(r2)
            java.lang.String r3 = "startExitTransition"
            int r3 = r10.getInt(r3)
            java.lang.String r4 = "finishEnterTransition"
            r5 = 0
            int r4 = r10.getInt(r4, r5)
            java.lang.String r6 = "finishExitTransition"
            int r10 = r10.getInt(r6, r5)
            if (r2 != 0) goto L50
            r2 = 2130771980(0x7f01000c, float:1.7147065E38)
        L50:
            r5 = 2130771982(0x7f01000e, float:1.714707E38)
            if (r3 != 0) goto L56
            r3 = r5
        L56:
            if (r4 != 0) goto L59
            r4 = r5
        L59:
            if (r10 != 0) goto L5e
            r10 = 2130771981(0x7f01000d, float:1.7147068E38)
        L5e:
            androidx.fragment.app.a r5 = new androidx.fragment.app.a
            r5.<init>(r0)
            boolean r11 = r11.f12365a
            r6 = 2131362558(0x7f0a02fe, float:1.83449E38)
            if (r11 == 0) goto L94
            androidx.fragment.app.a r11 = new androidx.fragment.app.a
            r11.<init>(r0)
            androidx.fragment.app.H r8 = r8.M()
            androidx.fragment.app.Q r8 = r8.f30883c
            java.util.List r8 = r8.f()
            java.util.Iterator r8 = r8.iterator()
        L7d:
            boolean r7 = r8.hasNext()
            if (r7 == 0) goto L90
            java.lang.Object r7 = r8.next()
            androidx.fragment.app.o r7 = (androidx.fragment.app.ComponentCallbacksC2867o) r7
            r11.m(r7)
            r0.T()
            goto L7d
        L90:
            r11.j()     // Catch: java.lang.IllegalStateException -> Lab
            goto Lab
        L94:
            androidx.fragment.app.o r8 = r0.D(r6)
            if (r8 == 0) goto Lab
            boolean r11 = r8.isRemoving()
            if (r11 != 0) goto Lab
            r5.f30980b = r2
            r5.f30981c = r3
            r5.f30982d = r4
            r5.f30983e = r10
            r5.l(r8)
        Lab:
            r5.f30980b = r2
            r5.f30981c = r3
            r5.f30982d = r4
            r5.f30983e = r10
            r8 = 1
            r5.d(r6, r9, r1, r8)
            r5.c(r1)
            r5.o(r9)
            r5.h(r8)     // Catch: java.lang.IllegalStateException -> Lc0
        Lc0:
            return
    }
}
