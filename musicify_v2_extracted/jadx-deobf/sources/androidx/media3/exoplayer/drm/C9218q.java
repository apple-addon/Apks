package androidx.media3.exoplayer.drm;

import android.os.Build;
import java.util.UUID;
import p154H3.InterfaceC1886b;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9218q implements InterfaceC1886b {

    /* JADX INFO: renamed from: c */
    public static final boolean f32432c;

    /* JADX INFO: renamed from: a */
    public final UUID f32433a;

    /* JADX INFO: renamed from: b */
    public final byte[] f32434b;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        f32432c = z10;
    }

    public C9218q(UUID uuid, byte[] bArr) {
        this.f32433a = uuid;
        this.f32434b = bArr;
    }
}
