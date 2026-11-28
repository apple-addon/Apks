package S5;

import M5.r;
import android.content.Intent;
import android.content.IntentFilter;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f<Boolean> {
    @Override // S5.i
    public final Object a() {
        Intent intentRegisterReceiver = this.f19129b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra(EmojiClass.COLUMN_EMOJI_STATUS, -1);
            return Boolean.valueOf(intExtra == 2 || intExtra == 5);
        }
        r rVarA = r.a();
        int i10 = b.f19120a;
        rVarA.getClass();
        return Boolean.FALSE;
    }

    @Override // S5.f
    public final IntentFilter e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // S5.f
    public final void f(Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        r rVarA = r.a();
        int i10 = b.f19120a;
        rVarA.getClass();
        switch (action.hashCode()) {
            case -1886648615:
                if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                    b(Boolean.FALSE);
                    break;
                }
                break;
            case -54942926:
                if (action.equals("android.os.action.DISCHARGING")) {
                    b(Boolean.FALSE);
                    break;
                }
                break;
            case 948344062:
                if (action.equals("android.os.action.CHARGING")) {
                    b(Boolean.TRUE);
                    break;
                }
                break;
            case 1019184907:
                if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                    b(Boolean.TRUE);
                    break;
                }
                break;
        }
    }
}
