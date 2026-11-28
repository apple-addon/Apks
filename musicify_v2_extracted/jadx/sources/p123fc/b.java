package p123fc;

import android.graphics.Color;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static int a(int i10, int i11) {
        return Color.argb(((i10 >> 24) & 255) * i11, (i10 >> 16) & 255, (i10 >> 8) & 255, i10 & 255);
    }
}
