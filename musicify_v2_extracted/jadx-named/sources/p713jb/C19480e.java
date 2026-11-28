package p713jb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: jb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.AuthenticationCoordinator", m24904f = "AuthenticationCoordinator.kt", m24905l = {383}, m24906m = "promptForHSA2VerificationCode")
public final class C19480e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19476a f62625a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21222a f62626b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f62627c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19476a f62628d;

    /* JADX INFO: renamed from: e */
    public int f62629e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19480e(C19476a c19476a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62628d = c19476a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62627c = obj;
        this.f62629e |= Integer.MIN_VALUE;
        return this.f62628d.m25835d(null, this);
    }
}
