package p180I9;

import com.apple.android.music.mediaapi.models.MediaEntity;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.jvm.internal.C19960B;

/* JADX INFO: renamed from: I9.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1455}, m24906m = "selectEntitiesSync")
public final class C2336r extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C2322d f7595a;

    /* JADX INFO: renamed from: b */
    public List f7596b;

    /* JADX INFO: renamed from: c */
    public MediaEntity f7597c;

    /* JADX INFO: renamed from: d */
    public C19960B f7598d;

    /* JADX INFO: renamed from: e */
    public boolean f7599e;

    /* JADX INFO: renamed from: f */
    public boolean f7600f;

    /* JADX INFO: renamed from: g */
    public int f7601g;

    /* JADX INFO: renamed from: h */
    public int f7602h;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f7603j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2322d f7604k;

    /* JADX INFO: renamed from: l */
    public int f7605l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2336r(C2322d c2322d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f7604k = c2322d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f7603j = obj;
        this.f7605l |= Integer.MIN_VALUE;
        return this.f7604k.mo3688m(null, null, false, 0, 0, false, this);
    }
}
