package p484X6;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: X6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.account.AccountCoordinator", m24904f = "AccountCoordinator.kt", m24905l = {135, C13449BR.fullName}, m24906m = "doSignIn")
public final class C7676a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f26192a;

    /* JADX INFO: renamed from: b */
    public String f26193b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f26194c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7680e f26195d;

    /* JADX INFO: renamed from: e */
    public int f26196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7676a(C7680e c7680e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26195d = c7680e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26194c = obj;
        this.f26196e |= Integer.MIN_VALUE;
        C7680e c7680e = C7680e.f26212a;
        return this.f26195d.m10213a(null, null, this);
    }
}
