package p565b7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b7.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.needsInputCode, C13449BR.numberSongs, 323}, m24906m = "fetchOriginalShowsEpisodes")
public final class C9809N extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9819Y f35726a;

    /* JADX INFO: renamed from: b */
    public List f35727b;

    /* JADX INFO: renamed from: c */
    public ArrayList f35728c;

    /* JADX INFO: renamed from: d */
    public MediaEntity[] f35729d;

    /* JADX INFO: renamed from: e */
    public ArrayList f35730e;

    /* JADX INFO: renamed from: f */
    public int f35731f;

    /* JADX INFO: renamed from: g */
    public int f35732g;

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f35733h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C9819Y f35734j;

    /* JADX INFO: renamed from: k */
    public int f35735k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9809N(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35734j = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35733h = obj;
        this.f35735k |= Integer.MIN_VALUE;
        return this.f35734j.m14145f(null, this);
    }
}
