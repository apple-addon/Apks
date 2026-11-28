package p056ca;

import android.annotation.SuppressLint;
import android.content.Context;
import com.apple.android.music.player.mediarouter.cast.CastManager;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static a f36639b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CastManager f36640a;

    static {
        G.f62970a.b(a.class).i();
    }

    public a(Context context) {
        this.f36640a = CastManager.INSTANCE.getInstance(context);
    }
}
