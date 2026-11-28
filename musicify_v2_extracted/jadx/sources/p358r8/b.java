package p358r8;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe", f = "FpdiHealthProbe.kt", l = {BR.hasOwnerRequestedToFollow}, m = "probeKeyAttestation")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f74850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f74851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74852c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, c cVar) {
        super(cVar);
        this.f74851b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74850a = obj;
        this.f74852c |= Integer.MIN_VALUE;
        a aVar = a.f74842a;
        return this.f74851b.c(this);
    }
}
