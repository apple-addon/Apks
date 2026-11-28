package p713jb;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: jb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.AuthenticationCoordinator", m24904f = "AuthenticationCoordinator.kt", m24905l = {C13449BR.heroArtwork}, m24906m = "showCreateLoginChoiceDialog")
public final class C19482g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19476a f62635b;

    /* JADX INFO: renamed from: c */
    public int f62636c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19482g(C19476a c19476a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62635b = c19476a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62634a = obj;
        this.f62636c |= Integer.MIN_VALUE;
        return this.f62635b.m25837f(this);
    }
}
