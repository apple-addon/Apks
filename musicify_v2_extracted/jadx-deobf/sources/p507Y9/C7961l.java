package p507Y9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Y9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController", m24904f = "WranglerPlayerController.kt", m24905l = {1052}, m24906m = "fetchMissingMetadata")
public final class C7961l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f27258a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7955f f27259b;

    /* JADX INFO: renamed from: c */
    public int f27260c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7961l(C7955f c7955f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f27259b = c7955f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f27258a = obj;
        this.f27260c |= Integer.MIN_VALUE;
        return this.f27259b.m10413c(null, null, this);
    }
}
