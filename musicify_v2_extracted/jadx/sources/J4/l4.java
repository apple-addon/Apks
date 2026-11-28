package J4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l4 {
    public static Intent a(Context context, int i10, Bundle bundle, String str, Class<? extends AbstractServiceC1423k3> cls) {
        F3.m.n(b(i10));
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(G2.d(str));
        intent.setComponent(new ComponentName(context, cls));
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, i10));
        return intent;
    }

    public static boolean b(int i10) {
        return i10 == 87 || i10 == 88 || i10 == 86 || i10 == 90 || i10 == 89 || i10 == 85;
    }

    public static int c(int i10) {
        if (i10 == 1) {
            return 85;
        }
        if (i10 == 3) {
            return 86;
        }
        if (i10 == 11) {
            return 89;
        }
        if (i10 == 12) {
            return 90;
        }
        switch (i10) {
            case 6:
            case 7:
                return 88;
            case 8:
            case 9:
                return 87;
            default:
                return 0;
        }
    }
}
