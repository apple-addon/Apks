package p484X6;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: X6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.account.AccountCoordinator", m24904f = "AccountCoordinator.kt", m24905l = {C13449BR.horizontalMargin, C13449BR.indicatorColor}, m24906m = "signOut")
public final class C7679d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f26209a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7680e f26210b;

    /* JADX INFO: renamed from: c */
    public int f26211c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7679d(C7680e c7680e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26210b = c7680e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26209a = obj;
        this.f26211c |= Integer.MIN_VALUE;
        return this.f26210b.m10215d(this);
    }
}
