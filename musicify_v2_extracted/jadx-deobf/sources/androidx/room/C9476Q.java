package androidx.room;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p615e5.C18238a;

/* JADX INFO: renamed from: androidx.room.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.negativeOptionDrawable}, m24906m = "syncTriggers$room_runtime_release")
public final class C9476Q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18238a f34205a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f34206b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9466I f34207c;

    /* JADX INFO: renamed from: d */
    public int f34208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9476Q(C9466I c9466i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f34207c = c9466i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f34206b = obj;
        this.f34208d |= Integer.MIN_VALUE;
        return this.f34207c.m13821f(this);
    }
}
