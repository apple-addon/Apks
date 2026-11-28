package p383S5;

import android.content.Intent;
import android.content.IntentFilter;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: S5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5734a extends AbstractC5739f<Boolean> {
    @Override // p383S5.AbstractC5742i
    /* JADX INFO: renamed from: a */
    public final Object mo8294a() {
        Intent intentRegisterReceiver = this.f19374b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra(EmojiClass.COLUMN_EMOJI_STATUS, -1);
            return Boolean.valueOf(intExtra == 2 || intExtra == 5);
        }
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C5735b.f19365a;
        abstractC3639rM5643a.getClass();
        return Boolean.FALSE;
    }

    @Override // p383S5.AbstractC5739f
    /* JADX INFO: renamed from: e */
    public final IntentFilter mo8295e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p383S5.AbstractC5739f
    /* JADX INFO: renamed from: f */
    public final void mo8296f(Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C5735b.f19365a;
        abstractC3639rM5643a.getClass();
        switch (action.hashCode()) {
            case -1886648615:
                if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                    m8299b(Boolean.FALSE);
                    break;
                }
                break;
            case -54942926:
                if (action.equals("android.os.action.DISCHARGING")) {
                    m8299b(Boolean.FALSE);
                    break;
                }
                break;
            case 948344062:
                if (action.equals("android.os.action.CHARGING")) {
                    m8299b(Boolean.TRUE);
                    break;
                }
                break;
            case 1019184907:
                if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                    m8299b(Boolean.TRUE);
                    break;
                }
                break;
        }
    }
}
