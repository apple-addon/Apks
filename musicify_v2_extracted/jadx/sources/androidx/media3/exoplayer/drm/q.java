package androidx.media3.exoplayer.drm;

import android.os.Build;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements H3.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f31956c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f31957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f31958b;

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
        f31956c = z10;
    }

    public q(UUID uuid, byte[] bArr) {
        this.f31957a = uuid;
        this.f31958b = bArr;
    }
}
