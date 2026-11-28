package p713jb;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: jb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.AuthenticationCoordinator", m24904f = "AuthenticationCoordinator.kt", m24905l = {C13449BR.startTime}, m24906m = "shouldCancelAfterInvalidPassword")
public final class C19481f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19476a f62630a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f62631b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19476a f62632c;

    /* JADX INFO: renamed from: d */
    public int f62633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19481f(C19476a c19476a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62632c = c19476a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62631b = obj;
        this.f62633d |= Integer.MIN_VALUE;
        return this.f62632c.m25836e(null, this);
    }
}
