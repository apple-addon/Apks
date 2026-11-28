package androidx.room;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: androidx.room.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.timeCaption, C13449BR.totalTime}, m24906m = "checkInvalidatedTables")
public final class C9467J extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f34147a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f34148b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9466I f34149c;

    /* JADX INFO: renamed from: d */
    public int f34150d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9467J(C9466I c9466i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f34149c = c9466i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f34148b = obj;
        this.f34150d |= Integer.MIN_VALUE;
        return C9466I.m13816a(this.f34149c, null, this);
    }
}
