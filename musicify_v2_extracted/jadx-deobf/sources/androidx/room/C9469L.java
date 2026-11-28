package androidx.room;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p615e5.C18238a;

/* JADX INFO: renamed from: androidx.room.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.spotlightTitle}, m24906m = "notifyInvalidation")
public final class C9469L extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9466I f34167a;

    /* JADX INFO: renamed from: b */
    public C18238a f34168b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f34169c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9466I f34170d;

    /* JADX INFO: renamed from: e */
    public int f34171e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9469L(C9466I c9466i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f34170d = c9466i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f34169c = obj;
        this.f34171e |= Integer.MIN_VALUE;
        return C9466I.m13817b(this.f34170d, this);
    }
}
