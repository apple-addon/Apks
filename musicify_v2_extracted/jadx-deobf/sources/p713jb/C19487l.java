package p713jb;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: jb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.BagOperationCoordinator", m24904f = "BagOperationCoordinator.kt", m24905l = {C13449BR.extendGradientColor}, m24906m = "waitForInFlightBagRequest")
public final class C19487l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19485j f62651a;

    /* JADX INFO: renamed from: b */
    public boolean f62652b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f62653c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19485j f62654d;

    /* JADX INFO: renamed from: e */
    public int f62655e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19487l(C19485j c19485j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62654d = c19485j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62653c = obj;
        this.f62655e |= Integer.MIN_VALUE;
        return this.f62654d.m25841b(null, this);
    }
}
