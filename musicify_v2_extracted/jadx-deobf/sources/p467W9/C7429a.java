package p467W9;

import com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import p292Nj.InterfaceC4052G;

/* JADX INFO: renamed from: W9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.fastplayback.FastPlaybackController", m24904f = "FastPlaybackController.kt", m24905l = {88}, m24906m = "getMiniSinfs")
public final class C7429a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC4052G f25155a;

    /* JADX INFO: renamed from: b */
    public MiniSinfsMetadata f25156b;

    /* JADX INFO: renamed from: c */
    public Iterator f25157c;

    /* JADX INFO: renamed from: d */
    public ArrayList f25158d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f25159e;

    /* JADX INFO: renamed from: f */
    public int f25160f;

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f25159e = obj;
        this.f25160f |= Integer.MIN_VALUE;
        FastPlaybackCache fastPlaybackCache = C7430b.f25161a;
        return C7430b.m9876a(null, null, null, this);
    }
}
