package androidx.room;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: androidx.room.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.profileUserName}, m24906m = "stopTrackingTable")
public final class C9475P extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC9500s f34197a;

    /* JADX INFO: renamed from: b */
    public String f34198b;

    /* JADX INFO: renamed from: c */
    public String[] f34199c;

    /* JADX INFO: renamed from: d */
    public int f34200d;

    /* JADX INFO: renamed from: e */
    public int f34201e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f34202f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9466I f34203g;

    /* JADX INFO: renamed from: h */
    public int f34204h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9475P(C9466I c9466i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f34203g = c9466i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f34202f = obj;
        this.f34204h |= Integer.MIN_VALUE;
        return C9466I.m13819d(this.f34203g, null, 0, this);
    }
}
