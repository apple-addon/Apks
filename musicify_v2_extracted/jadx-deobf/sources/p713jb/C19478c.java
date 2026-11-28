package p713jb;

import com.apple.android.music.storeapi.model.ErrorCode;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: jb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.AuthenticationCoordinator", m24904f = "AuthenticationCoordinator.kt", m24905l = {64, 80}, m24906m = "performAuthentication")
public final class C19478c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19476a f62616a;

    /* JADX INFO: renamed from: b */
    public ErrorCode f62617b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f62618c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19476a f62619d;

    /* JADX INFO: renamed from: e */
    public int f62620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19478c(C19476a c19476a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62619d = c19476a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62618c = obj;
        this.f62620e |= Integer.MIN_VALUE;
        return this.f62619d.m25833b(false, this);
    }
}
