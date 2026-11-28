package p774n5;

import android.security.keystore.KeyGenParameterSpec;

/* JADX INFO: renamed from: n5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20751b {

    /* JADX INFO: renamed from: a */
    public static final KeyGenParameterSpec f67389a = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
}
