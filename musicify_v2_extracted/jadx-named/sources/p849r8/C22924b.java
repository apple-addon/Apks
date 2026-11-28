package p849r8;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: r8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.diagnostics.FpdiHealthProbe", m24904f = "FpdiHealthProbe.kt", m24905l = {C13449BR.hasOwnerRequestedToFollow}, m24906m = "probeKeyAttestation")
public final class C22924b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f76572a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C22923a f76573b;

    /* JADX INFO: renamed from: c */
    public int f76574c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22924b(C22923a c22923a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f76573b = c22923a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f76572a = obj;
        this.f76574c |= Integer.MIN_VALUE;
        C22923a c22923a = C22923a.f76564a;
        return this.f76573b.m29261c(this);
    }
}
