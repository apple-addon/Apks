package p383S5;

import android.content.Intent;
import android.content.IntentFilter;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: S5.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5747n extends AbstractC5739f<Boolean> {
    @Override // p383S5.AbstractC5742i
    /* JADX INFO: renamed from: a */
    public final Object mo8294a() {
        Intent intentRegisterReceiver = this.f19374b.registerReceiver(null, mo8295e());
        boolean z10 = true;
        if (intentRegisterReceiver != null && intentRegisterReceiver.getAction() != null) {
            String action = intentRegisterReceiver.getAction();
            if (action == null) {
                z10 = false;
            } else {
                int iHashCode = action.hashCode();
                if (iHashCode == -1181163412) {
                    action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                } else if (iHashCode != -730838620 || !action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                }
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }

    @Override // p383S5.AbstractC5739f
    /* JADX INFO: renamed from: e */
    public final IntentFilter mo8295e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    @Override // p383S5.AbstractC5739f
    /* JADX INFO: renamed from: f */
    public final void mo8296f(Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C5748o.f19385a;
        intent.getAction();
        abstractC3639rM5643a.getClass();
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -1181163412) {
                if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                    m8299b(Boolean.FALSE);
                }
            } else if (iHashCode == -730838620 && action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                m8299b(Boolean.TRUE);
            }
        }
    }
}
