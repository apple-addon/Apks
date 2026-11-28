package ca;

import android.annotation.SuppressLint;
import android.content.Context;
import com.apple.android.music.player.mediarouter.cast.CastManager;
import kotlin.jvm.internal.C19965G;

/* JADX INFO: renamed from: ca.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10165a {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    public static C10165a f37210b;

    /* JADX INFO: renamed from: a */
    public final CastManager f37211a;

    static {
        C19965G.f64588a.mo26494b(C10165a.class).mo26515i();
    }

    public C10165a(Context context) {
        this.f37211a = CastManager.INSTANCE.getInstance(context);
    }
}
