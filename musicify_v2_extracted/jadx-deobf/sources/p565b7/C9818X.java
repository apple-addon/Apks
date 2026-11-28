package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.seekable, 401}, m24906m = "provideChildrenForRadioByGenre")
public final class C9818X extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9819Y f35777a;

    /* JADX INFO: renamed from: b */
    public List f35778b;

    /* JADX INFO: renamed from: c */
    public int f35779c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f35780d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9819Y f35781e;

    /* JADX INFO: renamed from: f */
    public int f35782f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9818X(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35781e = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35780d = obj;
        this.f35782f |= Integer.MIN_VALUE;
        return this.f35781e.m14154o(0, this, null);
    }
}
