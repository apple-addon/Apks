package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends S5.f<java.lang.Boolean> {
    @Override // S5.i
    public final java.lang.Object a() {
            r4 = this;
            android.content.IntentFilter r0 = r4.e()
            android.content.Context r4 = r4.f19129b
            r1 = 0
            android.content.Intent r4 = r4.registerReceiver(r1, r0)
            r0 = 1
            if (r4 == 0) goto L3b
            java.lang.String r1 = r4.getAction()
            if (r1 != 0) goto L15
            goto L3b
        L15:
            java.lang.String r4 = r4.getAction()
            r1 = 0
            if (r4 == 0) goto L3a
            int r2 = r4.hashCode()
            r3 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r2 == r3) goto L34
            r3 = -730838620(0xffffffffd47049a4, float:-4.1281105E12)
            if (r2 == r3) goto L2b
            goto L3a
        L2b:
            java.lang.String r2 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L3b
            goto L3a
        L34:
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r4 = r4.equals(r0)
        L3a:
            r0 = r1
        L3b:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
    }

    @Override // S5.f
    public final android.content.IntentFilter e() {
            r1 = this;
            android.content.IntentFilter r1 = new android.content.IntentFilter
            r1.<init>()
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_OK"
            r1.addAction(r0)
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_LOW"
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
            int r1 = S5.o.f19140a
            r3.getAction()
            r0.getClass()
            java.lang.String r3 = r3.getAction()
            if (r3 == 0) goto L45
            int r0 = r3.hashCode()
            r1 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r0 == r1) goto L37
            r1 = -730838620(0xffffffffd47049a4, float:-4.1281105E12)
            if (r0 == r1) goto L28
            goto L45
        L28:
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L31
            goto L45
        L31:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.b(r3)
            return
        L37:
            java.lang.String r0 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L40
            goto L45
        L40:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.b(r3)
        L45:
            return
    }
}
