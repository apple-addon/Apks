package W9;

import Nj.G;
import com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import java.util.ArrayList;
import java.util.Iterator;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.player.fastplayback.FastPlaybackController", f = "FastPlaybackController.kt", l = {88}, m = "getMiniSinfs")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public G f24821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MiniSinfsMetadata f24822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f24823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f24824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f24825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24826f;

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f24825e = obj;
        this.f24826f |= Integer.MIN_VALUE;
        FastPlaybackCache fastPlaybackCache = b.f24827a;
        return b.a(null, null, null, this);
    }
}
