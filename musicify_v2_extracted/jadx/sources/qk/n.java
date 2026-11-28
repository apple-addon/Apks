package qk;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f74588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, f fVar, int i10, b bVar) {
        super(str, true);
        this.f74588e = fVar;
        this.f74589f = i10;
    }

    @Override // mk.a
    public final long a() {
        this.f74588e.l.getClass();
        synchronized (this.f74588e) {
            this.f74588e.f74541a0.remove(Integer.valueOf(this.f74589f));
            Unit unit = Unit.f62964a;
        }
        return -1L;
    }
}
