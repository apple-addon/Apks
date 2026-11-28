package Ic;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f7587a = Charset.forName(C.UTF8_NAME);

    void b(MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
