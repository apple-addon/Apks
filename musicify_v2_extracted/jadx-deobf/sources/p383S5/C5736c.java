package p383S5;

import android.content.Intent;
import android.content.IntentFilter;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: S5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5736c extends AbstractC5739f<Boolean> {
    @Override // p383S5.AbstractC5742i
    /* JADX INFO: renamed from: a */
    public final Object mo8294a() {
        Intent intentRegisterReceiver = this.f19374b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            int i10 = C5737d.f19366a;
            abstractC3639rM5643a.getClass();
            return Boolean.FALSE;
        }
        int intExtra = intentRegisterReceiver.getIntExtra(EmojiClass.COLUMN_EMOJI_STATUS, -1);
        float intExtra2 = intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1);
        boolean z10 = true;
        if (intExtra != 1 && intExtra2 <= 0.15f) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    @Override // p383S5.AbstractC5739f
    /* JADX INFO: renamed from: e */
    public final IntentFilter mo8295e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // p383S5.AbstractC5739f
    /* JADX INFO: renamed from: f */
    public final void mo8296f(Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        int i10 = C5737d.f19366a;
        intent.getAction();
        abstractC3639rM5643a.getClass();
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -1980154005) {
                if (action.equals("android.intent.action.BATTERY_OKAY")) {
                    m8299b(Boolean.TRUE);
                }
            } else if (iHashCode == 490310653 && action.equals("android.intent.action.BATTERY_LOW")) {
                m8299b(Boolean.FALSE);
            }
        }
    }
}
