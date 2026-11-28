package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends S5.f<java.lang.Boolean> {
    @Override // S5.i
    public final java.lang.Object a() {
            r4 = this;
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            r1 = 0
            android.content.Context r4 = r4.f19129b
            android.content.Intent r4 = r4.registerReceiver(r1, r0)
            if (r4 != 0) goto L1c
            M5.r r4 = M5.r.a()
            int r0 = S5.d.f19121a
            r4.getClass()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L1c:
            java.lang.String r0 = "status"
            r1 = -1
            int r0 = r4.getIntExtra(r0, r1)
            java.lang.String r2 = "level"
            int r2 = r4.getIntExtra(r2, r1)
            java.lang.String r3 = "scale"
            int r4 = r4.getIntExtra(r3, r1)
            float r1 = (float) r2
            float r4 = (float) r4
            float r1 = r1 / r4
            r4 = 1
            if (r0 == r4) goto L3e
            r0 = 1041865114(0x3e19999a, float:0.15)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3d
            goto L3e
        L3d:
            r4 = 0
        L3e:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }

    @Override // S5.f
    public final android.content.IntentFilter e() {
            r1 = this;
            android.content.IntentFilter r1 = new android.content.IntentFilter
            r1.<init>()
            java.lang.String r0 = "android.intent.action.BATTERY_OKAY"
            r1.addAction(r0)
            java.lang.String r0 = "android.intent.action.BATTERY_LOW"
            r1.addAction(r0)
            return r1
    }

    @Override // S5.f
    public final void f(android.content.Intent r3) {
            r2 = this;
            java.lang.String r0 = r3.getAction()
            if (r0 != 0) goto L7
            goto L45
        L7:
            M5.r r0 = M5.r.a()
            int r1 = S5.d.f19121a
            r3.getAction()
            r0.getClass()
            java.lang.String r3 = r3.getAction()
            if (r3 == 0) goto L45
            int r0 = r3.hashCode()
            r1 = -1980154005(0xffffffff89f93f6b, float:-6.0004207E-33)
            if (r0 == r1) goto L37
            r1 = 490310653(0x1d398bfd, float:2.4556918E-21)
            if (r0 == r1) goto L28
            goto L45
        L28:
            java.lang.String r0 = "android.intent.action.BATTERY_LOW"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L31
            goto L45
        L31:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.b(r3)
            return
        L37:
            java.lang.String r0 = "android.intent.action.BATTERY_OKAY"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L40
            goto L45
        L40:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.b(r3)
        L45:
            return
    }
}
