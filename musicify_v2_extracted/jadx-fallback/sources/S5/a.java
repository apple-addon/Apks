package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends S5.f<java.lang.Boolean> {
    @Override // S5.i
    public final java.lang.Object a() {
            r2 = this;
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            r1 = 0
            android.content.Context r2 = r2.f19129b
            android.content.Intent r2 = r2.registerReceiver(r1, r0)
            if (r2 != 0) goto L1c
            M5.r r2 = M5.r.a()
            int r0 = S5.b.f19120a
            r2.getClass()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
        L1c:
            java.lang.String r0 = "status"
            r1 = -1
            int r2 = r2.getIntExtra(r0, r1)
            r0 = 2
            if (r2 == r0) goto L2c
            r0 = 5
            if (r2 != r0) goto L2a
            goto L2c
        L2a:
            r2 = 0
            goto L2d
        L2c:
            r2 = 1
        L2d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // S5.f
    public final android.content.IntentFilter e() {
            r1 = this;
            android.content.IntentFilter r1 = new android.content.IntentFilter
            r1.<init>()
            java.lang.String r0 = "android.os.action.CHARGING"
            r1.addAction(r0)
            java.lang.String r0 = "android.os.action.DISCHARGING"
            r1.addAction(r0)
            return r1
    }

    @Override // S5.f
    public final void f(android.content.Intent r3) {
            r2 = this;
            java.lang.String r3 = r3.getAction()
            if (r3 != 0) goto L7
            goto L4d
        L7:
            M5.r r0 = M5.r.a()
            int r1 = S5.b.f19120a
            r0.getClass()
            int r0 = r3.hashCode()
            switch(r0) {
                case -1886648615: goto L45;
                case -54942926: goto L36;
                case 948344062: goto L27;
                case 1019184907: goto L18;
                default: goto L17;
            }
        L17:
            goto L4d
        L18:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L21
            goto L4d
        L21:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.b(r3)
            return
        L27:
            java.lang.String r0 = "android.os.action.CHARGING"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L30
            goto L4d
        L30:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.b(r3)
            return
        L36:
            java.lang.String r0 = "android.os.action.DISCHARGING"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3f
            goto L4d
        L3f:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.b(r3)
            return
        L45:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L4e
        L4d:
            return
        L4e:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.b(r3)
            return
    }
}
