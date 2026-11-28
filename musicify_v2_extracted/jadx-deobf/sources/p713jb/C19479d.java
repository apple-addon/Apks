package p713jb;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: jb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.AuthenticationCoordinator", m24904f = "AuthenticationCoordinator.kt", m24905l = {C13449BR.pointerHeight}, m24906m = "promptForCredentials")
public final class C19479d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19476a f62621a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f62622b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19476a f62623c;

    /* JADX INFO: renamed from: d */
    public int f62624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19479d(C19476a c19476a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62623c = c19476a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62622b = obj;
        this.f62624d |= Integer.MIN_VALUE;
        return this.f62623c.m25834c(null, this);
    }
}
