package V0;

/* JADX INFO: renamed from: V0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2550p {
    public static final android.graphics.Shader.TileMode a(int r1) {
            if (r1 != 0) goto L5
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            return r1
        L5:
            r0 = 1
            if (r1 != r0) goto Lb
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            return r1
        Lb:
            r0 = 2
            if (r1 != r0) goto L11
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            return r1
        L11:
            r0 = 3
            if (r1 != r0) goto L22
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r1 < r0) goto L1f
            android.graphics.Shader$TileMode r1 = J3.u0.a()
            return r1
        L1f:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            return r1
        L22:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            return r1
    }
}
