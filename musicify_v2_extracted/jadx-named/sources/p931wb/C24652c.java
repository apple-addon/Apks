package p931wb;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: wb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.AnisetteProtocolAction", m24904f = "AnisetteProtocolAction.kt", m24905l = {C13449BR.isPlaying, 91, 93}, m24906m = "execute")
public final class C24652c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24651b f84082a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8346a f84083b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f84084c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24651b f84085d;

    /* JADX INFO: renamed from: e */
    public int f84086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24652c(C24651b c24651b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84085d = c24651b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84084c = obj;
        this.f84086e |= Integer.MIN_VALUE;
        return this.f84085d.mo19214a(null, this);
    }
}
