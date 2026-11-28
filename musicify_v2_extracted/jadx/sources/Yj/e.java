package Yj;

import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", l = {BR.transportButtonColorStates, BR.useBigFont}, m = "doSelectSuspend")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f27450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d<Object> f27452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, p150gi.c cVar) {
        super(cVar);
        this.f27452c = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27451b = obj;
        this.f27453d |= Integer.MIN_VALUE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f27435f;
        return this.f27452c.f(this);
    }
}
